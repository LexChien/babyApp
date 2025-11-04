package com.xsoin.babygrowth.core.data.db.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.paging.PagingSource;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.paging.LimitOffsetPagingSource;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.xsoin.babygrowth.core.data.db.entity.MeasurementEntity;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.Integer;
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
public final class MeasurementDao_Impl implements MeasurementDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<MeasurementEntity> __insertionAdapterOfMeasurementEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  public MeasurementDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMeasurementEntity = new EntityInsertionAdapter<MeasurementEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `measurements` (`id`,`childId`,`dateEpochDay`,`heightCm`,`weightKg`,`headCircumferenceCm`,`note`) VALUES (?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final MeasurementEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getChildId());
        statement.bindLong(3, entity.getDateEpochDay());
        if (entity.getHeightCm() == null) {
          statement.bindNull(4);
        } else {
          statement.bindDouble(4, entity.getHeightCm());
        }
        if (entity.getWeightKg() == null) {
          statement.bindNull(5);
        } else {
          statement.bindDouble(5, entity.getWeightKg());
        }
        if (entity.getHeadCircumferenceCm() == null) {
          statement.bindNull(6);
        } else {
          statement.bindDouble(6, entity.getHeadCircumferenceCm());
        }
        if (entity.getNote() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getNote());
        }
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM measurements WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object upsert(final MeasurementEntity entity,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfMeasurementEntity.insert(entity);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteById(final String id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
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
          __preparedStmtOfDeleteById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<MeasurementEntity>> observeByChild(final String childId) {
    final String _sql = "SELECT * FROM measurements WHERE childId = ? ORDER BY dateEpochDay DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, childId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"measurements"}, new Callable<List<MeasurementEntity>>() {
      @Override
      @NonNull
      public List<MeasurementEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfChildId = CursorUtil.getColumnIndexOrThrow(_cursor, "childId");
          final int _cursorIndexOfDateEpochDay = CursorUtil.getColumnIndexOrThrow(_cursor, "dateEpochDay");
          final int _cursorIndexOfHeightCm = CursorUtil.getColumnIndexOrThrow(_cursor, "heightCm");
          final int _cursorIndexOfWeightKg = CursorUtil.getColumnIndexOrThrow(_cursor, "weightKg");
          final int _cursorIndexOfHeadCircumferenceCm = CursorUtil.getColumnIndexOrThrow(_cursor, "headCircumferenceCm");
          final int _cursorIndexOfNote = CursorUtil.getColumnIndexOrThrow(_cursor, "note");
          final List<MeasurementEntity> _result = new ArrayList<MeasurementEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MeasurementEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpChildId;
            _tmpChildId = _cursor.getString(_cursorIndexOfChildId);
            final int _tmpDateEpochDay;
            _tmpDateEpochDay = _cursor.getInt(_cursorIndexOfDateEpochDay);
            final Double _tmpHeightCm;
            if (_cursor.isNull(_cursorIndexOfHeightCm)) {
              _tmpHeightCm = null;
            } else {
              _tmpHeightCm = _cursor.getDouble(_cursorIndexOfHeightCm);
            }
            final Double _tmpWeightKg;
            if (_cursor.isNull(_cursorIndexOfWeightKg)) {
              _tmpWeightKg = null;
            } else {
              _tmpWeightKg = _cursor.getDouble(_cursorIndexOfWeightKg);
            }
            final Double _tmpHeadCircumferenceCm;
            if (_cursor.isNull(_cursorIndexOfHeadCircumferenceCm)) {
              _tmpHeadCircumferenceCm = null;
            } else {
              _tmpHeadCircumferenceCm = _cursor.getDouble(_cursorIndexOfHeadCircumferenceCm);
            }
            final String _tmpNote;
            if (_cursor.isNull(_cursorIndexOfNote)) {
              _tmpNote = null;
            } else {
              _tmpNote = _cursor.getString(_cursorIndexOfNote);
            }
            _item = new MeasurementEntity(_tmpId,_tmpChildId,_tmpDateEpochDay,_tmpHeightCm,_tmpWeightKg,_tmpHeadCircumferenceCm,_tmpNote);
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
  public PagingSource<Integer, MeasurementEntity> pagingByChild(final String childId) {
    final String _sql = "SELECT * FROM measurements WHERE childId = ? ORDER BY dateEpochDay DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, childId);
    return new LimitOffsetPagingSource<MeasurementEntity>(_statement, __db, "measurements") {
      @Override
      @NonNull
      protected List<MeasurementEntity> convertRows(@NonNull final Cursor cursor) {
        final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(cursor, "id");
        final int _cursorIndexOfChildId = CursorUtil.getColumnIndexOrThrow(cursor, "childId");
        final int _cursorIndexOfDateEpochDay = CursorUtil.getColumnIndexOrThrow(cursor, "dateEpochDay");
        final int _cursorIndexOfHeightCm = CursorUtil.getColumnIndexOrThrow(cursor, "heightCm");
        final int _cursorIndexOfWeightKg = CursorUtil.getColumnIndexOrThrow(cursor, "weightKg");
        final int _cursorIndexOfHeadCircumferenceCm = CursorUtil.getColumnIndexOrThrow(cursor, "headCircumferenceCm");
        final int _cursorIndexOfNote = CursorUtil.getColumnIndexOrThrow(cursor, "note");
        final List<MeasurementEntity> _result = new ArrayList<MeasurementEntity>(cursor.getCount());
        while (cursor.moveToNext()) {
          final MeasurementEntity _item;
          final String _tmpId;
          _tmpId = cursor.getString(_cursorIndexOfId);
          final String _tmpChildId;
          _tmpChildId = cursor.getString(_cursorIndexOfChildId);
          final int _tmpDateEpochDay;
          _tmpDateEpochDay = cursor.getInt(_cursorIndexOfDateEpochDay);
          final Double _tmpHeightCm;
          if (cursor.isNull(_cursorIndexOfHeightCm)) {
            _tmpHeightCm = null;
          } else {
            _tmpHeightCm = cursor.getDouble(_cursorIndexOfHeightCm);
          }
          final Double _tmpWeightKg;
          if (cursor.isNull(_cursorIndexOfWeightKg)) {
            _tmpWeightKg = null;
          } else {
            _tmpWeightKg = cursor.getDouble(_cursorIndexOfWeightKg);
          }
          final Double _tmpHeadCircumferenceCm;
          if (cursor.isNull(_cursorIndexOfHeadCircumferenceCm)) {
            _tmpHeadCircumferenceCm = null;
          } else {
            _tmpHeadCircumferenceCm = cursor.getDouble(_cursorIndexOfHeadCircumferenceCm);
          }
          final String _tmpNote;
          if (cursor.isNull(_cursorIndexOfNote)) {
            _tmpNote = null;
          } else {
            _tmpNote = cursor.getString(_cursorIndexOfNote);
          }
          _item = new MeasurementEntity(_tmpId,_tmpChildId,_tmpDateEpochDay,_tmpHeightCm,_tmpWeightKg,_tmpHeadCircumferenceCm,_tmpNote);
          _result.add(_item);
        }
        return _result;
      }
    };
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
