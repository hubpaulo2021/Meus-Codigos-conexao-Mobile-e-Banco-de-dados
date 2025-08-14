package com.example.uc08exerccio2imc;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.MultiAutoCompleteTextView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {
    EditText nome, idade, peso, altura;

    Button btResultado;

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
         altura = findViewById(R.id.altura);
         btResultado = findViewById(R.id.btResultado);
         resultado = findViewById(R.id.resultado);


          btResultado.setOnClickListener(new View.OnClickListener() {
             @SuppressLint("SetTextI18n")
             @Override
             public void onClick(View v) {
                 double alt = Double.parseDouble(altura.getText().toString());
                 double pes = Double.parseDouble(peso.getText().toString());
                 double imc = pes/(alt*alt);
                 DecimalFormat  formatarIMC = new DecimalFormat("###,##0.00");
                 resultado.setText(nome.getText() + " Seu Peso e: "+formatarIMC.format(imc));

                if (imc <18.5){
                    resultado.setText("Nome:" +nome.getText().toString()+"\n"+
                            "idade: "+idade.getText().toString()+"\n"+
                            "altura: "+altura.getText().toString()+"\n"+
                            "peso: "+peso.getText().toString()+"\n"+
                            "Voce Esta Abaixo do Peso");


                }else if (imc>=18.5 && imc < 24.9){
                    resultado.setText("Nome:" +nome.getText().toString()+"\n"+
                            "idade: "+idade.getText().toString()+"\n"+
                            "altura: "+altura.getText().toString()+"\n"+
                            "peso: "+peso.getText().toString()+"\n"+
                            "Voce Esta Com Peso Normal");
                }

                else if (imc>=25 && imc <=29.9){
                    resultado.setText("Nome: "+nome.getText().toString()+"\n"+
                            "idade: "+idade.getText().toString()+"\n"+
                            "altura: "+altura.getText().toString()+"\n"+
                            "peso: "+peso.getText().toString()+"\n"+
                            "Voce Esta Com Sobrepeso");
                }

                else if (imc >= 30 && imc <= 34.9){
                    resultado.setText("Nome: "+nome.getText().toString()+"\n"+
                            "idade: "+idade.getText().toString()+"\n"+
                            "altura: "+altura.getText().toString()+"\n"+
                            "peso: "+peso.getText().toString()+"\n"+
                            "Voce Esta Com Obesidade Grau I");
                }

                else if (imc>=35 && imc <= 39.9){
                    resultado.setText("Nome: "+nome.getText().toString()+"\n"+
                            "idade: "+idade.getText().toString()+"\n"+
                            "altura: "+altura.getText().toString()+"\n"+
                            "peso: "+peso.getText().toString()+"\n"+
                            "Voce Esta Com Obesidade Grau II");
                }

                else if (imc >=40 && imc <=49.9){
                    resultado.setText("Nome: "+nome.getText().toString()+"\n"+
                            "idade: "+idade.getText().toString()+"\n"+
                            "altura: "+altura.getText().toString()+"\n"+
                            "peso: "+peso.getText().toString()+"\n"+
                            "Voce Esta Com Obesidade Grau III");
                }

                else if (imc >=50 && imc<= 59.9){
                    resultado.setText("Nome: "+nome.getText().toString()+"\n"+
                            "idade: "+idade.getText().toString()+"\n"+
                            "altura: "+altura.getText().toString()+"\n"+
                            "peso: "+peso.getText().toString()+"\n"+
                            "Voce Esta Com Obesidade Grau IV");
                }else if (imc>60){
                    resultado.setText("Nome: "+nome.getText()+"\n"+
                            "idade: "+idade.getText().toString()+"\n"+
                            "altura: "+altura.getText().toString()+"\n"+
                            "peso: "+peso.getText().toString()+"\n"+
                            "Voce Esta Com Obesidade Grau V");
                }






























             }
         });
    }
}