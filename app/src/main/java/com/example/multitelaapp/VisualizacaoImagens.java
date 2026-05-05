package com.example.multitelaapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class VisualizacaoImagens extends AppCompatActivity {
    Button buttonVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_visualizacao_imagens);

        buttonVoltar = findViewById(R.id.button);

        buttonVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // aqui volto para a tela inicial
                Intent intent = new Intent(VisualizacaoImagens.this, MainActivity.class);
                startActivity(intent);
                finish(); // fecho essa tela para nao ficar uma em cima da outra
            }
        });
    }
}
