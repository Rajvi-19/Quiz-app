package com.example.practiceset4;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity3 extends AppCompatActivity {

    private Button btn;
    private EditText sendTO;
    private EditText emailSub;
    private EditText emailBody;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        btn = findViewById(R.id.sendbtn);
        sendTO = findViewById(R.id.emailsend);
        emailSub = findViewById(R.id.emailsubject);
        emailBody = findViewById(R.id.emailbody);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String emailSend = sendTO.getText().toString();
                String emailSubject = emailSub.getText().toString();
                String emailContent = emailBody.getText().toString();

                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.putExtra(Intent.EXTRA_EMAIL, new String[]{emailSend});
                intent.putExtra(Intent.EXTRA_SUBJECT, emailSubject);
                intent.putExtra(Intent.EXTRA_TEXT, emailContent);

                intent.setType("message/rfc822");

                startActivity(Intent.createChooser(intent, "Choose an E-Mail Client: "));


            }
        });




    }
}