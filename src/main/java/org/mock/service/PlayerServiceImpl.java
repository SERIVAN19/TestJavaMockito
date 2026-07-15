package org.mock.service;

import org.mock.persistence.Player;
import org.mock.repository.PlayerRepositoryImpl;

import java.util.List;

public class PlayerServiceImpl implements IPlayerService {

    private PlayerRepositoryImpl playerRepository;

    public PlayerServiceImpl(PlayerRepositoryImpl playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Override
    public List<Player> findAll() {
        // Implementation for finding all players
        return playerRepository.findAll();
    }

    @Override
    public Player findById(Long id) {
        // Implementation for finding player by ID
        return playerRepository.findById(id);
    }

    @Override
    public void update(Player player) {
        // Implementation for updating a player
        playerRepository.update(player);
    }

    @Override
    public void save(Player player) {
        // Implementation for saving a player
        playerRepository.save(player);
    }

    @Override
    public void deleteById(Long id) {
        // Implementation for deleting a player by ID
        playerRepository.deleteById(id);
    }
}
