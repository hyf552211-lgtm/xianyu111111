package com.feijimiao.xianyuassistant.config.rag;

import java.util.regex.Pattern;

final class AiBaseUrlNormalizer {

    private static final Pattern OPENAI_ENDPOINT_SUFFIX = Pattern.compile(
            "(?i)/(?:v1/(?:chat/completions|embeddings)|v1)/*$");
    private static final Pattern TRAILING_SLASHES = Pattern.compile("/+$");

    private AiBaseUrlNormalizer() {
    }

    static String normalize(String baseUrl) {
        if (baseUrl == null) {
            return null;
        }

        String normalized = baseUrl.trim();
        normalized = OPENAI_ENDPOINT_SUFFIX.matcher(normalized).replaceFirst("");
        return TRAILING_SLASHES.matcher(normalized).replaceFirst("");
    }
}
