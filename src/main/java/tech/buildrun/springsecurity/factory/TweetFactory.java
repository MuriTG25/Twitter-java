package tech.buildrun.springsecurity.factory;

import tech.buildrun.springsecurity.entities.Tweet;
import tech.buildrun.springsecurity.entities.User;

public class TweetFactory {
    public static Tweet create(
            String content,
            User user
    ){
        Tweet tweet = new Tweet();
        tweet.setContent(content);
        tweet.setUser(user);
        return tweet;
    }
}
