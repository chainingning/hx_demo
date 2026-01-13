package com.example.ruleengine.model;

/**
 * 节点类型枚举
 */
public enum NodeType {
    /**
     * 过滤节点：用于根据条件过滤消息
     */
    FILTER,

    /**
     * 属性节点：用于处理设备属性（Attributes）
     */
    ATTRIBUTES,

    /**
     * 转换节点：用于转换消息内容和格式
     */
    TRANSFORM,

    /**
     * 动作节点：用于执行各种动作
     */
    ACTION,

    /**
     * 数学计算节点：用于执行数学计算
     */
    MATH,

    /**
     * 流程控制节点：用于控制流程执行
     */
    FLOW,

    /**
     * 预警节点：用于触发预警
     */
    ALARM,

    /**
     * 外部节点：用于与外部系统集成（External）
     */
    EXTERNAL,

    /**
     * 增强过滤节点：支持更复杂的条件判断
     */
    ADVANCED_FILTER,

    /**
     * 消息类型转换节点
     */
    MESSAGE_TYPE,

    /**
     * 数据验证节点：用于数据预处理和验证（演示用）
     */
    DATA_VALIDATION,

    /**
     * 数据转换节点：用于数据转换和格式化（演示用）
     */
    DATA_TRANSFORMATION,

    /**
     * 性能监控节点：用于监控节点执行性能（演示用）
     */
    PERFORMANCE_MONITOR
}
