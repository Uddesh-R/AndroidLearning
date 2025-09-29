package com.udx.sampleapp;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    String App = "SampleApp";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Log.i(App, "OnCreate");
        Button btnPushMe = (Button)findViewById(R.id.buttonPushMe);
        Button btnPushMe2 = (Button)findViewById(R.id.buttonPushMe2);
        //TextView textOne = (TextView) findViewById(R.id.textView);

        /*
         * Not a good way to register individual listeners for every button.
         * Instead register a class/global listener and handle based on the ID.
         * See the class definition and below
         */
/*

        btnPushMe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d(App, "You Pushed the button");
                textOne.setText("You Pushed the 1st button");
            }
        });

        btnPushMe2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d(App, "You Pushed the 2nd button");
                textOne.setText("You Pushed the 2nd button");
            }
        });
*/
        btnPushMe.setOnClickListener(this);
        btnPushMe2.setOnClickListener(this);

        // Intents examples.
        Button dialNumber, showLocation, openWeb, intentViewAll, intentViewComp, makeToast;
        dialNumber = (Button) findViewById(R.id.dialNumber);
        showLocation = (Button) findViewById(R.id.showLocation);
        openWeb = (Button) findViewById(R.id.openWebPage);
        intentViewAll = (Button) findViewById(R.id.intentView);
        intentViewComp = (Button) findViewById(R.id.viewIntentComp);
        makeToast = (Button) findViewById(R.id.makeToast);

        dialNumber.setOnClickListener(this);
        showLocation.setOnClickListener(this);
        openWeb.setOnClickListener(this);
        intentViewAll.setOnClickListener(this);
        intentViewComp.setOnClickListener(this);
        makeToast.setOnClickListener(this);
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i(App, "OnStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i(App, "OnResume");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.i(App, "OnRestart");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i(App, "OnStop");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i(App, "OnPause");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i(App, "OnDestroy");
    }

    @Override
    public void onClick(View v) {
        TextView textOne = (TextView) findViewById(R.id.textView);
        int id = v.getId();
        if (id == R.id.buttonPushMe) {
            Log.d(App, "You pushed the 1st button");
            textOne.setText("You Pushed the 1st button");
        } else if (id == R.id.buttonPushMe2) {
            Log.d(App, "You pushed the 2nd button");
            textOne.setText("You Pushed the 2nd button");
        } else if (id == R.id.dialNumber) {
            Log.d(App, "Dialing a number");
            Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:01234567890"));
            startActivity(intent);
        } else if (id == R.id.showLocation) {
            Log.d(App, "Showing a location");
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("geo:12.9165899,77.6193547"));
            startActivity(intent);
        } else if (id == R.id.openWebPage) {
            Log.d(App, "Open a webpage");
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"));
            startActivity(intent);
        } else if (id == R.id.intentView) {
            Log.d(App, "All possible intent view listeners");
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.putExtra("Key1", "Value 1");
            startActivity(intent);
        } else if (id == R.id.viewIntentComp) {
            Log.d(App, "All possible intent view listeners");
            Intent intent = new Intent("com.udx.sampleapp.SecondaryActivity");
            //TODO: This seems to crash for some reason in the SecondaryActivity while fetching the Key1.
            //intent.putExtra("Key1", "Value 2");
            startActivity(intent);
        } else if(id == R.id.makeToast) {
            Log.d(App, "Lets make a toast");
            Intent intent = new Intent(MainActivity.this, SecondaryActivity.class);
            startActivity(intent);
        } else {
            Log.d(App, "Invalid Id received");
        }
    }
}