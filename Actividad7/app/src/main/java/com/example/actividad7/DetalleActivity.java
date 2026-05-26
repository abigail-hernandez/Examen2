package com.example.actividad7;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;

public class DetalleActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);

        // Recibe los datos que mandó MainActivity
        String name = getIntent().getStringExtra("name");
        String description = getIntent().getStringExtra("description");
        String photo = getIntent().getStringExtra("photo");
        int attack = getIntent().getIntExtra("attack", 0);
        int defense = getIntent().getIntExtra("defense", 0);

        TextView tvNombre = findViewById(R.id.textViewNombre);
        TextView tvDesc = findViewById(R.id.textViewDescripcion);
        TextView tvAtaque = findViewById(R.id.textViewAtaque);
        TextView tvDefensa = findViewById(R.id.textViewDefensa);
        ImageView ivFoto = findViewById(R.id.imageView);

        tvNombre.setText(name);
        tvDesc.setText(description);
        tvAtaque.setText("ATK: " + attack);
        tvDefensa.setText("DEF: " + defense);

        Glide.with(this).load(photo).into(ivFoto);
    }
}