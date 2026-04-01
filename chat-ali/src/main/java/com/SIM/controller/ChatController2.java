package com.SIM.controller;

import com.alibaba.cloud.ai.dashscope.chat.DashScopeChatOptions;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author siming
 * @version 1.0
 * Project SIM-SSM
 * Description
 * Date 2026/4/1 18:42
 */

@RestController
public class ChatController2 {

    private final ChatClient chatClient;

    public ChatController2(ChatModel chatModel) {
        this.chatClient = ChatClient.builder(chatModel)
                .defaultOptions(
                        DashScopeChatOptions.builder()
                                .withTopP(0.7)
                                .build()

                )
                .build();
    }

    @GetMapping("/chatOptions1")
    public String chat2(String prompt) {
        return chatClient.prompt(prompt)
                .user(prompt)
                .call()
                .content();
    }

}
