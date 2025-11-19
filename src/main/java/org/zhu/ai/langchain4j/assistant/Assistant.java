package org.zhu.ai.langchain4j.assistant;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import reactor.core.publisher.Flux;

import static dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT;

@AiService(
        wiringMode = EXPLICIT,
        chatModel = "openAiChatModel",
        chatMemoryProvider = "chatMemoryProviderSeaStar",
        contentRetriever = "contentRetrieverQwenQdrant")
public interface Assistant {

    @SystemMessage(fromResource = "seastar-customer-service-template.txt")
    String chat(@MemoryId Long memoryId,@UserMessage String userMessage);


    /**
     * 流式输出对话
     * @param memoryId
     * @param userMessage
     * @return
     */
    @SystemMessage(fromResource = "seastar-customer-service-template.txt")
    Flux<String> chatFlux(@MemoryId Long memoryId, @UserMessage String userMessage);

}
