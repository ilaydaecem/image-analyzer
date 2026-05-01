package com.iozturk.image_analyzer;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.InputStream;

@Service
public class ImageAnalyzerService {

    public ImageReport analyze(MultipartFile file) throws Exception {
        String filename = file.getOriginalFilename();
        String format = getExtension(filename);
        long sizeBytes = file.getSize();
        String sizeFormatted = formatSize(sizeBytes);

        InputStream inputStream = file.getInputStream();
        BufferedImage image = ImageIO.read(inputStream);

        int width = 0;
        int height = 0;
        String dominantColor = "N/A";
        String brightness = "N/A";

        if (image != null) {
            width = image.getWidth();
            height = image.getHeight();
            dominantColor = getDominantColor(image);
            brightness = getBrightness(image);
        }

        return new ImageReport(filename, format.toUpperCase(), sizeFormatted,
                width, height, dominantColor, brightness);
    }

    private String getExtension(String filename) {
        if (filename == null || !filename.contains(".")) return "unknown";
        return filename.substring(filename.lastIndexOf(".") + 1);
    }

    private String formatSize(long bytes) {
        if (bytes < 1024) return bytes + " B";
        else if (bytes < 1024 * 1024) return String.format("%.1f KB", bytes / 1024.0);
        else return String.format("%.1f MB", bytes / (1024.0 * 1024));
    }

    private String getDominantColor(BufferedImage image) {
        long r = 0, g = 0, b = 0;
        int sampleStep = Math.max(1, Math.min(image.getWidth(), image.getHeight()) / 20);
        int count = 0;

        for (int x = 0; x < image.getWidth(); x += sampleStep) {
            for (int y = 0; y < image.getHeight(); y += sampleStep) {
                int pixel = image.getRGB(x, y);
                r += (pixel >> 16) & 0xFF;
                g += (pixel >> 8) & 0xFF;
                b += pixel & 0xFF;
                count++;
            }
        }

        if (count == 0) return "N/A";
        r /= count; g /= count; b /= count;
        return String.format("#%02X%02X%02X", r, g, b);
    }

    private String getBrightness(BufferedImage image) {
        long total = 0;
        int sampleStep = Math.max(1, Math.min(image.getWidth(), image.getHeight()) / 20);
        int count = 0;

        for (int x = 0; x < image.getWidth(); x += sampleStep) {
            for (int y = 0; y < image.getHeight(); y += sampleStep) {
                int pixel = image.getRGB(x, y);
                int r = (pixel >> 16) & 0xFF;
                int g = (pixel >> 8) & 0xFF;
                int b = pixel & 0xFF;
                total += (r + g + b) / 3;
                count++;
            }
        }

        if (count == 0) return "N/A";
        long avg = total / count;
        if (avg < 85) return "Dark (" + avg + ")";
        else if (avg < 170) return "Medium (" + avg + ")";
        else return "Bright (" + avg + ")";
    }

    public record ImageReport(
            String filename,
            String format,
            String fileSize,
            int width,
            int height,
            String dominantColor,
            String brightness
    ) {}
}