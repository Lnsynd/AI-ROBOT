package org.lqs.ai.robot.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.util.List;

/**
 * @Author lqs
 * @Date 2026/1/7 14:06:54
 */
@JsonPropertyOrder({"actor", "movies"})
public record ActorInfo(String name, List<String> film) {
}
