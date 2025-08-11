
package com.miempresa.gestionusuarios.exception;

/**
 * Excepción lanzada cuando no se encuentra un usuario por su id.
 */
public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(Long id) {
        super("User not found: " + id);
    }
}
