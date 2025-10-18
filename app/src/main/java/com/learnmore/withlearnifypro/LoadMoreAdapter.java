package com.learnmore.withlearnifypro;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class LoadMoreAdapter extends RecyclerView.Adapter<LoadMoreAdapter.LoadMoreViewHolder> {

    private final View.OnClickListener loadMoreClickListener;

    public LoadMoreAdapter(View.OnClickListener loadMoreClickListener) {
        this.loadMoreClickListener = loadMoreClickListener;
    }

    @NonNull
    @Override
    public LoadMoreViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_more_button, parent, false);
        return new LoadMoreViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LoadMoreViewHolder holder, int position) {
        holder.loadMoreButton.setOnClickListener(loadMoreClickListener);
    }

    @Override
    public int getItemCount() {
        return 1; // This adapter always has just one item
    }

    static class LoadMoreViewHolder extends RecyclerView.ViewHolder {
        Button loadMoreButton;

        LoadMoreViewHolder(@NonNull View itemView) {
            super(itemView);
            loadMoreButton = itemView.findViewById(R.id.btn_load_more_item);
        }
    }
}
