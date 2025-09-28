package app.dto;


import app.model.Hotel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor
@Getter
public class HotelDTO {
    private Integer id;
    private String name;
    private String address;
    private List<RoomDTO> rooms;

    // Konstruktør til at konvertere fra Entity til DTO
    public HotelDTO(Hotel hotel) {
        this.id = hotel.getId();
        this.name = hotel.getName();
        this.address = hotel.getAddress();
        if (hotel.getRooms() != null) {
            this.rooms = hotel.getRooms().stream().map(RoomDTO::new).collect(Collectors.toList());
        }
    }

    // Simpel konstruktør uden værelser
    public HotelDTO(Integer id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }
}