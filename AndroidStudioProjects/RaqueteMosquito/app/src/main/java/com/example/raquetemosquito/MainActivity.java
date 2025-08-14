package com.example.raquetemosquito;

import static android.widget.Toast.LENGTH_LONG;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    TextView bateria, statusligado, statusbateria,usar;

    Button btLigar,btCarregar,btUsar;
''
    int acumulador = 0;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        bateria = findViewById(R.id.bateria);
        statusbateria = findViewById(R.id.statusbateria);
        statusligado = findViewById(R.id.statusligado);
        usar = findViewById(R.id.usar);
        btCarregar = findViewById(R.id.btCarregar);
        btLigar = findViewById(R.id.btLigar);
        btUsar = findViewById(R.id.btUsar);

        bateria.setEnabled(false);
        statusligado.setEnabled(false);
        usar.setEnabled(false);

        btLigar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if ( acumulador > 0 && statusligado.getText().toString().equals("Desligado")){
                    statusligado.setText("Ligado");
                    btLigar.setText("Desligado");
                }else {
                    Toast.makeText(getApplication(), "Sem Carga! ",LENGTH_LONG).show();
                }
            }
        });

        btCarregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                acumulador = 100;
                bateria.setText(acumulador+"%");
                statusbateria.setText(acumulador+"%");
            }
        });

        btUsar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
              if(statusligado.getText().toString().equals("Ligado")&& acumulador>0){
                  acumulador = acumulador -10;
                  bateria.setText((acumulador+"%"));
                  statusbateria.setText(acumulador+"%");
              }else {
                  statusligado.setText("Desligado");
                  btLigar.setText("Ligar");
                  usar.setText("Nao ultilizado");
                  Toast.makeText(getApplication(), "Voce precisa carregar e ligar a Raquete!!", LENGTH_LONG);
              }
            }
        });









    }
}