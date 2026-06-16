package com.example.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentSecondary extends Fragment {

    public static final String KEY_NAME = "STRING";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_secondary, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        TextView textView = view.findViewById(R.id.textView2);

        if (getArguments() != null) {
            textView.setText(getArguments().getString(KEY_NAME));
        } else {
            textView.setText("Fill the text field");
        }
    }

    public static FragmentSecondary newInstance(String text) {
        Bundle args = new Bundle();
        args.putString(KEY_NAME, text);
        FragmentSecondary fragment = new FragmentSecondary();
        fragment.setArguments(args);
        return fragment;
    }
}
