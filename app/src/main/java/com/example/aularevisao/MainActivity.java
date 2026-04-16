package com.example.aularevisao;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private RadioGroup pergunta1;
    private Button enviar;
    private RadioButton resposta1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        pergunta1 = findViewById(R.id.radioGroupPergunta1);
        enviar = findViewById(R.id.buttonPergunta1);

        enviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int idResposta = pergunta1.getCheckedRadioButtonId();
                if(idResposta == -1){
                    Toast.makeText(MainActivity.this, "Preencha uma opção!", Toast.LENGTH_SHORT).show();
                }else{
                    resposta1 = findViewById(idResposta);
                    String resposta1Str = resposta1.getText().toString();
                    Intent intent1 = new Intent(MainActivity.this, Tela2.class);
                    intent1.putExtra("idResposta1", resposta1Str);
                    startActivity(intent1);
                }
            }
        });
    }
}