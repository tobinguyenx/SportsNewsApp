package com.example.sportsnewsapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sportsnewsapp.R;
import com.example.sportsnewsapp.adapter.NewsAdapter;
import com.example.sportsnewsapp.model.BookmarkManager;

public class BookmarkFragment extends Fragment {

    public BookmarkFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bookmark, container, false);

        RecyclerView recyclerBookmarks = view.findViewById(R.id.recyclerBookmarks);
        recyclerBookmarks.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerBookmarks.setAdapter(new NewsAdapter(BookmarkManager.getBookmarks(), news -> {
            DetailFragment detailFragment = DetailFragment.newInstance(news);
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, detailFragment)
                    .addToBackStack(null)
                    .commit();
        }));

        return view;
    }
}