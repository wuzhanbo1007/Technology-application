package com.groupsix.projectgroupsix.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author 武展博
 * @date 2022年11月23日 10:02
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserGroup {
    private Integer gId; //人员分组ID
    private String gName; //组类别名称
}
