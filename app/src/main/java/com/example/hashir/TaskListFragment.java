package com.example.hashir;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class TaskListFragment extends Fragment {

    private DatabaseHelper dbHelper;
    private TaskAdapter taskAdapter;
    private List<TaskModel> taskList;
    private RecyclerView recyclerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_task_list, container, false);

        dbHelper = new DatabaseHelper(requireContext());
        recyclerView = view.findViewById(R.id.recyclerViewTasks);
        FloatingActionButton fabAddTask = view.findViewById(R.id.fabAddTask);

        loadTasks();

        fabAddTask.setOnClickListener(v -> showTaskDialog(null, -1));

        return view;
    }

    private void loadTasks() {
        taskList = dbHelper.getAllTasks();
        taskAdapter = new TaskAdapter(taskList, (view, task, position) -> {
            // Popup Menu demonstration
            PopupMenu popupMenu = new PopupMenu(requireContext(), view);
            popupMenu.inflate(R.menu.popup_menu);
            popupMenu.setOnMenuItemClickListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.popup_share) {
                    Toast.makeText(requireContext(), "Shared: " + task.getTitle(), Toast.LENGTH_SHORT).show();
                    return true;
                } else if (itemId == R.id.popup_details) {
                    Toast.makeText(requireContext(), "Details: " + task.getDescription(), Toast.LENGTH_LONG).show();
                    return true;
                } else if (itemId == R.id.popup_favorite) {
                    Toast.makeText(requireContext(), "Marked favorite: " + task.getTitle(), Toast.LENGTH_SHORT).show();
                    return true;
                }
                return false;
            });
            popupMenu.show();
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(taskAdapter);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        // Handle Context Menu for Edit/Delete
        int position = taskAdapter.getPositionClicked();
        if (position < 0 || position >= taskList.size()) {
            return super.onContextItemSelected(item);
        }
        TaskModel task = taskList.get(position);

        int itemId = item.getItemId();
        if (itemId == R.id.action_edit) {
            showTaskDialog(task, position);
            return true;
        } else if (itemId == R.id.action_delete) {
            dbHelper.deleteTask(task.getId());
            loadTasks();
            Toast.makeText(requireContext(), "Task deleted", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }

    private void showTaskDialog(TaskModel taskToEdit, int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle(taskToEdit == null ? "Add New Task" : "Edit Task");

        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.activity_forgot_password, null); // reuse dialog or simple inputs
        // Let's create proper alert dialog with custom layout or EditTexts programmatically for simplicity and robustness
        final EditText etTitle = new EditText(requireContext());
        etTitle.setHint("Task Title");
        final EditText etDesc = new EditText(requireContext());
        etDesc.setHint("Task Description");

        LinearLayoutContainer(etTitle, etDesc, builder, taskToEdit, position);
    }

    private void LinearLayoutContainer(EditText etTitle, EditText etDesc, AlertDialog.Builder builder, TaskModel taskToEdit, int position) {
        android.widget.LinearLayout layout = new android.widget.LinearLayout(requireContext());
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        int padding = 32;
        layout.setPadding(padding, padding, padding, padding);
        layout.addView(etTitle);
        layout.addView(etDesc);

        if (taskToEdit != null) {
            etTitle.setText(taskToEdit.getTitle());
            etDesc.setText(taskToEdit.getDescription());
        }

        builder.setView(layout);
        builder.setPositiveButton("Save", (dialog, which) -> {
            String title = etTitle.getText().toString().trim();
            String desc = etDesc.getText().toString().trim();

            if (!title.isEmpty()) {
                if (taskToEdit == null) {
                    dbHelper.addTask(title, desc);
                    Toast.makeText(requireContext(), "Task added", Toast.LENGTH_SHORT).show();
                } else {
                    dbHelper.updateTask(taskToEdit.getId(), title, desc);
                    Toast.makeText(requireContext(), "Task updated", Toast.LENGTH_SHORT).show();
                }
                loadTasks();
            }
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}
