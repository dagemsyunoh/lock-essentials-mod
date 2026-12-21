plugins {
    id("dev.kikugie.loom-back-compat")
}

val submodNames = listOf("core", "hud", "overlays", "inventory", "tweaks")
val parentName = project.parent?.name ?: rootProject.name
val isSubmod = parentName in submodNames
val moduleArchiveName = if (isSubmod) "lock-$parentName" else sc.properties["mod.id"]
val mcVer = sc.current.version

version = "${sc.properties["mod.version"]}+mc$mcVer"
base.archivesName = moduleArchiveName

val requiredJava = JavaVersion.VERSION_25

repositories {
    fun strictMaven(url: String, alias: String, vararg groups: String) = exclusiveContent {
        forRepository { maven(url) { name = alias } }
        filter { groups.forEach(::includeGroup) }
    }
    strictMaven("https://cursemaven.com", "CurseForge", "curse.maven")
    strictMaven("https://modrinth.com", "Modrinth", "maven.modrinth")
}

loom {
    splitEnvironmentSourceSets()

    val modRootDir = if (isSubmod) rootProject.file(parentName) else rootProject.projectDir
    fabricModJsonPath = File(modRootDir, "src/main/resources/fabric.mod.json")

    mods {
        register(moduleArchiveName) {
            sourceSet(sourceSets["main"])
            sourceSet(sourceSets["client"])
        }
    }

    decompilerOptions.named("vineflower") {
        options.put("mark-corresponding-synthetics", "1")
    }

    runConfigs.all {
        preferGradleTask = true
        generateRunConfig = true
        runDirectory = rootProject.file("run")
        jvmArguments.add("-Dmixin.debug.export=true")
        if (!isSubmod) {
            programArguments.addAll("--username", "LockJinns")
        }
    }
}

dependencies {
    minecraft("com.mojang:minecraft:$mcVer")
    loomx.applyMojangMappings()

    modImplementation("net.fabricmc:fabric-loader:${sc.properties["deps.fabric_loader"]}")
    modImplementation("net.fabricmc.fabric-api:fabric-api:${sc.properties["deps.fabric_api"]}")
    compileOnly("com.google.j2objc:j2objc-annotations:3.0.0")

    if (isSubmod && parentName != "core") {
        evaluationDependsOn(":core")
        evaluationDependsOn(":core:$mcVer")
        val coreProj = rootProject.project(":core:$mcVer")
        implementation(coreProj)
        "clientImplementation"(coreProj.sourceSets["client"].output)
    }

    if (!isSubmod) {
        for (sub in submodNames) {
            evaluationDependsOn(":$sub")
            evaluationDependsOn(":$sub:$mcVer")
            val subProj = rootProject.project(":$sub:$mcVer")
            implementation(subProj)
            "clientImplementation"(subProj.sourceSets["client"].output)
            include(subProj)
        }
    }
}

java {
    withSourcesJar()
    targetCompatibility = requiredJava
    sourceCompatibility = requiredJava

    toolchain {
        vendor = JvmVendorSpec.ADOPTIUM
        languageVersion = JavaLanguageVersion.of(requiredJava.majorVersion)
    }
}

tasks {
    processResources {
        val archiveName = moduleArchiveName
        val modName = sc.properties["mod.name"]
        val modVer = project.version.toString()
        val mcCompat = sc.properties["mod.mc_compat"]
        val loaderVer = Regex("\\d+\\.\\d+").find(sc.properties["deps.fabric_loader"])!!.value

        inputs.property("version", modVer)
        inputs.property("minecraft_version", mcCompat)
        inputs.property("id", archiveName)
        inputs.property("name", modName)
        inputs.property("minecraft", mcCompat)
        inputs.property("loader", loaderVer)

        filesMatching("fabric.mod.json") {
            expand(
                "version" to modVer,
                "minecraft_version" to mcCompat,
                "id" to archiveName,
                "name" to modName,
                "minecraft" to mcCompat,
                "loader" to loaderVer
            )
        }

        val mixinJava = "JAVA_${requiredJava.majorVersion}"
        filesMatching("*.mixins.json") { expand("java" to mixinJava) }
    }

    val targetLibsDir = if (isSubmod) {
        rootProject.layout.projectDirectory.dir("$parentName/build/libs")
    } else {
        rootProject.layout.projectDirectory.dir("build/libs")
    }

    withType<Jar> {
        duplicatesStrategy = DuplicatesStrategy.EXCLUDE
        destinationDirectory.set(targetLibsDir)

        val archiveName = moduleArchiveName
        from(sourceSets["client"].output)
        val licenseFile = rootProject.file("LICENSE")
        if (licenseFile.exists()) {
            from(licenseFile) { rename { "${it}_$archiveName" } }
        }
    }

    afterEvaluate {
        tasks.withType<org.gradle.jvm.tasks.Jar>().configureEach {
            destinationDirectory.set(targetLibsDir)
        }
    }

    val collectTask = register<Copy>("copyJarsToOut") {
        group = "build"
        description = "Builds mod jars and copies results to root `out/{mc version}/`"
        outputs.upToDateWhen { false }

        from(project.tasks.named("jar"))

        if (!isSubmod) {
            for (sub in submodNames) {
                val subProj = rootProject.project(":$sub:$mcVer")
                from(subProj.tasks.named("jar"))
            }
        }


        into(rootProject.layout.projectDirectory.dir("out/$mcVer"))
    }

    named("build") {
        finalizedBy(collectTask)
        if (!isSubmod) {
            for (sub in submodNames) {
                dependsOn(":$sub:$mcVer:build")
            }
        }
    }
}
