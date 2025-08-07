package com.example.practiceset4;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

public class MainActivity2 extends AppCompatActivity {

    String[] ans = {"True", "False", "False", "True", "True"};

    RadioGroup[] rgArr;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        rgArr = new RadioGroup[]{findViewById(R.id.rg1), findViewById(R.id.rg2), findViewById(R.id.rg3), findViewById(R.id.rg4), findViewById(R.id.rg5)};

        Button btn = findViewById(R.id.button);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String s = String.valueOf(countScore());
                Toast.makeText(MainActivity2.this, "Score: "+s , Toast.LENGTH_SHORT).show();
            }
        });

    }

    public  int countScore(){

        int Score = 0;

        for (int i=0; i<rgArr.length; i++){
            int val = rgArr[i].getCheckedRadioButtonId();
            RadioButton r = findViewById(val);
            if (r.getText().toString().equals(ans[i])){
                Score += 10;
            }
        }
        return Score;

    }

}