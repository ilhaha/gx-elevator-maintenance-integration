package com.ilhaha.gxelevatormaintenanceintegration.server.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ilhaha.gxelevatormaintenanceintegration.config.ConnectionProperties;
import com.ilhaha.gxelevatormaintenanceintegration.resp.LoginResp;
import com.ilhaha.gxelevatormaintenanceintegration.server.ConnectionService;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;
import java.time.Instant;

/**
 * @author ilhaha
 * @Create 2026/2/2 15:15
 */
@Service
public class ConnectionServiceImpl implements ConnectionService {

    @Resource
    private ConnectionProperties connectionProperties;

    @Resource
    private RestTemplate restTemplate;

    @Resource
    private ObjectMapper objectMapper;


    /**
     * 登录获取 token
     * @return LoginResponse 包含 token, code, msg
     */
    @Override
    public LoginResp login() {
        try {
            String url = connectionProperties.getLoginUrl();

            // 请求头
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);
            headers.add("timestamp", String.valueOf(Instant.now().getEpochSecond()));

            // 请求体
            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
            body.add("username", connectionProperties.getUsername());
            body.add("password", connectionProperties.getPassword());

            HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

            // 发送请求
            ResponseEntity<String> responseEntity = restTemplate.postForEntity(url, requestEntity, String.class);

            // 解析 JSON
            return objectMapper.readValue(responseEntity.getBody(), LoginResp.class);

        } catch (Exception e) {
            e.printStackTrace();
            LoginResp error = new LoginResp();
            error.setCode(-1);
            error.setMsg("登录请求失败: " + e.getMessage());
            return error;
        }
    }
}

