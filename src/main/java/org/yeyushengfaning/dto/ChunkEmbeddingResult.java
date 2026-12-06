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
        this.dimension = vector.length;

        int min = Math.min(10, vector.length);
        this.preview = java.util.Arrays.copyOf(vector,min);
    }
}
