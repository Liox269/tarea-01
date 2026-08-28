package com.example.tarea01;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        LinearLayout btnAsistente = findViewById(R.id.btn1);
        LinearLayout btnVision = findViewById(R.id.btn2);
        LinearLayout btnChat = findViewById(R.id.btn3);
        LinearLayout btnAudio = findViewById(R.id.btn4);
        LinearLayout btnDatos = findViewById(R.id.btn5);
        LinearLayout btnAjustes = findViewById(R.id.btn6);
        Button btnCrearUsuario = findViewById(R.id.btnCrearUsuario);
        Button btnCerrar = findViewById(R.id.btnCerrar);
        btnAsistente.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Abriendo Asistente...", Toast.LENGTH_SHORT).show();
            }
        });

        btnVision.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Abriendo módulo de Visión...", Toast.LENGTH_SHORT).show();
            }
        });

        btnChat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Conectando al Chat...", Toast.LENGTH_SHORT).show();
            }
        });

        btnAudio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Iniciando módulo de Audio...", Toast.LENGTH_SHORT).show();
            }
        });

        btnDatos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Cargando Base de Datos...", Toast.LENGTH_SHORT).show();
            }
        });

        btnAjustes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Abriendo Ajustes...", Toast.LENGTH_SHORT).show();
            }
        });

        btnCrearUsuario.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Abriendo formulario de creación de usuario...", Toast.LENGTH_SHORT).show();
            }
        });

        btnCerrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishAffinity();
            }
        });
    }
}