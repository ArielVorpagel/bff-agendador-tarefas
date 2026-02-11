package com.javanauta.bff_agendador_tarefas.controller;



import com.javanauta.bff_agendador_tarefas.business.TarefasService;
import com.javanauta.bff_agendador_tarefas.business.dto.in.TarefasDTORequest;
import com.javanauta.bff_agendador_tarefas.business.dto.out.TarefasDTOResponse;
import com.javanauta.bff_agendador_tarefas.business.enums.StatusNotificacaoEnum;
import com.javanauta.bff_agendador_tarefas.infrastructure.security.SecurityConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/tarefas")
@RequiredArgsConstructor
@Tag(name = "Tarefas", description = "Cadastro de tarefas")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class TarefasController {

    private final TarefasService tarefasService;

    @PostMapping
    @Operation(summary = "cadastro de tarefa", description = "cria uma nova tarefa de usuario")
    @ApiResponse(responseCode = "200", description = "Tarefa cadastrado com sucesso")
    @ApiResponse(responseCode = "500", description = "erro de servidor")
    public ResponseEntity<TarefasDTOResponse> gravaTarefa(@RequestBody TarefasDTORequest tarefasDTO,
                                                          @RequestHeader(name = "Authorization", required = false) String token){
        return ResponseEntity.ok(tarefasService.gravarTarefa(token, tarefasDTO));
    }

    @GetMapping("/eventos")
    @Operation(summary = "busca lista de tarefas por periodo", description = "busca tarefas cadastradas por periodos")
    @ApiResponse(responseCode = "200", description = "tarefas encontradas com sucesso")
    @ApiResponse(responseCode = "500", description = "erro de servidor")
    public ResponseEntity<List<TarefasDTOResponse>> buscaTarefasAgendadasPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)LocalDateTime dataInicial,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal,
            @RequestHeader(name = "Authorization", required = false) String token
    ){
        return ResponseEntity.ok(tarefasService.buscaTarefasAgendadasPorPeriodo(dataInicial, dataFinal, token));
    }

    @GetMapping
    @Operation(summary = "busca lista de tarefas por por email do usuario", description = "busca tarefas cadastradas por email")
    @ApiResponse(responseCode = "200", description = "tarefas encontradas com sucesso")
    @ApiResponse(responseCode = "500", description = "erro de servidor")
    public ResponseEntity<List<TarefasDTOResponse>> buscaTarefasPorEmail(@RequestHeader(name = "Authorization", required = false) String token){
        return ResponseEntity.ok(tarefasService.buscaTarefasPorEmail(token));
    }
    @DeleteMapping
    @Operation(summary = "deleta tarefa por id", description = "deleta tarefas cadastradas por id")
    @ApiResponse(responseCode = "200", description = "tarefa deletada com sucesso")
    @ApiResponse(responseCode = "500", description = "erro de servidor")
    public ResponseEntity<Void> deletaTarefaPorId(@RequestParam("id") String id,
                                                  @RequestHeader(name = "Authorization", required = false) String token){
        tarefasService.deletaTarefaPorId(id, token);
        return ResponseEntity.ok().build();
    }
    @PatchMapping
    @Operation(summary = "altera stats de tarefas", description = "altera status das tarefas cadastradas")
    @ApiResponse(responseCode = "200", description = "status de tarefa alterada com sucesso")
    @ApiResponse(responseCode = "500", description = "erro de servidor")
    public ResponseEntity<TarefasDTOResponse> alteraStatusNotificacao(@RequestParam("status") StatusNotificacaoEnum status,
                                                                      @RequestParam("id") String id,
                                                                      @RequestHeader(name = "Authorization", required = false) String token){
        return ResponseEntity.ok(tarefasService.alteraStatus(status, id, token));
    }

    @PutMapping
    @Operation(summary = "altera dados de tarefas", description = "altera dados das tarefas cadastradas")
    @ApiResponse(responseCode = "200", description = "dados da tarefa alterada com sucesso")
    @ApiResponse(responseCode = "500", description = "erro de servidor")
    public ResponseEntity<TarefasDTOResponse> updateTarefa(@RequestBody TarefasDTORequest tarefasDTO,
                                                           @RequestParam("id") String id,
                                                           @RequestHeader(name = "Authorization", required = false) String token){
        return ResponseEntity.ok(tarefasService.updateTarefa(tarefasDTO, id, token));
    }

}
