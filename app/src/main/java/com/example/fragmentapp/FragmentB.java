package com.example.fragmentapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
public class FragmentB extends Fragment {
    ImageView imgAnimal;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_b, container, false);
        imgAnimal = view.findViewById(R.id.imgAnimal);
        if (getArguments() != null) {
            String animal = getArguments().getString("animal");
            if (animal != null) {
                switch (animal) {
                    case "Perro":
                        imgAnimal.setImageResource(R.drawable.perro);
                        break;
                    case "Gato":
                        imgAnimal.setImageResource(R.drawable.gato);
                        break;
                    case "León":
                        imgAnimal.setImageResource(R.drawable.leon);
                        break;
                    case "Elefante":
                        imgAnimal.setImageResource(R.drawable.elefante);
                        break;
                    case "Mapache":
                    imgAnimal.setImageResource(R.drawable.mapache);
                    break;
                    case "Therian":
                        imgAnimal.setImageResource(R.drawable.therian);
                        break;
                    default:
                        imgAnimal.setImageResource(R.drawable.perro);
                        break;
                }
            }
        }
        return view;
    }
}