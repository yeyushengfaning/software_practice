package org.yeyushengfaning.service.imp;

import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.yeyushengfaning.dto.ChunkEmbeddingResult;
import org.yeyushengfaning.service.ChunkEmbeddingService;
import org.yeyushengfaning.service.EmbeddingService;
import org.yeyushengfaning.service.TextChunkService;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChunkEmbeddingServiceImpl implements ChunkEmbeddingService {
    @Resource
    private TextChunkService textChunkService;
    @Resource
    private EmbeddingService embeddingService;
    @Override
    public List<ChunkEmbeddingResult> splitEmbed(String text) {

        //拆分文本
        List<String> chunks = textChunkService.split(text);
        //保存拆分后文本向量化结果
        List<ChunkEmbeddingResult> results = new ArrayList<>();
        //分块后的每个chunk分别进行向量化
        //每个chunk都会调用embed方法
        //向量化结果存到results中
        for(int i = 0; i < chunks.size(); i++) {
            String chunk = chunks.get(i);
            float[] embedding = embeddingService.embed(chunk);
            ChunkEmbeddingResult result = new ChunkEmbeddingResult(i+1, chunk, embedding);
            results.add(result);
        }
        return results;
    }
}
