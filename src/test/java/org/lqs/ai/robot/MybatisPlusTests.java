package org.lqs.ai.robot;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.lqs.ai.robot.domain.dos.ChatDO;
import org.lqs.ai.robot.domain.mapper.ChatMapper;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.UUID;

@SpringBootTest
class MybatisPlusTests {

    @Resource
    private ChatMapper chatMapper;

    /**
     * 添加数据
     */
    @Test
    void testInsert() {
        chatMapper.insert(ChatDO.builder()
                        .uuid(UUID.randomUUID().toString())
                        .summary("新对话")
                        .createTime(LocalDateTime.now())
                        .updateTime(LocalDateTime.now())
                        .build());
    }

}
