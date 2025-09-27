package com.example.apptareas;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class RightFragment extends Fragment {

    private TextView txtTitle, txtDescription, txtDateTime, txtAudio;
    private ImageView imgAttachment;

    @SuppressLint("MissingInflatedId")
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_right, container, false);

        txtTitle = view.findViewById(R.id.txtTitle);
        txtDescription = view.findViewById(R.id.txtDescription);
        txtDateTime = view.findViewById(R.id.txtDateTime);
        txtAudio = view.findViewById(R.id.txtAudio);
        imgAttachment = view.findViewById(R.id.imgAttachment);

        return view;
    }

    // Método para mostrar la tarea seleccionada
    public void showTask(Task task) {
        txtTitle.setText(task.getTitle());
        txtDescription.setText(task.getDescription());
        txtDateTime.setText(task.getDateTime());

        if (task.getImageResId() != 0) {
            imgAttachment.setVisibility(View.VISIBLE);
            imgAttachment.setImageResource(task.getImageResId());
        } else {
            imgAttachment.setVisibility(View.GONE);
        }

        if (task.getAudioResId() != 0) {
            txtAudio.setVisibility(View.VISIBLE);
            txtAudio.setText("Audio adjunto disponible");
        } else {
            txtAudio.setVisibility(View.GONE);
        }
    }
}
