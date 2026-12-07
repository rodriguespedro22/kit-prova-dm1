package br.edu.ifsul.dmi.appbsicatsidm1;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

public class MainActivityCadastroConvite extends AppCompatActivity {

    // declaração dos objetos para interagir com a tela
    private EditText etDestinatario, etData;
    private ImageView evImagemUpload;
    private RadioGroup rgVisibilidade;
    private Spinner spSelecionarCategoria;
    private EditText etTextoConvite;
    private Button tbSalvar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_cadastro_convite);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // vinculações
        etDestinatario = findViewById(R.id.editTextText);
        etData = findViewById(R.id.editTextDate);
        evImagemUpload = findViewById(R.id.imageView2);
        rgVisibilidade = findViewById(R.id.radioGroup);
        spSelecionarCategoria = findViewById(R.id.spinner);
        etTextoConvite = findViewById(R.id.editTextTextMultiLine);
        tbSalvar = findViewById(R.id.button5);

        // configurar o Spinner
        ArrayList<String> dadosSpinner = new ArrayList<>();
        dadosSpinner.add("Selecione");
        dadosSpinner.addAll(Categorias.getCategorias());

        ArrayAdapter<String> adaptadorCategorias = new ArrayAdapter<>(
                getApplicationContext(),
                android.R.layout.simple_list_item_1
        );
        adaptadorCategorias.addAll(dadosSpinner);
        // adicionar adaptador no Spinner
        spSelecionarCategoria.setAdapter(adaptadorCategorias);

        ///  evento no botão
        tbSalvar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String destinatario = etDestinatario.getText().toString();
                String data = etData.getText().toString();
                String texto = etTextoConvite.getText().toString();
                String categoria = spSelecionarCategoria.getSelectedItem().toString();
                String opcaoExibicao = "Público";
                if(rgVisibilidade.getCheckedRadioButtonId() == R.id.radioButton2){
                    opcaoExibicao = "Privado";
                }
                // valida campo de Spinner
                if(spSelecionarCategoria.getSelectedItemPosition() == 0 ){
                    Toast.makeText(getApplicationContext(),"Selecione uma categoria!",Toast.LENGTH_SHORT).show();
                    return;
                }
                // Exibe um log com informações
                String resultado = "destinatario: "+destinatario+
                                    "\ndata: "+data +
                                    "\ncategoria: "+categoria +
                                    "\nopcaoExibicao: "+opcaoExibicao +
                                    "\ntexto: "+texto;

                // exibe um log com informação
                Log.d("TESTE_CADASTRO",resultado);
                Log.e("TESTE_CADASTRO",resultado);

            }
        });

        // evento no botão de click na imagem
        evImagemUpload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                Intent takePictureIntent = new Intent(
                        Intent.ACTION_PICK,
                        android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI);

                takePictureIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);


                tratadorDeResposta.launch(takePictureIntent);

            }
        });
        // faz um processo para tratar a resposta
        tratadorDeResposta = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                        if(result.getResultCode() ==  RESULT_OK){
                            //Retorna os dados trazidos
                            carregaImagem(result);
                        }
                    }
                });

    }


    private ActivityResultLauncher<Intent> tratadorDeResposta;
    // função para carregar a imagem na tela
    public void carregaImagem(ActivityResult result){
        // 1. Seleciona a localização da imagem
        Uri imageUri = result.getData().getData();

        if (imageUri != null) {
            try {
                Bitmap imageBitmap;

                // 2. converte a URI para Bitmap.
                // Newer Android versions require ImageDecoder.
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                    ImageDecoder.Source source = ImageDecoder.createSource(getContentResolver(), imageUri);
                    imageBitmap = ImageDecoder.decodeBitmap(source);
                } else {
                    // Fallback for older Android versions
                    imageBitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), imageUri);
                }

                // 3. Exibe a imagem selecionada
                evImagemUpload.setImageBitmap(imageBitmap);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}