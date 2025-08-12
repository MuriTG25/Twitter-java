package tech.buildrun.springsecurity.service;

import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tech.buildrun.springsecurity.controller.dto.FeedDto;
import tech.buildrun.springsecurity.controller.dto.FeedItemDto;
import tech.buildrun.springsecurity.entities.Tweet;
import tech.buildrun.springsecurity.entities.User;
import tech.buildrun.springsecurity.factory.FeedDtoFactory;
import tech.buildrun.springsecurity.factory.TweetFactory;
import tech.buildrun.springsecurity.mapper.FeedItemMapper;
import tech.buildrun.springsecurity.repository.TweetRepository;

@Service
@AllArgsConstructor
public class TweetService {
    private final TweetRepository tweetRepository;

    public FeedItemDto createTweet(
            String content,
            User user
    ) {
        Tweet tweet = TweetFactory.create(
                content, user
        );
        tweetRepository.save(tweet);
        return FeedItemMapper.toFeedItem(tweet);
    }

    public void deleteTweet(
            Tweet tweet
    ) {
        tweetRepository.delete(tweet);
    }

    public Tweet findById(Long tweetId) {
        return tweetRepository.findById(tweetId).
                orElseThrow(
                        () -> new ResponseStatusException(HttpStatus.NOT_ACCEPTABLE)
                );
    }

    public FeedDto feed(
            int page,
            int pageSize
    ){
        Page<FeedItemDto> tweets = tweetRepository.findAll(
                PageRequest.of(
                        page,
                        pageSize,
                        Sort.Direction.DESC,
                        "creationTimestamp"
                )
        ).map(FeedItemMapper::toFeedItem);
        return FeedDtoFactory.create(tweets,page,pageSize);
    }
}
