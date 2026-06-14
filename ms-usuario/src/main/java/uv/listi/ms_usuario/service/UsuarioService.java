package uv.listi.ms_usuario.service;

import org.springframework.stereotype.Service;
import uv.listi.ms_usuario.repository.UsuarioRepository;
import uv.listi.ms_usuario.entity.Usuario;
import uv.listi.ms_usuario.dto.UsuarioDTO;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public String registrarUsuario(UsuarioDTO request) {
        if (usuarioRepository.findByCorreo(request.correo()).isPresent()) {
            throw new IllegalArgumentException("El correo ya está registrado");
        }

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setUsername(request.username());
        nuevoUsuario.setCorreo(request.correo());
        nuevoUsuario.setPassword(request.password()); 
        nuevoUsuario.setIdRol(request.idRol());
        nuevoUsuario.setIdTipoUsuario(request.idTipoUsuario());
        nuevoUsuario.setIdProgramaEducativo(request.idProgramaEducativo());

        usuarioRepository.save(nuevoUsuario);

        return "Usuario registrado con éxito";
    }
}