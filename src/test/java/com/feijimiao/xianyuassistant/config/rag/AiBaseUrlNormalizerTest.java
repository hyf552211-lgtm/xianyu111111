package com.feijimiao.xianyuassistant.config.rag;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AiBaseUrlNormalizerTest {

    @Test
    void stripsChatCompletionsEndpoint() {
        assertEquals(
                "https://dashscope.aliyuncs.com/compatible-mode",
                AiBaseUrlNormalizer.normalize(
                        "https://dashscope.aliyuncs.com/compatible-mode/v1/chat/completions"));
    }

    @Test
    void stripsEmbeddingsEndpoint() {
        assertEquals(
                "https://dashscope.aliyuncs.com/compatible-mode",
                AiBaseUrlNormalizer.normalize(
                        "https://dashscope.aliyuncs.com/compatible-mode/v1/embeddings/"));
    }

    @Test
    void stripsVersionAndTrailingSlashes() {
        assertEquals(
                "https://dashscope.aliyuncs.com/compatible-mode",
                AiBaseUrlNormalizer.normalize(
                        "https://dashscope.aliyuncs.com/compatible-mode/v1///"));
    }

    @Test
    void keepsBaseUrlUnchanged() {
        assertEquals(
                "https://dashscope.aliyuncs.com/compatible-mode",
                AiBaseUrlNormalizer.normalize(
                        " https://dashscope.aliyuncs.com/compatible-mode/ "));
    }
}
