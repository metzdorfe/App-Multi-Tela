package com.example.multitelaapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText senha, confirmarSenha;
    Button buttonCadastrar, buttonImagens;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        senha = findViewById(R.id.senha);
        confirmarSenha = findViewById(R.id.confirmarSenha);
        buttonCadastrar = findViewById(R.id.buttonCadastrar);
        buttonImagens = findViewById(R.id.buttonImagens);

        buttonCadastrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String senhaTexto = senha.getText().toString();
                String confirmarTexto = confirmarSenha.getText().toString();

                if (senhaTexto.equals(confirmarTexto)) {
                    Intent intent = new Intent(MainActivity.this, VisualizacaoImagens.class);
                    startActivity(intent);
                } else {
                    Toast.makeText(MainActivity.this, "As senhas não são iguais", Toast.LENGTH_SHORT).show();
                }
            }
        });

        buttonImagens.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, VisualizacaoImagens.class);
                startActivity(intent);
            }
        });
    }
}
