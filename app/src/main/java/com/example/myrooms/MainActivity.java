package com.example.myrooms;
import android.os.Bundle;
import android.widget.Toast;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.List;

import com.example.myrooms.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private int pressCount = 0;
    private static final String KEY_PRESS_COUNT = "press_count";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            pressCount = savedInstanceState.getInt(KEY_PRESS_COUNT, 0);
        }
        WindowCompat.enableEdgeToEdge(getWindow());
        Log.w("LIFE", "Main onCreate");
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        List<RoomItem> roomList = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            roomList.add(new RoomItem(i, "Room " + i, 5000 + (i * 100)));
        }
        binding.recyclerRooms.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerRooms.setAdapter(new RoomAdapter(roomList));
        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        binding.btnAddRoom.setOnClickListener(view -> {
            pressCount++;
            Toast.makeText(this, getString(R.string.pressed_count,pressCount) , Toast.LENGTH_SHORT).show();
        });
    }
    @Override
    protected void onStart() {
        super.onStart();
        Log.w("LIFE", "Main onStart");
    }
    @Override
    protected void onResume() {
        super.onResume();
        Log.w("LIFE", "Main onResume");
    }
    @Override
    protected void onPause() {
        super.onPause();
        Log.w("LIFE", "Main onPause");
    }
    @Override
    protected void onStop() {
        super.onStop();
        Log.w("LIFE", "Main onStop");
    }
    @Override
    protected void onRestart() {
        super.onRestart();
        Log.w("LIFE", "Main onRestart");
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.w("LIFE", "Main onDestroy");
    }
    @Override
    protected void onSaveInstanceState(Bundle outState){
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_PRESS_COUNT, pressCount);
    }
}
