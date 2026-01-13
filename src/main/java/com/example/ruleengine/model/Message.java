package com.example.ruleengine.model;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 消息类
 * 用于在规则链中传递数据，包含消息类型、载荷和元数据
 */
public class Message {
    // 消息唯一标识
    private String id;
    // 消息类型
    private MessageType type;
    // 消息载荷，存储实际数据
    private Map<String, Object> payload;
    // 消息元数据，存储附加信息
    private Map<String, Object> metadata;
    // 消息创建时间戳
    private long timestamp;

    /**
     * 构造函数
     * @param type 消息类型
     * @param payload 消息载荷
     */
    public Message(MessageType type, Map<String, Object> payload) {
        this.id = UUID.randomUUID().toString();
        this.type = type;
        this.payload = payload != null ? payload : new HashMap<>();
        this.metadata = new HashMap<>();
        this.timestamp = System.currentTimeMillis();
    }

    /**
     * 获取消息ID
     * @return 消息ID
     */
    public String getId() {
        return id;
    }

    /**
     * 获取消息类型
     * @return 消息类型
     */
    public MessageType getType() {
        return type;
    }

    /**
     * 获取消息载荷
     * @return 消息载荷
     */
    public Map<String, Object> getPayload() {
        return payload;
    }

    /**
     * 设置消息载荷
     * @param payload 消息载荷
     */
    public void setPayload(Map<String, Object> payload) {
        this.payload = payload;
    }

    /**
     * 获取消息元数据
     * @return 消息元数据
     */
    public Map<String, Object> getMetadata() {
        return metadata;
    }

    /**
     * 设置消息元数据
     * @param metadata 消息元数据
     */
    public void setMetadata(Map<String, Object> metadata) {
        this.metadata = metadata;
    }

    /**
     * 获取消息时间戳
     * @return 消息时间戳
     */
    public long getTimestamp() {
        return timestamp;
    }

    /**
     * 添加元数据
     * @param key 键
     * @param value 值
     */
    public void addMetadata(String key, Object value) {
        this.metadata.put(key, value);
    }

    /**
     * 添加载荷数据
     * @param key 键
     * @param value 值
     */
    public void addPayload(String key, Object value) {
        this.payload.put(key, value);
    }

    /**
     * 获取载荷中的特定值
     * @param key 键
     * @return 值
     */
    public Object getPayloadValue(String key) {
        return this.payload.get(key);
    }

    /**
     * 获取元数据中的特定值
     * @param key 键
     * @return 值
     */
    public Object getMetadataValue(String key) {
        return this.metadata.get(key);
    }

    /**
     * 重写toString方法
     * @return 消息的字符串表示
     */
    @Override
    public String toString() {
        return "Message{" +
                "id='" + id + '\'' +
                ", type=" + type +
                ", payload=" + payload +
                ", metadata=" + metadata +
                ", timestamp=" + timestamp +
                '}';
    }
}
