package com.javanauta.bff_agendador_tarefas.controller;



import com.javanauta.bff_agendador_tarefas.business.UsuarioService;
import com.javanauta.bff_agendador_tarefas.business.dto.in.EnderecoDTORequest;
import com.javanauta.bff_agendador_tarefas.business.dto.in.LoginDTORequest;
import com.javanauta.bff_agendador_tarefas.business.dto.in.TelefoneDTORequest;
import com.javanauta.bff_agendador_tarefas.business.dto.in.UsuarioDTORequest;
import com.javanauta.bff_agendador_tarefas.business.dto.out.EnderecoDTOResponse;
import com.javanauta.bff_agendador_tarefas.business.dto.out.TelefoneDTOResponse;
import com.javanauta.bff_agendador_tarefas.business.dto.out.UsuarioDTOResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
@Tag(name = "usuario", description = "cadastra e login de usuario")
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    @Operation(summary = "cadastro de ususario", description = "cria um novo usuario")
    @ApiResponse(responseCode = "200", description = "usuario cadastrado com sucesso")
    @ApiResponse(responseCode = "400", description = "usuario ja cadastrado")
    @ApiResponse(responseCode = "500", description = "erro de servidor")
    public ResponseEntity<UsuarioDTOResponse> salvaUsuario(@RequestBody UsuarioDTORequest usuarioDTO){
        return ResponseEntity.ok(usuarioService.salvaUsuario(usuarioDTO));
    }

    @PostMapping("/login")
    @Operation(summary = "login de usuario", description = "login do usuario")
    @ApiResponse(responseCode = "200", description = "usuario logado com sucesso")
    @ApiResponse(responseCode = "401", description = "credenciais invalidas")
    @ApiResponse(responseCode = "500", description = "erro de servidor")
    public String login(@RequestBody LoginDTORequest loginDTORequest){
        return usuarioService.login(loginDTORequest);
    }

    //REASSISTIR A PRIMEIRA AULA DE LOGIN

    @GetMapping
    @Operation(summary = "buscar dados de usuarios por email", description = "busca dados de usuario")
    @ApiResponse(responseCode = "200", description = "usuario encontrado")
    @ApiResponse(responseCode = "404", description = "usuario nao cadastrado")
    @ApiResponse(responseCode = "500", description = "erro de servidor")
    public ResponseEntity<UsuarioDTOResponse> buscarUsuarioPorEmail(@RequestParam("email") String email,
                                                                    @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email, token));
    }

    @DeleteMapping("/{email}")
    @Operation(summary = "deleta usuario por id", description = "deleta usuario")
    @ApiResponse(responseCode = "200", description = "usuario deletado com sucesso")
    @ApiResponse(responseCode = "404", description = "usuario nao encontrado")
    @ApiResponse(responseCode = "500", description = "erro de servidor")
    public ResponseEntity<Void> deletaUsuarioPorEmail(@PathVariable String email,
                                                      @RequestHeader("Authorization") String token){
        usuarioService.deletaUsuarioPorEmail(email, token);
        return ResponseEntity.ok().build();
    }
    @PutMapping
    @Operation(summary = "autaliza dados do usuario", description = "atualizar dados de usuario")
    @ApiResponse(responseCode = "200", description = "usuario atualizado com sucesso")
    @ApiResponse(responseCode = "404", description = "usuario nao cadastrado")
    @ApiResponse(responseCode = "500", description = "erro de servidor")
    public ResponseEntity<UsuarioDTOResponse> atualizaDadosUsuario(@RequestBody UsuarioDTORequest usuarioDTO,
                                                                   @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(usuarioService.atualizaDadosUsuario(token, usuarioDTO));
    }

    @PutMapping("/endereco")
    @Operation(summary = "atualiza endereco de usuario", description = "atualiza endereco de usuario")
    @ApiResponse(responseCode = "200", description = "endereco atualizado com sucesso")
    @ApiResponse(responseCode = "404", description = "usuario ja cadastrado")
    @ApiResponse(responseCode = "500", description = "erro de servidor")
    public ResponseEntity<EnderecoDTOResponse> atualizaEndereco(@RequestBody EnderecoDTORequest enderecoDTO,
                                                                @RequestParam("id") Long id,
                                                                @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(usuarioService.atualizaEndereco(id, enderecoDTO, token));
    }
    @PutMapping("/telefone")
    @Operation(summary = "atualiza telefone de usuario", description = "atualiza telefone de usuario")
    @ApiResponse(responseCode = "200", description = "atualiza atualizado com sucesso")
    @ApiResponse(responseCode = "404", description = "usuario ja cadastrado")
    @ApiResponse(responseCode = "500", description = "erro de servidor")
    public ResponseEntity<TelefoneDTOResponse> atualizaTelefone(@RequestBody TelefoneDTORequest telefoneDTO,
                                                                @RequestParam("id") Long id,
                                                                @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(usuarioService.atualizaTelefone(id, telefoneDTO, token));
    }

    @PostMapping("/endereco")
    @Operation(summary = "salva endereco de usuario", description = "salva endereco de usuario")
    @ApiResponse(responseCode = "200", description = "endereco salvo com sucesso")
    @ApiResponse(responseCode = "404", description = "usuario nao encontrado")
    @ApiResponse(responseCode = "500", description = "erro de servidor")
    public ResponseEntity<EnderecoDTOResponse> cadastraEndereco(@RequestBody EnderecoDTORequest enderecoDTO,
                                                                @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(usuarioService.addEndereco(token, enderecoDTO));
    }
    @PostMapping("/telefone")
    @Operation(summary = "atualiza tefe de usuario", description = "atualiza endereco de usuario")
    @ApiResponse(responseCode = "200", description = "endereco atualizado com sucesso")
    @ApiResponse(responseCode = "404", description = "usuario ja cadastrado")
    @ApiResponse(responseCode = "500", description = "erro de servidor")
    public ResponseEntity<TelefoneDTOResponse> cadastraTelefone(@RequestBody TelefoneDTORequest telefoneDTO,
                                                                @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(usuarioService.addTelefone(token, telefoneDTO));
    }
}