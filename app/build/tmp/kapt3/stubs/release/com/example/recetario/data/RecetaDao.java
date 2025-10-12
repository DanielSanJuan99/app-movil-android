package com.example.recetario.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nH\'J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010\u000f\u001a\u00020\u0005H\'J\u001c\u0010\u0010\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bH\u00a7@\u00a2\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000bH\u00a7@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\u001aJ2\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000bH\u0097@\u00a2\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\u001aJ2\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000bH\u0097@\u00a2\u0006\u0002\u0010\u001c\u00a8\u0006\u001f"}, d2 = {"Lcom/example/recetario/data/RecetaDao;", "", "deleteIngredientesPorIdReceta", "", "idReceta", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteInstruccionesPorIdReceta", "deleteRecetaPorId", "getAllRecetas", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/recetario/model/Receta;", "getRecetaConDetalles", "Lcom/example/recetario/model/RecetaConDetalles;", "id", "insertIngredientes", "ingredientes", "Lcom/example/recetario/model/Ingrediente;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertInstrucciones", "instrucciones", "Lcom/example/recetario/model/Instruccion;", "insertReceta", "", "receta", "(Lcom/example/recetario/model/Receta;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertRecetaCompleta", "(Lcom/example/recetario/model/Receta;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateReceta", "updateRecetaCompleta", "app_release"})
@androidx.room.Dao()
public abstract interface RecetaDao {
    
    @androidx.room.Transaction()
    @androidx.room.Query(value = "SELECT * FROM recetas_table WHERE id = :id")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.example.recetario.model.RecetaConDetalles> getRecetaConDetalles(int id);
    
    @androidx.room.Query(value = "SELECT * FROM recetas_table ORDER BY nombre ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.recetario.model.Receta>> getAllRecetas();
    
    @androidx.room.Insert(onConflict = 5)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertReceta(@org.jetbrains.annotations.NotNull()
    com.example.recetario.model.Receta receta, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Insert(onConflict = 5)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertIngredientes(@org.jetbrains.annotations.NotNull()
    java.util.List<com.example.recetario.model.Ingrediente> ingredientes, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 5)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertInstrucciones(@org.jetbrains.annotations.NotNull()
    java.util.List<com.example.recetario.model.Instruccion> instrucciones, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Transaction()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertRecetaCompleta(@org.jetbrains.annotations.NotNull()
    com.example.recetario.model.Receta receta, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.recetario.model.Ingrediente> ingredientes, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.recetario.model.Instruccion> instrucciones, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateReceta(@org.jetbrains.annotations.NotNull()
    com.example.recetario.model.Receta receta, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM ingredientes_table WHERE recetaId = :idReceta")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteIngredientesPorIdReceta(int idReceta, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM instrucciones_table WHERE recetaId = :idReceta")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteInstruccionesPorIdReceta(int idReceta, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM recetas_table WHERE id = :idReceta")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteRecetaPorId(int idReceta, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Transaction()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateRecetaCompleta(@org.jetbrains.annotations.NotNull()
    com.example.recetario.model.Receta receta, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.recetario.model.Ingrediente> ingredientes, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.recetario.model.Instruccion> instrucciones, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
        
        @androidx.room.Transaction()
        @org.jetbrains.annotations.Nullable()
        public static java.lang.Object insertRecetaCompleta(@org.jetbrains.annotations.NotNull()
        com.example.recetario.data.RecetaDao $this, @org.jetbrains.annotations.NotNull()
        com.example.recetario.model.Receta receta, @org.jetbrains.annotations.NotNull()
        java.util.List<com.example.recetario.model.Ingrediente> ingredientes, @org.jetbrains.annotations.NotNull()
        java.util.List<com.example.recetario.model.Instruccion> instrucciones, @org.jetbrains.annotations.NotNull()
        kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
            return null;
        }
        
        @androidx.room.Transaction()
        @org.jetbrains.annotations.Nullable()
        public static java.lang.Object updateRecetaCompleta(@org.jetbrains.annotations.NotNull()
        com.example.recetario.data.RecetaDao $this, @org.jetbrains.annotations.NotNull()
        com.example.recetario.model.Receta receta, @org.jetbrains.annotations.NotNull()
        java.util.List<com.example.recetario.model.Ingrediente> ingredientes, @org.jetbrains.annotations.NotNull()
        java.util.List<com.example.recetario.model.Instruccion> instrucciones, @org.jetbrains.annotations.NotNull()
        kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
            return null;
        }
    }
}