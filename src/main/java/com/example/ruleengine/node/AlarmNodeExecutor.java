package com.example.ruleengine.node;

import com.example.ruleengine.model.Message;
import com.example.ruleengine.model.RuleNode;
import com.googlecode.aviator.AviatorEvaluator;

/**
 * 预警节点执行器
 * 用于根据条件触发预警
 */
public class AlarmNodeExecutor extends NodeExecutorTemplate {

    //TODO NodeType executorType = NodeType.ALARM;

    /**
     * 执行预警逻辑
     * @param message 消息对象
     * @param node 规则节点
     * @return 执行结果，"alarm"表示触发预警，"normal"表示正常，"error"表示异常
     */
    @Override
    protected String doExecute(Message message, RuleNode node) {
        // 获取预警条件
        String condition = getConfigValue(node, "condition", "");
        
        if (condition.isEmpty()) {
            return "next";
        }
        
        // 获取预警类型和消息
        String alarmType = getConfigValue(node, "alarmType", "UNKNOWN");
        String alarmMessage = getConfigValue(node, "alarmMessage", "Alarm triggered");
        
        // 执行条件判断
        Boolean result = (Boolean) AviatorEvaluator.execute(condition, message.getPayload());
        
        if (result) {
            // 触发预警
            System.out.println("ALARM TRIGGERED: " + alarmType + " - " + alarmMessage);
            message.addMetadata("alarmTriggered", "true");
            message.addMetadata("alarmType", alarmType);
            return "alarm";
        }
        
        return "normal";
    }
}
