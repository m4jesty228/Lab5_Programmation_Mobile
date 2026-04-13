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
 * Fragment de conversion de distances (Kilomètres <-> Miles)
 * @author DOSSAH Landry
 */
public class DistanceFragment extends Fragment {

    // Facteur de conversion entre kilomètres et miles
    private static final double FACTEUR_KM_MILES = 0.6214;

    private RadioGroup groupeChoix;
    private RadioButton choixKmVersMiles, choixMilesVersKm;
    private EditText champSaisie;
    private Button boutonCalculer;
    private TextView labelResultat;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View vue = inflater.inflate(R.layout.fragment_distance, container, false);

        // Initialisation des composants de l'interface
        groupeChoix      = vue.findViewById(R.id.rgDist);
        choixKmVersMiles = vue.findViewById(R.id.rbKmToMiles);
        choixMilesVersKm = vue.findViewById(R.id.rbMilesToKm);
        champSaisie      = vue.findViewById(R.id.etDistInput);
        boutonCalculer   = vue.findViewById(R.id.btnConvertDist);
        labelResultat    = vue.findViewById(R.id.tvDistResult);

        boutonCalculer.setOnClickListener(v -> lancerConversion());

        return vue;
    }

    /**
     * Effectue la conversion selon le choix de l'utilisateur
     */
    private void lancerConversion() {
        String saisie = champSaisie.getText().toString().trim();

        if (TextUtils.isEmpty(saisie)) {
            Toast.makeText(getContext(), "Veuillez entrer une valeur", Toast.LENGTH_SHORT).show();
            return;
        }

        double valeur = Double.parseDouble(saisie);
        double resultat;
        String unite;

        if (choixKmVersMiles.isChecked()) {
            resultat = valeur * FACTEUR_KM_MILES;
            unite = "miles";
        } else {
            resultat = valeur / FACTEUR_KM_MILES;
            unite = "km";
        }

        labelResultat.setText("Résultat : " + String.format("%.2f", resultat) + " " + unite);
    }
}