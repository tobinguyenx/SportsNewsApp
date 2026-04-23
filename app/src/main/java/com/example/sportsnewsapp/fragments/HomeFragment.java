package com.example.sportsnewsapp.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sportsnewsapp.R;
import com.example.sportsnewsapp.adapter.NewsAdapter;
import com.example.sportsnewsapp.model.News;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private RecyclerView recyclerFeatured, recyclerLatest;
    private EditText editSearch;
    private Button btnBookmarks;

    private List<News> allNews;
    private NewsAdapter featuredAdapter;
    private NewsAdapter latestAdapter;

    public HomeFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        recyclerFeatured = view.findViewById(R.id.recyclerFeatured);
        recyclerLatest = view.findViewById(R.id.recyclerLatest);
        editSearch = view.findViewById(R.id.editSearch);
        btnBookmarks = view.findViewById(R.id.btnBookmarks);

        allNews = getDummyNews();

        featuredAdapter = new NewsAdapter(allNews, this::openDetailFragment);
        latestAdapter = new NewsAdapter(allNews, this::openDetailFragment);

        recyclerFeatured.setLayoutManager(
                new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        recyclerFeatured.setAdapter(featuredAdapter);

        recyclerLatest.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerLatest.setAdapter(latestAdapter);

        btnBookmarks.setOnClickListener(v -> requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, new BookmarkFragment())
                .addToBackStack(null)
                .commit());

        editSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterNews(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        return view;
    }

    private void openDetailFragment(News news) {
        DetailFragment detailFragment = DetailFragment.newInstance(news);
        requireActivity().getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, detailFragment)
                .addToBackStack(null)
                .commit();
    }

    private void filterNews(String query) {
        List<News> filtered = new ArrayList<>();

        if (query.trim().isEmpty()) {
            filtered.addAll(allNews);
        } else {
            for (News news : allNews) {
                if (news.getCategory().toLowerCase().contains(query.toLowerCase())) {
                    filtered.add(news);
                }
            }
        }

        featuredAdapter.updateList(filtered);
        latestAdapter.updateList(filtered);
    }

    private List<News> getDummyNews() {
        List<News> newsList = new ArrayList<>();

        newsList.add(new News(
                "Football Final Ends in Dramatic Victory",
                "The football championship ended with a dramatic last-minute goal that secured victory for the underdogs.",
                R.mipmap.ic_launcher,
                "Football"
        ));

        newsList.add(new News(
                "Basketball Team Wins Season Opener",
                "The basketball team delivered an impressive performance in their opening game of the season.",
                R.mipmap.ic_launcher,
                "Basketball"
        ));

        newsList.add(new News(
                "Cricket Star Scores a Brilliant Century",
                "A brilliant century led the cricket team to a memorable win in front of a large home crowd.",
                R.mipmap.ic_launcher,
                "Cricket"
        ));

        newsList.add(new News(
                "Football Club Announces New Coach",
                "The football club has appointed a new head coach ahead of the upcoming season.",
                R.mipmap.ic_launcher,
                "Football"
        ));

        newsList.add(new News(
                "Basketball Finals Expected to Break Records",
                "Ticket sales are already breaking records ahead of this year’s basketball finals.",
                R.mipmap.ic_launcher,
                "Basketball"
        ));

        return newsList;
    }
}