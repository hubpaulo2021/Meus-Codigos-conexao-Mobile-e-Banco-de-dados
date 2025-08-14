package com.example.appaeronave;

import static android.widget.Toast.LENGTH_LONG;
import static android.widget.Toast.LENGTH_SHORT;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.MultiAutoCompleteTextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button btLigar, btAutorizar, btChecklist, btSubir, btAutorizarDescer, btDescer;

    EditText statusLigar, statusChecklist, statusAutorizar, StatusSubir,StatusAutdescer, statusDescer;

    MultiAutoCompleteTextView resultado;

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
        btLigar = findViewById(R.id.btLigar);
        btAutorizar = findViewById(R.id.btAutorizar);
        btSubir = findViewById(R.id.btSubir);
        btChecklist = findViewById(R.id.btChecklist);
        btAutorizarDescer = findViewById(R.id.btAutorizarDescer);
        btDescer = findViewById(R.id.btDescer);
        statusLigar = findViewById(R.id.statusLigar);
        statusChecklist = findViewById(R.id.StatusChecklist);
        statusAutorizar = findViewById(R.id.StatusAutorizar);
        StatusAutdescer = findViewById(R.id.StatusAutdescer);
        statusDescer = findViewById(R.id.StatusDescer);
        StatusSubir = findViewById(R.id.StatusSubir);
        resultado = findViewById(R.id.resultado);

        statusLigar.setEnabled(false);
        statusChecklist.setEnabled(false);
        StatusSubir.setEnabled(false);
        statusAutorizar.setEnabled(false);
        statusAutorizar.setEnabled(false);
        StatusAutdescer.setEnabled(false);
        statusDescer.setEnabled(false);
        resultado.setEnabled(false);
        statusaeronave();

        btLigar.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View v) {
                if  (statusChecklist.getText().toString().equals("Checklist Feito")
                && statusLigar.getText().toString().equals("Desligado")){
                    statusLigar.setText("Ligado");
                    statusaeronave();
                }else{
                    Toast.makeText(getApplication(), "Voce Precisa Fazer Checklist", LENGTH_LONG).show();
                }
            }
        });

        btChecklist.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View v) {
                statusChecklist.setText("Checklist Feito");
                statusaeronave();
            }
        });

        btAutorizar.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View v) {
                if(statusChecklist.getText().toString().equals("Checklist Feito")
                        &&statusLigar.getText().toString().equals("Ligado")){
                        statusAutorizar.setText("Autorizado");
                    statusaeronave();
                }else{
                    Toast.makeText(getApplication(), "Voce precisa fazer checklist", LENGTH_LONG).show();
                }
            }
        });

        btSubir.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View v) {
                if (statusAutorizar.getText().toString().equals("Autorizado ")
                && acumulador<40){
                    acumulador = acumulador +10;
                    StatusSubir.setText(acumulador+ " mil pes");
                    statusaeronave();
                }else{
                    Toast.makeText(getApplication(), "Voce Precisa de  autorizacao ", LENGTH_SHORT).show();
                }
            }
        });

        btAutorizarDescer.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            public void onClick(View v) {
                if(acumulador>0){
                    StatusAutdescer.setText("pouso Autorizado");

                    statusaeronave();
                }else{
                    Toast.makeText(getApplication(), "Voce precisa de autorizacao para descer ",LENGTH_SHORT).show();
                }
            }
        });

        btDescer.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View v) {
                if (StatusAutdescer.getText().toString().equals("Autorizado")
                &&acumulador>=0) {
                    acumulador = acumulador -10;
                    statusDescer.setText(acumulador + " pes");
                    statusaeronave();
                }else if(acumulador==0){
                    Toast.makeText(getApplication(), "aeronave ja esta em solo",LENGTH_SHORT).show();
                    statusLigar.setText("Desligado");
                    statusAutorizar.setText("Nao Autorizado");
                    statusDescer.setText("Nao Autorizado");
                    StatusSubir.setText("0 pes");
                    statusChecklist.setText("Nao Feito");
                }
                else{
                    Toast.makeText(getApplication(), "aeronave ja esta em solo ", LENGTH_SHORT ).show();
                }

            }

        });

    }

    @SuppressLint("SetTextI18n")
    public void statusaeronave(){

        resultado.setText("Status Ligado: "+statusLigar.getText().toString()+"\n"+
                "Status Checklist: "+statusChecklist.getText().toString()+"\n"+
                "Altorizacao Decolagem: "+statusAutorizar.getText().toString()+"\n"+
                "Altitude Subir: "+StatusSubir.getText().toString()+"\n"+
                "Autorizar Pouso: "+StatusAutdescer.getText().toString()+"\n"+
                "Altitude Descer: "+statusDescer.getText().toString());
    }
}