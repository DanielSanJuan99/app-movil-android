package com.example.recetario.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J2\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\tH\u0086@\u00a2\u0006\u0002\u0010\u0014J \u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001dH\u0086@\u00a2\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010#J2\u0010$\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\tH\u0086@\u00a2\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006%"}, d2 = {"Lcom/example/recetario/data/RecetarioRepository;", "", "recetaDao", "Lcom/example/recetario/data/RecetaDao;", "personaDao", "Lcom/example/recetario/data/PersonaDao;", "(Lcom/example/recetario/data/RecetaDao;Lcom/example/recetario/data/PersonaDao;)V", "todasLasRecetas", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/recetario/model/Receta;", "getTodasLasRecetas", "()Lkotlinx/coroutines/flow/Flow;", "actualizarRecetaCompleta", "", "receta", "ingredientes", "Lcom/example/recetario/model/Ingrediente;", "instrucciones", "Lcom/example/recetario/model/Instruccion;", "(Lcom/example/recetario/model/Receta;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "autenticarPersona", "Lcom/example/recetario/model/Persona;", "correo", "", "password", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eliminarRecetaPorId", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecetaConDetalles", "Lcom/example/recetario/model/RecetaConDetalles;", "insertarPersona", "persona", "(Lcom/example/recetario/model/Persona;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertarRecetaCompleta", "app_release"})
public final class RecetarioRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.recetario.data.RecetaDao recetaDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.recetario.data.PersonaDao personaDao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.example.recetario.model.Receta>> todasLasRecetas = null;
    
    public RecetarioRepository(@org.jetbrains.annotations.NotNull()
    com.example.recetario.data.RecetaDao recetaDao, @org.jetbrains.annotations.NotNull()
    com.example.recetario.data.PersonaDao personaDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.recetario.model.Receta>> getTodasLasRecetas() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.example.recetario.model.RecetaConDetalles> getRecetaConDetalles(int id) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertarRecetaCompleta(@org.jetbrains.annotations.NotNull()
    com.example.recetario.model.Receta receta, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.recetario.model.Ingrediente> ingredientes, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.recetario.model.Instruccion> instrucciones, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object actualizarRecetaCompleta(@org.jetbrains.annotations.NotNull()
    com.example.recetario.model.Receta receta, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.recetario.model.Ingrediente> ingredientes, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.recetario.model.Instruccion> instrucciones, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object eliminarRecetaPorId(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object autenticarPersona(@org.jetbrains.annotations.NotNull()
    java.lang.String correo, @org.jetbrains.annotations.NotNull()
    java.lang.String password, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.recetario.model.Persona> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertarPersona(@org.jetbrains.annotations.NotNull()
    com.example.recetario.model.Persona persona, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}