package com.example.SpringRestHospital.services;

import com.example.SpringRestHospital.entity.Room;
import com.example.SpringRestHospital.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public Room createRoom(Room room) {
        return roomRepository.save(room);
    }

    public Room getRoomById(Long id) {
        return roomRepository.findById(id).orElse(null);
    }

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public Room updateRoom(Long id, Room room) {
        Optional<Room> existing = roomRepository.findById(id);
        if (existing.isPresent()) {
            room.setId(id);
            return roomRepository.save(room);
        }
        return null;
    }

    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);
    }

    // Custom queries
    public List<Room> findByType(String type) {
        return roomRepository.findByType(type);
    }

    public List<Room> findByOccupied(boolean occupied) {
        return roomRepository.findByOccupied(occupied);
    }

    public Room findByRoomNumber(String roomNumber) {
        return roomRepository.findByRoomNumber(roomNumber);
    }
}
