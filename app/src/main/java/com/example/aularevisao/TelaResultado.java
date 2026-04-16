package com.example.aularevisao;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TelaResultado extends AppCompatActivity {
    private TextView tvQtdAcertos;
    private TextView tvMensagem;
    private ImageView imagemNeymar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_resultado);
        tvQtdAcertos = findViewById(R.id.textViewQtdAcertos);
        tvMensagem = findViewById(R.id.textViewMensagemDesempenho);
        imagemNeymar = findViewById(R.id.imageViewResultado);

        String resposta1 = getIntent().getStringExtra("idResposta1");
        String resposta2 = getIntent().getStringExtra("idResposta2");
        String resposta3 = getIntent().getStringExtra("idResposta3");

        int qtdAcertos = 0;

        if(resposta1.equalsIgnoreCase("Não")){
            qtdAcertos++;
        }
        if(resposta2.equalsIgnoreCase("Não")){
            qtdAcertos++;
        }
        if(resposta3.equalsIgnoreCase("Sim")){
            qtdAcertos++;
        }
        tvQtdAcertos.setText("Quantidade de acertos: " + qtdAcertos); //EXIBINDO A QUANTIDADE DE ACERTOS DO USUÁRIO

        if(qtdAcertos == 3){
            tvMensagem.setText("Você é um verdadeiro fã do Neymar!");
            imagemNeymar.setImageResource(R.drawable.neymarfeliz);
        }else if(qtdAcertos == 2){
            tvMensagem.setText("Você precisa estudar mais sobre Neymar");
            imagemNeymar.setImageResource(R.drawable.neymarpreocupado);
        }else if(qtdAcertos == 1){
            tvMensagem.setText("Neymar não está satisfeito com seu desempenho");
            imagemNeymar.setImageResource(R.drawable.neymarinsatisfeito);
        }else{
            tvMensagem.setText("Neymar e o Brasil estão tristes com você");
            imagemNeymar.setImageResource(R.drawable.neymartotalmenteperdido);
        }

    }
}