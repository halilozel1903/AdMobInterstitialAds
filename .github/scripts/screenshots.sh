#!/usr/bin/env bash
source "$(dirname "$0")/lib.sh"

launch
sleep 15 # wait for the test ad
shot loaded "SHOW AD"
tap "SHOW AD"
sleep 5
adb exec-out screencap -p > screenshots/interstitial.png
