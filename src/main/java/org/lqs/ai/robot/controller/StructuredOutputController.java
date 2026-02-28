package org.lqs.ai.robot.controller;

import jakarta.annotation.Resource;
import org.lqs.ai.robot.model.ActorInfo;
import org.lqs.ai.robot.model.Book;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.logging.Logger;

/**
 * @Author lqs
 * @Date 2026/1/7 14:27:23
 */

@RestController
@RequestMapping("/v8/ai")
public class StructuredOutputController {
    @Resource
    private ChatClient chatClient;

    @GetMapping("/actor/films")
    public ActorInfo generate(@RequestParam(value = "name") String name) {
        return chatClient.prompt()
                .user(u -> u.text("""
                        请为演员 {actor} 生成包含5部代表作的电影作品集,
                        只包含 {actor} 担任主演的电影，不要包含任何解释说明。
                        """).param("actor", name)
                )
                .call()
                .entity(ActorInfo.class);
    }

    @GetMapping("/book-info")
    public Book getBookInfo(@RequestParam(value = "name") String bookTitle) {
        BeanOutputConverter<Book> converter = new BeanOutputConverter<>(Book.class);
        // 提示词模板
        String template = """
                请提供关于书籍《{bookTitle}》的详细信息：
                1. 作者姓名
                2. 出版年份
                3. 主要类型（数组）
                4. 书籍描述（不少于50字）
                
                不要包含任何解释说明，直接按指定格式输出。
                {format}
                """;
        PromptTemplate promptTemplate = new PromptTemplate(template);
        Prompt prompt = promptTemplate.create(Map.of("bookTitle", bookTitle, "format", converter.getFormat()));
        System.out.println(converter.getFormat());
        return chatClient.prompt(prompt).call().entity(Book.class);
    }
}
