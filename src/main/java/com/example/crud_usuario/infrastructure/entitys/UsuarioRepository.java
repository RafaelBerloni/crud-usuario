package com.example.crud_usuario.infrastructure.entitys;


import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

   Optional<Usuario> findByEmail(String email); /* Sempre corresponde ao que está escrito na tabela Usuário, então, se por exemplo, for utilizar o campo telefone caso houvesse, teria que estar "telefone" lá na tabela Usuario */

   @Transactional
   void deleteByEmail(String email);

}
