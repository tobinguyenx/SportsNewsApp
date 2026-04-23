package com.example.sportsnewsapp.model;

import java.util.ArrayList;
import java.util.List;

public class BookmarkManager {
    private static final List<News> bookmarkedNews = new ArrayList<>();

    public static void addBookmark(News news) {
        for (News item : bookmarkedNews) {
            if (item.getTitle().equals(news.getTitle())) {
                return;
            }
        }
        bookmarkedNews.add(news);
    }

    public static List<News> getBookmarks() {
        return bookmarkedNews;
    }
}