package com.zzyl.common.test;

import com.baidubce.qianfan.Qianfan;
import com.baidubce.qianfan.core.auth.Auth;
import com.baidubce.qianfan.model.chat.ChatResponse;

public class AIModelTest {


    public static void main(String[] args) {
        String accessKey = System.getenv("BAIDU_ACCESS_KEY");
        String secretKey = System.getenv("BAIDU_SECRET_KEY");
        if (accessKey == null || accessKey.isBlank() || secretKey == null || secretKey.isBlank()) {
            throw new IllegalStateException(
                    "Set BAIDU_ACCESS_KEY and BAIDU_SECRET_KEY before running this manual test.");
        }
        Qianfan qianfan = new Qianfan(Auth.TYPE_OAUTH, accessKey, secretKey);

        // 指定模型
        ChatResponse resp = qianfan.chatCompletion()
                .model("ERNIE-4.0-8K-Preview")
                .addMessage("user", "帮我创建一个user用户的数据，以json格式返回")
                .temperature(0.7)
                .maxOutputTokens(2000)
                .responseFormat("json_object")
                .execute();
        System.out.println(resp.getResult());
    }
}
