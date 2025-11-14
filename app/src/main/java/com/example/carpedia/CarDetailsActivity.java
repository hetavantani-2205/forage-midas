package com.example.carpedia;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;


import androidx.appcompat.widget.Toolbar;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.appcompat.app.AppCompatActivity;

public class CarDetailsActivity extends AppCompatActivity {

    ImageView carImage;
    TextView carName, carDescription;
    Button wikiButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.car_details);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);


        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setHomeButtonEnabled(true);
            getSupportActionBar().setDisplayShowTitleEnabled(false);


        }

        carImage = findViewById(R.id.carDetailImage);
        carName = findViewById(R.id.carDetailName);
        carDescription = findViewById(R.id.carDetailDescription);
        wikiButton = findViewById(R.id.wikiButton);

        String name = getIntent().getStringExtra("carName");
        String description = getIntent().getStringExtra("carDescription");
        int imageResId = getIntent().getIntExtra("carImageResId", 0);
        String carWiki = getIntent().getStringExtra("carWiki");

        carName.setText(name);
        carDescription.setText(description);
        carImage.setImageResource(imageResId);

        wikiButton.setOnClickListener(v -> {
            CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
            builder.setToolbarColor(getResources().getColor(R.color.white));

            CustomTabsIntent customTabsIntent = builder.build();
            customTabsIntent.launchUrl(CarDetailsActivity.this, Uri.parse(carWiki));
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }


}