package com.javarush.jira;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.Import;

@Import(TestSecurityConfig.class)
class JiraRushApplicationTests extends BaseTests {
    @Test
    void contextLoads() {
    }
}
