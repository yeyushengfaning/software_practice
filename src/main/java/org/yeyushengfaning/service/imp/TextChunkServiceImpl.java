package org.yeyushengfaning.service.imp;

import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.yeyushengfaning.service.TextChunkService;

import java.util.ArrayList;
import java.util.List;
@Service
public class TextChunkServiceImpl implements TextChunkService {
    //每个分块最多有多少个字符
    private static final int CHUNK_SIZE = 500; // Define the chunk size
    //每个分块之间的重叠字符数最多有多少个
    private static final int OVERLAP_SIZE = 50; // Define the overlap size
    @Override
    public List<String> split(String text) {
        if (text == null || text.isBlank()) {
            return List.of();
        }
        List<String> chunks = new ArrayList<>();
        int start = 0;
        while (start < text.length()) {
            int end = Math.min(start + CHUNK_SIZE, text.length());
            String chunk = text.substring(start, end).trim();
            if (!chunk.isEmpty()) {
                chunks.add(chunk);
            }
            if (end == text.length()) {
                break;
            }
            start = end - OVERLAP_SIZE;
        }
        return chunks;
    }
}
