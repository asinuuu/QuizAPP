package alan.alan.quizapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SettingsActivity extends AppCompatActivity {

    SharedPreferences prefs;

    EditText nameInput;
    CheckBox showAnswerCheckBox;
    Button saveButton, backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_settings);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.settingsMain), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        nameInput = findViewById(R.id.nameInput);
        showAnswerCheckBox = findViewById(R.id.showAnswerCheckBox);
        saveButton = findViewById(R.id.saveButton);
        backButton = findViewById(R.id.backButton);

        prefs = getSharedPreferences(MainActivity.PREFS_NAME, MODE_PRIVATE);
        String savedName = prefs.getString(MainActivity.NAME_KEY, "");
        boolean savedShowAnswer = prefs.getBoolean(MainActivity.SHOW_ANSWER_KEY, false);
        nameInput.setText(savedName);
        showAnswerCheckBox.setChecked(savedShowAnswer);

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nameInput.getText().toString().trim();
                boolean showAnswer = showAnswerCheckBox.isChecked();

                SharedPreferences.Editor editor = prefs.edit();
                editor.putString(MainActivity.NAME_KEY, name);
                editor.putBoolean(MainActivity.SHOW_ANSWER_KEY, showAnswer);
                editor.apply();

                finish();
            }
        });

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
