package com.example.tp5;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.widget.Button;
import android.widget.TextView;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
public class ResultatActivity extends AppCompatActivity {
    private TextView textResult, textETAT;
    private Button btnBack, btnCall;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultat);
        textResult = findViewById(R.id.textIMC);
        textETAT = findViewById(R.id.textETAT);
        btnBack = findViewById(R.id.btnBack);
        btnCall = findViewById(R.id.btnCall);
        String prenom = getIntent().getStringExtra("prenom");
        String sexe = getIntent().getStringExtra("sexe");
        double imc = getIntent().getDoubleExtra("imc", 0);
        String civilite;
        if(sexe!=null && sexe.equals("Femme")){
            civilite="Madame";
        }
        else{
            civilite="Monsieur";
        }
        String etat;
        int couleur;
        if (imc < 18.5) {
            etat = "Maigreur";
            couleur = R.color.colorOrange;
        } else if (imc < 25) {
            etat = "Normal";
            couleur = R.color.colorGreen;
        } else if (imc <= 30) {
            etat = "Surpoids";
            couleur = R.color.colorOrange;
        } else {
            etat = "Obésité";
            couleur = R.color.colorRed;
        }
        textResult.setText("Bonjour " + prenom + "\nSexe : " + sexe + "\nVotre IMC : " + String.format("%.2f", imc));
        textETAT.setText("Votre état : " + etat);
        textETAT.setTextColor(ContextCompat.getColor(this, couleur));
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
        btnCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:123"));
                startActivity(intent);
            }
        });
        btnBack.setOnClickListener(V->finish());
    }
}
