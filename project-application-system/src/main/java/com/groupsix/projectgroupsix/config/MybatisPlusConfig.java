package com.groupsix.projectgroupsix.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * @author Zhang
 * @date 2022年11月28日10:12
 */
@MapperScan("com.groupsix.projectgroupsix.dao")
@Configuration
public class MybatisPlusConfig {

}
