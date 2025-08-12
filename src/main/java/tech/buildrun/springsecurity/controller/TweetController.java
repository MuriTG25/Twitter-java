package tech.buildrun.springsecurity.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.*;
import tech.buildrun.springsecurity.controller.dto.CreateTweetDto;
import tech.buildrun.springsecurity.controller.dto.FeedDto;
import tech.buildrun.springsecurity.controller.dto.FeedItemDto;
import tech.buildrun.springsecurity.entities.Tweet;
import tech.buildrun.springsecurity.entities.User;
import tech.buildrun.springsecurity.service.TweetService;
import tech.buildrun.springsecurity.service.UserService;

import java.net.URI;
import java.util.UUID;

@RestController
@AllArgsConstructor
public class TweetController {
    private final TweetService tweetService;
    private final UserService userService;
    @PostMapping("/tweets")
    public ResponseEntity<FeedItemDto> creteTweeet(
            @RequestBody CreateTweetDto tweetDto,
            JwtAuthenticationToken token
            ){
        User user = userService.getUserById(
                UUID.fromString(token.getName())
        );
        FeedItemDto tweet = tweetService.createTweet(
                tweetDto.content(),
                user
        );
        URI location = URI.create("/tweets"+tweet.tweetId());
        return ResponseEntity.created(location).body(tweet);
    }
    @DeleteMapping("/tweets/{id}")
    public ResponseEntity<Void> deleteTweet(
        @PathVariable("id")
        Long tweetId,
        JwtAuthenticationToken token
    ){
        Tweet tweet = tweetService.findById(tweetId);
        userService.loggedUserIsOwnerTweetOrAdmin(
                UUID.fromString(token.getName()),
                tweet.getUser().getUserId()
        );
        tweetService.deleteTweet(tweet);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/feed")
    public ResponseEntity<FeedDto> feed(
        @RequestParam(value = "page",defaultValue = "0")
        int page,
        @RequestParam(value = "pageSize",defaultValue = "10")
        int pageSize
    ){
        FeedDto tweets = tweetService.feed(page, pageSize);
        return ResponseEntity.ok(tweets);
    }
}
