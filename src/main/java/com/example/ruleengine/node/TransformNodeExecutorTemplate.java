package com.example.ruleengine.node;

import com.example.ruleengine.model.Message;
import com.example.ruleengine.model.RuleNode;
import com.googlecode.aviator.AviatorEvaluator;

import java.util.HashMap;
import java.util.Map;

/**
 * 转换节点执行器
 * 用于转换消息内容和格式
 */
public class TransformNodeExecutorTemplate extends NodeExecutorTemplate {
    
    /**
     * 执行转换逻辑
     * @param message 消息对象
     * @param node 规则节点
     * @return 执行结果，固定返回"next"
     */
    @Override
    protected String doExecute(Message message, RuleNode node) {
        // 获取转换映射配置
        @SuppressWarnings("unchecked")
        Map<String, String> mappings = getConfigValue(node, "mappings", new HashMap<>());
        
        if (mappings.isEmpty()) {
            return "next";
        }
        
        // 创建新的payload，避免修改原始数据
        Map<String, Object> newPayload = new HashMap<>(message.getPayload());
        
        // 执行转换逻辑
        for (Map.Entry<String, String> entry : mappings.entrySet()) {
            String targetField = entry.getKey();
            String expression = entry.getValue();
            
            try {
                // 使用Aviator表达式计算转换结果
                Object result = AviatorEvaluator.execute(expression, message.getPayload());
                newPayload.put(targetField, result);
            } catch (Exception e) {
                // 异常已在基类中处理
                throw e;
            }
        }
        
        // 更新消息payload
        message.setPayload(newPayload);
        return "next";
    }
}
