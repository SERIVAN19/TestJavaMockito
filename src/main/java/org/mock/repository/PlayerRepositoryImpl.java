package org.mock.repository;

import org.mock.persistence.Player;

import java.util.ArrayList;
import java.util.List;

public class PlayerRepositoryImpl implements IPlayerRepository {

    //Simulando la base de datos
//    private List<Player> playerList = new ArrayList<>(List.of(
//            new Player(1L, "James", "Colombia", "Medio"),
//            new Player(2L, "Diaz", "Bayern", "Delantero"),
//            new Player(3L, "Messi", "Inter", "Defender")
//    ));

    private List<Player> playerList = new ArrayList<>();

    @Override
    public List<Player> findAll() {
        System.out.println("-> Metodo findAll real!!");
        return playerList;
    }

    @Override
    public Player findById(Long id) {
        System.out.println("-> Metodo findById real!!");
        return playerList.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void save(Player player) {
        System.out.println("-> Metodo save real!!");
        playerList.add(player);
    }

    @Override
    public void update(Player player) {
        System.out.println("-> Metodo update real!!");
        playerList.remove(player);
        playerList.add(player);
    }

    @Override
    public void deleteById(Long id) {
        System.out.println("-> Metodo deleteById real!!");
        playerList.removeIf(p -> p.getId().equals(id));
    }
}
