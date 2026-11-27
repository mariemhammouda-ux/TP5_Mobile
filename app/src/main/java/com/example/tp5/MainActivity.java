package com.example.tp5;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
public class MainActivity extends AppCompatActivity {
    private EditText etPrenom, etPoids, etTaille;
    private RadioGroup rgSexe;
    private RadioButton rbHomme, rbFemme;
    Button btnCalculer;
    private TextView imc;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etPrenom = findViewById(R.id.etPrenom);
        etPoids = findViewById(R.id.etPoids);
        etTaille = findViewById(R.id.etTaille);
        rbHomme = findViewById(R.id.rbHomme);
        rbFemme = findViewById(R.id.rbFemme);
        btnCalculer = findViewById(R.id.btnCalculer);
        imc=findViewById(R.id.imc);
        imc.setTextColor(ContextCompat.getColor(this,R.color.colorGreen));
        btnCalculer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String prenom=etPrenom.getText().toString();
                float poids=Float.parseFloat(etPoids.getText().toString());
                float taille=Float.parseFloat(etTaille.getText().toString());
                float imc=poids / (taille * taille);
                String sexe=rbHomme.isChecked()? "Homme" :" Femme ";
                Intent i=new Intent(MainActivity.this,ResultatActivity.class);
                i.putExtra("prenom",prenom);
                i.putExtra("imc",(double) imc);
                i.putExtra("sexe",sexe);
                startActivity(i);
            }
        });
    }
}