package com.zzyl.controller.manager;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Slf4j
@RestController
@RequestMapping("/ai/chat")
@Api(tags = "AI助手")
public class AiChatController {

    private final ExecutorService executor = Executors.newCachedThreadPool();

    @PostMapping
    @ApiOperation("发送消息给AI")
    public String chat(@RequestBody String message) {
        return "AI chat response placeholder";
    }

    @PostMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    @ApiOperation("AI流式对话")
    public SseEmitter stream(@RequestBody Map<String, String> body) {
        String message = body.getOrDefault("message", "");
        SseEmitter emitter = new SseEmitter(120000L);

        executor.execute(() -> {
            try {
                String reply = "您好！我是小智AI助手。您的问题是：「" + message + "」\n\n"
                        + "目前AI服务正在配置中，这是一个模拟回复。\n\n"
                        + "您可以尝试以下功能：\n"
                        + "- 查询老人健康数据\n"
                        + "- 查看设备告警信息\n"
                        + "- 了解护理计划安排\n\n"
                        + "完整功能将在接入大模型后开放。";

                // 模拟流式输出
                for (int i = 0; i < reply.length(); i++) {
                    emitter.send(SseEmitter.event().data(reply.substring(i, i + 1)));
                    Thread.sleep(20);
                }
                emitter.complete();
            } catch (IOException e) {
                emitter.completeWithError(e);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                emitter.completeWithError(e);
            }
        });

        return emitter;
    }
}
