@echo off
call gradlew.bat stonecutterSwitchTo26.3 :core:stonecutterSwitchTo26.3 :hud:stonecutterSwitchTo26.3 :inventory:stonecutterSwitchTo26.3 :overlays:stonecutterSwitchTo26.3 :tweaks:stonecutterSwitchTo26.3 --no-parallel --console=plain || exit /b %errorlevel%
call gradlew.bat :26.3:build --console=plain || exit /b %errorlevel%
call gradlew.bat stonecutterSwitchTo26.4 :core:stonecutterSwitchTo26.4 :hud:stonecutterSwitchTo26.4 :inventory:stonecutterSwitchTo26.4 :overlays:stonecutterSwitchTo26.4 :tweaks:stonecutterSwitchTo26.4 --no-parallel --console=plain || exit /b %errorlevel%
call gradlew.bat :26.4:build --console=plain || exit /b %errorlevel%
call gradlew.bat stonecutterSwitchTo26.3 :core:stonecutterSwitchTo26.3 :hud:stonecutterSwitchTo26.3 :inventory:stonecutterSwitchTo26.3 :overlays:stonecutterSwitchTo26.3 :tweaks:stonecutterSwitchTo26.3 --no-parallel --console=plain || exit /b %errorlevel%
