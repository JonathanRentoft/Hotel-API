package app.dto;


import app.model.Room;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Getter
public class RoomDTO {
    private Integer id;
    private Integer hotelId;
    private int number;
    private double price;

    // Konstruktør til at konvertere fra Entity til DTO
    public RoomDTO(Room room) {
        this.id = room.getId();
        this.hotelId = room.getHotel() != null ? room.getHotel().getId() : null;
        this.number = room.getNumber();
        this.price = room.getPrice();
    }
}