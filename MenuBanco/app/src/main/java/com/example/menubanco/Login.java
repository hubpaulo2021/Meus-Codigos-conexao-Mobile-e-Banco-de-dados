package com.example.menubanco;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Login extends AppCompatActivity {
    EditText usuario, senha;

    Button btEntrar;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        usuario = findViewById(R.id.usuario);
        senha = findViewById(R.id.senha);
        btEntrar = findViewById(R.id.btentrar);


        btEntrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try {
                    Connection  con = ConexaoMysql.conectar();
                    String sql = "SELECT * FROM Login WHERE usuario = ? AND senha = UPPER(MD5(?));";
                    PreparedStatement stmt = con.prepareStatement(sql);
                    stmt.setString(1, usuario.getText().toString());
                    stmt.setString(2, senha.getText().toString());
                    ResultSet rs = stmt.executeQuery();
                    if(rs.next()){
                        Intent menu = new Intent(Login.this, MainActivity.class);
                        startActivity(menu);
                        finish();
                    }else{
                        new AlertDialog.Builder(Login.this).setMessage("Usuario ou Senha Incorretos").show();
                    }
                    stmt.close();
                    rs.close();
                    con.close();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        });






    }
}