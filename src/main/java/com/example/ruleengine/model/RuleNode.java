package com.example.ruleengine.model;


import java.util.HashMap;
import java.util.Map;

/**
 * 规则节点类
 * 表示规则链中的一个节点，包含节点类型、配置和连接信息
 */
public class RuleNode {

    // 节点唯一标识
    private String id;
    // 节点类型
    private NodeType type;
    // 节点名称
    private String name;
    // 节点配置
    private Map<String, Object> configuration;
    // 节点连接关系，key为关系类型，value为目标节点ID
    private Map<String, String> connections;

    /**
     * 构造函数
     * @param id 节点ID
     * @param type 节点类型
     * @param name 节点名称
     */
    public RuleNode(String id, NodeType type, String name) {
        this.id = id;
        this.type = type;
        this.name = name;
        this.configuration = new HashMap<>();
        this.connections = new HashMap<>();
    }

    /**
     * 获取节点ID
     * @return 节点ID
     */
    public String getId() {
        return id;
    }

    /**
     * 获取节点类型
     * @return 节点类型
     */
    public NodeType getType() {
        return type;
    }

    /**
     * 获取节点名称
     * @return 节点名称
     */
    public String getName() {
        return name;
    }

    /**
     * 获取节点配置
     * @return 节点配置
     */
    public Map<String, Object> getConfiguration() {
        return configuration;
    }

    /**
     * 设置节点配置
     * @param configuration 节点配置
     */
    public void setConfiguration(Map<String, Object> configuration) {
        this.configuration = configuration;
    }

    /**
     * 添加节点配置项
     * @param key 配置键
     * @param value 配置值
     */
    public void addConfiguration(String key, Object value) {
        this.configuration.put(key, value);
    }

    /**
     * 获取节点连接关系
     * @return 节点连接关系
     */
    public Map<String, String> getConnections() {
        return connections;
    }

    /**
     * 设置节点连接关系
     * @param connections 节点连接关系
     */
    public void setConnections(Map<String, String> connections) {
        this.connections = connections;
    }

    /**
     * 添加节点连接
     * @param relationType 关系类型
     * @param targetNodeId 目标节点ID
     */
    public void addConnection(String relationType, String targetNodeId) {
        this.connections.put(relationType, targetNodeId);
    }

    /**
     * 重写toString方法
     * @return 节点的字符串表示
     */
    @Override
    public String toString() {
        return "RuleNode{" +
                "id='" + id + '\'' +
                ", type=" + type +
                ", name='" + name + '\'' +
                ", configuration=" + configuration +
                ", connections=" + connections +
                '}';
    }
}
