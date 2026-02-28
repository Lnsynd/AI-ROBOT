package org.lqs.ai.robot.service;

import org.lqs.ai.robot.model.dto.SearchResultDTO;

import java.util.List;

/**
 * @Author lqs
 * @Date 2025/9/12 11:17:13
 */
public interface SearXNGService {

    List<SearchResultDTO> search(String query);
}
