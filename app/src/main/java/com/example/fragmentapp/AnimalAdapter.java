package com.example.fragmentapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
@SuppressWarnings("ALL")
public class AnimalAdapter extends RecyclerView.Adapter<AnimalAdapter.ViewHolder> {
    private List<String> animals;
    private OnItemClickListener listener;
    public interface OnItemClickListener {
        void onClick(String animal);
    }
    public AnimalAdapter(List<String> animals, OnItemClickListener listener) {
        this.animals = animals;
        this.listener = listener;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_animal, parent, false);
        return new ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String animal = animals.get(position);
        holder.txtAnimal.setText(animal);
        holder.itemView.setOnClickListener(v -> {
            listener.onClick(animal);
        });
    }
    @Override
    public int getItemCount() {
        return animals.size();
    }
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtAnimal;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtAnimal = itemView.findViewById(R.id.txtAnimal);
        }
    }
}