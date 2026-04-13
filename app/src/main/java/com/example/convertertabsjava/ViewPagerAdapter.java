package com.example.convertertabsjava;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

/**
 * Adaptateur de fragments pour la navigation par onglets
 * Gère l'affichage de chaque onglet via ViewPager2
 * @author DOSSAH Landry
 */
public class ViewPagerAdapter extends FragmentStateAdapter {

    // Nombre total d'onglets dans l'application
    private static final int NOMBRE_ONGLETS = 2;

    // Indices des onglets
    private static final int ONGLET_TEMPERATURE = 0;
    private static final int ONGLET_DISTANCE    = 1;

    public ViewPagerAdapter(@NonNull FragmentActivity activite) {
        super(activite);
    }

    /**
     * Retourne le fragment correspondant à la position de l'onglet
     */
    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case ONGLET_TEMPERATURE:
                return new TempFragment();
            case ONGLET_DISTANCE:
                return new DistanceFragment();
            default:
                return new TempFragment();
        }
    }

    @Override
    public int getItemCount() {
        return NOMBRE_ONGLETS;
    }
}