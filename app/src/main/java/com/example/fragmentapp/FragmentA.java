package com.example.fragmentapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.List;
public class FragmentA extends Fragment {
    RecyclerView recyclerView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_a, container, false);
        recyclerView = view.findViewById(R.id.recyclerAnimals);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        List<String> animals = Arrays.asList(
                "Perro",
                "Gato",
                "León",
                "Elefante",
                "Mapache",
                "Therian"
        );
        AnimalAdapter adapter = new AnimalAdapter(animals, animal -> {
            FragmentB fragmentB = new FragmentB();
            Bundle bundle = new Bundle();
            bundle.putString("animal", animal);
            fragmentB.setArguments(bundle);
            requireActivity()
                    .getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragmentB)
                    .addToBackStack(null)
                    .commit();
        });
        recyclerView.setAdapter(adapter);
        return view;
    }
}