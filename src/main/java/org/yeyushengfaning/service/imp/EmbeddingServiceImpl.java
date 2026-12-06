package org.yeyushengfaning.service.imp;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.yeyushengfaning.service.EmbeddingService;

@Service
public class EmbeddingServiceImpl implements EmbeddingService {

    // 注入 Spring AI 提供的 Embedding 模型
    @Autowired
    private EmbeddingModel embeddingModel;

    @Override
    public float[] embed(String text) {
        // 调用模型将文本转为向量
        // Spring AI 的 embed 方法会自动处理并返回 float[]
        return embeddingModel.embed(text);
    }
}