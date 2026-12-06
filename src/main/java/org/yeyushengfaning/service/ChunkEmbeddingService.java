package org.yeyushengfaning.service;

import org.yeyushengfaning.dto.ChunkEmbeddingResult;

import java.util.List;

public interface ChunkEmbeddingService {
    //chunk向量化
    List<ChunkEmbeddingResult> splitEmbed(String text);
}
