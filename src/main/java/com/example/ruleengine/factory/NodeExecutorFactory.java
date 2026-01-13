package com.example.ruleengine.factory;

import com.example.ruleengine.model.NodeType;
import com.example.ruleengine.node.*;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * 节点执行器工厂类
 * 实现工厂模式，根据节点类型创建相应的执行器
 */
public class NodeExecutorFactory {
    // 节点执行器映射，key为节点类型，value为执行器实例
    private static final Map<NodeType, NodeExecutor> executorMap = new HashMap<>();

    public NodeExecutorFactory(Map<String, NodeExecutor> map){
        Collection<NodeExecutor> values = map.values();
    }

    // 静态初始化块，注册默认的节点执行器
    static {
        executorMap.put(NodeType.FILTER, new FilterNodeExecutor());
        executorMap.put(NodeType.TRANSFORM, new TransformNodeExecutorTemplate());
        executorMap.put(NodeType.ACTION, new ActionNodeExecutor());
        executorMap.put(NodeType.MATH, new MathNodeExecutor());
        executorMap.put(NodeType.ALARM, new AlarmNodeExecutor());
        executorMap.put(NodeType.FLOW, new FlowNodeExecutor());
    }

    /**
     * 根据节点类型获取执行器
     * @param type 节点类型
     * @return 节点执行器
     * @throws IllegalArgumentException 如果节点类型未知
     */
    public static NodeExecutor getExecutor(NodeType type) {
        NodeExecutor executor = executorMap.get(type);
        if (executor == null) {
            throw new IllegalArgumentException("未知的节点类型: " + type);
        }
        return executor;
    }

    /**
     * 注册自定义节点执行器
     * @param type 节点类型
     * @param executor 节点执行器
     */
    public static void registerExecutor(NodeType type, NodeExecutor executor) {
        executorMap.put(type, executor);
    }
}
