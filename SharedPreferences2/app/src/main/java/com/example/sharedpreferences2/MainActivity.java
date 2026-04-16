package com.example.sharedpreferences2;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    public static final String dataUserCache = "dataUser";
    private static final int modo_private = Context.MODE_PRIVATE;

    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;
    Button btnGuardar;
    EditText edtNombre, edtEdad;
    Spinner spnCategorias;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btnGuardar = findViewById(R.id.btnGuardar);
        edtNombre = findViewById(R.id.edtNombre);
        edtEdad = findViewById(R.id.edtEdad);
        spnCategorias = findViewById(R.id.spnCategorias);

        sharedPreferences = getSharedPreferences(dataUserCache, modo_private);
        editor = sharedPreferences.edit();

        validarLogin();

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edtNombre.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Los campos deben estar llenos", Toast.LENGTH_SHORT).show();
                } else {
                    editor.putString("user", edtNombre.getText().toString());
                    editor.commit();
                    Intent i = new Intent(MainActivity.this, SegundaPantalla.class);
                    startActivity(i);
                    finish();
                }
            }
        });


    }

    private void validarLogin() {

        String user = this.getSharedPreferences(dataUserCache, modo_private).getString("user", "0");

        if (!user.equalsIgnoreCase("0")) {
            Intent i = new Intent(MainActivity.this, SegundaPantalla.class);
            startActivity(i);
            finish();
        }
    }
}