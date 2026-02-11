package com.javanauta.bff_agendador_tarefas.business;



import com.javanauta.bff_agendador_tarefas.business.dto.out.TarefasDTOResponse;
import com.javanauta.bff_agendador_tarefas.infrastructure.client.EmailClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class EmailService {


    private final EmailClient client;

    public void enviaEmail(TarefasDTOResponse dto){
        client.enviarEmail(dto);
    }
}
