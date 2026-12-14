package com.example.myrooms;
public class RoomItem {
    private int roomId;
    private String roomName;
    private int rent;
    public RoomItem(int roomId, String roomName, int rent) {
        this.roomId = roomId;
        this.roomName = roomName;
        this.rent = rent;
    }
    public int getRoomId(){
        return roomId;
    }
    public String getRoomName(){
        return roomName;
    }
    public int getRent() {
        return rent;
    }
}
