package com.example.fragmentapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.fragmentapp.databinding.FragmentBBinding;

public class FragmentB extends Fragment {
    private FragmentBBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentBBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            String animal = FragmentBArgs.fromBundle(getArguments()).getAnimal();
            switch (animal) {
                case "Perro":
                    binding.imgAnimal.setImageResource(R.drawable.perro);
                    break;
                case "Gato":
                    binding.imgAnimal.setImageResource(R.drawable.gato);
                    break;
                case "León":
                    binding.imgAnimal.setImageResource(R.drawable.leon);
                    break;
                case "Elefante":
                    binding.imgAnimal.setImageResource(R.drawable.elefante);
                    break;
                case "Mapache":
                    binding.imgAnimal.setImageResource(R.drawable.mapache);
                    break;
                case "Therian":
                    binding.imgAnimal.setImageResource(R.drawable.therian);
                    break;
                default:
                    binding.imgAnimal.setImageResource(R.drawable.perro);
                    break;
            }
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}