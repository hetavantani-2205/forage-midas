package com.example.carpedia;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.SearchView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView carRecyclerView;
    CarAdapter carAdapter;
    List<Car> carList;

    SearchView searchView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        carRecyclerView = findViewById(R.id.carRecyclerView);

        searchView = findViewById(R.id.searchView);


        carRecyclerView.setLayoutManager(new LinearLayoutManager(this));


        carList = new ArrayList<>();
        carList.add(new Car("Tata Sumo",
                "Launched in 1994, the Tata Sumo became one of India’s most popular utility vehicles. It was among the first passenger vehicles designed entirely in India by Tata Motors. Known for its sturdy frame, powerful diesel engine, and ability to handle rough terrain, it was widely used by government agencies, military units, and large families. The Sumo’s spacious cabin and reliability made it a preferred choice for long-distance travel. Over time, models like the Sumo Victa and Sumo Gold were introduced, improving comfort and design while maintaining the rugged identity that made it a legend.",
                R.drawable.tata_sumo,
                "https://en.wikipedia.org/wiki/Tata_Sumo"));
        carList.add(new Car("Hindustan Ambassador",
                "The Hindustan Ambassador, based on the British Morris Oxford, was launched in 1958 and ruled Indian roads for more than 50 years. Revered as the “King of Indian Roads,” it was the car of choice for government officials, politicians, and taxi drivers. Its spacious interior, smooth suspension, and strong metal body made it ideal for Indian conditions. The Ambassador wasn’t just a car — it was a status symbol and an emotion for millions. Though production ended in 2014, it continues to hold a nostalgic place in the hearts of Indians as the car that defined an era.",
                R.drawable.hindustan_ambassador,
                "https://en.wikipedia.org/wiki/Hindustan_Ambassador"));
        carList.add(new Car("Premier Padmini",
                "Produced by Premier Automobiles Limited, the Premier Padmini was an elegant and stylish compact car that ruled Indian cities from the 1960s through the 1990s. Based on the Fiat 1100, it combined European sophistication with Indian practicality. It was smooth, reliable, and easy to drive — earning popularity among middle-class families and taxi drivers alike. The Padmini became an urban icon, particularly in Mumbai, where it served as the city’s signature black-and-yellow taxi for decades. Today, it stands as a nostalgic reminder of India’s automotive past and cultural charm.",
                R.drawable.premier_padmini,
                "https://en.wikipedia.org/wiki/Premier_Padmini"));
        carList.add(new Car("Maruti 800",
                "The Maruti 800, introduced in 1983, transformed personal mobility in India. Affordable, efficient, and easy to maintain, it became the car of the Indian middle class. Powered by a small but reliable 796cc engine, it was fuel-efficient and perfect for city driving. Its simple design and excellent build quality gave Indian families their first taste of four-wheel independence. For decades, it dominated the market and symbolized progress and aspiration. Even after being discontinued in 2014, the Maruti 800 remains one of the most iconic and beloved cars in Indian automotive history.",
                R.drawable.maruti_800,
                "https://en.wikipedia.org/wiki/Maruti_800"));
        carList.add(new Car("Hindustan Contessa",
                "Introduced in the 1980s, the Hindustan Contessa was India’s first true luxury sedan. With its muscular body and plush interiors, it became a symbol of power and prestige. Inspired by the Vauxhall Victor, the Contessa offered unmatched comfort for its era.",
                R.drawable.contessa,
                "https://en.wikipedia.org/wiki/Hindustan_Contessa"));
        carList.add(new Car("Maruti Gypsy",
                "The Maruti Gypsy, introduced in 1985, was India’s most popular lightweight off-roader. Its 4x4 capabilities and tough build made it a favorite of the Indian Army and adventure enthusiasts. Compact yet powerful, the Gypsy became synonymous with exploration and freedom.",
                R.drawable.maruti_gypsy,
                "https://en.wikipedia.org/wiki/Maruti_Gypsy"));
        carList.add(new Car("Tata Indica",
                "Launched in 1998, the Tata Indica was India’s first fully indigenous passenger car. Designed for comfort and efficiency, it was a major milestone for Tata Motors. The Indica offered excellent mileage and space, becoming a household name across the country.",
                R.drawable.tata_indica,
                "https://en.wikipedia.org/wiki/Tata_Indica"));
        carList.add(new Car("Maruti Zen",
                "The Maruti Zen, launched in 1993, combined sporty performance with compact design. Its name meant 'Zero Engine Noise', and it was loved for its refined engine, smooth handling, and stylish looks. It became the choice of young urban buyers throughout the 1990s.",
                R.drawable.maruti_zen,
                "https://en.wikipedia.org/wiki/Maruti_Zen"));
        carList.add(new Car("Fiat Uno",
                "The Fiat Uno, introduced in India in the mid-1990s, was known for its solid European build and comfort. It featured efficient engines and robust quality but struggled due to service issues. Still, its legacy lives on as one of the best-handling small cars of its time.",
                R.drawable.fiat_uno,
                "https://en.wikipedia.org/wiki/Fiat_Uno"));
        carList.add(new Car("Maruti Esteem",
                "The Maruti Esteem was India’s preferred sedan during the 1990s and early 2000s. Elegant, reliable, and easy to maintain, it became the top choice of professionals and families alike. Its peppy engine and refined ride made it one of Maruti’s most successful models.",
                R.drawable.maruti_esteem,
                "https://en.wikipedia.org/wiki/Maruti_Esteem"));
        carList.add(new Car("Tata Sierra",
                "The Tata Sierra, launched in 1991, was one of India’s first lifestyle SUVs. Its bold, futuristic design with large rear glass panels made it stand out. It was powered by a strong diesel engine and became an icon among enthusiasts who valued adventure and uniqueness.",
                R.drawable.tata_sierra,
                "https://en.wikipedia.org/wiki/Tata_Sierra"));
        carList.add(new Car("Mahindra Armada",
                "Before the Bolero came the Mahindra Armada — a stylish, practical utility vehicle launched in the 1990s. It was rugged yet comfortable and served as a bridge between the old Mahindra Jeeps and the modern Bolero. It symbolized evolution in India’s SUV market.",
                R.drawable.mahindra_armada,
                "https://en.wikipedia.org/wiki/Mahindra_Armada"));
        carList.add(new Car("Maruti Omni",
                "Launched in 1984, the Maruti Omni was India’s most versatile van. It served as a family car, delivery vehicle, and even ambulance. Compact, reliable, and affordable, it was one of the longest-running models from Maruti and played a key role in urban transport.",
                R.drawable.maruti_omni,
                "https://en.wikipedia.org/wiki/Maruti_Omni"));
        carList.add(new Car("Hindustan Landmaster",
                "The Hindustan Landmaster, launched in 1954, was the predecessor to the Ambassador. Based on the Morris Oxford Series II, it was elegant and reliable. Although production lasted only a few years, it laid the foundation for India’s most iconic car — the Ambassador.",
                R.drawable.landmaster,
                "https://en.wikipedia.org/wiki/Hindustan_Landmaster"));
        carList.add(new Car("Mitsubishi Lancer",
                "The Mitsubishi Lancer was one of the most stylish and performance-oriented sedans to hit Indian roads in the late 1990s. Known for its sleek design, refined interiors, and excellent handling, the Lancer quickly became a favorite among driving enthusiasts. Its build quality and reliability made it a symbol of sophistication and power. Even today, it’s remembered fondly as one of the most iconic sedans of its era.",
                R.drawable.lancer,
                "https://en.wikipedia.org/wiki/Mitsubishi_Lancer"));


        carAdapter = new CarAdapter(this, carList);
        carRecyclerView.setAdapter(carAdapter);

        Button openMapButton = findViewById(R.id.openMapButton);
        openMapButton.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, MapActivity.class));
        });

        Button quizButton = findViewById(R.id.quizButton);
        quizButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, QuizActivity.class);
            startActivity(intent);
        });




        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                carAdapter.getFilter().filter(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                carAdapter.getFilter().filter(newText);
                return false;
            }
        });
    }

}
