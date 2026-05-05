package com.example.myapplication;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

public class Fragment3 extends Fragment {

    private static final String ARG_NAME = "name";

    // Interface
    public interface OnFragment3CheckboxListener {
        void onCheckboxChanged(boolean isChecked);
    }

    private OnFragment3CheckboxListener listener;

    public Fragment3() {}

    public static Fragment3 newInstance(String name) {
        Fragment3 fragment = new Fragment3();
        Bundle args = new Bundle();
        args.putString(ARG_NAME, name);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnFragment3CheckboxListener) {
            listener = (OnFragment3CheckboxListener) context;
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_3, container, false);

        TextView textViewWelcome = view.findViewById(R.id.textViewWelcome);
        CheckBox checkBox = view.findViewById(R.id.checkBox);
        Button buttonFinish = view.findViewById(R.id.buttonFinish);

        // عرض الاسم
        String name = "";
        if (getArguments() != null) {
            name = getArguments().getString(ARG_NAME, "");
        }
        textViewWelcome.setText("Welcome, " + name + "!");

        // CheckBox listener
        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            buttonFinish.setEnabled(isChecked);
            if (isChecked) {
                buttonFinish.setText("Finish");
            } else {
                buttonFinish.setText("Continue");
            }
            if (listener != null) {
                listener.onCheckboxChanged(isChecked);
            }
        });

        return view;
    }
}