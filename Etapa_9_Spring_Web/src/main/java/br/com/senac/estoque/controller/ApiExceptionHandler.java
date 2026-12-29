package br.com.senac.estoque.controller;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestControllerAdvice public class ApiExceptionHandler {
 @ExceptionHandler(NoSuchElementException.class) @ResponseStatus(HttpStatus.NOT_FOUND)
 public Map<String,String> naoEncontrado(NoSuchElementException e){return Map.of("erro",e.getMessage());}
 @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class) @ResponseStatus(HttpStatus.BAD_REQUEST)
 public Map<String,String> validacao(org.springframework.web.bind.MethodArgumentNotValidException e){return Map.of("erro","Dados inválidos. Verifique nome, preço e quantidade.");}
}
