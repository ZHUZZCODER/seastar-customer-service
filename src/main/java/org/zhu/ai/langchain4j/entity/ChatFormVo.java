package org.zhu.ai.langchain4j.entity;

import lombok.Data;

@Data
public class ChatFormVo {
    private Long memoryId; // 对话id
    private String message; // 用户问题
}
