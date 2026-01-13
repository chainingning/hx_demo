package com.example.ruleengine.node;

import com.example.ruleengine.model.Message;
import com.example.ruleengine.model.RuleNode;

/**
 * 流程节点执行器
 * 用于控制流程执行（继续、结束、分支等）
 */
public class FlowNodeExecutor extends NodeExecutorTemplate {
    
    /**
     * 执行流程控制逻辑
     * @param message 消息对象
     * @param node 规则节点
     * @return 执行结果，用于控制流程方向
     */
    @Override
    protected String doExecute(Message message, RuleNode node) {
        // 获取流程类型，默认值为"continue"
        String flowType = getConfigValue(node, "flowType", "continue");

        // 根据流程类型执行不同的逻辑
        switch (flowType) {
            case "continue":
                return "next";
            case "end":
                return "end";
            case "fork":
                return "fork";
            case "join":
                return "join";
            default:
                return "next";
        }
    }
}
