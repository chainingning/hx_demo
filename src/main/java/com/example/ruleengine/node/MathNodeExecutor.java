package com.example.ruleengine.node;

import com.example.ruleengine.model.Message;
import com.example.ruleengine.model.RuleNode;
import com.googlecode.aviator.AviatorEvaluator;

/**
 * 数学计算节点执行器
 * 执行数学表达式计算并将结果存储回消息中
 */
public class MathNodeExecutor extends NodeExecutorTemplate {
    
    /**
     * 执行数学计算逻辑
     * @param message 消息对象
     * @param node 规则节点
     * @return 执行结果，成功返回"next"，失败返回"error"
     */
    @Override
    protected String doExecute(Message message, RuleNode node) {
        // 获取数学表达式
        String expression = getConfigValue(node, "expression", "");
        // 获取结果字段名
        String resultField = getConfigValue(node, "resultField", "");
        
        if (expression.isEmpty() || resultField.isEmpty()) {
            return "next";
        }
        
        // 执行数学计算
        Object result = AviatorEvaluator.execute(expression, message.getPayload());
        // 将结果存储回消息中
        message.addPayload(resultField, result);
        
        return "next";
    }
}
