package com.rentopia.app.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.rentopia.app.data.local.entity.Cart;
import com.rentopia.app.data.local.entity.CartItem;
import com.rentopia.app.data.local.entity.DetailPeminjaman;
import com.rentopia.app.data.local.entity.Peminjaman;
import com.rentopia.app.data.local.entity.Produk;
import com.rentopia.app.data.local.entity.User;
import com.rentopia.app.data.local.relations.CartItemWithProduk;
import com.rentopia.app.data.local.relations.DetailPeminjamanWithProduk;
import com.rentopia.app.data.local.relations.PeminjamanWithDetails;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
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
public final class AppDao_Impl implements AppDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<User> __insertionAdapterOfUser;

  private final EntityInsertionAdapter<Produk> __insertionAdapterOfProduk;

  private final EntityInsertionAdapter<Cart> __insertionAdapterOfCart;

  private final EntityInsertionAdapter<CartItem> __insertionAdapterOfCartItem;

  private final EntityInsertionAdapter<Peminjaman> __insertionAdapterOfPeminjaman;

  private final EntityInsertionAdapter<DetailPeminjaman> __insertionAdapterOfDetailPeminjaman;

  private final EntityDeletionOrUpdateAdapter<Produk> __deletionAdapterOfProduk;

  private final EntityDeletionOrUpdateAdapter<Produk> __updateAdapterOfProduk;

  private final SharedSQLiteStatement __preparedStmtOfDeleteCart;

  private final SharedSQLiteStatement __preparedStmtOfUpdateCartItemQty;

  private final SharedSQLiteStatement __preparedStmtOfDeleteCartItem;

  private final SharedSQLiteStatement __preparedStmtOfClearCartItems;

  private final SharedSQLiteStatement __preparedStmtOfUpdatePeminjamanStatus;

  private final SharedSQLiteStatement __preparedStmtOfUpdatePeminjamanStatusAndDates;

  public AppDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUser = new EntityInsertionAdapter<User>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `users` (`id`,`name`,`email`,`password`,`role`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final User entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getName());
        statement.bindString(3, entity.getEmail());
        statement.bindString(4, entity.getPassword());
        statement.bindString(5, entity.getRole());
      }
    };
    this.__insertionAdapterOfProduk = new EntityInsertionAdapter<Produk>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `produks` (`id`,`nama_produk`,`deskripsi`,`kategori`,`harga_sewa`,`stok`,`gambar_uri`,`link_akses`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Produk entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getNamaProduk());
        statement.bindString(3, entity.getDeskripsi());
        statement.bindString(4, entity.getKategori());
        statement.bindDouble(5, entity.getHargaSewa());
        statement.bindLong(6, entity.getStok());
        if (entity.getGambarUri() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getGambarUri());
        }
        statement.bindString(8, entity.getLinkAkses());
      }
    };
    this.__insertionAdapterOfCart = new EntityInsertionAdapter<Cart>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `carts` (`id`,`user_id`) VALUES (nullif(?, 0),?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Cart entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
      }
    };
    this.__insertionAdapterOfCartItem = new EntityInsertionAdapter<CartItem>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `cart_items` (`id`,`cart_id`,`product_id`,`qty`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CartItem entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getCartId());
        statement.bindLong(3, entity.getProductId());
        statement.bindLong(4, entity.getQty());
      }
    };
    this.__insertionAdapterOfPeminjaman = new EntityInsertionAdapter<Peminjaman>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `peminjamans` (`id`,`user_id`,`tanggal_pinjam`,`tanggal_kembali`,`status`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Peminjaman entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
        if (entity.getTanggalPinjam() == null) {
          statement.bindNull(3);
        } else {
          statement.bindLong(3, entity.getTanggalPinjam());
        }
        if (entity.getTanggalKembali() == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, entity.getTanggalKembali());
        }
        statement.bindString(5, entity.getStatus());
      }
    };
    this.__insertionAdapterOfDetailPeminjaman = new EntityInsertionAdapter<DetailPeminjaman>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `detail_peminjamans` (`id`,`peminjaman_id`,`product_id`,`harga_sewa`,`qty`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DetailPeminjaman entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getPeminjamanId());
        statement.bindLong(3, entity.getProductId());
        statement.bindDouble(4, entity.getHargaSewa());
        statement.bindLong(5, entity.getQty());
      }
    };
    this.__deletionAdapterOfProduk = new EntityDeletionOrUpdateAdapter<Produk>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `produks` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Produk entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfProduk = new EntityDeletionOrUpdateAdapter<Produk>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `produks` SET `id` = ?,`nama_produk` = ?,`deskripsi` = ?,`kategori` = ?,`harga_sewa` = ?,`stok` = ?,`gambar_uri` = ?,`link_akses` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Produk entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getNamaProduk());
        statement.bindString(3, entity.getDeskripsi());
        statement.bindString(4, entity.getKategori());
        statement.bindDouble(5, entity.getHargaSewa());
        statement.bindLong(6, entity.getStok());
        if (entity.getGambarUri() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getGambarUri());
        }
        statement.bindString(8, entity.getLinkAkses());
        statement.bindLong(9, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteCart = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM carts WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateCartItemQty = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE cart_items SET qty = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteCartItem = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM cart_items WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfClearCartItems = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM cart_items WHERE cart_id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdatePeminjamanStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE peminjamans SET status = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdatePeminjamanStatusAndDates = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE peminjamans SET status = ?, tanggal_pinjam = ?, tanggal_kembali = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertUser(final User user, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfUser.insertAndReturnId(user);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertProduk(final Produk produk, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfProduk.insertAndReturnId(produk);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertCart(final Cart cart, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfCart.insertAndReturnId(cart);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertCartItem(final CartItem cartItem,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfCartItem.insert(cartItem);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertPeminjaman(final Peminjaman peminjaman,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfPeminjaman.insertAndReturnId(peminjaman);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertDetailPeminjaman(final DetailPeminjaman detail,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfDetailPeminjaman.insert(detail);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteProduk(final Produk produk, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfProduk.handle(produk);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateProduk(final Produk produk, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfProduk.handle(produk);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteCart(final long cartId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteCart.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, cartId);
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
          __preparedStmtOfDeleteCart.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateCartItemQty(final long itemId, final int qty,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateCartItemQty.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, qty);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, itemId);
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
          __preparedStmtOfUpdateCartItemQty.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteCartItem(final long itemId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteCartItem.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, itemId);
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
          __preparedStmtOfDeleteCartItem.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object clearCartItems(final long cartId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearCartItems.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, cartId);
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
          __preparedStmtOfClearCartItems.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updatePeminjamanStatus(final long id, final String status,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdatePeminjamanStatus.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, status);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, id);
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
          __preparedStmtOfUpdatePeminjamanStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updatePeminjamanStatusAndDates(final long id, final String status,
      final long tanggalPinjam, final long tanggalKembali,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdatePeminjamanStatusAndDates.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, status);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, tanggalPinjam);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, tanggalKembali);
        _argIndex = 4;
        _stmt.bindLong(_argIndex, id);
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
          __preparedStmtOfUpdatePeminjamanStatusAndDates.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object getUserByEmailAndPassword(final String email, final String password,
      final Continuation<? super User> $completion) {
    final String _sql = "SELECT * FROM users WHERE email = ? AND password = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, email);
    _argIndex = 2;
    _statement.bindString(_argIndex, password);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<User>() {
      @Override
      @Nullable
      public User call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
          final int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, "role");
          final User _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final String _tmpPassword;
            _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
            final String _tmpRole;
            _tmpRole = _cursor.getString(_cursorIndexOfRole);
            _result = new User(_tmpId,_tmpName,_tmpEmail,_tmpPassword,_tmpRole);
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

  @Override
  public Object getUserById(final long id, final Continuation<? super User> $completion) {
    final String _sql = "SELECT * FROM users WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<User>() {
      @Override
      @Nullable
      public User call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPassword = CursorUtil.getColumnIndexOrThrow(_cursor, "password");
          final int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, "role");
          final User _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpName;
            _tmpName = _cursor.getString(_cursorIndexOfName);
            final String _tmpEmail;
            _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            final String _tmpPassword;
            _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
            final String _tmpRole;
            _tmpRole = _cursor.getString(_cursorIndexOfRole);
            _result = new User(_tmpId,_tmpName,_tmpEmail,_tmpPassword,_tmpRole);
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

  @Override
  public Object getPembeliCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM users WHERE role = 'pembeli'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Produk>> getAllProduks() {
    final String _sql = "SELECT * FROM produks ORDER BY id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"produks"}, new Callable<List<Produk>>() {
      @Override
      @NonNull
      public List<Produk> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNamaProduk = CursorUtil.getColumnIndexOrThrow(_cursor, "nama_produk");
          final int _cursorIndexOfDeskripsi = CursorUtil.getColumnIndexOrThrow(_cursor, "deskripsi");
          final int _cursorIndexOfKategori = CursorUtil.getColumnIndexOrThrow(_cursor, "kategori");
          final int _cursorIndexOfHargaSewa = CursorUtil.getColumnIndexOrThrow(_cursor, "harga_sewa");
          final int _cursorIndexOfStok = CursorUtil.getColumnIndexOrThrow(_cursor, "stok");
          final int _cursorIndexOfGambarUri = CursorUtil.getColumnIndexOrThrow(_cursor, "gambar_uri");
          final int _cursorIndexOfLinkAkses = CursorUtil.getColumnIndexOrThrow(_cursor, "link_akses");
          final List<Produk> _result = new ArrayList<Produk>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Produk _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpNamaProduk;
            _tmpNamaProduk = _cursor.getString(_cursorIndexOfNamaProduk);
            final String _tmpDeskripsi;
            _tmpDeskripsi = _cursor.getString(_cursorIndexOfDeskripsi);
            final String _tmpKategori;
            _tmpKategori = _cursor.getString(_cursorIndexOfKategori);
            final double _tmpHargaSewa;
            _tmpHargaSewa = _cursor.getDouble(_cursorIndexOfHargaSewa);
            final int _tmpStok;
            _tmpStok = _cursor.getInt(_cursorIndexOfStok);
            final String _tmpGambarUri;
            if (_cursor.isNull(_cursorIndexOfGambarUri)) {
              _tmpGambarUri = null;
            } else {
              _tmpGambarUri = _cursor.getString(_cursorIndexOfGambarUri);
            }
            final String _tmpLinkAkses;
            _tmpLinkAkses = _cursor.getString(_cursorIndexOfLinkAkses);
            _item = new Produk(_tmpId,_tmpNamaProduk,_tmpDeskripsi,_tmpKategori,_tmpHargaSewa,_tmpStok,_tmpGambarUri,_tmpLinkAkses);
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
  public Flow<List<Produk>> searchProduks(final String search) {
    final String _sql = "SELECT * FROM produks WHERE nama_produk LIKE '%' || ? || '%' OR kategori LIKE '%' || ? || '%' ORDER BY id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, search);
    _argIndex = 2;
    _statement.bindString(_argIndex, search);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"produks"}, new Callable<List<Produk>>() {
      @Override
      @NonNull
      public List<Produk> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNamaProduk = CursorUtil.getColumnIndexOrThrow(_cursor, "nama_produk");
          final int _cursorIndexOfDeskripsi = CursorUtil.getColumnIndexOrThrow(_cursor, "deskripsi");
          final int _cursorIndexOfKategori = CursorUtil.getColumnIndexOrThrow(_cursor, "kategori");
          final int _cursorIndexOfHargaSewa = CursorUtil.getColumnIndexOrThrow(_cursor, "harga_sewa");
          final int _cursorIndexOfStok = CursorUtil.getColumnIndexOrThrow(_cursor, "stok");
          final int _cursorIndexOfGambarUri = CursorUtil.getColumnIndexOrThrow(_cursor, "gambar_uri");
          final int _cursorIndexOfLinkAkses = CursorUtil.getColumnIndexOrThrow(_cursor, "link_akses");
          final List<Produk> _result = new ArrayList<Produk>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Produk _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpNamaProduk;
            _tmpNamaProduk = _cursor.getString(_cursorIndexOfNamaProduk);
            final String _tmpDeskripsi;
            _tmpDeskripsi = _cursor.getString(_cursorIndexOfDeskripsi);
            final String _tmpKategori;
            _tmpKategori = _cursor.getString(_cursorIndexOfKategori);
            final double _tmpHargaSewa;
            _tmpHargaSewa = _cursor.getDouble(_cursorIndexOfHargaSewa);
            final int _tmpStok;
            _tmpStok = _cursor.getInt(_cursorIndexOfStok);
            final String _tmpGambarUri;
            if (_cursor.isNull(_cursorIndexOfGambarUri)) {
              _tmpGambarUri = null;
            } else {
              _tmpGambarUri = _cursor.getString(_cursorIndexOfGambarUri);
            }
            final String _tmpLinkAkses;
            _tmpLinkAkses = _cursor.getString(_cursorIndexOfLinkAkses);
            _item = new Produk(_tmpId,_tmpNamaProduk,_tmpDeskripsi,_tmpKategori,_tmpHargaSewa,_tmpStok,_tmpGambarUri,_tmpLinkAkses);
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
  public Object getProdukById(final long id, final Continuation<? super Produk> $completion) {
    final String _sql = "SELECT * FROM produks WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Produk>() {
      @Override
      @Nullable
      public Produk call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNamaProduk = CursorUtil.getColumnIndexOrThrow(_cursor, "nama_produk");
          final int _cursorIndexOfDeskripsi = CursorUtil.getColumnIndexOrThrow(_cursor, "deskripsi");
          final int _cursorIndexOfKategori = CursorUtil.getColumnIndexOrThrow(_cursor, "kategori");
          final int _cursorIndexOfHargaSewa = CursorUtil.getColumnIndexOrThrow(_cursor, "harga_sewa");
          final int _cursorIndexOfStok = CursorUtil.getColumnIndexOrThrow(_cursor, "stok");
          final int _cursorIndexOfGambarUri = CursorUtil.getColumnIndexOrThrow(_cursor, "gambar_uri");
          final int _cursorIndexOfLinkAkses = CursorUtil.getColumnIndexOrThrow(_cursor, "link_akses");
          final Produk _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpNamaProduk;
            _tmpNamaProduk = _cursor.getString(_cursorIndexOfNamaProduk);
            final String _tmpDeskripsi;
            _tmpDeskripsi = _cursor.getString(_cursorIndexOfDeskripsi);
            final String _tmpKategori;
            _tmpKategori = _cursor.getString(_cursorIndexOfKategori);
            final double _tmpHargaSewa;
            _tmpHargaSewa = _cursor.getDouble(_cursorIndexOfHargaSewa);
            final int _tmpStok;
            _tmpStok = _cursor.getInt(_cursorIndexOfStok);
            final String _tmpGambarUri;
            if (_cursor.isNull(_cursorIndexOfGambarUri)) {
              _tmpGambarUri = null;
            } else {
              _tmpGambarUri = _cursor.getString(_cursorIndexOfGambarUri);
            }
            final String _tmpLinkAkses;
            _tmpLinkAkses = _cursor.getString(_cursorIndexOfLinkAkses);
            _result = new Produk(_tmpId,_tmpNamaProduk,_tmpDeskripsi,_tmpKategori,_tmpHargaSewa,_tmpStok,_tmpGambarUri,_tmpLinkAkses);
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

  @Override
  public Object getProdukCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM produks";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getCartByUserId(final long userId, final Continuation<? super Cart> $completion) {
    final String _sql = "SELECT * FROM carts WHERE user_id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Cart>() {
      @Override
      @Nullable
      public Cart call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "user_id");
          final Cart _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpUserId;
            _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
            _result = new Cart(_tmpId,_tmpUserId);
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

  @Override
  public Flow<List<CartItemWithProduk>> getCartItemsWithProdukByCartId(final long cartId) {
    final String _sql = "SELECT * FROM cart_items WHERE cart_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, cartId);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"produks",
        "cart_items"}, new Callable<List<CartItemWithProduk>>() {
      @Override
      @NonNull
      public List<CartItemWithProduk> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfCartId = CursorUtil.getColumnIndexOrThrow(_cursor, "cart_id");
            final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "product_id");
            final int _cursorIndexOfQty = CursorUtil.getColumnIndexOrThrow(_cursor, "qty");
            final LongSparseArray<Produk> _collectionProduk = new LongSparseArray<Produk>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfProductId);
              _collectionProduk.put(_tmpKey, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipproduksAscomRentopiaAppDataLocalEntityProduk(_collectionProduk);
            final List<CartItemWithProduk> _result = new ArrayList<CartItemWithProduk>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final CartItemWithProduk _item;
              final CartItem _tmpCartItem;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final long _tmpCartId;
              _tmpCartId = _cursor.getLong(_cursorIndexOfCartId);
              final long _tmpProductId;
              _tmpProductId = _cursor.getLong(_cursorIndexOfProductId);
              final int _tmpQty;
              _tmpQty = _cursor.getInt(_cursorIndexOfQty);
              _tmpCartItem = new CartItem(_tmpId,_tmpCartId,_tmpProductId,_tmpQty);
              final Produk _tmpProduk;
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfProductId);
              _tmpProduk = _collectionProduk.get(_tmpKey_1);
              _item = new CartItemWithProduk(_tmpCartItem,_tmpProduk);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getCartItemsByCartIdSync(final long cartId,
      final Continuation<? super List<CartItem>> $completion) {
    final String _sql = "SELECT * FROM cart_items WHERE cart_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, cartId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<CartItem>>() {
      @Override
      @NonNull
      public List<CartItem> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCartId = CursorUtil.getColumnIndexOrThrow(_cursor, "cart_id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "product_id");
          final int _cursorIndexOfQty = CursorUtil.getColumnIndexOrThrow(_cursor, "qty");
          final List<CartItem> _result = new ArrayList<CartItem>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CartItem _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpCartId;
            _tmpCartId = _cursor.getLong(_cursorIndexOfCartId);
            final long _tmpProductId;
            _tmpProductId = _cursor.getLong(_cursorIndexOfProductId);
            final int _tmpQty;
            _tmpQty = _cursor.getInt(_cursorIndexOfQty);
            _item = new CartItem(_tmpId,_tmpCartId,_tmpProductId,_tmpQty);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<Integer> getCartItemCountByCartId(final long cartId) {
    final String _sql = "SELECT SUM(qty) FROM cart_items WHERE cart_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, cartId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"cart_items"}, new Callable<Integer>() {
      @Override
      @Nullable
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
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
  public Object getCartItemByCartAndProduct(final long cartId, final long productId,
      final Continuation<? super CartItem> $completion) {
    final String _sql = "SELECT * FROM cart_items WHERE cart_id = ? AND product_id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, cartId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, productId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<CartItem>() {
      @Override
      @Nullable
      public CartItem call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCartId = CursorUtil.getColumnIndexOrThrow(_cursor, "cart_id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "product_id");
          final int _cursorIndexOfQty = CursorUtil.getColumnIndexOrThrow(_cursor, "qty");
          final CartItem _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpCartId;
            _tmpCartId = _cursor.getLong(_cursorIndexOfCartId);
            final long _tmpProductId;
            _tmpProductId = _cursor.getLong(_cursorIndexOfProductId);
            final int _tmpQty;
            _tmpQty = _cursor.getInt(_cursorIndexOfQty);
            _result = new CartItem(_tmpId,_tmpCartId,_tmpProductId,_tmpQty);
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

  @Override
  public Flow<List<PeminjamanWithDetails>> getPeminjamansByUserId(final long userId) {
    final String _sql = "SELECT * FROM peminjamans WHERE user_id = ? ORDER BY id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"produks", "detail_peminjamans",
        "users", "peminjamans"}, new Callable<List<PeminjamanWithDetails>>() {
      @Override
      @NonNull
      public List<PeminjamanWithDetails> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "user_id");
            final int _cursorIndexOfTanggalPinjam = CursorUtil.getColumnIndexOrThrow(_cursor, "tanggal_pinjam");
            final int _cursorIndexOfTanggalKembali = CursorUtil.getColumnIndexOrThrow(_cursor, "tanggal_kembali");
            final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
            final LongSparseArray<ArrayList<DetailPeminjamanWithProduk>> _collectionDetailsWithProduk = new LongSparseArray<ArrayList<DetailPeminjamanWithProduk>>();
            final LongSparseArray<User> _collectionUser = new LongSparseArray<User>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionDetailsWithProduk.containsKey(_tmpKey)) {
                _collectionDetailsWithProduk.put(_tmpKey, new ArrayList<DetailPeminjamanWithProduk>());
              }
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfUserId);
              _collectionUser.put(_tmpKey_1, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipdetailPeminjamansAscomRentopiaAppDataLocalRelationsDetailPeminjamanWithProduk(_collectionDetailsWithProduk);
            __fetchRelationshipusersAscomRentopiaAppDataLocalEntityUser(_collectionUser);
            final List<PeminjamanWithDetails> _result = new ArrayList<PeminjamanWithDetails>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final PeminjamanWithDetails _item;
              final Peminjaman _tmpPeminjaman;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final long _tmpUserId;
              _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
              final Long _tmpTanggalPinjam;
              if (_cursor.isNull(_cursorIndexOfTanggalPinjam)) {
                _tmpTanggalPinjam = null;
              } else {
                _tmpTanggalPinjam = _cursor.getLong(_cursorIndexOfTanggalPinjam);
              }
              final Long _tmpTanggalKembali;
              if (_cursor.isNull(_cursorIndexOfTanggalKembali)) {
                _tmpTanggalKembali = null;
              } else {
                _tmpTanggalKembali = _cursor.getLong(_cursorIndexOfTanggalKembali);
              }
              final String _tmpStatus;
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
              _tmpPeminjaman = new Peminjaman(_tmpId,_tmpUserId,_tmpTanggalPinjam,_tmpTanggalKembali,_tmpStatus);
              final ArrayList<DetailPeminjamanWithProduk> _tmpDetailsWithProdukCollection;
              final long _tmpKey_2;
              _tmpKey_2 = _cursor.getLong(_cursorIndexOfId);
              _tmpDetailsWithProdukCollection = _collectionDetailsWithProduk.get(_tmpKey_2);
              final User _tmpUser;
              final long _tmpKey_3;
              _tmpKey_3 = _cursor.getLong(_cursorIndexOfUserId);
              _tmpUser = _collectionUser.get(_tmpKey_3);
              _item = new PeminjamanWithDetails(_tmpPeminjaman,_tmpDetailsWithProdukCollection,_tmpUser);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<PeminjamanWithDetails>> getAllPeminjamans() {
    final String _sql = "SELECT * FROM peminjamans ORDER BY id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"produks", "detail_peminjamans",
        "users", "peminjamans"}, new Callable<List<PeminjamanWithDetails>>() {
      @Override
      @NonNull
      public List<PeminjamanWithDetails> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "user_id");
            final int _cursorIndexOfTanggalPinjam = CursorUtil.getColumnIndexOrThrow(_cursor, "tanggal_pinjam");
            final int _cursorIndexOfTanggalKembali = CursorUtil.getColumnIndexOrThrow(_cursor, "tanggal_kembali");
            final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
            final LongSparseArray<ArrayList<DetailPeminjamanWithProduk>> _collectionDetailsWithProduk = new LongSparseArray<ArrayList<DetailPeminjamanWithProduk>>();
            final LongSparseArray<User> _collectionUser = new LongSparseArray<User>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionDetailsWithProduk.containsKey(_tmpKey)) {
                _collectionDetailsWithProduk.put(_tmpKey, new ArrayList<DetailPeminjamanWithProduk>());
              }
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfUserId);
              _collectionUser.put(_tmpKey_1, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipdetailPeminjamansAscomRentopiaAppDataLocalRelationsDetailPeminjamanWithProduk(_collectionDetailsWithProduk);
            __fetchRelationshipusersAscomRentopiaAppDataLocalEntityUser(_collectionUser);
            final List<PeminjamanWithDetails> _result = new ArrayList<PeminjamanWithDetails>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final PeminjamanWithDetails _item;
              final Peminjaman _tmpPeminjaman;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final long _tmpUserId;
              _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
              final Long _tmpTanggalPinjam;
              if (_cursor.isNull(_cursorIndexOfTanggalPinjam)) {
                _tmpTanggalPinjam = null;
              } else {
                _tmpTanggalPinjam = _cursor.getLong(_cursorIndexOfTanggalPinjam);
              }
              final Long _tmpTanggalKembali;
              if (_cursor.isNull(_cursorIndexOfTanggalKembali)) {
                _tmpTanggalKembali = null;
              } else {
                _tmpTanggalKembali = _cursor.getLong(_cursorIndexOfTanggalKembali);
              }
              final String _tmpStatus;
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
              _tmpPeminjaman = new Peminjaman(_tmpId,_tmpUserId,_tmpTanggalPinjam,_tmpTanggalKembali,_tmpStatus);
              final ArrayList<DetailPeminjamanWithProduk> _tmpDetailsWithProdukCollection;
              final long _tmpKey_2;
              _tmpKey_2 = _cursor.getLong(_cursorIndexOfId);
              _tmpDetailsWithProdukCollection = _collectionDetailsWithProduk.get(_tmpKey_2);
              final User _tmpUser;
              final long _tmpKey_3;
              _tmpKey_3 = _cursor.getLong(_cursorIndexOfUserId);
              _tmpUser = _collectionUser.get(_tmpKey_3);
              _item = new PeminjamanWithDetails(_tmpPeminjaman,_tmpDetailsWithProdukCollection,_tmpUser);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<PeminjamanWithDetails>> getPeminjamansByStatus(final String status) {
    final String _sql = "SELECT * FROM peminjamans WHERE status = ? ORDER BY id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, status);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"produks", "detail_peminjamans",
        "users", "peminjamans"}, new Callable<List<PeminjamanWithDetails>>() {
      @Override
      @NonNull
      public List<PeminjamanWithDetails> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "user_id");
            final int _cursorIndexOfTanggalPinjam = CursorUtil.getColumnIndexOrThrow(_cursor, "tanggal_pinjam");
            final int _cursorIndexOfTanggalKembali = CursorUtil.getColumnIndexOrThrow(_cursor, "tanggal_kembali");
            final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
            final LongSparseArray<ArrayList<DetailPeminjamanWithProduk>> _collectionDetailsWithProduk = new LongSparseArray<ArrayList<DetailPeminjamanWithProduk>>();
            final LongSparseArray<User> _collectionUser = new LongSparseArray<User>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionDetailsWithProduk.containsKey(_tmpKey)) {
                _collectionDetailsWithProduk.put(_tmpKey, new ArrayList<DetailPeminjamanWithProduk>());
              }
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfUserId);
              _collectionUser.put(_tmpKey_1, null);
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipdetailPeminjamansAscomRentopiaAppDataLocalRelationsDetailPeminjamanWithProduk(_collectionDetailsWithProduk);
            __fetchRelationshipusersAscomRentopiaAppDataLocalEntityUser(_collectionUser);
            final List<PeminjamanWithDetails> _result = new ArrayList<PeminjamanWithDetails>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final PeminjamanWithDetails _item;
              final Peminjaman _tmpPeminjaman;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final long _tmpUserId;
              _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
              final Long _tmpTanggalPinjam;
              if (_cursor.isNull(_cursorIndexOfTanggalPinjam)) {
                _tmpTanggalPinjam = null;
              } else {
                _tmpTanggalPinjam = _cursor.getLong(_cursorIndexOfTanggalPinjam);
              }
              final Long _tmpTanggalKembali;
              if (_cursor.isNull(_cursorIndexOfTanggalKembali)) {
                _tmpTanggalKembali = null;
              } else {
                _tmpTanggalKembali = _cursor.getLong(_cursorIndexOfTanggalKembali);
              }
              final String _tmpStatus;
              _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
              _tmpPeminjaman = new Peminjaman(_tmpId,_tmpUserId,_tmpTanggalPinjam,_tmpTanggalKembali,_tmpStatus);
              final ArrayList<DetailPeminjamanWithProduk> _tmpDetailsWithProdukCollection;
              final long _tmpKey_2;
              _tmpKey_2 = _cursor.getLong(_cursorIndexOfId);
              _tmpDetailsWithProdukCollection = _collectionDetailsWithProduk.get(_tmpKey_2);
              final User _tmpUser;
              final long _tmpKey_3;
              _tmpKey_3 = _cursor.getLong(_cursorIndexOfUserId);
              _tmpUser = _collectionUser.get(_tmpKey_3);
              _item = new PeminjamanWithDetails(_tmpPeminjaman,_tmpDetailsWithProdukCollection,_tmpUser);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getPeminjamanMenungguCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM peminjamans WHERE status = 'Menunggu'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getPeminjamanAktifCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM peminjamans WHERE status = 'Disetujui'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getExpiredApprovedPeminjamans(final long currentTime,
      final Continuation<? super List<Peminjaman>> $completion) {
    final String _sql = "SELECT * FROM peminjamans WHERE status = 'Disetujui' AND tanggal_kembali < ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, currentTime);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Peminjaman>>() {
      @Override
      @NonNull
      public List<Peminjaman> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "user_id");
          final int _cursorIndexOfTanggalPinjam = CursorUtil.getColumnIndexOrThrow(_cursor, "tanggal_pinjam");
          final int _cursorIndexOfTanggalKembali = CursorUtil.getColumnIndexOrThrow(_cursor, "tanggal_kembali");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<Peminjaman> _result = new ArrayList<Peminjaman>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Peminjaman _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpUserId;
            _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
            final Long _tmpTanggalPinjam;
            if (_cursor.isNull(_cursorIndexOfTanggalPinjam)) {
              _tmpTanggalPinjam = null;
            } else {
              _tmpTanggalPinjam = _cursor.getLong(_cursorIndexOfTanggalPinjam);
            }
            final Long _tmpTanggalKembali;
            if (_cursor.isNull(_cursorIndexOfTanggalKembali)) {
              _tmpTanggalKembali = null;
            } else {
              _tmpTanggalKembali = _cursor.getLong(_cursorIndexOfTanggalKembali);
            }
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            _item = new Peminjaman(_tmpId,_tmpUserId,_tmpTanggalPinjam,_tmpTanggalKembali,_tmpStatus);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getPeminjamanById(final long id,
      final Continuation<? super Peminjaman> $completion) {
    final String _sql = "SELECT * FROM peminjamans WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Peminjaman>() {
      @Override
      @Nullable
      public Peminjaman call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "user_id");
          final int _cursorIndexOfTanggalPinjam = CursorUtil.getColumnIndexOrThrow(_cursor, "tanggal_pinjam");
          final int _cursorIndexOfTanggalKembali = CursorUtil.getColumnIndexOrThrow(_cursor, "tanggal_kembali");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final Peminjaman _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpUserId;
            _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
            final Long _tmpTanggalPinjam;
            if (_cursor.isNull(_cursorIndexOfTanggalPinjam)) {
              _tmpTanggalPinjam = null;
            } else {
              _tmpTanggalPinjam = _cursor.getLong(_cursorIndexOfTanggalPinjam);
            }
            final Long _tmpTanggalKembali;
            if (_cursor.isNull(_cursorIndexOfTanggalKembali)) {
              _tmpTanggalKembali = null;
            } else {
              _tmpTanggalKembali = _cursor.getLong(_cursorIndexOfTanggalKembali);
            }
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            _result = new Peminjaman(_tmpId,_tmpUserId,_tmpTanggalPinjam,_tmpTanggalKembali,_tmpStatus);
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

  @Override
  public Object getDetailsByPeminjamanIdSync(final long peminjamanId,
      final Continuation<? super List<DetailPeminjaman>> $completion) {
    final String _sql = "SELECT * FROM detail_peminjamans WHERE peminjaman_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, peminjamanId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<DetailPeminjaman>>() {
      @Override
      @NonNull
      public List<DetailPeminjaman> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPeminjamanId = CursorUtil.getColumnIndexOrThrow(_cursor, "peminjaman_id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "product_id");
          final int _cursorIndexOfHargaSewa = CursorUtil.getColumnIndexOrThrow(_cursor, "harga_sewa");
          final int _cursorIndexOfQty = CursorUtil.getColumnIndexOrThrow(_cursor, "qty");
          final List<DetailPeminjaman> _result = new ArrayList<DetailPeminjaman>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DetailPeminjaman _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPeminjamanId;
            _tmpPeminjamanId = _cursor.getLong(_cursorIndexOfPeminjamanId);
            final long _tmpProductId;
            _tmpProductId = _cursor.getLong(_cursorIndexOfProductId);
            final double _tmpHargaSewa;
            _tmpHargaSewa = _cursor.getDouble(_cursorIndexOfHargaSewa);
            final int _tmpQty;
            _tmpQty = _cursor.getInt(_cursorIndexOfQty);
            _item = new DetailPeminjaman(_tmpId,_tmpPeminjamanId,_tmpProductId,_tmpHargaSewa,_tmpQty);
            _result.add(_item);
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

  private void __fetchRelationshipproduksAscomRentopiaAppDataLocalEntityProduk(
      @NonNull final LongSparseArray<Produk> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchLongSparseArray(_map, false, (map) -> {
        __fetchRelationshipproduksAscomRentopiaAppDataLocalEntityProduk(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `id`,`nama_produk`,`deskripsi`,`kategori`,`harga_sewa`,`stok`,`gambar_uri`,`link_akses` FROM `produks` WHERE `id` IN (");
    final int _inputSize = _map.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (int i = 0; i < _map.size(); i++) {
      final long _item = _map.keyAt(i);
      _stmt.bindLong(_argIndex, _item);
      _argIndex++;
    }
    final Cursor _cursor = DBUtil.query(__db, _stmt, false, null);
    try {
      final int _itemKeyIndex = CursorUtil.getColumnIndex(_cursor, "id");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfId = 0;
      final int _cursorIndexOfNamaProduk = 1;
      final int _cursorIndexOfDeskripsi = 2;
      final int _cursorIndexOfKategori = 3;
      final int _cursorIndexOfHargaSewa = 4;
      final int _cursorIndexOfStok = 5;
      final int _cursorIndexOfGambarUri = 6;
      final int _cursorIndexOfLinkAkses = 7;
      while (_cursor.moveToNext()) {
        final long _tmpKey;
        _tmpKey = _cursor.getLong(_itemKeyIndex);
        if (_map.containsKey(_tmpKey)) {
          final Produk _item_1;
          final long _tmpId;
          _tmpId = _cursor.getLong(_cursorIndexOfId);
          final String _tmpNamaProduk;
          _tmpNamaProduk = _cursor.getString(_cursorIndexOfNamaProduk);
          final String _tmpDeskripsi;
          _tmpDeskripsi = _cursor.getString(_cursorIndexOfDeskripsi);
          final String _tmpKategori;
          _tmpKategori = _cursor.getString(_cursorIndexOfKategori);
          final double _tmpHargaSewa;
          _tmpHargaSewa = _cursor.getDouble(_cursorIndexOfHargaSewa);
          final int _tmpStok;
          _tmpStok = _cursor.getInt(_cursorIndexOfStok);
          final String _tmpGambarUri;
          if (_cursor.isNull(_cursorIndexOfGambarUri)) {
            _tmpGambarUri = null;
          } else {
            _tmpGambarUri = _cursor.getString(_cursorIndexOfGambarUri);
          }
          final String _tmpLinkAkses;
          _tmpLinkAkses = _cursor.getString(_cursorIndexOfLinkAkses);
          _item_1 = new Produk(_tmpId,_tmpNamaProduk,_tmpDeskripsi,_tmpKategori,_tmpHargaSewa,_tmpStok,_tmpGambarUri,_tmpLinkAkses);
          _map.put(_tmpKey, _item_1);
        }
      }
    } finally {
      _cursor.close();
    }
  }

  private void __fetchRelationshipdetailPeminjamansAscomRentopiaAppDataLocalRelationsDetailPeminjamanWithProduk(
      @NonNull final LongSparseArray<ArrayList<DetailPeminjamanWithProduk>> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchLongSparseArray(_map, true, (map) -> {
        __fetchRelationshipdetailPeminjamansAscomRentopiaAppDataLocalRelationsDetailPeminjamanWithProduk(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `id`,`peminjaman_id`,`product_id`,`harga_sewa`,`qty` FROM `detail_peminjamans` WHERE `peminjaman_id` IN (");
    final int _inputSize = _map.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (int i = 0; i < _map.size(); i++) {
      final long _item = _map.keyAt(i);
      _stmt.bindLong(_argIndex, _item);
      _argIndex++;
    }
    final Cursor _cursor = DBUtil.query(__db, _stmt, true, null);
    try {
      final int _itemKeyIndex = CursorUtil.getColumnIndex(_cursor, "peminjaman_id");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfId = 0;
      final int _cursorIndexOfPeminjamanId = 1;
      final int _cursorIndexOfProductId = 2;
      final int _cursorIndexOfHargaSewa = 3;
      final int _cursorIndexOfQty = 4;
      final LongSparseArray<Produk> _collectionProduk = new LongSparseArray<Produk>();
      while (_cursor.moveToNext()) {
        final long _tmpKey;
        _tmpKey = _cursor.getLong(_cursorIndexOfProductId);
        _collectionProduk.put(_tmpKey, null);
      }
      _cursor.moveToPosition(-1);
      __fetchRelationshipproduksAscomRentopiaAppDataLocalEntityProduk(_collectionProduk);
      while (_cursor.moveToNext()) {
        final long _tmpKey_1;
        _tmpKey_1 = _cursor.getLong(_itemKeyIndex);
        final ArrayList<DetailPeminjamanWithProduk> _tmpRelation = _map.get(_tmpKey_1);
        if (_tmpRelation != null) {
          final DetailPeminjamanWithProduk _item_1;
          final DetailPeminjaman _tmpDetail;
          final long _tmpId;
          _tmpId = _cursor.getLong(_cursorIndexOfId);
          final long _tmpPeminjamanId;
          _tmpPeminjamanId = _cursor.getLong(_cursorIndexOfPeminjamanId);
          final long _tmpProductId;
          _tmpProductId = _cursor.getLong(_cursorIndexOfProductId);
          final double _tmpHargaSewa;
          _tmpHargaSewa = _cursor.getDouble(_cursorIndexOfHargaSewa);
          final int _tmpQty;
          _tmpQty = _cursor.getInt(_cursorIndexOfQty);
          _tmpDetail = new DetailPeminjaman(_tmpId,_tmpPeminjamanId,_tmpProductId,_tmpHargaSewa,_tmpQty);
          final Produk _tmpProduk;
          final long _tmpKey_2;
          _tmpKey_2 = _cursor.getLong(_cursorIndexOfProductId);
          _tmpProduk = _collectionProduk.get(_tmpKey_2);
          _item_1 = new DetailPeminjamanWithProduk(_tmpDetail,_tmpProduk);
          _tmpRelation.add(_item_1);
        }
      }
    } finally {
      _cursor.close();
    }
  }

  private void __fetchRelationshipusersAscomRentopiaAppDataLocalEntityUser(
      @NonNull final LongSparseArray<User> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchLongSparseArray(_map, false, (map) -> {
        __fetchRelationshipusersAscomRentopiaAppDataLocalEntityUser(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `id`,`name`,`email`,`password`,`role` FROM `users` WHERE `id` IN (");
    final int _inputSize = _map.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (int i = 0; i < _map.size(); i++) {
      final long _item = _map.keyAt(i);
      _stmt.bindLong(_argIndex, _item);
      _argIndex++;
    }
    final Cursor _cursor = DBUtil.query(__db, _stmt, false, null);
    try {
      final int _itemKeyIndex = CursorUtil.getColumnIndex(_cursor, "id");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfId = 0;
      final int _cursorIndexOfName = 1;
      final int _cursorIndexOfEmail = 2;
      final int _cursorIndexOfPassword = 3;
      final int _cursorIndexOfRole = 4;
      while (_cursor.moveToNext()) {
        final long _tmpKey;
        _tmpKey = _cursor.getLong(_itemKeyIndex);
        if (_map.containsKey(_tmpKey)) {
          final User _item_1;
          final long _tmpId;
          _tmpId = _cursor.getLong(_cursorIndexOfId);
          final String _tmpName;
          _tmpName = _cursor.getString(_cursorIndexOfName);
          final String _tmpEmail;
          _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
          final String _tmpPassword;
          _tmpPassword = _cursor.getString(_cursorIndexOfPassword);
          final String _tmpRole;
          _tmpRole = _cursor.getString(_cursorIndexOfRole);
          _item_1 = new User(_tmpId,_tmpName,_tmpEmail,_tmpPassword,_tmpRole);
          _map.put(_tmpKey, _item_1);
        }
      }
    } finally {
      _cursor.close();
    }
  }
}
