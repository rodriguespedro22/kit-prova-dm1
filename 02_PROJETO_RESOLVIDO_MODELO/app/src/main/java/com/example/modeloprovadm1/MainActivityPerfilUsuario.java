package com.example.modeloprovadm1;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// Tela do usuário logado (pedida no Simulado 1): mostra e permite editar e-mail e senha
public class MainActivityPerfilUsuario extends AppCompatActivity {

    private EditText txtEmail, txtSenha;
    private Button btEditar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_perfil_usuario);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        txtEmail = findViewById(R.id.txtEmail);
        txtSenha = findViewById(R.id.txtSenha);
        btEditar = findViewById(R.id.btEditar);

        // LÊ o que foi salvo no login
        SharedPreferences preferences = getSharedPreferences("sessao", MODE_PRIVATE);
        txtEmail.setText(preferences.getString("email", ""));
        txtSenha.setText(preferences.getString("senha", ""));

        // SALVA as alterações
        btEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor edit = preferences.edit();
                edit.putString("email", txtEmail.getText().toString());
                edit.putString("senha", txtSenha.getText().toString());
                edit.apply();
                Toast.makeText(getApplicationContext(), "Dados atualizados!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
