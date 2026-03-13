package com.example.fragmentapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavDirections;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.fragmentapp.databinding.FragmentABinding;
import java.util.Arrays;
import java.util.List;

public class FragmentA extends Fragment {
    private FragmentABinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentABinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.recyclerAnimals.setLayoutManager(new LinearLayoutManager(getContext()));
        List<String> animals = Arrays.asList(
                "Perro",
                "Gato",
                "León",
                "Elefante",
                "Mapache",
                "Therian"
        );

        AnimalAdapter adapter = new AnimalAdapter(animals, animal -> {
            NavDirections action =
                FragmentADirections.actionFragmentAToFragmentB(animal);
            Navigation.findNavController(view).navigate(action);
        });
        binding.recyclerAnimals.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
