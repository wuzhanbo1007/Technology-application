package com.groupsix.projectgroupsix.vo;

import lombok.Data;

/**
 * @author Zhang
 * @date 2022年11月24日15:17
 */
@Data
public class UserVo {
    private String username;
    private Integer gId;

    public UserVo(String username, Integer gId)
    {
        this.username = username;
        this.gId = gId;
    }


    public UserVo(String username)
    {
        this.username = username;
    }

    public UserVo(Integer gId) {
        this.gId = gId;
    }
}
