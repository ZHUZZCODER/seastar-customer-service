package org.zhu.ai.langchain4j.config;

import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.qdrant.QdrantEmbeddingStore;
import io.qdrant.client.QdrantClient;
import io.qdrant.client.QdrantGrpcClient;
import io.qdrant.client.grpc.Collections;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.concurrent.ExecutionException;

@Configuration
public class EmbeddingStoreConfig {



    @Autowired
    private QdrantProperties qdrantProperties;

    /**
     * 配置embeddingStore
     * @return
     */
    @Bean
    public EmbeddingStore<TextSegment> embeddingStore(){

        return QdrantEmbeddingStore.builder()
                        .host(qdrantProperties.getHost())
                        .port(qdrantProperties.getPort())
                        .collectionName(qdrantProperties.getCollection())
                        .build();
    }

    /**
     * Qdrant gRPC 客户端 ：创建Collection
     */
    @Bean
    public QdrantGrpcClient qdrantGrpcClient() {
        return QdrantGrpcClient.newBuilder(
                        qdrantProperties.getHost(),
                        qdrantProperties.getPort(),
                        qdrantProperties.getHttps())
                .build();
    }

    /**
     * Qdrant 客户端并自动创建 collection
     */
    @Bean
    public QdrantClient qdrantClient(QdrantGrpcClient grpcClient) throws ExecutionException, InterruptedException {
        QdrantClient client = new QdrantClient(grpcClient);



        Collections.Distance distance = Collections.Distance.valueOf(qdrantProperties.getDistance());

        // Qdrant 1.8.0-beta15 返回 List<String>
        List<String> collections = client.listCollectionsAsync().get();

        boolean exists = collections.stream()
                .anyMatch(c -> c.equals(qdrantProperties.getCollection()));




        // 自动创建 collection，如果已存在会忽略
        if(!exists){
            client.createCollectionAsync(
                    qdrantProperties.getCollection(),
                    Collections.VectorParams.newBuilder()
                            .setSize(qdrantProperties.getVectorDimension())
                            .setDistance(distance)
                            .build()
            ).get();

        }

        return client;
    }
}
