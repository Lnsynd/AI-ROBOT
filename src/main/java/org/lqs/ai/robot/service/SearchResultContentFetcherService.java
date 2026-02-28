package org.lqs.ai.robot.service;

import org.lqs.ai.robot.model.dto.SearchResultDTO;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

/**
 * @Author lqs
 * @Date 2025/9/12 11:16:52
 */
public interface SearchResultContentFetcherService {
    CompletableFuture<List<SearchResultDTO>> batchFetch(List<SearchResultDTO> searchResults, long timeout, TimeUnit unit);
}
