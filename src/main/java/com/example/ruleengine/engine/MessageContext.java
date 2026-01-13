package com.example.ruleengine.engine;



import com.example.ruleengine.model.Message;

import javax.management.relation.RelationType;
import java.util.ArrayList;
import java.util.List;

/**
 * 消息上下文 - 封装消息在规则链中的处理状态
 * @deprecated 使用 @see RuleEngineEvent
 */
public class MessageContext {
    
    /**
     * 当前处理的消息
     */
    private Message message;
    
    /**
     * 当前节点ID
     */
    private String currentNodeId;
    
    /**
     * 输出关系类型（决定下一步流向）
     */
    private RelationType outputRelation;
    
    /**
     * 错误信息（如果有）
     */
    private String error;
    
    /**
     * 是否处理成功
     */
    private boolean success = true;
    
    /**
     * 执行路径（用于调试和追踪）
     */
    private List<String> executionPath = new ArrayList<>();
    
    public MessageContext(Message message) {
        this.message = message;
    }
    
    /**
     * 记录执行路径
     */
    public void recordPath(String nodeId, String nodeName) {
        executionPath.add(String.format("[%s] %s", nodeId, nodeName));
    }
    
    /**
     * 标记失败
     */
    public void markFailure(String error) {
        this.success = false;
        this.error = error;
    }
    
    /**
     * 标记成功
     */
    public void markSuccess(RelationType relation) {
        this.success = true;
        this.outputRelation = relation;
    }
}
