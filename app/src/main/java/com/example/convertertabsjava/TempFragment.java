package com.example.convertertabsjava;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/**
 * Fragment de conversion de températures (Celsius <-> Fahrenheit)
 * @author DOSSAH Landry
 */
public class TempFragment extends Fragment {

    // Constantes de conversion Celsius/Fahrenheit
    private static final double COEFFICIENT = 1.8;
    private static final double DECALAGE    = 32.0;

    private RadioGroup    groupeDirection;
    private RadioButton   choixCversF, choixFversC;
    private EditText      champTemperature;
    private Button        boutonConvertir;
    private TextView      labelResultat;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View vue = inflater.inflate(R.layout.fragment_temp, container, false);

        // Liaison des composants graphiques
        groupeDirection  = vue.findViewById(R.id.rgTemp);
        choixCversF      = vue.findViewById(R.id.rbCtoF);
        choixFversC      = vue.findViewById(R.id.rbFtoC);
        champTemperature = vue.findViewById(R.id.etTempInput);
        boutonConvertir  = vue.findViewById(R.id.btnConvertTemp);
        labelResultat    = vue.findViewById(R.id.tvTempResult);

        boutonConvertir.setOnClickListener(v -> effectuerConversion());

        return vue;
    }

    /**
     * Effectue la conversion de température selon la direction choisie
     */
    private void effectuerConversion() {
        String saisie = champTemperature.getText().toString().trim();

        if (TextUtils.isEmpty(saisie)) {
            Toast.makeText(getContext(), "Veuillez entrer une valeur", Toast.LENGTH_SHORT).show();
            return;
        }

        double temperature = Double.parseDouble(saisie);
        double resultat;
        String unite;

        if (choixCversF.isChecked()) {
            // Formule : °C vers °F
            resultat = (COEFFICIENT * temperature) + DECALAGE;
            unite = "°F";
        } else {
            // Formule : °F vers °C
            resultat = (temperature - DECALAGE) / COEFFICIENT;
            unite = "°C";
        }

        labelResultat.setText("Résultat : " + String.format("%.2f", resultat) + " " + unite);
    }
}