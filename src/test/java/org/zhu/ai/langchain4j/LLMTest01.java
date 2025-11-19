package org.zhu.ai.langchain4j;

import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.spring.AiService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.zhu.ai.langchain4j.assistant.Assistant;

@SpringBootTest
@ImportAutoConfiguration(exclude = {DataSourceAutoConfiguration.class})
public class LLMTest01 {

    @Autowired
    private OpenAiChatModel openAiChatModel;

    // @Test
    // public void testGPTDemo(){
    //     // 初始化模型
    //     OpenAiChatModel model = OpenAiChatModel.builder()
    //             // langChain4j提供的代理服务器，该代理服务器会将演示密钥替换成真实密钥，再将请求转发给OpenAI API
    //             .baseUrl("http://langchain4j.dev/demo/openai/v1") // 设置模型api地址 (如果apiKey="demo",则可省略baseUrl的地址)
    //             .apiKey("demo") // 设置模型apikey
    //             .modelName("gpt-4o-mini") // 设置模型名称
    //             .build();
    //     // 向模型提问
    //     String answer = model.chat("你好");
    //     // 输出结果
    //     System.out.println(answer);
    // }

    // @Test
    // public void llmTest(){
    //    String message =  openAiChatModel.chat("你是谁");
    //    System.out.println(message);
    // }

    // /**
    //  * 手动测试aiService
    //  */
    // @Test
    // public void aiServiceTest(){
    //    Assistant assistant = AiServices.create(Assistant.class,openAiChatModel);
    //    String answer = assistant.chat("你是谁");
    //    System.out.println(answer);
    // }

    @Autowired
    private Assistant assistant;

    // /**
    //  * AiService注解测试
    //  */
    // @Test
    // public void aiServiceTest02(){
    //     String answer = assistant.chat("你是谁");
    //     System.out.println("answer="+answer);
    // }

    @Test
    public void aiServiceTest03(){
        String answer = openAiChatModel.chat("你是谁");
        System.out.println("answer="+answer);
    }
}
