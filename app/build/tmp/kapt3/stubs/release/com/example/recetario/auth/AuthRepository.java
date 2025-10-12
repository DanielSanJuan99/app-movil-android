package com.example.recetario.auth;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&\u00a8\u0006\u0007"}, d2 = {"Lcom/example/recetario/auth/AuthRepository;", "", "autenticar", "Lcom/example/recetario/auth/LoginResult;", "correo", "", "password", "app_release"})
public abstract interface AuthRepository {
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.recetario.auth.LoginResult autenticar(@org.jetbrains.annotations.NotNull()
    java.lang.String correo, @org.jetbrains.annotations.NotNull()
    java.lang.String password);
}