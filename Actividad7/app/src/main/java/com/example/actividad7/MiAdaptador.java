package com.example.actividad7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

// <-- IMPORTA GLIDE
import com.bumptech.glide.Glide;

public class MiAdaptador extends RecyclerView.Adapter<MiViewHolder> {

    private ArrayList<Personaje> localDataSet;

    public MiAdaptador(ArrayList<Personaje> dataSet) {
        localDataSet = dataSet;
    }

    @Override
    public MiViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        View view = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.text_row_item, viewGroup, false);
        return new MiViewHolder(view);
    }

    @Override
    public void onBindViewHolder(MiViewHolder viewHolder, int position) {
        Personaje p = localDataSet.get(position);
        viewHolder.getTextView().setText(p.getName());
        Glide.with(viewHolder.itemView.getContext())
                .load(p.getPhoto())
                .into(viewHolder.getImageView());

        // Click → abre la pantalla de detalle
        viewHolder.itemView.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(
                    v.getContext(), DetalleActivity.class);
            intent.putExtra("name", p.getName());
            intent.putExtra("description", p.getDescription());
            intent.putExtra("photo", p.getPhoto());
            intent.putExtra("attack", p.getAttack());
            intent.putExtra("defense", p.getDefense());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return localDataSet.size();
    }

    public void addElemento(Personaje newElement) {
        localDataSet.add(newElement);
        notifyItemInserted(localDataSet.size() - 1);
    }
}