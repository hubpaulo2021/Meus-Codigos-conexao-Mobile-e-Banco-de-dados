package com.example.appcalculoagua;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.MultiAutoCompleteTextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {
    EditText nome, idade, peso, temperatura;

    Button  btCalcular;

    MultiAutoCompleteTextView resultado;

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

        nome = findViewById(R.id.nome);
        idade = findViewById(R.id.idade);
        peso = findViewById(R.id.peso);
        temperatura = findViewById(R.id.temperatura);
        btCalcular = findViewById(R.id.btCalcular);
        resultado = findViewById(R.id.resultado);

        resultado.setEnabled(false);

        btCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double pe = Double.parseDouble(peso.getText().toString());
                double temp = Double.parseDouble(temperatura.getText().toString());
                double agua = (pe*temp)/1000;

                DecimalFormat  formataragua = new DecimalFormat("##,##00.00");
                resultado.setText(" Olá!!: " +nome.getText().toString() +" \n"+
                        " Sua idade é : "+idade.getText().toString() +"\n"+
                        " E Hoje Você tem que Beber " +formataragua.format(agua)+" Litros de  Água!!");


                if (temp <=32){
                     agua = (pe*35)/1000;
                    resultado.setText(" Olá!!:" +nome.getText().toString() +"\n"+
                            " Sua idade é: "+idade.getText().toString() +"\n" +
                            " E  Hoje Você tem que Beber " +formataragua.format(agua)+" Litros de Água!!");


                }else if(temp >32 && temp<=37) {
                    agua = (pe*45)/1000;
                    resultado.setText(" Olá!!: "+nome.getText().toString() +"\n"+
                            "  Sua Idade é: "+idade.getText().toString() +"\n"+
                            " e Hoje Voce tem que Beber: "+formataragua.format(agua)+" Litros");
                }else {
                    agua = (pe*65)/1000;
                    resultado.setText(" Olá!!: "+nome.getText().toString()+"\n"+
                            " Sua Idade é: "+idade.getText().toString() +"\n"+
                            " e Hoje  Voce tem que Beber "+formataragua.format(agua)+" Litros De Água!");
                }
            }
        });
    }
}