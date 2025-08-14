package com.example.apppostodegasolina;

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

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {
    EditText valorEtanol,valorGasolina,preco, precoG;

    Button btCalcular;

    MultiAutoCompleteTextView resultado;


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
        valorEtanol = findViewById(R.id.valorEtanol);
        valorGasolina = findViewById(R.id.valorGasolina);
        btCalcular = findViewById(R.id.btCalcular);
        resultado = findViewById(R.id.resultado);

        resultado.setEnabled(false);





        btCalcular.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View v) {
                double et = Double.parseDouble(valorEtanol.getText().toString());
                double gs = Double.parseDouble(valorGasolina.getText().toString());
                double cal = et / gs;
                DecimalFormat formatarcal = new DecimalFormat("###,##0.00");
                resultado.setText(resultado.getText()+ "o preco do: "+formatarcal.format(cal));

                if(cal <=0.7){
                    resultado.setText("O Preço do Etanol: "+valorEtanol.getText()+"\n"+
                            "Preco da Gasolina:"+valorGasolina.getText()+"\n"+
                            "Diferenca Entre Eles:  "+formatarcal.format(cal)+"\n"+
                            "Nesse Momento e Mais Vantagem Abastecer Com Etanol");


                }else if (cal >0.7){
                    resultado.setText("Preco do Etanol: "+valorEtanol.getText()+"\n"+
                            "Preco da Gasolina: "+valorGasolina.getText()+"\n"+
                            "A Diferenca entre eles é: "+formatarcal.format(cal)+"\n"+
                            "Nesse Momento e Mais Vantagem Abastecer com Gasolina!!");

                }
            }
        });

    }
}