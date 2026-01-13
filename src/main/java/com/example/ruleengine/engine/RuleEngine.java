package com.example.ruleengine.engine;

import com.example.ruleengine.factory.NodeExecutorFactory;
import com.example.ruleengine.model.Message;
import com.example.ruleengine.model.RuleChain;
import com.example.ruleengine.model.RuleNode;
import com.example.ruleengine.node.NodeExecutor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 规则引擎核心类
 * 负责管理规则链、执行规则和处理消息流
 */
public class RuleEngine {
    // 规则链映射，使用private final修饰，增强封装性
    private final Map<String, RuleChain> ruleChains;
    // 事件监听器列表，用于实现观察者模式
    private final List<RuleEngineEventListener> eventListeners;

    /**
     * 构造函数
     */
    public RuleEngine() {
        this.ruleChains = new HashMap<>();
        this.eventListeners = new ArrayList<>();
    }

    /**
     * 注册规则链
     * @param ruleChain 规则链对象
     */
    public void registerRuleChain(RuleChain ruleChain) {
        ruleChains.put(ruleChain.getId(), ruleChain);
    }

    /**
     * 注销规则链
     * @param ruleChainId 规则链ID
     */
    public void unregisterRuleChain(String ruleChainId) {
        ruleChains.remove(ruleChainId);
    }

    /**
     * 注册事件监听器
     * @param listener 事件监听器
     */
    public void registerEventListener(RuleEngineEventListener listener) {
        if (!eventListeners.contains(listener)) {
            eventListeners.add(listener);
        }
    }

    /**
     * 注销事件监听器
     * @param listener 事件监听器
     */
    public void unregisterEventListener(RuleEngineEventListener listener) {
        eventListeners.remove(listener);
    }

    /**
     * 处理消息
     * @param ruleChainId 规则链ID
     * @param message 消息对象
     */
    public void processMessage(String ruleChainId, Message message) {
        RuleChain ruleChain = ruleChains.get(ruleChainId);
        if (ruleChain == null) {
            throw new IllegalArgumentException("规则链不存在: " + ruleChainId);
        }

        executeRuleChain(ruleChainId, ruleChain, message);
    }

    /**
     * 执行规则链
     * @param ruleChainId 规则链ID
     * @param ruleChain 规则链对象
     * @param message 消息对象
     */
    private void executeRuleChain(String ruleChainId, RuleChain ruleChain, Message message) {
        // 触发规则链开始事件
        fireEvent(new RuleEngineEvent(RuleEngineEvent.EventType.RULE_CHAIN_START, ruleChainId, message));
        
        String currentNodeId = ruleChain.getFirstNodeId();

        while (currentNodeId != null && !"end".equals(currentNodeId)) {
            RuleNode currentNode = ruleChain.getNode(currentNodeId);
            if (currentNode == null) {
                break;
            }
            
            // 触发节点执行开始事件
            fireEvent(new RuleEngineEvent(
                    RuleEngineEvent.EventType.NODE_EXECUTE_START, 
                    ruleChainId, 
                    currentNodeId, 
                    message));

            String relationType = null;
            try {
                NodeExecutor executor = NodeExecutorFactory.getExecutor(currentNode.getType());
                relationType = executor.execute(message, currentNode);
                
                // 如果是预警节点，且触发了预警，发送预警事件
                if (relationType != null && relationType.equals("alarm")) {
                    fireEvent(new RuleEngineEvent(
                            RuleEngineEvent.EventType.ALARM_TRIGGERED, 
                            ruleChainId, 
                            currentNodeId, 
                            message));
                }
            } catch (Exception e) {
                // 触发错误事件
                fireEvent(new RuleEngineEvent(
                        RuleEngineEvent.EventType.ERROR_OCCURRED, 
                        ruleChainId, 
                        currentNodeId, 
                        message, 
                        e));
                relationType = "error";
            }
            
            // 触发节点执行结束事件
            fireEvent(new RuleEngineEvent(
                    RuleEngineEvent.EventType.NODE_EXECUTE_END, 
                    ruleChainId, 
                    currentNodeId, 
                    message));

            if ("end".equals(relationType)) {
                break;
            }

            currentNodeId = currentNode.getConnections().get(relationType);
        }
        
        // 触发规则链结束事件
        fireEvent(new RuleEngineEvent(RuleEngineEvent.EventType.RULE_CHAIN_END, ruleChainId, message));
    }
    
    /**
     * 触发事件
     * @param event 事件对象
     */
    private void fireEvent(RuleEngineEvent event) {
        // 遍历所有事件监听器，触发事件
        for (RuleEngineEventListener listener : new ArrayList<>(eventListeners)) {
            listener.onEvent(event);
        }
    }

    /**
     * 获取规则链映射（返回不可修改的映射，增强封装性）
     * @return 规则链映射
     */
    public Map<String, RuleChain> getRuleChains() {
        return new HashMap<>(ruleChains);
    }
}
