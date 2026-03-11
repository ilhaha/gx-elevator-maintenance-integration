package com.ilhaha.gxelevatormaintenanceintegration.task;

import com.ilhaha.gxelevatormaintenanceintegration.resp.LoginResp;
import com.ilhaha.gxelevatormaintenanceintegration.server.ConnectionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class ConnectionTask {

    private static final Logger logger = LoggerFactory.getLogger(ConnectionTask.class);

    @Resource
    private ConnectionService connectionService;

    /**
     * 每 5 分钟刷新一次 token
     */
    @Scheduled(fixedRate = 5 * 60 * 1000)
    public void refreshTokenEveryFiveMinutes() {
        LoginResp loginResp = connectionService.login();
        if (loginResp.getCode() == 200) {
            // 手写日志
        } else {
            logger.error("Token 获取失败: {}", loginResp);
        }
    }
}
