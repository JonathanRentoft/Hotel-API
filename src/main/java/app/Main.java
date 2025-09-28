package app;

import app.routes.Routes;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.javalin.Javalin;
import io.javalin.validation.ValidationException;

import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Javalin app = Javalin.create(config -> {
            config.http.defaultContentType = "application/json";
        }).start(7007);

        // Registrer ruter
        Routes.registerRoutes(app);

        // Tilføj exception handlers
        addExceptionHandlers(app);
    }

    private static void addExceptionHandlers(Javalin app) {
        ObjectMapper objectMapper = new ObjectMapper();

        // Handler for forkert JSON-format (kastes ofte som IllegalStateException af Jackson)
        app.exception(IllegalStateException.class, (e, ctx) -> {
            ctx.status(400)
                    .json(Map.of("error", "Bad Request - Invalid JSON or data format", "details", e.getMessage()));
        });

        // Handler for valideringsfejl
        app.exception(ValidationException.class, (e, ctx) -> {
            ctx.status(400)
                    .json(Map.of("error", "Validation Error", "details", e.getErrors()));
        });

        // Generel handler for alle andre fejl
        app.exception(Exception.class, (e, ctx) -> {
            System.err.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
            ctx.status(500)
                    .json(Map.of("error", "Internal Server Error", "details", "An unexpected error occurred."));
        });
    }
}