package com.example.ruleengine.node;

import com.example.ruleengine.model.Message;
import com.example.ruleengine.model.RuleNode;

/**
 * 节点执行器抽象基类
 * 实现模板方法模式，定义节点执行的基本流程
 */
public abstract class NodeExecutorTemplate implements NodeExecutor {
    
    /**
     * 模板方法：定义节点执行的整体流程
     * @param message 消息对象
     * @param node 规则节点
     * @return 执行结果，用于确定下一个节点
     */
    @Override
    public final String execute(Message message, RuleNode node) {
        try {
            // 预处理阶段
            preExecute(message, node);
            
            // 核心执行逻辑（由子类实现）
            String result = doExecute(message, node);
            
            // 后处理阶段
            postExecute(message, node);
            
            return result;
        } catch (Exception e) {
            // 异常处理
            handleException(message, node, e);
            return "error";
        }
    }
    
    /**
     * 预处理方法，在核心执行逻辑前调用
     * @param message 消息对象
     * @param node 规则节点
     */
    protected void preExecute(Message message, RuleNode node) {
        // 默认实现为空，子类可根据需要重写
        System.out.println("111");
    }
    
    /**
     * 核心执行逻辑，由子类实现
     * @param message 消息对象
     * @param node 规则节点
     * @return 执行结果
     */
    protected abstract String doExecute(Message message, RuleNode node);
    
    /**
     * 后处理方法，在核心执行逻辑后调用
     * @param message 消息对象
     * @param node 规则节点
     */
    protected void postExecute(Message message, RuleNode node) {
        // 默认实现为空，子类可根据需要重写
    }
    
    /**
     * 异常处理方法
     * @param message 消息对象
     * @param node 规则节点
     * @param e 异常对象
     */
    protected void handleException(Message message, RuleNode node, Exception e) {
        // 默认实现：打印异常信息
        System.err.println("节点执行异常 - 节点ID: " + node.getId() + ", 节点名称: " + node.getName());
        e.printStackTrace();
    }
    
    /**
     * 获取节点配置参数
     * @param node 规则节点
     * @param key 配置键
     * @param defaultValue 默认值
     * @param <T> 配置值类型
     * @return 配置值
     */
    @SuppressWarnings("unchecked")
    protected <T> T getConfigValue(RuleNode node, String key, T defaultValue) {
        Object value = node.getConfiguration().get(key);
        return value != null ? (T) value : defaultValue;
    }
}
