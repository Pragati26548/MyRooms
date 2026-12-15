package com.example.myrooms;

import android.os.Bundle;
import android.widget.Toast;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myrooms.databinding.ActivityRoomDetailBinding;

public class RoomDetailActivity extends AppCompatActivity {

    public static final String EXTRA_ROOM_ID = "ROOM_ID";
    public static final String EXTRA_ROOM_NAME = "ROOM_NAME";
    public static final String EXTRA_ROOM_RENT = "ROOM_RENT";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.w("LIFE","Detail onCreate");
        ActivityRoomDetailBinding binding =
                ActivityRoomDetailBinding.inflate(getLayoutInflater());

        setContentView(binding.getRoot());
        int left = binding.getRoot().getPaddingLeft();
        int top = binding.getRoot().getPaddingTop();
        int right = binding.getRoot().getPaddingRight();
        int bottom = binding.getRoot().getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(),(v,insets)->{
            Insets systemBars = insets.getInsets(
            WindowInsetsCompat.Type.systemBars()
        );
        v.setPadding(
                left + systemBars.left, top + systemBars.top, right + systemBars.right, bottom + systemBars.bottom
        );
        return insets;
        });

        int roomId = getIntent().getIntExtra(EXTRA_ROOM_ID, -1);

        if (roomId == -1) {
            Toast.makeText(this,getString(R.string.invalid_room), Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        String roomName = getIntent().getStringExtra(EXTRA_ROOM_NAME);
        int rent = getIntent().getIntExtra(EXTRA_ROOM_RENT, 0);

        binding.textRoomId.setText(getString(R.string.room_id, roomId));
        binding.textRoomName.setText(getString(R.string.room_name, roomName));
        binding.textRoomRent.setText(getString(R.string.room_rent, rent));
    }
    @Override
    protected void onStart() {
        super.onStart();
        Log.w("LIFE", "Detail onStart");
    }
    @Override
    protected void onResume() {
         super.onResume();
         Log.w("LIFE","Detail onResume");
    }
    @Override
    protected void onPause() {
        super.onPause();
        Log.w("LIFE", "Detail onPause");
    }
    @Override
    protected void onStop() {
        super.onStop();
        Log.w("LIFE", "Detail onStop");
    }
    @Override
    protected void onRestart() {
        super.onRestart();
        Log.w("LIFE", "Detail onRestart");
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.w("LIFE", "Detail onDestroy");
    }
}