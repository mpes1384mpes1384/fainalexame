package com.example.a2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class LogAdapter extends RecyclerView.Adapter<LogAdapter.VH> {

    List<LogEntity> list;

    public LogAdapter(List<LogEntity> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup p, int v) {
        return new VH(LayoutInflater.from(p.getContext())
                .inflate(R.layout.item_log, p, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int i) {
        h.type.setText(list.get(i).type);
        h.time.setText(list.get(i).time);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView type, time;
        VH(View v) {
            super(v);
            type = v.findViewById(R.id.txtType);
            time = v.findViewById(R.id.txtTime);
        }
    }
}
