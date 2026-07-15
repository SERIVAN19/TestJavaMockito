package org.mock;

import org.mock.persistence.Player;

import java.util.List;

public class DataProvider {

    // Simulando una lista de players de la base de datos
    public static List<Player> providePlayersMock() {
        System.out.println(" --> Obteniendo datos de prueba desde DataProvider");
        return List.of(
            new Player(1L, "James", "Colombia", "Medio"),
            new Player(2L, "Diaz", "Bayern", "Delantero"),
            new Player(3L, "Messi", "Inter", "Defender")
        );
    }

    // Simulando un player de la base de datos
    public static Player providePlayerMock() {
        System.out.println(" --> Obteniendo un jugador de prueba desde DataProvider");
        return new Player(1L, "James", "Colombia", "Medio");
    }

    // Simulando un nuevo player de la base de datos
    public static Player newPlayerMock() {
        System.out.println(" --> Obteniendo un jugador de prueba desde DataProvider");
        return new Player(4L, "Ronaldo", "Portugal", "Delantero");
    }
}
