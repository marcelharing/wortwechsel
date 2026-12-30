#!/usr/bin/env bash
set -euo pipefail

mkdir -p tablet-results
adb shell wm size 1200x1920
adb shell wm density 240
adb shell settings put system accelerometer_rotation 0
adb shell settings put system user_rotation 0
adb shell wm size | tee tablet-results/display.txt
adb shell wm density | tee -a tablet-results/display.txt

bash ./gradlew --no-daemon :app:connectedDebugAndroidTest
bash ./gradlew --no-daemon :app:installDebug
adb shell am start -n de.wortwechsel.app/de.wortwechsel.app.MainActivity
adb shell uiautomator dump /sdcard/tablet-portrait.xml
adb exec-out screencap -p > tablet-results/portrait.png
adb pull /sdcard/tablet-portrait.xml tablet-results/portrait.xml

adb shell settings put system user_rotation 1
adb shell uiautomator dump /sdcard/tablet-landscape.xml
adb exec-out screencap -p > tablet-results/landscape.png
adb pull /sdcard/tablet-landscape.xml tablet-results/landscape.xml
adb shell dumpsys display > tablet-results/display-details.txt
