package org.yeyushengfaning.controller;

import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.yeyushengfaning.dto.ChunkEmbeddingResult;
import org.yeyushengfaning.service.ChunkEmbeddingService;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/chunk")
public class TextController {

    @Resource
    private ChunkEmbeddingService chunkEmbeddingService;

    @PostMapping("/test")
    public Map<String, Object> test(@RequestBody Map<String, String> request) {
        String text = request.get("text");
        if(text == null || text.isBlank()) {
            return Map.of("error", "Input text is null or blank.");
        }

        List<ChunkEmbeddingResult> chunks = chunkEmbeddingService.splitEmbed(text);
        return Map.of("originalLength", text.length(),
                "chunkCount", chunks.size(),
                "chunks", chunks);

    }
}
