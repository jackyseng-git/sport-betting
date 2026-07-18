package com.betting.service;


import com.betting.repository.PlayerRepository;

import org.junit.jupiter.api.Test;

import org.mockito.Mockito;


import static org.junit.jupiter.api.Assertions.*;


class PlayerServiceTest {


    @Test
    void shouldCreateService(){


        PlayerRepository repository =
                Mockito.mock(PlayerRepository.class);


        PlayerService service =
                new PlayerService(repository);



        assertNotNull(service);

    }

}