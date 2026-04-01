package com.SIM.controller;

import com.alibaba.cloud.ai.dashscope.api.DashScopeApi;
import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatOptions;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * @author siming
 * @version 1.0
 * Project SIM-SSM
 * Description
 * Date 2026/4/1 18:58
 */
@RestController
public class ChatController3 {

    private final ChatModel chatModel;

    public ChatController3(ChatModel chatModel) { this.chatModel = chatModel ;}

    @GetMapping("/chatModel")
    public String chatModel(String prompt) {
        return chatModel.call(new Prompt(prompt, DashScopeChatOptions
                .builder()
                .withModel(DashScopeApi.ChatModel.QWEN_PLUS.getModel())
                .build()))
                .getResult()
                .getOutput()
                .getText();
    }

    @GetMapping("/chatStream")
    public Flux<String> chatStream(HttpServletResponse response, String prompt) {
        response.setCharacterEncoding("UTF-8");
        Flux< ChatResponse > stream = chatModel.stream(new Prompt(prompt, DashScopeChatOptions
                .builder()
                .withModel(DashScopeApi.ChatModel.QWEN_PLUS.getModel())
                .build()));
        return stream.map(resp ->resp.getResult().getOutput().getText());
    }

    @GetMapping("/chatStream1")
    public Flux<String> chatStream1(HttpServletResponse response, String prompt) {
        response.setCharacterEncoding("UTF-8");
        DashScopeChatOptions options = DashScopeChatOptions.builder()
                .withTopP(0.7)
                .withTopK(10)
                .withTemperature(0.7)
                .withMaxToken(100)
                .build();
        return chatModel.stream(new Prompt(prompt, options))
                .map(resp ->resp.getResult().getOutput().getText());
    }


}
