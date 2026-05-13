package com.groupsix.projectgroupsix.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author 武展博
 * @date 2022年11月25日 12:32
 */
@Data
@NoArgsConstructor
public class LoginVo {
    private String username;
    private String password;

    public LoginVo(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public LoginVo(String username) {
        this.username = username;
    }
}
