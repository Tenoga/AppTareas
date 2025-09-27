package com.example.apptareas;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;

public class LeftFragment extends Fragment {

    private ArrayList<Task> tasks;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_left, container, false);

        ListView listView = view.findViewById(R.id.taskList);

        // Lista de ejemplo
        tasks = new ArrayList<>();
        tasks.add(new Task("Estudiar Android", "Repasar Fragments y ListView", "2025-09-27 10:00", R.drawable.ic_launcher_foreground, 0));
        tasks.add(new Task("Preparar entrega", "Hacer el documento con pantallazos y código", "2025-09-28 14:00", 0, 0));
        tasks.add(new Task("Ejercicio", "Salir a correr 5km", "2025-09-29 07:00", 0, 0));

        ArrayList<String> titles = new ArrayList<>();
        for (Task t : tasks) {
            titles.add(t.getTitle());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_list_item_1, titles);

        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view1, position, id) -> {
            Task selectedTask = tasks.get(position);
            RightFragment rightFragment = (RightFragment) getParentFragmentManager()
                    .findFragmentById(R.id.right_fragment_container);
            if (rightFragment != null) {
                rightFragment.showTask(selectedTask);
            }
        });

        return view;
    }
}
