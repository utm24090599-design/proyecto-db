package org.example.modelos;

public class Categoria {
    private int categoriaId;
    private String categoriaNombre;

    public Categoria() {
    }

    public Categoria(int categoriaId, String categoriaNombre) {
        this.categoriaId = categoriaId;
        this.categoriaNombre = categoriaNombre;
    }

    public int getCategoriaId() { return categoriaId; }
    public void setCategoriaId(int categoriaId) { this.categoriaId = categoriaId; }

    public String getCategoriaNombre() { return categoriaNombre; }
    public void setCategoriaNombre(String categoriaNombre) { this.categoriaNombre = categoriaNombre; }

    @Override
    public String toString() {
        return "Categoria{id=" + categoriaId + ", nombre='" + categoriaNombre + "'}";
    }
}
