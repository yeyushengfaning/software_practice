package org.yeyushengfaning.controller;

import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.yeyushengfaning.service.EmbeddingService;

import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/api/embed")
public class EmbeddingController {

    @Resource
    private EmbeddingService embeddingService;

    @RequestMapping("/test")
    public Map<String, Object> test(@RequestParam(defaultValue = "恋爱关系中，良好的沟通应该怎么做？") String text) {

        float[] vector = embeddingService.embed(text);

        return Map.of("text", text,
                "dimension", vector.length,
                "preview", Arrays.copyOf(vector,Math.min(10,vector.length)));
    }
}
