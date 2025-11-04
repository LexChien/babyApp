package com.xsoin.babygrowth.core.data.db.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.xsoin.babygrowth.core.data.db.entity.ChildEntity;
import com.xsoin.babygrowth.core.data.db.util.SexConverter;
import com.xsoin.babygrowth.core.model.Sex;
import java.lang.Class;
import java.lang.Exception;
import java.lang.IllegalStateException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ChildDao_Impl implements ChildDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ChildEntity> __insertionAdapterOfChildEntity;

  private final SexConverter __sexConverter = new SexConverter();

  private final SharedSQLiteStatement __preparedStmtOfDelete;

  public ChildDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfChildEntity = new EntityInsertionAdapter<ChildEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `children` (`id`,`name`,`birthDateEpochDay`,`sex`,`isPreterm`,`notes`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ChildEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getName());
        statement.bindLong(3, entity.getBirthDateEpochDay());
        final String _tmp = __sexConverter.toString(entity.getSex());
        if (_tmp == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, _tmp);
        }
        final int _tmp_1 = entity.isPreterm() ? 1 : 0;
        statement.bindLong(5, _tmp_1);
        if (entity.getNotes() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getNotes());
        }
      }
    };
    this.__preparedStmtOfDelete = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM children WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object upsert(final ChildEntity entity, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfChildEntity.insert(entity);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final String id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDelete.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDelete.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ChildEntity>> observeAll() {
    final String _sql = "SELECT * FROM children ORDER BY name";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"children"}, new Callable<List<ChildEntity>>() {
      @Override
      @NonNull
      public List<ChildEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfBirthDateEpochDay = CursorUtil.getColumnIndexOrThrow(_cursor, "birthDateEpochDay");
          final int _cursorIndexOfSex = CursorUtil.getColumnIndexOrThrow(_cursor, "sex");
          final int _cursorIndexOfIsPreterm = CursorUtil.getColumnIndexOrThrow(_cursor, "isPreterm");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<ChildEntity> _result = new ArrayList<ChildEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ChildEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final int _tmpBirthDateEpochDay;
            _tmpBirthDateEpochDay = _cursor.getInt(_cursorIndexOfBirthDateEpochDay);
            final Sex _tmpSex;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfSex)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfSex);
            }
            final Sex _tmp_1 = __sexConverter.fromString(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.xsoin.babygrowth.core.model.Sex', but it was NULL.");
            } else {
              _tmpSex = _tmp_1;
            }
            final boolean _tmpIsPreterm;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsPreterm);
            _tmpIsPreterm = _tmp_2 != 0;
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item = new ChildEntity(_tmpId,_tmpName,_tmpBirthDateEpochDay,_tmpSex,_tmpIsPreterm,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object get(final String id, final Continuation<? super ChildEntity> $completion) {
    final String _sql = "SELECT * FROM children WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ChildEntity>() {
      @Override
      @Nullable
      public ChildEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfBirthDateEpochDay = CursorUtil.getColumnIndexOrThrow(_cursor, "birthDateEpochDay");
          final int _cursorIndexOfSex = CursorUtil.getColumnIndexOrThrow(_cursor, "sex");
          final int _cursorIndexOfIsPreterm = CursorUtil.getColumnIndexOrThrow(_cursor, "isPreterm");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final ChildEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final int _tmpBirthDateEpochDay;
            _tmpBirthDateEpochDay = _cursor.getInt(_cursorIndexOfBirthDateEpochDay);
            final Sex _tmpSex;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfSex)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfSex);
            }
            final Sex _tmp_1 = __sexConverter.fromString(_tmp);
            if (_tmp_1 == null) {
              throw new IllegalStateException("Expected NON-NULL 'com.xsoin.babygrowth.core.model.Sex', but it was NULL.");
            } else {
              _tmpSex = _tmp_1;
            }
            final boolean _tmpIsPreterm;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsPreterm);
            _tmpIsPreterm = _tmp_2 != 0;
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            _result = new ChildEntity(_tmpId,_tmpName,_tmpBirthDateEpochDay,_tmpSex,_tmpIsPreterm,_tmpNotes);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
