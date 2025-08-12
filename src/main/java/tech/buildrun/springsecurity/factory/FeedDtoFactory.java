package tech.buildrun.springsecurity.factory;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import tech.buildrun.springsecurity.controller.dto.FeedDto;
import tech.buildrun.springsecurity.controller.dto.FeedItemDto;

import java.util.List;
public class FeedDtoFactory {
    public static FeedDto create(
            Page<FeedItemDto> tweets,
            int page,
            int pageSize
    ){
        return new FeedDto(
                tweets.getContent(),
                page,
                pageSize,
                tweets.getTotalPages(),
                tweets.getTotalElements()
        );
    }
}
