package org.yeyushengfaning.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.yeyushengfaning.service.TextChunkService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/chunk")
public class TextController {
    private final TextChunkService textChunkService;
    public TextController(TextChunkService textChunkService) {
        this.textChunkService = textChunkService;
    }
    @RequestMapping("/test")
    public Map<String, Object> test(@RequestBody Map<String, String> request) {
        String text = request.get("text");
        if(text == null || text.isBlank()) {
            return Map.of("error", "Input text is null or blank.");
        }
        List<String> chunks = textChunkService.split(text);
        return Map.of("originallength", text.length(),
                "chunkCount", chunks.size(),
                "chunks", chunks);

    }

}
