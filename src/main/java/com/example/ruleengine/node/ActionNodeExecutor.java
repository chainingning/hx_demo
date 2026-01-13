package com.example.ruleengine.node;

import com.example.ruleengine.model.Message;
import com.example.ruleengine.model.RuleNode;
import java.util.Map;

/**
 * 动作节点执行器
 * 执行各种动作，如日志记录、发送通知等
 */
public class ActionNodeExecutor extends NodeExecutorTemplate {
    
    /**
     * 模板变量替换方法
     * @param template 模板字符串
     * @param data 数据映射
     * @return 替换后的字符串
     */
    private String replaceTemplateVariables(String template, Map<String, Object> data) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < template.length()) {
            int start = template.indexOf("${", i);
            if (start == -1) {
                result.append(template.substring(i));
                break;
            }
            result.append(template.substring(i, start));
            int end = template.indexOf("}", start);
            if (end == -1) {
                result.append(template.substring(start));
                break;
            }
            String key = template.substring(start + 2, end);
            Object value = data.get(key);
            if (value != null) {
                result.append(value.toString());
            }
            i = end + 1;
        }
        return result.toString();
    }

    /**
     * 执行动作逻辑
     * @param message 消息对象
     * @param node 规则节点
     * @return 执行结果，固定返回"next"
     */
    @Override
    protected String doExecute(Message message, RuleNode node) {
        // 获取动作类型，默认值为"log"
        String actionType = getConfigValue(node, "actionType", "log");

        // 根据动作类型执行不同的逻辑
        switch (actionType) {
            case "log":
                System.out.println("LOG Action: " + message);
                break;
            case "notification":
                // 获取通知模板
                String messageTemplate = getConfigValue(node, "messageTemplate", "Event occurred");
                // 替换模板变量
                String formattedMessage = replaceTemplateVariables(messageTemplate, message.getPayload());
                System.out.println("NOTIFICATION: " + formattedMessage);
                break;
            case "custom":
                // 获取自定义动作
                String customAction = getConfigValue(node, "customAction", null);
                if (customAction != null) {
                    System.out.println("CUSTOM ACTION: " + customAction);
                }
                break;
            default:
                System.out.println("UNKNOWN ACTION: " + actionType);
        }

        return "next";
    }
}
