package com.example.ruleengine.node;

import com.example.ruleengine.model.Message;
import com.example.ruleengine.model.RuleNode;

public interface NodeExecutor {
    String execute(Message message, RuleNode node);
}
