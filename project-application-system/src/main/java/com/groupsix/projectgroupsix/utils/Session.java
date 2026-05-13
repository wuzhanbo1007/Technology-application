package com.groupsix.projectgroupsix.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * @author 武展博
 * @date 2022年11月24日 10:42
 */

public class Session {
    @Autowired
    private HttpServletRequest request;

    @Autowired
    private HttpServletResponse response;

    @Bean
    public HttpSession getSession(){
        HttpSession session = request.getSession();
        return session;
    }
}
