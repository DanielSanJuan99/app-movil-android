package com.example.recetario.data;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.example.recetario.model.Persona;
import java.lang.Class;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class PersonaDao_Impl implements PersonaDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<Persona> __insertAdapterOfPersona;

  public PersonaDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfPersona = new EntityInsertAdapter<Persona>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `personas_table` (`id`,`nombre`,`correo`,`password`,`pais`,`recibeNoticias`,`recibeOfertas`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Persona entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getNombre() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getNombre());
        }
        if (entity.getCorreo() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getCorreo());
        }
        if (entity.getPassword() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getPassword());
        }
        if (entity.getPais() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getPais());
        }
        final int _tmp = entity.getRecibeNoticias() ? 1 : 0;
        statement.bindLong(6, _tmp);
        final int _tmp_1 = entity.getRecibeOfertas() ? 1 : 0;
        statement.bindLong(7, _tmp_1);
      }
    };
  }

  @Override
  public Object insertarPersona(final Persona persona,
      final Continuation<? super Unit> $completion) {
    if (persona == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfPersona.insert(_connection, persona);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object getPersona(final String correo, final String password,
      final Continuation<? super Persona> $completion) {
    final String _sql = "SELECT * FROM personas_table WHERE correo = ? AND password = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (correo == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, correo);
        }
        _argIndex = 2;
        if (password == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, password);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfNombre = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "nombre");
        final int _columnIndexOfCorreo = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "correo");
        final int _columnIndexOfPassword = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "password");
        final int _columnIndexOfPais = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "pais");
        final int _columnIndexOfRecibeNoticias = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "recibeNoticias");
        final int _columnIndexOfRecibeOfertas = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "recibeOfertas");
        final Persona _result;
        if (_stmt.step()) {
          final int _tmpId;
          _tmpId = (int) (_stmt.getLong(_columnIndexOfId));
          final String _tmpNombre;
          if (_stmt.isNull(_columnIndexOfNombre)) {
            _tmpNombre = null;
          } else {
            _tmpNombre = _stmt.getText(_columnIndexOfNombre);
          }
          final String _tmpCorreo;
          if (_stmt.isNull(_columnIndexOfCorreo)) {
            _tmpCorreo = null;
          } else {
            _tmpCorreo = _stmt.getText(_columnIndexOfCorreo);
          }
          final String _tmpPassword;
          if (_stmt.isNull(_columnIndexOfPassword)) {
            _tmpPassword = null;
          } else {
            _tmpPassword = _stmt.getText(_columnIndexOfPassword);
          }
          final String _tmpPais;
          if (_stmt.isNull(_columnIndexOfPais)) {
            _tmpPais = null;
          } else {
            _tmpPais = _stmt.getText(_columnIndexOfPais);
          }
          final boolean _tmpRecibeNoticias;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfRecibeNoticias));
          _tmpRecibeNoticias = _tmp != 0;
          final boolean _tmpRecibeOfertas;
          final int _tmp_1;
          _tmp_1 = (int) (_stmt.getLong(_columnIndexOfRecibeOfertas));
          _tmpRecibeOfertas = _tmp_1 != 0;
          _result = new Persona(_tmpId,_tmpNombre,_tmpCorreo,_tmpPassword,_tmpPais,_tmpRecibeNoticias,_tmpRecibeOfertas);
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
