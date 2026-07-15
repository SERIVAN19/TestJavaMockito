package org.mock.service;

import org.mock.persistence.Player;

import java.util.List;

public interface IPlayerService {

    List<Player> findAll();
    Player findById(Long id);
    void update(Player player);
    void save (Player player);
    void deleteById(Long id);
















}
