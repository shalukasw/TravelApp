# Travel Companion App

## Overview
The Travel Companion App is an Android mobile application developed using Kotlin in Android Studio. The purpose of this app is to assist international travellers by providing quick and accurate conversions for essential values such as currency, fuel efficiency, and temperature.

## Features
- Currency conversion (USD, AUD, EUR, JPY, GBP)
- Fuel and distance conversion (mpg, km/L, Gallon, Liter, Nautical Mile, Kilometer)
- Temperature conversion (Celsius, Fahrenheit, Kelvin)
- Input validation and error handling:
  - Prevents empty input
  - Prevents non-numeric values
  - Handles identity conversions (same unit)
  - Restricts invalid negative values
- User-friendly interface with modern UI design
- Swap and clear functionality for better usability

## Conversion Logic
The application uses fixed conversion rates as specified in the assignment:

### Currency
- 1 USD = 1.55 AUD
- 1 USD = 0.92 EUR
- 1 USD = 148.50 JPY
- 1 USD = 0.78 GBP

### Fuel & Distance
- 1 mpg = 0.425 km/L
- 1 Gallon = 3.785 Liters
- 1 Nautical Mile = 1.852 Kilometers

### Temperature
- Fahrenheit = (Celsius × 1.8) + 32
- Celsius = (Fahrenheit − 32) / 1.8
- Kelvin = Celsius + 273.15

## Technologies Used
- Kotlin (Programming Language)
- Android Studio (IDE)
- XML (User Interface Design)
- Android SDK

## Project Structure
- `MainActivity.kt` → Handles UI interaction, validation, and conversion logic
- `activity_main.xml` → Defines the user interface layout
- `res/values` → Contains themes, colors, and strings

## How to Run the Project
1. Clone this repository:
   ```bash
   git clone https://github.com/yourusername/TravelApp.git
