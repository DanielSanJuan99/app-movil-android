package com.example.recetario.data;

import androidx.annotation.NonNull;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile RecetaDao _recetaDao;

  private volatile PersonaDao _personaDao;

  @Override
  @NonNull
  protected RoomOpenDelegate createOpenDelegate() {
    final RoomOpenDelegate _openDelegate = new RoomOpenDelegate(3, "154e951cdacf73f07392d3fca0a2fb2b", "c2245e40e50b64fa4d271472fe95d2f7") {
      @Override
      public void createAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `recetas_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nombre` TEXT NOT NULL, `descripcion` TEXT NOT NULL, `tiempoPreparacion` INTEGER NOT NULL, `tiempoCoccion` INTEGER NOT NULL, `porciones` INTEGER NOT NULL)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `ingredientes_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `recetaId` INTEGER NOT NULL, `descripcion` TEXT NOT NULL, `cantidad` TEXT, FOREIGN KEY(`recetaId`) REFERENCES `recetas_table`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `instrucciones_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `recetaId` INTEGER NOT NULL, `paso` INTEGER NOT NULL, `descripcion` TEXT NOT NULL, FOREIGN KEY(`recetaId`) REFERENCES `recetas_table`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `personas_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nombre` TEXT NOT NULL, `correo` TEXT NOT NULL, `password` TEXT NOT NULL, `pais` TEXT NOT NULL, `recibeNoticias` INTEGER NOT NULL, `recibeOfertas` INTEGER NOT NULL)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '154e951cdacf73f07392d3fca0a2fb2b')");
      }

      @Override
      public void dropAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `recetas_table`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `ingredientes_table`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `instrucciones_table`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `personas_table`");
      }

      @Override
      public void onCreate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      public void onOpen(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(connection);
      }

      @Override
      public void onPreMigrate(@NonNull final SQLiteConnection connection) {
        DBUtil.dropFtsSyncTriggers(connection);
      }

      @Override
      public void onPostMigrate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      @NonNull
      public RoomOpenDelegate.ValidationResult onValidateSchema(
          @NonNull final SQLiteConnection connection) {
        final Map<String, TableInfo.Column> _columnsRecetasTable = new HashMap<String, TableInfo.Column>(6);
        _columnsRecetasTable.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRecetasTable.put("nombre", new TableInfo.Column("nombre", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRecetasTable.put("descripcion", new TableInfo.Column("descripcion", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRecetasTable.put("tiempoPreparacion", new TableInfo.Column("tiempoPreparacion", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRecetasTable.put("tiempoCoccion", new TableInfo.Column("tiempoCoccion", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsRecetasTable.put("porciones", new TableInfo.Column("porciones", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysRecetasTable = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesRecetasTable = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoRecetasTable = new TableInfo("recetas_table", _columnsRecetasTable, _foreignKeysRecetasTable, _indicesRecetasTable);
        final TableInfo _existingRecetasTable = TableInfo.read(connection, "recetas_table");
        if (!_infoRecetasTable.equals(_existingRecetasTable)) {
          return new RoomOpenDelegate.ValidationResult(false, "recetas_table(com.example.recetario.model.Receta).\n"
                  + " Expected:\n" + _infoRecetasTable + "\n"
                  + " Found:\n" + _existingRecetasTable);
        }
        final Map<String, TableInfo.Column> _columnsIngredientesTable = new HashMap<String, TableInfo.Column>(4);
        _columnsIngredientesTable.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsIngredientesTable.put("recetaId", new TableInfo.Column("recetaId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsIngredientesTable.put("descripcion", new TableInfo.Column("descripcion", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsIngredientesTable.put("cantidad", new TableInfo.Column("cantidad", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysIngredientesTable = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysIngredientesTable.add(new TableInfo.ForeignKey("recetas_table", "CASCADE", "NO ACTION", Arrays.asList("recetaId"), Arrays.asList("id")));
        final Set<TableInfo.Index> _indicesIngredientesTable = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoIngredientesTable = new TableInfo("ingredientes_table", _columnsIngredientesTable, _foreignKeysIngredientesTable, _indicesIngredientesTable);
        final TableInfo _existingIngredientesTable = TableInfo.read(connection, "ingredientes_table");
        if (!_infoIngredientesTable.equals(_existingIngredientesTable)) {
          return new RoomOpenDelegate.ValidationResult(false, "ingredientes_table(com.example.recetario.model.Ingrediente).\n"
                  + " Expected:\n" + _infoIngredientesTable + "\n"
                  + " Found:\n" + _existingIngredientesTable);
        }
        final Map<String, TableInfo.Column> _columnsInstruccionesTable = new HashMap<String, TableInfo.Column>(4);
        _columnsInstruccionesTable.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsInstruccionesTable.put("recetaId", new TableInfo.Column("recetaId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsInstruccionesTable.put("paso", new TableInfo.Column("paso", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsInstruccionesTable.put("descripcion", new TableInfo.Column("descripcion", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysInstruccionesTable = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysInstruccionesTable.add(new TableInfo.ForeignKey("recetas_table", "CASCADE", "NO ACTION", Arrays.asList("recetaId"), Arrays.asList("id")));
        final Set<TableInfo.Index> _indicesInstruccionesTable = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoInstruccionesTable = new TableInfo("instrucciones_table", _columnsInstruccionesTable, _foreignKeysInstruccionesTable, _indicesInstruccionesTable);
        final TableInfo _existingInstruccionesTable = TableInfo.read(connection, "instrucciones_table");
        if (!_infoInstruccionesTable.equals(_existingInstruccionesTable)) {
          return new RoomOpenDelegate.ValidationResult(false, "instrucciones_table(com.example.recetario.model.Instruccion).\n"
                  + " Expected:\n" + _infoInstruccionesTable + "\n"
                  + " Found:\n" + _existingInstruccionesTable);
        }
        final Map<String, TableInfo.Column> _columnsPersonasTable = new HashMap<String, TableInfo.Column>(7);
        _columnsPersonasTable.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPersonasTable.put("nombre", new TableInfo.Column("nombre", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPersonasTable.put("correo", new TableInfo.Column("correo", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPersonasTable.put("password", new TableInfo.Column("password", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPersonasTable.put("pais", new TableInfo.Column("pais", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPersonasTable.put("recibeNoticias", new TableInfo.Column("recibeNoticias", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPersonasTable.put("recibeOfertas", new TableInfo.Column("recibeOfertas", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysPersonasTable = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesPersonasTable = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPersonasTable = new TableInfo("personas_table", _columnsPersonasTable, _foreignKeysPersonasTable, _indicesPersonasTable);
        final TableInfo _existingPersonasTable = TableInfo.read(connection, "personas_table");
        if (!_infoPersonasTable.equals(_existingPersonasTable)) {
          return new RoomOpenDelegate.ValidationResult(false, "personas_table(com.example.recetario.model.Persona).\n"
                  + " Expected:\n" + _infoPersonasTable + "\n"
                  + " Found:\n" + _existingPersonasTable);
        }
        return new RoomOpenDelegate.ValidationResult(true, null);
      }
    };
    return _openDelegate;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final Map<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final Map<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "recetas_table", "ingredientes_table", "instrucciones_table", "personas_table");
  }

  @Override
  public void clearAllTables() {
    super.performClear(true, "recetas_table", "ingredientes_table", "instrucciones_table", "personas_table");
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final Map<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(RecetaDao.class, RecetaDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PersonaDao.class, PersonaDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final Set<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public RecetaDao recetaDao() {
    if (_recetaDao != null) {
      return _recetaDao;
    } else {
      synchronized(this) {
        if(_recetaDao == null) {
          _recetaDao = new RecetaDao_Impl(this);
        }
        return _recetaDao;
      }
    }
  }

  @Override
  public PersonaDao personaDao() {
    if (_personaDao != null) {
      return _personaDao;
    } else {
      synchronized(this) {
        if(_personaDao == null) {
          _personaDao = new PersonaDao_Impl(this);
        }
        return _personaDao;
      }
    }
  }
}
