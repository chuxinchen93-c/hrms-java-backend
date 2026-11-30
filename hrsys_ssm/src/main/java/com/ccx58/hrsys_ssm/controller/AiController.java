package com.ccx58.hrsys_ssm.controller;

import com.ccx58.hrsys_ssm.service.AiService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin
@RestController
@RequestMapping("ai")
@Tag(name = "AI Controller", description = "智能助手对话接口")
public class AiController {

    @Autowired
    AiService aiService;

    @Operation(summary = "对话", description = "发送消息获取 AI 回复")
    @PostMapping("chat")
    @SuppressWarnings("unchecked")
    public Map<String, Object> chat(@RequestBody Map<String, Object> body) {
        String account = body.get("account") == null ? "" : String.valueOf(body.get("account"));
        String message = body.get("message") == null ? "" : String.valueOf(body.get("message"));
        List<Map<String, String>> history = null;
        Object rawHistory = body.get("history");
        if (rawHistory instanceof List) {
            history = (List<Map<String, String>>) rawHistory;
        }
        String reply = aiService.chat(account, message, history);
        Map<String, Object> result = new HashMap<>();
        result.put("reply", reply);
        return result;
    }
}
