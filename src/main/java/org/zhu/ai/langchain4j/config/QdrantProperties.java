package org.zhu.ai.langchain4j.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "qdrant")
public class QdrantProperties {
    private String host;
    private Integer port;
    private Boolean https;
    private String collection;
    private Integer vectorDimension;
    private String distance;
}
