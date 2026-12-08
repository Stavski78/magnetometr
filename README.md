# Magnetometer

A simple Android magnetometer app written in Kotlin.

![1](https://i.postimg.cc/gcyF8ZBj/1000015538.jpg)

## Features

- Reads magnetic field data from the phone's magnetometer.
- Displays magnetic field strength in microteslas (µT).
- Shows a basic status based on the measured field strength.
- Displays a message if the device does not have a magnetometer.

## Requirements

- An Android device with a magnetic field sensor.
- Android Studio to build and run the app.

## Notes

The app uses Android's `SensorManager` and `Sensor.TYPE_MAGNETIC_FIELD` APIs.

If the readings seem inaccurate, move the phone in a figure-eight pattern several times to recalibrate the sensor.

This repository contains the app's source files and resources. Add them to the corresponding locations in an Android Studio project.
