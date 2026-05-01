# Image Analyzer

A lightweight image analysis tool built with Spring Boot. Upload any image and instantly get a detailed report including format, dimensions, file size, dominant color, and brightness level.

## What it does

- Detects image format (JPG, PNG, GIF, BMP)
- Shows image dimensions (width x height in pixels)
- Calculates file size
- Analyzes dominant color with hex code and color preview
- Measures brightness level (Dark / Medium / Bright)
- Clean dark-themed dashboard

## Tech Stack

- Java 21
- Spring Boot 4.0.6
- Spring Web + Thymeleaf
- Maven

## How to run

### Prerequisites
- Java 21+
- Maven

### Run locally

```bash
./mvnw spring-boot:run
```

Then open your browser and go to:

http://localhost:8083

## Screenshots

![Image Analyzer - Upload](screenshot2.png)

![Image Analyzer - Result](screenshot.png)

## About

Built by **Ilayda Öztürk** as a portfolio project.