package com.ilhaha.gxelevatormaintenanceintegration.server;

import com.ilhaha.gxelevatormaintenanceintegration.resp.LoginResp;

/**
 * @author ilhaha
 * @Create 2026/2/2 15:15
 */
public interface ConnectionService {

    /**
     * 登录获取 token
     * @return LoginResponse 包含 token, code, msg
     */
    LoginResp login();
}
