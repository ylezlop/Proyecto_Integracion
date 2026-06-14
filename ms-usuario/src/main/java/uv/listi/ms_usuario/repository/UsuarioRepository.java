package uv.listi.ms_usuario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uv.listi.ms_usuario.entity.Usuario;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
Optional<Usuario> findByCorreo(String correo);    
}
