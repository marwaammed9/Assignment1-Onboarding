package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Toast;
import com.example.myapplication.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity
        implements Fragment2.OnFragment2DataListener,
        Fragment3.OnFragment3CheckboxListener {

    private ActivityMainBinding binding;
    private int currentFragment = 1;
    private String userName = "";
    private Fragment2 fragment2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Fragment1 fragment1 = Fragment1.newInstance(null, null);
        fragment2 = Fragment2.newInstance(null, null);

        getSupportFragmentManager()
                .beginTransaction()
                .add(R.id.fragment_container, fragment1)
                .commit();

        binding.buttonContinue.setOnClickListener(view -> {
            if (currentFragment == 1) {
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, fragment2)
                        .addToBackStack(null)
                        .commit();
                currentFragment = 2;
            } else if (currentFragment == 2) {
                fragment2.submitData();
            }
        });
    }

    // من Fragment2
    @Override
    public void onNameSubmitted(String name) {
        if (!name.isEmpty()) {
            userName = name;
            Fragment3 fragment3 = Fragment3.newInstance(userName);
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment3)
                    .addToBackStack(null)
                    .commit();
            currentFragment = 3;
            binding.buttonContinue.setVisibility(android.view.View.GONE);
        } else {
            Toast.makeText(this, "Enter name!", Toast.LENGTH_SHORT).show();
        }
    }

    // من Fragment3
    @Override
    public void onCheckboxChanged(boolean isChecked) {

    }
}