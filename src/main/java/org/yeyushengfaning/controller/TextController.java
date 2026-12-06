package org.yeyushengfaning.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.yeyushengfaning.dto.ChunkEmbeddingResult;
import org.yeyushengfaning.service.ChunkEmbeddingService;
import org.yeyushengfaning.service.TextChunkService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/chunk")
public class TextController {
    private final TextChunkService textChunkService;
    private final ChunkEmbeddingService chunkEmbeddingService;
    public TextController(TextChunkService textChunkService, ChunkEmbeddingService chunkEmbeddingService) {
        this.textChunkService = textChunkService;
        this.chunkEmbeddingService = chunkEmbeddingService;
    }
    @PostMapping("/test")
    public Map<String, Object> test(@RequestBody Map<String, String> request) {
        String text = request.get("text");
        if(text == null || text.isBlank()) {
            return Map.of("error", "Input text is null or blank.");
        }

        List<ChunkEmbeddingResult> chunks = chunkEmbeddingService.splitEmbed(text);
        return Map.of("originallength", text.length(),
                "chunkCount", chunks.size(),
                "chunks", chunks);

    }
}
