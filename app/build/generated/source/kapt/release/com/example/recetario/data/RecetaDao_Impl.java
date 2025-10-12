package com.example.recetario.data;

import androidx.annotation.NonNull;
import androidx.collection.LongSparseArray;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.example.recetario.model.Ingrediente;
import com.example.recetario.model.Instruccion;
import com.example.recetario.model.Receta;
import com.example.recetario.model.RecetaConDetalles;
import java.lang.Class;
import java.lang.Long;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class RecetaDao_Impl implements RecetaDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<Receta> __insertAdapterOfReceta;

  private final EntityInsertAdapter<Ingrediente> __insertAdapterOfIngrediente;

  private final EntityInsertAdapter<Instruccion> __insertAdapterOfInstruccion;

  private final EntityDeleteOrUpdateAdapter<Receta> __updateAdapterOfReceta;

  public RecetaDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfReceta = new EntityInsertAdapter<Receta>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `recetas_table` (`id`,`nombre`,`descripcion`,`tiempoPreparacion`,`tiempoCoccion`,`porciones`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Receta entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getNombre() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getNombre());
        }
        if (entity.getDescripcion() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getDescripcion());
        }
        statement.bindLong(4, entity.getTiempoPreparacion());
        statement.bindLong(5, entity.getTiempoCoccion());
        statement.bindLong(6, entity.getPorciones());
      }
    };
    this.__insertAdapterOfIngrediente = new EntityInsertAdapter<Ingrediente>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `ingredientes_table` (`id`,`recetaId`,`descripcion`,`cantidad`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final Ingrediente entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getRecetaId());
        if (entity.getDescripcion() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getDescripcion());
        }
        if (entity.getCantidad() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getCantidad());
        }
      }
    };
    this.__insertAdapterOfInstruccion = new EntityInsertAdapter<Instruccion>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `instrucciones_table` (`id`,`recetaId`,`paso`,`descripcion`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final Instruccion entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getRecetaId());
        statement.bindLong(3, entity.getPaso());
        if (entity.getDescripcion() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getDescripcion());
        }
      }
    };
    this.__updateAdapterOfReceta = new EntityDeleteOrUpdateAdapter<Receta>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `recetas_table` SET `id` = ?,`nombre` = ?,`descripcion` = ?,`tiempoPreparacion` = ?,`tiempoCoccion` = ?,`porciones` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Receta entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getNombre() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getNombre());
        }
        if (entity.getDescripcion() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getDescripcion());
        }
        statement.bindLong(4, entity.getTiempoPreparacion());
        statement.bindLong(5, entity.getTiempoCoccion());
        statement.bindLong(6, entity.getPorciones());
        statement.bindLong(7, entity.getId());
      }
    };
  }

  @Override
  public Object insertReceta(final Receta receta, final Continuation<? super Long> $completion) {
    if (receta == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      return __insertAdapterOfReceta.insertAndReturnId(_connection, receta);
    }, $completion);
  }

  @Override
  public Object insertIngredientes(final List<Ingrediente> ingredientes,
      final Continuation<? super Unit> $completion) {
    if (ingredientes == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfIngrediente.insert(_connection, ingredientes);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object insertInstrucciones(final List<Instruccion> instrucciones,
      final Continuation<? super Unit> $completion) {
    if (instrucciones == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfInstruccion.insert(_connection, instrucciones);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object updateReceta(final Receta receta, final Continuation<? super Unit> $completion) {
    if (receta == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __updateAdapterOfReceta.handle(_connection, receta);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object insertRecetaCompleta(final Receta receta, final List<Ingrediente> ingredientes,
      final List<Instruccion> instrucciones, final Continuation<? super Unit> $completion) {
    return DBUtil.performInTransactionSuspending(__db, (_cont) -> {
      return RecetaDao.DefaultImpls.insertRecetaCompleta(RecetaDao_Impl.this, receta, ingredientes, instrucciones, _cont);
    }, $completion);
  }

  @Override
  public Object updateRecetaCompleta(final Receta receta, final List<Ingrediente> ingredientes,
      final List<Instruccion> instrucciones, final Continuation<? super Unit> $completion) {
    return DBUtil.performInTransactionSuspending(__db, (_cont) -> {
      return RecetaDao.DefaultImpls.updateRecetaCompleta(RecetaDao_Impl.this, receta, ingredientes, instrucciones, _cont);
    }, $completion);
  }

  @Override
  public Flow<RecetaConDetalles> getRecetaConDetalles(final int id) {
    final String _sql = "SELECT * FROM recetas_table WHERE id = ?";
    return FlowUtil.createFlow(__db, true, new String[] {"ingredientes_table",
        "instrucciones_table", "recetas_table"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfNombre = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "nombre");
        final int _columnIndexOfDescripcion = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "descripcion");
        final int _columnIndexOfTiempoPreparacion = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "tiempoPreparacion");
        final int _columnIndexOfTiempoCoccion = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "tiempoCoccion");
        final int _columnIndexOfPorciones = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "porciones");
        final LongSparseArray<ArrayList<Ingrediente>> _collectionIngredientes = new LongSparseArray<ArrayList<Ingrediente>>();
        final LongSparseArray<ArrayList<Instruccion>> _collectionInstrucciones = new LongSparseArray<ArrayList<Instruccion>>();
        while (_stmt.step()) {
          final long _tmpKey;
          _tmpKey = _stmt.getLong(_columnIndexOfId);
          if (!_collectionIngredientes.containsKey(_tmpKey)) {
            _collectionIngredientes.put(_tmpKey, new ArrayList<Ingrediente>());
          }
          final long _tmpKey_1;
          _tmpKey_1 = _stmt.getLong(_columnIndexOfId);
          if (!_collectionInstrucciones.containsKey(_tmpKey_1)) {
            _collectionInstrucciones.put(_tmpKey_1, new ArrayList<Instruccion>());
          }
        }
        _stmt.reset();
        __fetchRelationshipingredientesTableAscomExampleRecetarioModelIngrediente(_connection, _collectionIngredientes);
        __fetchRelationshipinstruccionesTableAscomExampleRecetarioModelInstruccion(_connection, _collectionInstrucciones);
        final RecetaConDetalles _result;
        if (_stmt.step()) {
          final Receta _tmpReceta;
          final int _tmpId;
          _tmpId = (int) (_stmt.getLong(_columnIndexOfId));
          final String _tmpNombre;
          if (_stmt.isNull(_columnIndexOfNombre)) {
            _tmpNombre = null;
          } else {
            _tmpNombre = _stmt.getText(_columnIndexOfNombre);
          }
          final String _tmpDescripcion;
          if (_stmt.isNull(_columnIndexOfDescripcion)) {
            _tmpDescripcion = null;
          } else {
            _tmpDescripcion = _stmt.getText(_columnIndexOfDescripcion);
          }
          final int _tmpTiempoPreparacion;
          _tmpTiempoPreparacion = (int) (_stmt.getLong(_columnIndexOfTiempoPreparacion));
          final int _tmpTiempoCoccion;
          _tmpTiempoCoccion = (int) (_stmt.getLong(_columnIndexOfTiempoCoccion));
          final int _tmpPorciones;
          _tmpPorciones = (int) (_stmt.getLong(_columnIndexOfPorciones));
          _tmpReceta = new Receta(_tmpId,_tmpNombre,_tmpDescripcion,_tmpTiempoPreparacion,_tmpTiempoCoccion,_tmpPorciones);
          final ArrayList<Ingrediente> _tmpIngredientesCollection;
          final long _tmpKey_2;
          _tmpKey_2 = _stmt.getLong(_columnIndexOfId);
          _tmpIngredientesCollection = _collectionIngredientes.get(_tmpKey_2);
          final ArrayList<Instruccion> _tmpInstruccionesCollection;
          final long _tmpKey_3;
          _tmpKey_3 = _stmt.getLong(_columnIndexOfId);
          _tmpInstruccionesCollection = _collectionInstrucciones.get(_tmpKey_3);
          _result = new RecetaConDetalles(_tmpReceta,_tmpIngredientesCollection,_tmpInstruccionesCollection);
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Flow<List<Receta>> getAllRecetas() {
    final String _sql = "SELECT * FROM recetas_table ORDER BY nombre ASC";
    return FlowUtil.createFlow(__db, false, new String[] {"recetas_table"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfNombre = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "nombre");
        final int _columnIndexOfDescripcion = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "descripcion");
        final int _columnIndexOfTiempoPreparacion = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "tiempoPreparacion");
        final int _columnIndexOfTiempoCoccion = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "tiempoCoccion");
        final int _columnIndexOfPorciones = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "porciones");
        final List<Receta> _result = new ArrayList<Receta>();
        while (_stmt.step()) {
          final Receta _item;
          final int _tmpId;
          _tmpId = (int) (_stmt.getLong(_columnIndexOfId));
          final String _tmpNombre;
          if (_stmt.isNull(_columnIndexOfNombre)) {
            _tmpNombre = null;
          } else {
            _tmpNombre = _stmt.getText(_columnIndexOfNombre);
          }
          final String _tmpDescripcion;
          if (_stmt.isNull(_columnIndexOfDescripcion)) {
            _tmpDescripcion = null;
          } else {
            _tmpDescripcion = _stmt.getText(_columnIndexOfDescripcion);
          }
          final int _tmpTiempoPreparacion;
          _tmpTiempoPreparacion = (int) (_stmt.getLong(_columnIndexOfTiempoPreparacion));
          final int _tmpTiempoCoccion;
          _tmpTiempoCoccion = (int) (_stmt.getLong(_columnIndexOfTiempoCoccion));
          final int _tmpPorciones;
          _tmpPorciones = (int) (_stmt.getLong(_columnIndexOfPorciones));
          _item = new Receta(_tmpId,_tmpNombre,_tmpDescripcion,_tmpTiempoPreparacion,_tmpTiempoCoccion,_tmpPorciones);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object deleteIngredientesPorIdReceta(final int idReceta,
      final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM ingredientes_table WHERE recetaId = ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, idReceta);
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object deleteInstruccionesPorIdReceta(final int idReceta,
      final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM instrucciones_table WHERE recetaId = ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, idReceta);
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object deleteRecetaPorId(final int idReceta,
      final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM recetas_table WHERE id = ?";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, idReceta);
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }

  private void __fetchRelationshipingredientesTableAscomExampleRecetarioModelIngrediente(
      @NonNull final SQLiteConnection _connection,
      @NonNull final LongSparseArray<ArrayList<Ingrediente>> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > 999) {
      RelationUtil.recursiveFetchLongSparseArray(_map, true, (_tmpMap) -> {
        __fetchRelationshipingredientesTableAscomExampleRecetarioModelIngrediente(_connection, _tmpMap);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = new StringBuilder();
    _stringBuilder.append("SELECT `id`,`recetaId`,`descripcion`,`cantidad` FROM `ingredientes_table` WHERE `recetaId` IN (");
    final int _inputSize = _map.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final SQLiteStatement _stmt = _connection.prepare(_sql);
    int _argIndex = 1;
    for (int i = 0; i < _map.size(); i++) {
      final long _item = _map.keyAt(i);
      _stmt.bindLong(_argIndex, _item);
      _argIndex++;
    }
    try {
      final int _itemKeyIndex = SQLiteStatementUtil.getColumnIndex(_stmt, "recetaId");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _columnIndexOfId = 0;
      final int _columnIndexOfRecetaId = 1;
      final int _columnIndexOfDescripcion = 2;
      final int _columnIndexOfCantidad = 3;
      while (_stmt.step()) {
        final long _tmpKey;
        _tmpKey = _stmt.getLong(_itemKeyIndex);
        final ArrayList<Ingrediente> _tmpRelation = _map.get(_tmpKey);
        if (_tmpRelation != null) {
          final Ingrediente _item_1;
          final int _tmpId;
          _tmpId = (int) (_stmt.getLong(_columnIndexOfId));
          final int _tmpRecetaId;
          _tmpRecetaId = (int) (_stmt.getLong(_columnIndexOfRecetaId));
          final String _tmpDescripcion;
          if (_stmt.isNull(_columnIndexOfDescripcion)) {
            _tmpDescripcion = null;
          } else {
            _tmpDescripcion = _stmt.getText(_columnIndexOfDescripcion);
          }
          final String _tmpCantidad;
          if (_stmt.isNull(_columnIndexOfCantidad)) {
            _tmpCantidad = null;
          } else {
            _tmpCantidad = _stmt.getText(_columnIndexOfCantidad);
          }
          _item_1 = new Ingrediente(_tmpId,_tmpRecetaId,_tmpDescripcion,_tmpCantidad);
          _tmpRelation.add(_item_1);
        }
      }
    } finally {
      _stmt.close();
    }
  }

  private void __fetchRelationshipinstruccionesTableAscomExampleRecetarioModelInstruccion(
      @NonNull final SQLiteConnection _connection,
      @NonNull final LongSparseArray<ArrayList<Instruccion>> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > 999) {
      RelationUtil.recursiveFetchLongSparseArray(_map, true, (_tmpMap) -> {
        __fetchRelationshipinstruccionesTableAscomExampleRecetarioModelInstruccion(_connection, _tmpMap);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = new StringBuilder();
    _stringBuilder.append("SELECT `id`,`recetaId`,`paso`,`descripcion` FROM `instrucciones_table` WHERE `recetaId` IN (");
    final int _inputSize = _map.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final SQLiteStatement _stmt = _connection.prepare(_sql);
    int _argIndex = 1;
    for (int i = 0; i < _map.size(); i++) {
      final long _item = _map.keyAt(i);
      _stmt.bindLong(_argIndex, _item);
      _argIndex++;
    }
    try {
      final int _itemKeyIndex = SQLiteStatementUtil.getColumnIndex(_stmt, "recetaId");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _columnIndexOfId = 0;
      final int _columnIndexOfRecetaId = 1;
      final int _columnIndexOfPaso = 2;
      final int _columnIndexOfDescripcion = 3;
      while (_stmt.step()) {
        final long _tmpKey;
        _tmpKey = _stmt.getLong(_itemKeyIndex);
        final ArrayList<Instruccion> _tmpRelation = _map.get(_tmpKey);
        if (_tmpRelation != null) {
          final Instruccion _item_1;
          final int _tmpId;
          _tmpId = (int) (_stmt.getLong(_columnIndexOfId));
          final int _tmpRecetaId;
          _tmpRecetaId = (int) (_stmt.getLong(_columnIndexOfRecetaId));
          final int _tmpPaso;
          _tmpPaso = (int) (_stmt.getLong(_columnIndexOfPaso));
          final String _tmpDescripcion;
          if (_stmt.isNull(_columnIndexOfDescripcion)) {
            _tmpDescripcion = null;
          } else {
            _tmpDescripcion = _stmt.getText(_columnIndexOfDescripcion);
          }
          _item_1 = new Instruccion(_tmpId,_tmpRecetaId,_tmpPaso,_tmpDescripcion);
          _tmpRelation.add(_item_1);
        }
      }
    } finally {
      _stmt.close();
    }
  }
}
