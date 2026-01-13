package com.example.ruleengine.model;

/**
 * 消息类型枚举
 */
public enum MessageType {
    /**
     * 遥测数据消息
     */
    TELEMETRY,
    /**
     * 事件消息
     */
    EVENT,
    /**
     * 预警消息
     */
    ALARM,
    /**
     * 命令消息
     */
    COMMAND
}
