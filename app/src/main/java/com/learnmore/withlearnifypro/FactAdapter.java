package com.learnmore.withlearnifypro;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.learnmore.withlearnifypro.model.Fact;

import java.util.ArrayList;
import java.util.List;

public class FactAdapter extends RecyclerView.Adapter<FactAdapter.FactViewHolder> {

    private List<Fact> factList;
    private Context context;

    public FactAdapter(List<Fact> factList, Context context) {
        this.factList = factList;
        this.context = context;
    }

    @NonNull
    @Override
    public FactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.card_fact, parent, false);
        return new FactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FactViewHolder holder, int position) {
        Fact fact = factList.get(position);
        holder.title.setText(fact.getTitle());
        holder.category.setText(fact.getCategory());
        holder.preview.setText(fact.getDescription());

        holder.learnMore.setOnClickListener(v -> {
            SharedPreferences sp = context.getSharedPreferences("userData", Context.MODE_PRIVATE);
            String categoryKey = "points_" + fact.getCategory().toLowerCase();
            int categoryPoints = sp.getInt(categoryKey, 0);
            sp.edit().putInt(categoryKey, categoryPoints + 10).apply();

            Intent intent = new Intent(context, FactDetailActivity.class);
            intent.putExtra("fact_id", fact.getId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return factList.size();
    }

    public void filterList(List<Fact> filteredList) {
        factList = filteredList;
        notifyDataSetChanged();
    }

    public static class FactViewHolder extends RecyclerView.ViewHolder {
        TextView title, category, preview;
        Button learnMore;

        public FactViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tv_fact_title);
            category = itemView.findViewById(R.id.tv_fact_category);
            preview = itemView.findViewById(R.id.tv_fact_preview);
            learnMore = itemView.findViewById(R.id.btn_learn_more);
        }
    }
}
