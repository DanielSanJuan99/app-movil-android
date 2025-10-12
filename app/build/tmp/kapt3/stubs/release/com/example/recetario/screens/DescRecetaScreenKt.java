package com.example.recetario.screens;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007\u001a$\u0010\u000f\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0007\u001a\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007\u001a\u0010\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007\u001a\u0018\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007\u001a\b\u0010\u001b\u001a\u00020\nH\u0007\u001a6\u0010\u001c\u001a\u00020\n2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\"H\u0007\u001a\u0010\u0010&\u001a\u00020\n2\u0006\u0010\'\u001a\u00020\u0017H\u0007\"\u0013\u0010\u0000\u001a\u00020\u0001\u00a2\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0013\u0010\u0005\u001a\u00020\u0001\u00a2\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u0013\u0010\u0007\u001a\u00020\u0001\u00a2\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\b\u0010\u0003\u00a8\u0006("}, d2 = {"lightCream", "Landroidx/compose/ui/graphics/Color;", "getLightCream", "()J", "J", "numberColor", "getNumberColor", "textPrimary", "getTextPrimary", "DescRecetaScreen", "", "navController", "Landroidx/navigation/NavHostController;", "recetaId", "", "DescRecetaTopBar", "onBack", "Lkotlin/Function0;", "onEdit", "InfoItem", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "text", "", "IngredientItem", "InstructionItem", "number", "PreviewDescRecetaScreen", "RecipeContent", "modifier", "Landroidx/compose/ui/Modifier;", "receta", "Lcom/example/recetario/model/Receta;", "ingredientes", "", "Lcom/example/recetario/model/Ingrediente;", "instrucciones", "Lcom/example/recetario/model/Instruccion;", "SectionTitle", "title", "app_release"})
public final class DescRecetaScreenKt {
    private static final long lightCream = 0L;
    private static final long numberColor = 0L;
    private static final long textPrimary = 0L;
    
    public static final long getLightCream() {
        return 0L;
    }
    
    public static final long getNumberColor() {
        return 0L;
    }
    
    public static final long getTextPrimary() {
        return 0L;
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void DescRecetaScreen(@org.jetbrains.annotations.NotNull()
    androidx.navigation.NavHostController navController, int recetaId) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void RecipeContent(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier, @org.jetbrains.annotations.NotNull()
    com.example.recetario.model.Receta receta, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.recetario.model.Ingrediente> ingredientes, @org.jetbrains.annotations.NotNull()
    java.util.List<com.example.recetario.model.Instruccion> instrucciones) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void DescRecetaTopBar(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBack, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onEdit) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void SectionTitle(@org.jetbrains.annotations.NotNull()
    java.lang.String title) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void InfoItem(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.graphics.vector.ImageVector icon, @org.jetbrains.annotations.NotNull()
    java.lang.String text) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void IngredientItem(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void InstructionItem(int number, @org.jetbrains.annotations.NotNull()
    java.lang.String text) {
    }
    
    @androidx.compose.ui.tooling.preview.Preview(showBackground = true)
    @androidx.compose.runtime.Composable()
    public static final void PreviewDescRecetaScreen() {
    }
}