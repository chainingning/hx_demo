package com.example.ruleengine;

import com.example.ruleengine.engine.RuleEngine;
import com.example.ruleengine.engine.RuleEngineEvent;
import com.example.ruleengine.engine.RuleEngineEventListener;
import com.example.ruleengine.model.Message;
import com.example.ruleengine.model.MessageType;
import com.example.ruleengine.model.NodeType;
import com.example.ruleengine.model.RuleChain;
import com.example.ruleengine.model.RuleNode;
import org.junit.Before;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class RuleEngineTest {
    private RuleEngine ruleEngine;

    @Before
    public void setUp() {
        ruleEngine = new RuleEngine();

        // 注册事件监听器，增强告警检测功能
        ruleEngine.registerEventListener(new RuleEngineEventListener() {
            @Override
            public void onEvent(RuleEngineEvent event) {
                System.out.println("[EVENT] " + event.getType() + " - RuleChain: " + event.getRuleChainId() +
                        (event.getNodeId() != null ? ", Node: " + event.getNodeId() : "") +
                        ", Timestamp: " + event.getTimestamp());

                // 特别标记告警事件
                if (event.getType() == RuleEngineEvent.EventType.ALARM_TRIGGERED) {
                    System.out.println("[ALARM DETECTED] 告警已触发！");
                    System.out.println("[ALARM DETAILS] " +
                            "告警类型: " + event.getMessage().getMetadata().get("alarmType") +
                            ", 消息内容: " + event.getMessage().getPayload());
                }
            }
        });
    }

    /**
     * 创建温度监控规则链，适用于每一步计算，完整的链路
     * @return 规则链ID
     */
    private String createTemperatureMonitoringRuleChain() {
        // 创建规则链
        RuleChain ruleChain = new RuleChain("rc-1", "Temperature Monitoring");

        // 创建过滤节点：温度超过30度
        RuleNode filterNode = new RuleNode("n1", NodeType.FILTER, "Temperature Filter");
        filterNode.addConfiguration("expression", "temperature > 30");
        filterNode.addConnection("true", "n2");
        filterNode.addConnection("false", "n6");
        ruleChain.addNode(filterNode);

        // 创建数学计算节点：计算温度变化率
        RuleNode mathNode = new RuleNode("n2", NodeType.MATH, "Temperature Change Rate");
        mathNode.addConfiguration("expression", "(temperature - prevTemperature) / (currentTime - prevTime)");
        mathNode.addConfiguration("resultField", "tempChangeRate");
        mathNode.addConnection("next", "n3");
        ruleChain.addNode(mathNode);

        // 创建转换节点：格式化数据
        RuleNode transformNode = new RuleNode("n3", NodeType.TRANSFORM, "Data Transformer");
        Map<String, String> mappings = new HashMap<>();
        mappings.put("formattedTemp", "'Current temperature: ' + temperature + '°C'");
        mappings.put("status", "temperature > 35 ? 'CRITICAL' : (temperature > 30 ? 'WARNING' : 'NORMAL')");
        transformNode.addConfiguration("mappings", mappings);
        transformNode.addConnection("next", "n4");
        ruleChain.addNode(transformNode);

        // 创建预警节点：温度过高预警
        RuleNode alarmNode = new RuleNode("n4", NodeType.ALARM, "Temperature Alarm");
        alarmNode.addConfiguration("condition", "temperature > 35");
        alarmNode.addConfiguration("alarmType", "HIGH_TEMPERATURE");
        alarmNode.addConfiguration("alarmMessage", "Temperature exceeded critical threshold");
        alarmNode.addConnection("alarm", "n5");
        alarmNode.addConnection("normal", "n5");
        ruleChain.addNode(alarmNode);

        // 创建动作节点：发送通知
        RuleNode actionNode = new RuleNode("n5", NodeType.ACTION, "Notification Action");
        actionNode.addConfiguration("actionType", "notification");
        actionNode.addConfiguration("messageTemplate", "Temperature alert: ${formattedTemp}, Status: ${status}");
        actionNode.addConnection("next", "n6");
        ruleChain.addNode(actionNode);

        // 创建结束节点
        RuleNode endNode = new RuleNode("n6", NodeType.FLOW, "End Flow");
        endNode.addConfiguration("flowType", "end");
        ruleChain.addNode(endNode);

        // 设置起始节点
        ruleChain.setFirstNodeId("n1");

        // 注册规则链
        ruleEngine.registerRuleChain(ruleChain);

        return ruleChain.getId();
    }

    /**
     * 创建温度测试消息，适用于处理计算产出的数据
     * @param temperature 当前温度
     * @param prevTemperature 之前温度
     * @return 消息对象
     */
    private Message createTemperatureMessage(double temperature, double prevTemperature) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("temperature", temperature);
        payload.put("prevTemperature", prevTemperature);
        payload.put("currentTime", System.currentTimeMillis());
        payload.put("prevTime", System.currentTimeMillis() - 60000);
        return new Message(MessageType.TELEMETRY, payload);
    }

    @Test
    public void testNormalTemperature() {
        // 创建规则链
        String ruleChainId = createTemperatureMonitoringRuleChain();

        // 创建正常温度测试消息
        Message message = createTemperatureMessage(25.5, 24.5);

        System.out.println("=== Testing Normal Temperature ===");
        ruleEngine.processMessage(ruleChainId, message);

        // 验证结果
        System.out.println("Normal Temperature - Status: " + message.getPayload().get("status"));
        System.out.println("Normal Temperature - Alarm Triggered: " + message.getMetadata().get("alarmTriggered"));
    }

    @Test
    public void testWarningTemperature() {
        // 创建规则链
        String ruleChainId = createTemperatureMonitoringRuleChain();

        // 创建警告温度测试消息
        Message message = createTemperatureMessage(40.0, 32.0);

        System.out.println("\n=== Testing Warning Temperature ===");
        ruleEngine.processMessage(ruleChainId, message);

        // 验证结果
        System.out.println("Warning Temperature - Status: " + message.getPayload().get("status"));
        System.out.println("Warning Temperature - Alarm Triggered: " + message.getMetadata().get("alarmTriggered"));
    }
}
