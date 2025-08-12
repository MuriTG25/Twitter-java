package tech.buildrun.springsecurity.controller.dto;

import java.util.List;

public record FeedDto(
    List<FeedItemDto> feedItens,
    int pages,
    int pageSize,
    int totalPages,
    long totalElements
) {
}
