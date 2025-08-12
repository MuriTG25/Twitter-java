package tech.buildrun.springsecurity.mapper;

import tech.buildrun.springsecurity.controller.dto.FeedItemDto;
import tech.buildrun.springsecurity.entities.Tweet;


public class FeedItemMapper {
    public static FeedItemDto toFeedItem(
        Tweet tweet
    ){
        return new FeedItemDto(
                tweet.getTweetId(),
                tweet.getContent(),
                tweet.getUser().getUsername()
        );
    }
}
