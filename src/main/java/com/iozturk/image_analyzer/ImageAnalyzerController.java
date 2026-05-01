package com.iozturk.image_analyzer;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class ImageAnalyzerController {

    private final ImageAnalyzerService imageAnalyzerService;

    public ImageAnalyzerController(ImageAnalyzerService imageAnalyzerService) {
        this.imageAnalyzerService = imageAnalyzerService;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/analyze")
    public String analyze(@RequestParam("file") MultipartFile file, Model model) {
        try {
            ImageAnalyzerService.ImageReport report = imageAnalyzerService.analyze(file);
            model.addAttribute("report", report);
        } catch (Exception e) {
            model.addAttribute("error", "Resim okunamadı: " + e.getMessage());
        }
        return "result";
    }
}