package com.groupsix.projectgroupsix.domain;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * @author wangzihao
 * @date 2022年11月23日17:00
 */
@Data
@ToString
@NoArgsConstructor  //无参构造
public class CategoryUnit {
    private Integer categoryId;  //项目id
    private Integer unitId;      //单位id
}
