package org.example.database;

/**
 * Roles del sistema. Se obtienen de la columna tipousuarios_descripcion
 * de la tabla tipousuarios (valores esperados: "administrador", "editor",
 * "lector"), asociada a usuarios mediante usuarios.tipousuarios_id.
 */
public enum Rol {
    ADMINISTRADOR,
    EDITOR,
    LECTOR;

    public static Rol desdeTexto(String texto) {
        if (texto == null) {
            throw new IllegalArgumentException("El rol no puede ser nulo");
        }
        switch (texto.trim().toLowerCase()) {
            case "administrador":
                return ADMINISTRADOR;
            case "editor":
                return EDITOR;
            case "lector":
                return LECTOR;
                case "admin":
                return ADMINISTRADOR;
            default:
                throw new IllegalArgumentException("Rol no reconocido: " + texto);
        }
    }
}
