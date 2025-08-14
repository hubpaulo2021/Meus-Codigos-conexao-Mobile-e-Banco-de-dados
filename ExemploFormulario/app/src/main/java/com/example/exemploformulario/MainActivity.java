package com.example.exemploformulario;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.CalendarView;
import android.widget.ImageButton;
import android.widget.MultiAutoCompleteTextView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.jetbrains.annotations.NotNull;

public class MainActivity extends AppCompatActivity {
    RadioGroup rbgenero;

    RadioButton rbMaculino, rbFeminino;

    ToggleButton statussituacao;

    Switch statusligado;

    MultiAutoCompleteTextView resultado;

    String genero, recebeData;

    ImageButton btcalendario;

    CalendarView calendario;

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

        rbgenero = findViewById(R.id.rbGenero);
        rbMaculino = findViewById(R.id.rbMaculino);
        rbFeminino = findViewById(R.id.rbFeminino);
        statusligado = findViewById(R.id.statusligado);
        statussituacao = findViewById(R.id.statussituacao);
        resultado = findViewById(R.id.resultado);
        btcalendario = findViewById(R.id.btcalendario);
        calendario = findViewById(R.id.calendario);


        btcalendario.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calendario.setVisibility(VISIBLE);
                resultado.setVisibility(GONE);
                rbgenero.setVisibility(GONE);
                statusligado.setVisibility(GONE);
                statussituacao.setVisibility(GONE);
                btcalendario.setVisibility(GONE);

            }
        });

        calendario.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            public void onSelectedDayChange(@NotNull CalendarView view, int ano, int mes, int dia) {
                int meses = mes + 1;//incrementa o  mes(pois comeca do zero)
                recebeData = dia + "/" + meses + "/" + ano;//Forma a data como  String

                //Restaura os componentes visuais e oculta o calendario
                calendario.setVisibility(GONE);
                resultado.setVisibility(VISIBLE);
                rbgenero.setVisibility(VISIBLE);
                statusligado.setVisibility(VISIBLE);
                statussituacao.setVisibility(VISIBLE);
                btcalendario.setVisibility(VISIBLE);
                atualizarResultado();// Atualiza o campo de resultado com os dados


            }


        });
        //Quando selecionar o genero Feminino

        rbFeminino.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                genero = "Feminino"; //Define o genero
                atualizarResultado(); //atualizar o resultado
            }
        });
        //quando seleciona o genero masculino
        rbMaculino.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                genero = "Masculino";//Define o genero
                atualizarResultado();//atualiza o  resultado
            }
        });

        //envento clicar no switch(ligado/desligado
        statusligado.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Verificar se o Switch esta ativado

                if (statusligado.isChecked() == true) {
                    statusligado.setText("Ligado");//atualizar o texto para desligado
                } else if (statusligado.isChecked() == false) {
                    statusligado.setText("Desligado");//atualizar o texto para "Ligado"
                }
                atualizarResultado(); //Atualizar o resultado
            }
        });

        //Evento ao clicar no toggerButton (status)
        statussituacao.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                atualizarResultado(); // Apenas atualiza o resultado
            }
        });





    }
    //Funcao que atualiza o campo de texto resultado com os dados atuais
    public void atualizarResultado(){
        resultado.setText("status Ligado: " +statusligado.getText().toString()+"\n"+
                "status Situacao: "+statussituacao.getText().toString()+"\n"+
                "Genero: "+genero+"\n"+
                "Data: "+recebeData);
    }

}
