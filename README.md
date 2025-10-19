# Calculator App

A dual-mode Android calculator that automatically switches between simple and scientific modes based on device orientation.

## Features

### Simple Calculator (Portrait Mode)
- Basic arithmetic operations: +, -, ×, ÷
- Decimal point support
- Percentage calculations
- Clear function
- Clean, intuitive interface

### Scientific Calculator (Landscape Mode)
- All basic calculator functions
- Trigonometric functions: sin, cos, tan
- Logarithmic functions: log, ln
- Power functions: x², x³, e^x
- Square root (√)
- Factorial (n!)
- Inverse (1/x)
- Pi constant (π)
- Backspace functionality

## How to Use

1. **Portrait Mode**: Use the simple calculator for basic arithmetic
2. **Landscape Mode**: Rotate your device to access scientific functions
3. The calculator automatically preserves your current calculation when switching orientations

## Technical Details

- Built with Kotlin and Android XML layouts
- Orientation-aware design with separate layouts for portrait and landscape
- State preservation during orientation changes
- Error handling for invalid operations
- Clean, modern UI with dark theme

## Installation

1. Open the project in Android Studio
2. Sync the project with Gradle files
3. Build and run on an Android device or emulator

## Requirements

- Android API level 21+ (Android 5.0+)
- Kotlin support
- AndroidX libraries
