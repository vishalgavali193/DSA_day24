package StreamAPI;

import java.util.*;
import java.util.stream.*;

class Comment {
    private int newsId;
    private String commentByUser;
    private String comment;

    public Comment(int newsId, String commentByUser, String comment) {
        this.newsId = newsId;
        this.commentByUser = commentByUser;
        this.comment = comment;
    }

    public int getNewsId() { return newsId; }
    public String getCommentByUser() { return commentByUser; }
    public String getComment() { return comment; }
}

public class newsQuetion {
    public static void main(String[] args) {

        List<Comment> comments = Arrays.asList(
                new Comment(101, "Aman", "Budget is good"),
                new Comment(102, "Riya", "Sports news"),
                new Comment(101, "Aman", "Budget should be better"),
                new Comment(103, "Karan", "Weather report"),
                new Comment(101, "Riya", "Budget discussion"),
                new Comment(102, "Aman", "Nice update")
        );

        // 1. newsId with maximum comments
        Map<Integer, Long> newsCount =
                comments.stream()
                        .collect(Collectors.groupingBy(
                                Comment::getNewsId,
                                Collectors.counting()
                        ));

        int maxNewsId = newsCount.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .get()
                .getKey();

        System.out.println("1. NewsId with maximum comments: " + maxNewsId);

        // 2. Count how many times word "budget" appears
        long budgetCount =
                comments.stream()
                        .filter(c -> c.getComment().toLowerCase().contains("budget"))
                        .count();

        System.out.println("2. 'budget' word appeared: " + budgetCount + " times");

        // 3. User who posted maximum comments
        Map<String, Long> userCount =
                comments.stream()
                        .collect(Collectors.groupingBy(
                                Comment::getCommentByUser,
                                Collectors.counting()
                        ));

        String topUser = userCount.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .get()
                .getKey();

        System.out.println("3. User with maximum comments: " + topUser);

        // 4. commentByUser wise number of comments
        System.out.println("4. Number of comments by each user:");
        userCount.forEach((user, count) ->
                System.out.println(user + " -> " + count));
    }
}
