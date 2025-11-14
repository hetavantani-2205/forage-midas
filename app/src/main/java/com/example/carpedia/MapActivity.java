package com.example.carpedia;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;

import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

import java.util.HashMap;
import java.util.Map;

public class MapActivity extends AppCompatActivity implements OnMapReadyCallback, GoogleMap.OnInfoWindowClickListener {

    private GoogleMap mMap;

    private final Map<Marker, String> markerToCar = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);

        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.mapFragment);
        if (mapFragment != null) mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;


        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);


        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowTitleEnabled(false);

        }

        mMap.getUiSettings().setZoomControlsEnabled(true);
        mMap.getUiSettings().setMapToolbarEnabled(true);

        // Add markers for car manufacturing/heritage cities.
        // Coordinates are sample — change to exact ones if needed.
        addCarMarker(new LatLng(18.5204, 73.8567), "Tata (Pune)", "Tata manufacturing hub near Pune. Models: Tata Sumo, Tata Safari");
        addCarMarker(new LatLng(13.0827, 80.2707), "Chennai (Hindustan / Ford / Renault plants)", "Historic auto industry area; many manufacturers operate here.");
        addCarMarker(new LatLng(22.5726, 88.3639), "Kolkata (Hindustan Motors)", "Home of Hindustan Ambassador production (historic).");
        addCarMarker(new LatLng(19.0760, 72.8777), "Mumbai (Premier, Padmini taxis)", "Premier Padmini — iconic Mumbai taxi.");
        addCarMarker(new LatLng(17.3850, 78.4867), "Hyderabad (Fiat/Other plants)", "Regional manufacturing and supplier clusters.");
        addCarMarker(new LatLng(11.0168, 76.9558), "Coimbatore (Auto components)", "Major components and auxiliary manufacturing region.");
        addCarMarker(new LatLng(23.0225, 72.5714), "Ahmedabad (Maruti Suppliers)", "Supplier base and nearby plants.");
        addCarMarker(new LatLng(12.9716, 77.5946), "Bengaluru (Design & R&D centers)", "Design houses and engineering centers for many OEMs.");

        // Move camera to India view
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(22.0, 79.0), 4.5f));

        // Listen to info window clicks
        mMap.setOnInfoWindowClickListener(this);
    }

    private void addCarMarker(LatLng pos, String title, String snippet) {
        MarkerOptions mo = new MarkerOptions()
                .position(pos)
                .title(title)
                .snippet(snippet)
                .icon(getBitmapDescriptorFromVector(R.drawable.ic_marker_car)); // fallback to default if missing

        Marker marker = mMap.addMarker(mo);
        if (marker != null) {
            markerToCar.put(marker, title + " - " + snippet);
        }
    }


    private BitmapDescriptor getBitmapDescriptorFromVector(int vectorResId) {
        try {
            // load the vector as drawable and draw to bitmap
            final android.graphics.drawable.Drawable vectorDrawable = getResources().getDrawable(vectorResId, getTheme());
            int width = (int) (vectorDrawable.getIntrinsicWidth() * 1.2f);
            int height = (int) (vectorDrawable.getIntrinsicHeight() * 1.2f);
            vectorDrawable.setBounds(0, 0, width, height);
            Bitmap bm = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bm);
            vectorDrawable.draw(canvas);
            return BitmapDescriptorFactory.fromBitmap(bm);
        } catch (Exception e) {
            return BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_ORANGE);
        }
    }


    @Override
    public void onInfoWindowClick(@NonNull Marker marker) {
        String info = markerToCar.get(marker);

        android.widget.Toast.makeText(this, info, android.widget.Toast.LENGTH_LONG).show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}


