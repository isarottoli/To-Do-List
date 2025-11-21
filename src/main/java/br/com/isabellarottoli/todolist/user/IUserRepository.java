package br.com.isabellarottoli.todolist.user;

//Representacao; tipo um contrato sobre o que tem que ter

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IUserRepository extends JpaRepository<UserModel, UUID> {
     UserModel findByUsername(String username);
}
