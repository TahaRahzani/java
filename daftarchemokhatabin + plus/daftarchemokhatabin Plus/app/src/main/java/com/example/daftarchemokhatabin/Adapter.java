package com.example.daftarchemokhatabin;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Adapter extends RecyclerView.Adapter<Adapter.ViewHolder> {

    ArrayList<String> etelaat;

    public Adapter(ArrayList<String> etelaat) {
        this.etelaat = etelaat;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.matn.setText(etelaat.get(position));
    }

    @Override
    public int getItemCount() {
        return etelaat.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView matn;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            matn = itemView.findViewById(R.id.matn);
        }
    }
}