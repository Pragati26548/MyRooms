package com.example.myrooms;

public class RoomItem {
    private String roomName;
    private int rent;
    public RoomItem(String roomName, int rent) {
        this.roomName = roomName;
        this.rent = rent;
    }
    public String getRoomName(){
        return roomName;
    }
    public int getRent() {
        return rent;
    }
}
