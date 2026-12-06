package org.yeyushengfaning.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class ChunkEmbeddingResult {
    private final int index;
    private final String text;
    private final int dimension;
    private final float preview[];
    public ChunkEmbeddingResult(int index, String text, float[] vector){
        this.index = index;
        this.text = text;
        this.dimension = vector.length;// 向量维度 = 数组长度

        int min = Math.min(10, vector.length);// 取 10 和实际长度中较小者
        this.preview = java.util.Arrays.copyOf(vector,min); // 拷贝前 min 个元素，生成独立副本
    }
}
