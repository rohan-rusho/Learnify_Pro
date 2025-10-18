package com.learnmore.withlearnifypro;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Map;

public class ProgressBreakdownAdapter extends RecyclerView.Adapter<ProgressBreakdownAdapter.ViewHolder> {

    private final List<Map.Entry<String, Integer>> pointsData;

    public ProgressBreakdownAdapter(List<Map.Entry<String, Integer>> pointsData) {
        this.pointsData = pointsData;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_progress_breakdown, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Map.Entry<String, Integer> entry = pointsData.get(position);
        // Reformat the key for display (e.g., "points_science" -> "Science")
        String categoryName = entry.getKey().replace("points_", "");
        categoryName = categoryName.substring(0, 1).toUpperCase() + categoryName.substring(1);

        holder.categoryName.setText(categoryName);
        holder.categoryPoints.setText(String.valueOf(entry.getValue()));
    }

    @Override
    public int getItemCount() {
        return pointsData.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView categoryName;
        TextView categoryPoints;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            categoryName = itemView.findViewById(R.id.tv_category_name);
            categoryPoints = itemView.findViewById(R.id.tv_category_points);
        }
    }
}
