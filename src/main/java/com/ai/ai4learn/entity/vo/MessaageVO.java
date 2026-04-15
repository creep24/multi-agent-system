package com.ai.ai4learn.entity.vo;

import lombok.Data;
import org.springframework.ai.chat.messages.Message;

@Data
public class MessaageVO {
    private String role;
    private String content;

    public MessaageVO(Message message) {
        switch (message.getMessageType()) {
            case USER:
                role="user";
                break;
            case ASSISTANT:
                role="assistant";
                break;
            default:
                role="";
                break;
        }
        this.content = message.getText();
    }
}