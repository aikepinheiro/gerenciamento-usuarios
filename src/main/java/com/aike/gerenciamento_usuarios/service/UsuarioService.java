package com.aike.gerenciamento_usuarios.service;

import com.aike.gerenciamento_usuarios.model.Usuario;
import com.aike.gerenciamento_usuarios.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    // Injeta o repositório via construtor
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario create(Usuario usuario) {
        // Valida duplicidade antes de persistir
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new IllegalArgumentException("Já existe esse email cadastrado");
        }
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> list() {
        // Retorna todos os registros da tabela
        return usuarioRepository.findAll();
    }

    public Usuario searchId(Long id) {
        // Busca por ID ou falha se não existir
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario não encontrado!"));
    }

    public Usuario update(Long id, Usuario dadosAtualizados) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario não encontrado!"));

        // Atualiza só campos enviados e não vazios; id e dataCriacao ficam protegidos
        if (dadosAtualizados.getNome() != null && !dadosAtualizados.getNome().isBlank()) {
            usuario.setNome(dadosAtualizados.getNome());
        }
        if (dadosAtualizados.getEmail() != null && !dadosAtualizados.getEmail().isBlank()) {
            String novoEmail = dadosAtualizados.getEmail().trim().toLowerCase();
            String emailAtual = usuario.getEmail() == null ? "" : usuario.getEmail().trim().toLowerCase();

            if (!novoEmail.equals(emailAtual)) {
                if (usuarioRepository.existsByEmail(novoEmail)) {
                    throw new IllegalArgumentException("Email já cadastrado");
                }
                usuario.setEmail(novoEmail);
            }
        }

        return usuarioRepository.save(usuario);
    }

    public void delete(Long id) {
        // Garante que o registro existe antes de remover
        if (!usuarioRepository.existsById(id)) {
            throw new IllegalArgumentException("O id nao existe");
        }
        usuarioRepository.deleteById(id);
    }
}