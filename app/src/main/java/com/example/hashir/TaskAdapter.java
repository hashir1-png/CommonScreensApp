package com.example.hashir;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private List<TaskModel> taskList;
    private OnPopupClickListener popupClickListener;
    private int positionClicked;

    public interface OnPopupClickListener {
        void onPopupClick(View view, TaskModel task, int position);
    }

    public TaskAdapter(List<TaskModel> taskList, OnPopupClickListener listener) {
        this.taskList = taskList;
        this.popupClickListener = listener;
    }

    public int getPositionClicked() {
        return positionClicked;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        TaskModel task = taskList.get(position);
        holder.tvTitle.setText(task.getTitle());
        holder.tvDesc.setText(task.getDescription());

        // Save position for context menu
        holder.itemView.setOnLongClickListener(v -> {
            positionClicked = holder.getAdapterPosition();
            return false; // let context menu show
        });

        holder.btnPopup.setOnClickListener(v -> {
            if (popupClickListener != null) {
                popupClickListener.onPopupClick(v, task, holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    public static class TaskViewHolder extends RecyclerView.ViewHolder implements View.OnCreateContextMenuListener {
        TextView tvTitle, tvDesc;
        ImageButton btnPopup;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTaskTitle);
            tvDesc = itemView.findViewById(R.id.tvTaskDesc);
            btnPopup = itemView.findViewById(R.id.btnItemPopup);
            itemView.setOnCreateContextMenuListener(this);
        }

        @Override
        public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
            menu.add(0, R.id.action_edit, 0, "Edit");
            menu.add(0, R.id.action_delete, 1, "Delete");
        }
    }
}
