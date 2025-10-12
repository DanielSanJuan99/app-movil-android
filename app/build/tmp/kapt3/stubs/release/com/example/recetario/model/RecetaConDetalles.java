package com.example.recetario.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\u0002\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001a"}, d2 = {"Lcom/example/recetario/model/RecetaConDetalles;", "", "receta", "Lcom/example/recetario/model/Receta;", "ingredientes", "", "Lcom/example/recetario/model/Ingrediente;", "instrucciones", "Lcom/example/recetario/model/Instruccion;", "(Lcom/example/recetario/model/Receta;Ljava/util/List;Ljava/util/List;)V", "getIngredientes", "()Ljava/util/List;", "getInstrucciones", "getReceta", "()Lcom/example/recetario/model/Receta;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"})
public final class RecetaConDetalles {
    @androidx.room.Embedded()
    @org.jetbrains.annotations.NotNull()
    private final com.example.recetario.model.Receta receta = null;
    @androidx.room.Relation(parentColumn = "id", entityColumn = "recetaId")
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.example.recetario.model.Ingrediente> ingredientes = null;
    @androidx.room.Relation(parentColumn = "id", entityColumn = "recetaId")
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.example.recetario.model.Instruccion> instrucciones = null;
    
    public RecetaConDetalles(@org.jetbrains.annotations.NotNull()
    com.example.recetario.model.Receta receta, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.recetario.model.Ingrediente> ingredientes, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.recetario.model.Instruccion> instrucciones) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.recetario.model.Receta getReceta() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.recetario.model.Ingrediente> getIngredientes() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.recetario.model.Instruccion> getInstrucciones() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.recetario.model.Receta component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.recetario.model.Ingrediente> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.example.recetario.model.Instruccion> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.example.recetario.model.RecetaConDetalles copy(@org.jetbrains.annotations.NotNull()
    com.example.recetario.model.Receta receta, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.recetario.model.Ingrediente> ingredientes, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.recetario.model.Instruccion> instrucciones) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}