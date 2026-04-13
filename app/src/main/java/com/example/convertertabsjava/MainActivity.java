package com.example.convertertabsjava;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/**
 * Activité principale de l'application Convertisseur
 * Gère la navigation par onglets et le menu de sortie
 * @author DOSSAH Landry
 */
public class MainActivity extends AppCompatActivity {

    // Noms des onglets affichés à l'utilisateur
    private static final String ONGLET_TEMPERATURE = "Température";
    private static final String ONGLET_DISTANCE    = "Distance";

    private TabLayout barreOnglets;
    private ViewPager2 conteneurFragments;
    private ViewPagerAdapter pagerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Configuration de la barre d'actions
        Toolbar barreActions = findViewById(R.id.toolbar);
        setSupportActionBar(barreActions);
        getSupportActionBar().setTitle("Convertisseur");

        // Initialisation des composants de navigation
        barreOnglets       = findViewById(R.id.tabLayout);
        conteneurFragments = findViewById(R.id.viewPager);

        // Connexion du ViewPager à son adaptateur
        pagerAdapter = new ViewPagerAdapter(this);
        conteneurFragments.setAdapter(pagerAdapter);

        // Synchronisation des onglets avec le ViewPager
        new TabLayoutMediator(barreOnglets, conteneurFragments,
                (onglet, position) -> {
                    onglet.setText(position == 0 ? ONGLET_TEMPERATURE : ONGLET_DISTANCE);
                }
        ).attach();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_quit) {
            afficherDialogueQuitter();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    /**
     * Affiche une boîte de dialogue de confirmation avant de quitter
     */
    private void afficherDialogueQuitter() {
        new AlertDialog.Builder(this)
                .setTitle("Quitter l'application")
                .setMessage("Êtes-vous sûr de vouloir quitter ?")
                .setPositiveButton("Oui, quitter", (dialogue, choix) -> finish())
                .setNegativeButton("Annuler", null)
                .show();
    }

    @Override
    public void onBackPressed() {
        // Interception du bouton Retour → confirmation avant fermeture
        afficherDialogueQuitter();
    }
}