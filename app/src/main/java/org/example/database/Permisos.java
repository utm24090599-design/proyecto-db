package org.example.database;

import java.util.EnumSet;
import java.util.Set;

/**
 * Matriz de permisos del sistema:
 *
 *  - ADMINISTRADOR: CRUD completo sobre usuarios, categorias, ventas,
 *    productos, clientes y detalle de venta.
 *  - EDITOR: CRUD completo solo sobre productos y categorias; solo VER
 *    en el resto de las entidades.
 *  - LECTOR: solo puede VER (select) en cualquier entidad.
 *
 * Cada DAO llama a Permisos.verificar(...) antes de ejecutar la
 * operacion; si el rol no tiene permiso se lanza una SecurityException.
 */
public class Permisos {

    // Entidades donde el EDITOR tiene CRUD completo.
    private static final Set<Entidad> ENTIDADES_EDITOR = EnumSet.of(
            Entidad.PRODUCTOS,
            Entidad.CATEGORIAS
    );

    public static boolean tienePermiso(Rol rol, Entidad entidad, Accion accion) {
        if (rol == null || entidad == null || accion == null) {
            return false;
        }

        switch (rol) {
            case ADMINISTRADOR:
                return true;

            case EDITOR:
                if (ENTIDADES_EDITOR.contains(entidad)) {
                    return true;
                }
                return accion == Accion.VER;

            case LECTOR:
                return accion == Accion.VER;

            default:
                return false;
        }
    }

    public static void verificar(Rol rol, Entidad entidad, Accion accion) {
        if (!tienePermiso(rol, entidad, accion)) {
            throw new SecurityException(
                    "El rol " + rol + " no tiene permiso para " + accion
                    + " en " + entidad);
        }
    }
}
