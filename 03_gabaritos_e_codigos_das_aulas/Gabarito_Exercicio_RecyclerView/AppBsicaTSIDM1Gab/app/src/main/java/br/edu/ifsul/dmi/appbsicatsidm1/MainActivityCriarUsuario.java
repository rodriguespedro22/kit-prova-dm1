package br.edu.ifsul.dmi.appbsicatsidm1;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivityCriarUsuario extends AppCompatActivity {

    // declarar os componentes View
    private EditText tvEmail, tvSenha, tvConfirmarSenha;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_criar_usuario);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // vincular componentes
        tvEmail = findViewById(R.id.tvEmail);
        tvSenha = findViewById(R.id.tvSenha);
        tvConfirmarSenha = findViewById(R.id.tvConfirmarSenha);

    }

    public void onClickCriarUsuario(View v) {
        // validação Obrigatória
        String email = tvEmail.getText().toString();
        String senha = tvSenha.getText().toString();
        String confirmarSenha = tvConfirmarSenha.getText().toString();
        // validação obrigatória
        if(email.isEmpty()){
            tvEmail.setError("Email é obrigatório");
            tvEmail.requestFocus();
            return;
        }
        if(senha.isEmpty()){
            tvSenha.setError("Este campo é obrigatório");
            tvSenha.requestFocus();
            return;
        }
        if(confirmarSenha.isEmpty()){
            tvConfirmarSenha.setError("Este campo é obrigatório");
            tvConfirmarSenha.requestFocus();
            return;
        }
        // validação confirmar senha
        if(!senha.equals(confirmarSenha)){
            tvSenha.setError("Senha e confirmação não conferem");
            tvConfirmarSenha.setError("Senha e confirmação não conferem");
            // limpar campos
            tvSenha.setText("");
            tvConfirmarSenha.setText("");
            return;
        }


        // declaro a Intent
        Intent it = new Intent(
                getApplicationContext(),    // 1 - onde estou
                MainActivityEditarUsuario.class     // 2 - para onde vou
        );
        // inicia a Intent
        startActivity(it);
    }
}