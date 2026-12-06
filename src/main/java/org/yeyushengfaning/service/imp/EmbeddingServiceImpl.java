package org.yeyushengfaning.service.imp;

import org.springframework.stereotype.Service;
import org.yeyushengfaning.service.EmbeddingService;

@Service
public class EmbeddingServiceImpl implements EmbeddingService {

    @Override
    public float[] embed(String text) {
        return new float[0];
    }
}
