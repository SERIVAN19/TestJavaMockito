package org.mock;

import org.mock.repository.PlayerRepositoryImpl;
import org.mock.service.PlayerServiceImpl;

public class Main {
    public static void main(String[] args) {

        PlayerRepositoryImpl playerRepository = new PlayerRepositoryImpl();
        PlayerServiceImpl playerService = new PlayerServiceImpl(playerRepository);

        //TESTEO DE METODOS
//        System.out.println("-> Metodo findAll");
//        playerService.findAll().forEach(System.out::println);
//
//        System.out.println("-> Metodo findById");
//        System.out.println(playerService.findById(1L));
//
//        System.out.println("-> Metodo save");
//        playerService.save(new org.mock.persistence.Player(4L, "Ronaldo", "Manchester", "Delantero"));
//        playerService.findAll().forEach(System.out::println);
//
//        System.out.println("-> Metodo update");
//        playerService.update(new org.mock.persistence.Player(4L, "Ronaldo", "Manchester United", "Delantero"));
//        playerService.findAll().forEach(System.out::println);
//
//        System.out.println("-> Metodo deleteById");
//        playerService.deleteById(4L);
//        playerService.findAll().forEach(System.out::println);

    }
}