package com.example.ruleengine.node;

import com.example.ruleengine.model.Message;
import com.example.ruleengine.model.RuleNode;
import com.googlecode.aviator.AviatorEvaluator;

/**
 * 过滤节点执行器
 * 使用Aviator表达式进行条件判断，决定消息是否继续流转
 */
public class FilterNodeExecutor extends NodeExecutorTemplate {
    
    /**
     * 执行过滤逻辑
     * @param message 消息对象
     * @param node 规则节点
     * @return "true"表示条件满足，"false"表示条件不满足
     */
    @Override
    protected String doExecute(Message message, RuleNode node) {
        // 获取过滤表达式
        String expression = getConfigValue(node, "expression", "");
        
        // 表达式为空时，默认通过
        if (expression.isEmpty()) {
            return "true";
        }
        
        // 执行Aviator表达式计算
        Boolean result = (Boolean) AviatorEvaluator.execute(expression, message.getPayload());
        return result ? "true" : "false";
    }
}
