package org.mock.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mock.DataProvider;
import org.mock.persistence.Player;
import org.mock.repository.PlayerRepositoryImpl;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;


import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class PlayerServiceImplTest {

    @Mock
    private PlayerRepositoryImpl playerRepository;
    @InjectMocks
    private PlayerServiceImpl playerService;

//    void init(){
//        this.playerRepository = Mockito.mock(PlayerRepositoryImpl.class);
//        this.playerService = new PlayerServiceImpl(playerRepository);
//        MockitoAnnotations.openMocks(this); //Inicializa los mocks y los inyecta en la clase de prueba
//    }

    @Test
    public void testFindAll(){
        //Given
        //PlayerRepositoryImpl playerRepository = new PlayerRepositoryImpl();
//        PlayerRepositoryImpl playerRepository = Mockito.mock(PlayerRepositoryImpl.class); //Mock -> simulacion
//        PlayerServiceImpl playerService = new PlayerServiceImpl(playerRepository);

        //When
        when(playerRepository.findAll()).thenReturn(DataProvider.providePlayersMock()); //Simulando el comportamiento del metodo findAll
        List<Player> result = playerService.findAll();
        //Then
        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertEquals("James", result.get(0).getName()); //Llamando datos desde la base de datos
        assertEquals("Colombia", result.get(0).getTeam());
        assertEquals("Medio", result.get(0).getPosition());

    }

    @Test
    public void testFindById(){

        //Given
        Long id = 1L;

        //When
        when(this.playerRepository.findById( anyLong() )).thenReturn(DataProvider.providePlayerMock()); //anyLong() --> Cualquier valor de tipo Long
        Player player = this.playerService.findById(id);

        //Then
        assertNotNull(player);
        assertEquals("James", player.getName());
        assertEquals("Colombia", player.getTeam());
        assertEquals("Medio", player.getPosition());
        verify(this.playerRepository).findById(anyLong()); //Verifica que el metodo findById fue llamado una vez con cualquier valor de tipo Long
    }

    @Test
    public void testSave(){
        //Given
        Player player = DataProvider.newPlayerMock();
        //When
        this.playerService.save(player);
        //Then
        ArgumentCaptor<Player> playerArgumentCaptor = ArgumentCaptor.forClass(Player.class);
        verify(this.playerRepository).save( playerArgumentCaptor.capture()); //Verifica que el metodo save fue llamado una vez con cualquier valor de tipo Player
        assertEquals(4L,playerArgumentCaptor.getValue().getId());
        assertEquals("Ronaldo",playerArgumentCaptor.getValue().getName());
        assertEquals("Portugal",playerArgumentCaptor.getValue().getTeam());
        assertEquals("Delantero",playerArgumentCaptor.getValue().getPosition());
    }

    @Test
    public void testDeleteByd(){
        //Given
        Long id = 1L;
        //When
        this.playerService.deleteById(id);
        //Then
        ArgumentCaptor<Long> longArgumentCaptor = ArgumentCaptor.forClass(Long.class);
        verify(this.playerRepository).deleteById(longArgumentCaptor.capture()); //Verifica que el metodo deleteById fue llamado una vez con cualquier valor de tipo Long
        assertEquals(1L,longArgumentCaptor.getValue());
    }
}
