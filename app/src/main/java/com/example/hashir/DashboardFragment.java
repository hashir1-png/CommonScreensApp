package com.example.hashir;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DashboardFragment extends Fragment {

    private String[] moduleTitles = {
            "Courses", "Assignments", "Schedule",
            "Notes", "Grades", "Settings"
    };

    private int[] moduleIcons = {
            android.content.res.Resources.getSystem().getIdentifier("ic_menu_agenda", "drawable", "android") != 0 ? android.R.drawable.ic_menu_agenda : android.R.drawable.ic_menu_compass,
            android.R.drawable.ic_menu_edit,
            android.R.drawable.ic_menu_day,
            android.R.drawable.ic_menu_my_calendar,
            android.R.drawable.ic_menu_sort_by_size,
            android.R.drawable.ic_menu_preferences
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        GridView gvDashboard = view.findViewById(R.id.gvDashboard);
        DashboardAdapter adapter = new DashboardAdapter(requireContext(), moduleTitles, moduleIcons);
        gvDashboard.setAdapter(adapter);

        gvDashboard.setOnItemClickListener((parent, v, position, id) -> {
            Toast.makeText(requireContext(), "Selected: " + moduleTitles[position], Toast.LENGTH_SHORT).show();
        });

        return view;
    }
}
