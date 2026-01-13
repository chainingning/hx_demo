package com.example.ruleengine.model;

import java.util.HashMap;
import java.util.Map;

/**
 * 规则链类
 * 表示一组规则节点的集合，定义了节点间的执行流程
 */
public class RuleChain {
    // 规则链唯一标识
    private String id;
    // 规则链名称
    private String name;
    // 起始节点ID
    private String firstNodeId;
    // 规则节点映射，key为节点ID，value为节点对象
    private Map<String, RuleNode> nodes;

    /**
     * 构造函数
     * @param id 规则链ID
     * @param name 规则链名称
     */
    public RuleChain(String id, String name) {
        this.id = id;
        this.name = name;
        this.nodes = new HashMap<>();
    }

    /**
     * 获取规则链ID
     * @return 规则链ID
     */
    public String getId() {
        return id;
    }

    /**
     * 获取规则链名称
     * @return 规则链名称
     */
    public String getName() {
        return name;
    }

    /**
     * 获取起始节点ID
     * @return 起始节点ID
     */
    public String getFirstNodeId() {
        return firstNodeId;
    }

    /**
     * 设置起始节点ID
     * @param firstNodeId 起始节点ID
     */
    public void setFirstNodeId(String firstNodeId) {
        this.firstNodeId = firstNodeId;
    }

    /**
     * 获取规则节点映射
     * @return 规则节点映射
     */
    public Map<String, RuleNode> getNodes() {
        return nodes;
    }

    /**
     * 添加规则节点
     * @param node 规则节点
     */
    public void addNode(RuleNode node) {
        this.nodes.put(node.getId(), node);
    }

    /**
     * 根据节点ID获取规则节点
     * @param nodeId 节点ID
     * @return 规则节点
     */
    public RuleNode getNode(String nodeId) {
        return this.nodes.get(nodeId);
    }

    /**
     * 重写toString方法
     * @return 规则链的字符串表示
     */
    @Override
    public String toString() {
        return "RuleChain{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", firstNodeId='" + firstNodeId + '\'' +
                ", nodes=" + nodes +
                '}';
    }
}
