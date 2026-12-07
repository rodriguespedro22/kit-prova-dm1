package br.edu.ifsul.dmi.appbsicatsidm1;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.DialogInterface;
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

public class MainActivityEditarUsuario extends AppCompatActivity {

    // declarar os componentes View
    private EditText tvEmail, tvSenha, tvConfirmarSenha;
    private Button btSalvar;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_editar_usuario);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // vinculações
        tvEmail = findViewById(R.id.tvEmail);
        tvSenha = findViewById(R.id.tvSenha);
        tvConfirmarSenha = findViewById(R.id.tvConfirmarSenha);
        btSalvar = findViewById(R.id.btSalvarAlteracoes);
        // evento no btSalvar
        btSalvar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // validação Obrigatória
                String email = tvEmail.getText().toString();
                String senha = tvSenha.getText().toString();
                String confirmarSenha = tvConfirmarSenha.getText().toString();
                // variavel para exibir
                String texto = "Email: "+email +"\nSenha: "+senha +"\nConfirmar Senha: " +confirmarSenha;
                // exibir as infos
                Toast.makeText(getApplicationContext(), texto, Toast.LENGTH_LONG).show();
            }
        });
    }

    public void onClickExcluir(View v) {
        // Cria mensagem de alerta
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivityEditarUsuario.this);
        // Adiciona texto do Título
        builder.setTitle("Exclusão de registro");
        // Adiciona mensagem do Alerta
        builder.setMessage("Você realmente deseja excluir esse registro?");
        // Adiciona botão, se null apenas fecha o alerta
        builder.setNegativeButton("Não", null);
        // adiciona botão, evento onClick adicionado
        builder.setPositiveButton("Sim", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // Faz algo

                        Toast.makeText(getApplicationContext(), "Excluído!", Toast.LENGTH_LONG).show();
                    }
                });
        // exibe o Alerta na tela
        builder.show();
    }

}