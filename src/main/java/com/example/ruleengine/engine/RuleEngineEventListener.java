package com.example.ruleengine.engine;

/**
 * 规则引擎事件监听器接口
 * 实现观察者模式，用于监听规则执行过程中的事件
 */
public interface RuleEngineEventListener {
    
    /**
     * 处理规则引擎事件
     * @param event 事件对象
     */
    void onEvent(RuleEngineEvent event);
}