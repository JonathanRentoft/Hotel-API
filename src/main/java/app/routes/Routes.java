package app.routes;

import app.controller.HotelController;
import io.javalin.Javalin;

import static io.javalin.apibuilder.ApiBuilder.*;

public class Routes {
    public static void registerRoutes(Javalin app) {
        HotelController hotelController = new HotelController();

        app.get("/hotel", hotelController::getAllHotels);
        app.post("/hotel", hotelController::createHotel);
        app.get("/hotel/{id}", hotelController::getHotelById);
        app.put("/hotel/{id}", hotelController::updateHotel);
        app.delete("/hotel/{id}", hotelController::deleteHotel);
        app.get("/hotel/{id}/rooms", hotelController::getRoomsForHotel);
    }
}