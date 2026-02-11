package com.javanauta.bff_agendador_tarefas.infrastructure.client;


import com.javanauta.bff_agendador_tarefas.business.dto.out.TarefasDTOResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "notificacao", url = "${notificacao.url}")
public interface EmailClient {

    //UTILIZADO O RESPONSE POR CONTA DO EMAIL NO CORPO DA REQUISICAO ### CONFIA, PROF MANDOU
    void enviarEmail(@RequestBody TarefasDTOResponse dto);

}
