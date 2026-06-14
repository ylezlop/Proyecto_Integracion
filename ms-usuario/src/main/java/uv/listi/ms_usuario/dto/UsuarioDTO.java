package uv.listi.ms_usuario.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UsuarioDTO (
        @NotBlank String username,
        @Email String correo,
        @NotBlank String password,
        int idRol,
        int idTipoUsuario,
        int idProgramaEducativo
        ) {}
