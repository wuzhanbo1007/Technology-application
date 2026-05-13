package com.groupsix.projectgroupsix;

import com.groupsix.projectgroupsix.service.ExpertService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DProjectGroupSixApplicationTests {

    @Autowired
    private ExpertService expertService;

    @Test
    void contextLoads() {
      /*  boolean delete = expertService.delete(3);
        System.out.println(delete);*/

    }
}
