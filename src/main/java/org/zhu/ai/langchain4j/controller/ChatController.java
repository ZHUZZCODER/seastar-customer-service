package org.zhu.ai.langchain4j.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.zhu.ai.langchain4j.assistant.Assistant;
import org.zhu.ai.langchain4j.entity.ChatFormVo;
import reactor.core.publisher.Flux;

@Tag(name = "海星客服")
@RestController
@RequestMapping("/seastar")
public class ChatController {

    @Autowired
    private Assistant assistant;

    @Operation(summary = "对话")
    @PostMapping("/chat")
    public String chat(@RequestBody ChatFormVo chatFormVo){
        return assistant.chat(chatFormVo.getMemoryId(),chatFormVo.getMessage());
    }

    @Operation(summary = "流式输出对话")
    @PostMapping(value = "/chatStream",produces = "text/stream;charset=utf-8")
    public Flux<String> chatStream(@RequestBody ChatFormVo chatFormVo){
        return assistant.chatFlux(chatFormVo.getMemoryId(),chatFormVo.getMessage());
    }
}
