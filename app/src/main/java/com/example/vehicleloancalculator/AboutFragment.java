package com.example.vehicleloancalculator;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class AboutFragment extends Fragment {

    TextView githubLink;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_about, container, false);

        githubLink = view.findViewById(R.id.githubLink);
        githubLink.setOnClickListener(v -> {
            String url = "https://github.com/YOUR_REPO_LINK";
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        });

        return view;
    }
}
