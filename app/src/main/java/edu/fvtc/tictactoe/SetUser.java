package edu.fvtc.tictactoe;


import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class SetUser extends AppCompatActivity {

    private static final String TAG = "myDebug";
    TextView textViewName;
    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_set_user);
        initSubmitButton();
        preferences = getApplicationContext().getSharedPreferences("GamesPreferences", MODE_PRIVATE);
        textViewName = findViewById(R.id.editTextPersonName);
        String username = preferences.getString("username", "human");
        textViewName.setText(username);
        Log.d(TAG, "onCreate: Completed..." + username);

        Navbar.initListButton(this);
        Navbar.initSettingsButton(this);
    }

    private void initSubmitButton() {
        Button btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d(TAG, "onClick: ");
                SharedPreferences.Editor editor = preferences.edit();  // Begin Trans and open for editing

                String username = textViewName.getText().toString();
                Log.d(TAG, "onClick: " + username);
                // Change it
                editor.putString("username", username);

                // Commit the changes
                editor.commit();
                Log.d(TAG, "onClick: Completed");
            }
        });
    }
}