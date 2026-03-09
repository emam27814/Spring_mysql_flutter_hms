package com.example.SpringRestHospital.repository;

import com.example.SpringRestHospital.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByType(String type);

    List<Room> findByOccupied(boolean occupied);

    Room findByRoomNumber(String roomNumber);
}

