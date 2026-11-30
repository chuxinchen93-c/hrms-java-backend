package com.ccx58.hrsys_ssm.service;

import java.util.List;
import java.util.Map;

public interface AiService {

    /**
     * 调用大模型对话接口，并结合当前登录员工的业务档案回答
     *
     * @param account 当前登录账号（username/email/phone），可为空
     * @param message 用户当前输入
     * @param history 最近对话记录，元素为 {role, content}，可为空
     * @return 模型回复文本
     */
    String chat(String account, String message, List<Map<String, String>> history);
}
