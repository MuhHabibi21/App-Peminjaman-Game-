package com.rentopia.app.data.local;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.rentopia.app.data.local.dao.AppDao;
import com.rentopia.app.data.local.dao.AppDao_Impl;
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
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile AppDao _appDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `users` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `email` TEXT NOT NULL, `password` TEXT NOT NULL, `role` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `produks` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nama_produk` TEXT NOT NULL, `deskripsi` TEXT NOT NULL, `kategori` TEXT NOT NULL, `harga_sewa` REAL NOT NULL, `stok` INTEGER NOT NULL, `gambar_uri` TEXT, `link_akses` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `carts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `user_id` INTEGER NOT NULL, FOREIGN KEY(`user_id`) REFERENCES `users`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_carts_user_id` ON `carts` (`user_id`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `cart_items` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `cart_id` INTEGER NOT NULL, `product_id` INTEGER NOT NULL, `qty` INTEGER NOT NULL, FOREIGN KEY(`cart_id`) REFERENCES `carts`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`product_id`) REFERENCES `produks`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_cart_items_cart_id` ON `cart_items` (`cart_id`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_cart_items_product_id` ON `cart_items` (`product_id`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `peminjamans` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `user_id` INTEGER NOT NULL, `tanggal_pinjam` INTEGER, `tanggal_kembali` INTEGER, `status` TEXT NOT NULL, FOREIGN KEY(`user_id`) REFERENCES `users`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_peminjamans_user_id` ON `peminjamans` (`user_id`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `detail_peminjamans` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `peminjaman_id` INTEGER NOT NULL, `product_id` INTEGER NOT NULL, `harga_sewa` REAL NOT NULL, `qty` INTEGER NOT NULL, FOREIGN KEY(`peminjaman_id`) REFERENCES `peminjamans`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`product_id`) REFERENCES `produks`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_detail_peminjamans_peminjaman_id` ON `detail_peminjamans` (`peminjaman_id`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_detail_peminjamans_product_id` ON `detail_peminjamans` (`product_id`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'e0f8073b5392d45d60b42c4e31aa8f05')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `users`");
        db.execSQL("DROP TABLE IF EXISTS `produks`");
        db.execSQL("DROP TABLE IF EXISTS `carts`");
        db.execSQL("DROP TABLE IF EXISTS `cart_items`");
        db.execSQL("DROP TABLE IF EXISTS `peminjamans`");
        db.execSQL("DROP TABLE IF EXISTS `detail_peminjamans`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsUsers = new HashMap<String, TableInfo.Column>(5);
        _columnsUsers.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("email", new TableInfo.Column("email", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("password", new TableInfo.Column("password", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("role", new TableInfo.Column("role", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUsers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUsers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUsers = new TableInfo("users", _columnsUsers, _foreignKeysUsers, _indicesUsers);
        final TableInfo _existingUsers = TableInfo.read(db, "users");
        if (!_infoUsers.equals(_existingUsers)) {
          return new RoomOpenHelper.ValidationResult(false, "users(com.rentopia.app.data.local.entity.User).\n"
                  + " Expected:\n" + _infoUsers + "\n"
                  + " Found:\n" + _existingUsers);
        }
        final HashMap<String, TableInfo.Column> _columnsProduks = new HashMap<String, TableInfo.Column>(8);
        _columnsProduks.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProduks.put("nama_produk", new TableInfo.Column("nama_produk", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProduks.put("deskripsi", new TableInfo.Column("deskripsi", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProduks.put("kategori", new TableInfo.Column("kategori", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProduks.put("harga_sewa", new TableInfo.Column("harga_sewa", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProduks.put("stok", new TableInfo.Column("stok", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProduks.put("gambar_uri", new TableInfo.Column("gambar_uri", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProduks.put("link_akses", new TableInfo.Column("link_akses", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysProduks = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesProduks = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoProduks = new TableInfo("produks", _columnsProduks, _foreignKeysProduks, _indicesProduks);
        final TableInfo _existingProduks = TableInfo.read(db, "produks");
        if (!_infoProduks.equals(_existingProduks)) {
          return new RoomOpenHelper.ValidationResult(false, "produks(com.rentopia.app.data.local.entity.Produk).\n"
                  + " Expected:\n" + _infoProduks + "\n"
                  + " Found:\n" + _existingProduks);
        }
        final HashMap<String, TableInfo.Column> _columnsCarts = new HashMap<String, TableInfo.Column>(2);
        _columnsCarts.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarts.put("user_id", new TableInfo.Column("user_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCarts = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysCarts.add(new TableInfo.ForeignKey("users", "CASCADE", "NO ACTION", Arrays.asList("user_id"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesCarts = new HashSet<TableInfo.Index>(1);
        _indicesCarts.add(new TableInfo.Index("index_carts_user_id", false, Arrays.asList("user_id"), Arrays.asList("ASC")));
        final TableInfo _infoCarts = new TableInfo("carts", _columnsCarts, _foreignKeysCarts, _indicesCarts);
        final TableInfo _existingCarts = TableInfo.read(db, "carts");
        if (!_infoCarts.equals(_existingCarts)) {
          return new RoomOpenHelper.ValidationResult(false, "carts(com.rentopia.app.data.local.entity.Cart).\n"
                  + " Expected:\n" + _infoCarts + "\n"
                  + " Found:\n" + _existingCarts);
        }
        final HashMap<String, TableInfo.Column> _columnsCartItems = new HashMap<String, TableInfo.Column>(4);
        _columnsCartItems.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCartItems.put("cart_id", new TableInfo.Column("cart_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCartItems.put("product_id", new TableInfo.Column("product_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCartItems.put("qty", new TableInfo.Column("qty", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCartItems = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysCartItems.add(new TableInfo.ForeignKey("carts", "CASCADE", "NO ACTION", Arrays.asList("cart_id"), Arrays.asList("id")));
        _foreignKeysCartItems.add(new TableInfo.ForeignKey("produks", "CASCADE", "NO ACTION", Arrays.asList("product_id"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesCartItems = new HashSet<TableInfo.Index>(2);
        _indicesCartItems.add(new TableInfo.Index("index_cart_items_cart_id", false, Arrays.asList("cart_id"), Arrays.asList("ASC")));
        _indicesCartItems.add(new TableInfo.Index("index_cart_items_product_id", false, Arrays.asList("product_id"), Arrays.asList("ASC")));
        final TableInfo _infoCartItems = new TableInfo("cart_items", _columnsCartItems, _foreignKeysCartItems, _indicesCartItems);
        final TableInfo _existingCartItems = TableInfo.read(db, "cart_items");
        if (!_infoCartItems.equals(_existingCartItems)) {
          return new RoomOpenHelper.ValidationResult(false, "cart_items(com.rentopia.app.data.local.entity.CartItem).\n"
                  + " Expected:\n" + _infoCartItems + "\n"
                  + " Found:\n" + _existingCartItems);
        }
        final HashMap<String, TableInfo.Column> _columnsPeminjamans = new HashMap<String, TableInfo.Column>(5);
        _columnsPeminjamans.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPeminjamans.put("user_id", new TableInfo.Column("user_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPeminjamans.put("tanggal_pinjam", new TableInfo.Column("tanggal_pinjam", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPeminjamans.put("tanggal_kembali", new TableInfo.Column("tanggal_kembali", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPeminjamans.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPeminjamans = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysPeminjamans.add(new TableInfo.ForeignKey("users", "CASCADE", "NO ACTION", Arrays.asList("user_id"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesPeminjamans = new HashSet<TableInfo.Index>(1);
        _indicesPeminjamans.add(new TableInfo.Index("index_peminjamans_user_id", false, Arrays.asList("user_id"), Arrays.asList("ASC")));
        final TableInfo _infoPeminjamans = new TableInfo("peminjamans", _columnsPeminjamans, _foreignKeysPeminjamans, _indicesPeminjamans);
        final TableInfo _existingPeminjamans = TableInfo.read(db, "peminjamans");
        if (!_infoPeminjamans.equals(_existingPeminjamans)) {
          return new RoomOpenHelper.ValidationResult(false, "peminjamans(com.rentopia.app.data.local.entity.Peminjaman).\n"
                  + " Expected:\n" + _infoPeminjamans + "\n"
                  + " Found:\n" + _existingPeminjamans);
        }
        final HashMap<String, TableInfo.Column> _columnsDetailPeminjamans = new HashMap<String, TableInfo.Column>(5);
        _columnsDetailPeminjamans.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetailPeminjamans.put("peminjaman_id", new TableInfo.Column("peminjaman_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetailPeminjamans.put("product_id", new TableInfo.Column("product_id", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetailPeminjamans.put("harga_sewa", new TableInfo.Column("harga_sewa", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetailPeminjamans.put("qty", new TableInfo.Column("qty", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDetailPeminjamans = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysDetailPeminjamans.add(new TableInfo.ForeignKey("peminjamans", "CASCADE", "NO ACTION", Arrays.asList("peminjaman_id"), Arrays.asList("id")));
        _foreignKeysDetailPeminjamans.add(new TableInfo.ForeignKey("produks", "CASCADE", "NO ACTION", Arrays.asList("product_id"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesDetailPeminjamans = new HashSet<TableInfo.Index>(2);
        _indicesDetailPeminjamans.add(new TableInfo.Index("index_detail_peminjamans_peminjaman_id", false, Arrays.asList("peminjaman_id"), Arrays.asList("ASC")));
        _indicesDetailPeminjamans.add(new TableInfo.Index("index_detail_peminjamans_product_id", false, Arrays.asList("product_id"), Arrays.asList("ASC")));
        final TableInfo _infoDetailPeminjamans = new TableInfo("detail_peminjamans", _columnsDetailPeminjamans, _foreignKeysDetailPeminjamans, _indicesDetailPeminjamans);
        final TableInfo _existingDetailPeminjamans = TableInfo.read(db, "detail_peminjamans");
        if (!_infoDetailPeminjamans.equals(_existingDetailPeminjamans)) {
          return new RoomOpenHelper.ValidationResult(false, "detail_peminjamans(com.rentopia.app.data.local.entity.DetailPeminjaman).\n"
                  + " Expected:\n" + _infoDetailPeminjamans + "\n"
                  + " Found:\n" + _existingDetailPeminjamans);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "e0f8073b5392d45d60b42c4e31aa8f05", "538342bba4743c14c51c8472ff39d184");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "users","produks","carts","cart_items","peminjamans","detail_peminjamans");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `users`");
      _db.execSQL("DELETE FROM `produks`");
      _db.execSQL("DELETE FROM `carts`");
      _db.execSQL("DELETE FROM `cart_items`");
      _db.execSQL("DELETE FROM `peminjamans`");
      _db.execSQL("DELETE FROM `detail_peminjamans`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(AppDao.class, AppDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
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
  public AppDao appDao() {
    if (_appDao != null) {
      return _appDao;
    } else {
      synchronized(this) {
        if(_appDao == null) {
          _appDao = new AppDao_Impl(this);
        }
        return _appDao;
      }
    }
  }
}
