package com.ai.ai4learn.repository;

import java.util.List;

public interface ChatHistoryRepository {
    /**
     * 保存会话记录
     * @param type
     * @param chatId
     */
    void save(String type, String chatId);

    /**
     * 查询会话id
     * @param type
     * @return
     */
    List<String> getChatIds(String type);
}
