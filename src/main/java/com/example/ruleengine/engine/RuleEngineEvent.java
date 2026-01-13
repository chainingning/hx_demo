package com.example.ruleengine.engine;

import com.example.ruleengine.model.Message;
import com.example.ruleengine.model.RuleNode;

/**
 * 规则引擎事件类
 * 用于表示规则执行过程中的各种事件
 */
public class RuleEngineEvent {
    /**
     * 事件类型枚举
     */
    public enum EventType {
        RULE_CHAIN_START,
        RULE_CHAIN_END,
        NODE_EXECUTE_START,
        NODE_EXECUTE_END,
        ALARM_TRIGGERED,
        ERROR_OCCURRED
    }
    
    private EventType type;
    private String ruleChainId;
    private String nodeId;
    private Message message;
    private Throwable error;
    private long timestamp;
    
    /**
     * 构造函数
     * @param type 事件类型
     * @param ruleChainId 规则链ID
     * @param message 消息对象
     */
    public RuleEngineEvent(EventType type, String ruleChainId, Message message) {
        this.type = type;
        this.ruleChainId = ruleChainId;
        this.message = message;
        this.timestamp = System.currentTimeMillis();
    }
    
    /**
     * 构造函数（带节点ID）
     * @param type 事件类型
     * @param ruleChainId 规则链ID
     * @param nodeId 节点ID
     * @param message 消息对象
     */
    public RuleEngineEvent(EventType type, String ruleChainId, String nodeId, Message message) {
        this(type, ruleChainId, message);
        this.nodeId = nodeId;
    }
    
    /**
     * 构造函数（带异常信息）
     * @param type 事件类型
     * @param ruleChainId 规则链ID
     * @param nodeId 节点ID
     * @param message 消息对象
     * @param error 异常对象
     */
    public RuleEngineEvent(EventType type, String ruleChainId, String nodeId, Message message, Throwable error) {
        this(type, ruleChainId, nodeId, message);
        this.error = error;
    }
    
    // Getters and Setters
    public EventType getType() {
        return type;
    }
    
    public String getRuleChainId() {
        return ruleChainId;
    }
    
    public String getNodeId() {
        return nodeId;
    }
    
    public Message getMessage() {
        return message;
    }
    
    public Throwable getError() {
        return error;
    }
    
    public long getTimestamp() {
        return timestamp;
    }
    
    @Override
    public String toString() {
        return "RuleEngineEvent{" +
                "type=" + type +
                ", ruleChainId='" + ruleChainId + '\'' +
                ", nodeId='" + nodeId + '\'' +
                ", message=" + message +
                ", error=" + error +
                ", timestamp=" + timestamp +
                '}';
    }
}