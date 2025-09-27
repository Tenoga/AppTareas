package com.example.apptareas;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        FragmentManager fm = getSupportFragmentManager();

        // Cargar fragmentos
        if (savedInstanceState == null) {
            fm.beginTransaction()
                    .replace(R.id.left_fragment_container, new LeftFragment())
                    .replace(R.id.right_fragment_container, new RightFragment())
                    .commit();
        }
    }
}
