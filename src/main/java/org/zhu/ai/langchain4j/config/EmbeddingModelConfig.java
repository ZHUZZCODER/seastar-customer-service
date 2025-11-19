package org.zhu.ai.langchain4j.config;

import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.openai.OpenAiEmbeddingModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class EmbeddingModelConfig {
    @Bean
    public EmbeddingModel embeddingModel() {
        return OpenAiEmbeddingModel.builder()
                // Ollama的OpenAI兼容API地址（默认端口11434，务必正确）
                .baseUrl("https://model.gzseastar.com/v1")
                // Ollama无需真实APIKey，填任意非空字符串即可
                .apiKey("")
                // 必须指定Ollama中部署的嵌入模型名（qwen3-embedding）
                .modelName("qwen3-embedding")
                // 可选：设置超时时间（避免Ollama启动慢导致超时）
                .timeout(Duration.ofSeconds(600)) // 60秒超时（推荐）
                .build();
    }
}
