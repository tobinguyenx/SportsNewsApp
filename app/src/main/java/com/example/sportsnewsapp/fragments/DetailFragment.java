package com.example.sportsnewsapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sportsnewsapp.R;
import com.example.sportsnewsapp.adapter.NewsAdapter;
import com.example.sportsnewsapp.model.BookmarkManager;
import com.example.sportsnewsapp.model.News;

import java.util.ArrayList;
import java.util.List;
import android.widget.Button;
import com.example.sportsnewsapp.fragments.HomeFragment;

public class DetailFragment extends Fragment {

    private static final String ARG_NEWS = "arg_news";
    private News selectedNews;

    public static DetailFragment newInstance(News news) {
        DetailFragment fragment = new DetailFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_NEWS, news);
        fragment.setArguments(args);
        return fragment;
    }

    public DetailFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_detail, container, false);

        ImageView detailImage = view.findViewById(R.id.detailImage);
        TextView detailTitle = view.findViewById(R.id.detailTitle);
        TextView detailDescription = view.findViewById(R.id.detailDescription);
        Button btnBack = view.findViewById(R.id.btnBack);
        Button btnBookmark = view.findViewById(R.id.btnBookmark);
        RecyclerView recyclerRelated = view.findViewById(R.id.recyclerRelated);

        btnBack.setOnClickListener(v -> {
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new HomeFragment())
                    .commit();
        });

        if (getArguments() != null) {
            selectedNews = (News) getArguments().getSerializable(ARG_NEWS);
        }

        if (selectedNews != null) {
            detailImage.setImageResource(selectedNews.getImageResId());
            detailTitle.setText(selectedNews.getTitle());
            detailDescription.setText(selectedNews.getDescription());
        }

        btnBookmark.setOnClickListener(v -> {
            if (selectedNews != null) {
                BookmarkManager.addBookmark(selectedNews);
                Toast.makeText(getContext(), "Bookmarked", Toast.LENGTH_SHORT).show();
            }
        });

        List<News> relatedStories = getRelatedStories(selectedNews);

        recyclerRelated.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerRelated.setAdapter(new NewsAdapter(relatedStories, news -> {
            DetailFragment newDetail = DetailFragment.newInstance(news);
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, newDetail)
                    .addToBackStack(null)
                    .commit();
        }));

        return view;
    }

    private List<News> getRelatedStories(News currentNews) {
        List<News> related = new ArrayList<>();

        if (currentNews == null) return related;

        if (currentNews.getCategory().equals("Football")) {
            related.add(new News(
                    "Football Coach Prepares New Strategy",
                    "The coaching staff is preparing a new strategy for the next football match.",
                    R.mipmap.ic_launcher,
                    "Football"
            ));
        }

        if (currentNews.getCategory().equals("Basketball")) {
            related.add(new News(
                    "Basketball Captain Praises Teamwork",
                    "The team captain praised the squad’s teamwork after the important win.",
                    R.mipmap.ic_launcher,
                    "Basketball"
            ));
        }

        if (currentNews.getCategory().equals("Cricket")) {
            related.add(new News(
                    "Cricket Tournament Draw Released",
                    "Organisers have released the official draw for the upcoming cricket tournament.",
                    R.mipmap.ic_launcher,
                    "Cricket"
            ));
        }

        return related;
    }
}