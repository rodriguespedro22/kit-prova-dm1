package com.example.modeloprovadm1;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivityLogin extends AppCompatActivity {

    private EditText etEmail, etSenha;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // vincular objetos
        etEmail = findViewById(R.id.editTextTextEmailAddress);
        etSenha = findViewById(R.id.editTextTextPassword);
    }

    // ligado no XML pelo android:onClick="abrirInicial"
    public void abrirInicial(View v) {
        String email = etEmail.getText().toString();
        String senha = etSenha.getText().toString();

        // validação: campos obrigatórios (setError mostra o aviso vermelho no campo)
        if (email.isEmpty()) {
            etEmail.setError("Campo obrigatório");
            etEmail.requestFocus();
            return;
        }
        if (senha.isEmpty()) {
            etSenha.setError("Campo obrigatório");
            etSenha.requestFocus();
            return;
        }

        // salva a sessão (SharedPreferences = "lembrar login")
        SharedPreferences preferences = getSharedPreferences("sessao", MODE_PRIVATE);
        SharedPreferences.Editor edit = preferences.edit();
        edit.putBoolean("logado", true);
        edit.putString("email", email);
        edit.putString("senha", senha);
        edit.apply();

        Intent it = new Intent(getApplicationContext(), MainActivityInicialLogado.class);
        startActivity(it);
        finish();
    }
}
