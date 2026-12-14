package com.example.myrooms;

import android.content.Intent;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import com.example.myrooms.databinding.ItemRoomBinding;
import java.util.List;

public class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.RoomViewHolder> {
    private final List<RoomItem> roomList;
    public RoomAdapter(List<RoomItem>roomList){
        this.roomList = roomList;
    }
    //This method creates a new row for the RecyclerView.
    @NonNull
    @Override
    public RoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        android.util.Log.w("ROOM_TEST","CREATE");
        ItemRoomBinding binding = ItemRoomBinding.inflate(LayoutInflater.from(parent.getContext()),parent,
                false
        );
        return new RoomViewHolder(binding);
    }
    // This method puts room data into the row.
    @Override
    public void onBindViewHolder(@NonNull RoomViewHolder holder, int position) {
        android.util.Log.w("ROOM_TEST","BIND"+ position);
        RoomItem room = roomList.get(position);
        holder.binding.textRoomName.setText(room.getRoomName());
        holder.binding.textRent.setText("₹" + room.getRent());
        holder.binding.getRoot().setOnClickListener(v ->{
            Intent intent = new Intent(v.getContext(),RoomDetailActivity.class);
            intent.putExtra(RoomDetailActivity.EXTRA_ROOM_ID, room.getRoomId());
            intent.putExtra(RoomDetailActivity.EXTRA_ROOM_NAME, room.getRoomName());
            intent.putExtra(RoomDetailActivity.EXTRA_ROOM_RENT, room.getRent());
            v.getContext().startActivity(intent);
        });
    }
    // This method returns the total number of rooms.
    @Override
    public int getItemCount() {
        return roomList.size();
    }

     static class RoomViewHolder extends RecyclerView.ViewHolder {
        final ItemRoomBinding binding;
        public RoomViewHolder(ItemRoomBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
