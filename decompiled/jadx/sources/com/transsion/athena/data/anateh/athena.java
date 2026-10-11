package com.transsion.athena.data.anateh;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.cloud.config.utils.CommonUtils;
import com.transsion.api.gateway.utils.SafeStringUtils;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.data.anateh.anehat;
import com.transsion.athena.taaneh.aethna;
import java.io.File;

/* compiled from: source */
public class athena extends SQLiteOpenHelper {

    /* renamed from: a  reason: collision with root package name */
    private static final String f51978a;

    /* renamed from: b  reason: collision with root package name */
    private static final String f51979b = ("CREATE TABLE " + anehat.athena.TID_CONFIG.a() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, " + "tid" + " INTEGER NOT NULL UNIQUE," + "ev" + " TEXT," + "pt" + " INTEGER DEFAULT 0," + "cf" + " TEXT," + "ext" + " TEXT)");

    /* renamed from: c  reason: collision with root package name */
    private static final String f51980c = ("CREATE TABLE " + anehat.athena.APPID_CONFIG.a() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, " + SafeStringUtils.SP_APPID + " INTEGER NOT NULL UNIQUE," + "base" + " TEXT," + "cfg" + " TEXT," + CommonUtils.PARAM_UID + " TEXT," + "try" + " INTEGER DEFAULT 0," + "date" + " TEXT," + "cnt" + " INTEGER DEFAULT 0," + "ext" + " TEXT)");

    /* renamed from: d  reason: collision with root package name */
    private static final String f51981d;

    /* renamed from: e  reason: collision with root package name */
    private static final String f51982e;

    /* renamed from: f  reason: collision with root package name */
    private static final String f51983f;

    /* renamed from: g  reason: collision with root package name */
    private static final String f51984g;

    /* renamed from: h  reason: collision with root package name */
    private static final String f51985h;

    /* renamed from: i  reason: collision with root package name */
    private static final String f51986i;

    /* renamed from: j  reason: collision with root package name */
    private final File f51987j;

    static {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("CREATE TABLE ");
        anehat.athena athena = anehat.athena.EVENTS;
        sb2.append(athena.a());
        sb2.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, ");
        sb2.append("tid");
        sb2.append(" INTEGER NOT NULL,");
        sb2.append(NotificationCompat.CATEGORY_EVENT);
        sb2.append(" TEXT NOT NULL,");
        sb2.append("et");
        sb2.append(" INTEGER NOT NULL,");
        sb2.append("pi");
        sb2.append(" INTEGER NOT NULL,");
        sb2.append("created_at");
        sb2.append(" INTEGER NOT NULL,");
        sb2.append(CommonUtils.PARAM_UID);
        sb2.append(" TEXT,");
        sb2.append("ext");
        sb2.append(" TEXT,");
        sb2.append("er_ts");
        sb2.append(" INTEGER DEFAULT 0,");
        sb2.append("boot_id");
        sb2.append(" TEXT)");
        f51978a = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append("ALTER TABLE ");
        sb3.append(athena.a());
        sb3.append(" ADD COLUMN ");
        sb3.append(CommonUtils.PARAM_UID);
        sb3.append(" TEXT");
        f51981d = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        sb4.append("ALTER TABLE ");
        sb4.append(athena.a());
        sb4.append(" ADD COLUMN ");
        sb4.append("ext");
        sb4.append(" TEXT");
        f51982e = sb4.toString();
        f51983f = "ALTER TABLE " + athena.a() + " ADD COLUMN " + "er_ts" + " INTEGER";
        f51984g = "ALTER TABLE " + athena.a() + " ADD COLUMN " + "boot_id" + " TEXT";
        f51985h = "CREATE INDEX IF NOT EXISTS t_idx ON " + athena.a() + " (" + "tid" + "," + "created_at" + ")";
        StringBuilder sb5 = new StringBuilder();
        sb5.append("DROP TABLE ");
        sb5.append(athena.a());
        f51986i = sb5.toString();
    }

    athena(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 6);
        this.f51987j = context.getDatabasePath(str);
    }

    public void a() {
        close();
        if (this.f51987j.delete()) {
            aethna.a("mDatabaseFile deleted");
        }
    }

    public boolean b() {
        if (!this.f51987j.exists() || this.f51987j.length() <= ((long) ehanat.k())) {
            return false;
        }
        return true;
    }

    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        super.onConfigure(sQLiteDatabase);
        sQLiteDatabase.enableWriteAheadLogging();
        Cursor cursor = null;
        try {
            cursor = sQLiteDatabase.rawQuery("PRAGMA mmap_size=0;", (String[]) null);
            cursor.moveToFirst();
            cursor.close();
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        aethna.a("Creating a new Athena DB");
        try {
            sQLiteDatabase.beginTransaction();
            sQLiteDatabase.execSQL(f51978a);
            sQLiteDatabase.execSQL(f51985h);
            sQLiteDatabase.execSQL(f51979b);
            sQLiteDatabase.execSQL(f51980c);
            sQLiteDatabase.setTransactionSuccessful();
        } catch (Exception e11) {
            aethna.a(Log.getStackTraceString(e11));
        } catch (Throwable th2) {
            sQLiteDatabase.endTransaction();
            throw th2;
        }
        sQLiteDatabase.endTransaction();
    }

    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        aethna.a("Upgrading app, replacing Athena DB oldVersion = " + i11);
        try {
            sQLiteDatabase.beginTransaction();
            if (i11 < 4) {
                sQLiteDatabase.execSQL(f51979b);
                sQLiteDatabase.execSQL(f51980c);
            }
            if (i11 < 3) {
                try {
                    sQLiteDatabase.execSQL(f51981d);
                } catch (SQLiteException e11) {
                    aethna.b(Log.getStackTraceString(e11));
                    sQLiteDatabase.execSQL(f51986i);
                    sQLiteDatabase.execSQL(f51978a);
                }
            }
            if (i11 < 5) {
                sQLiteDatabase.execSQL(f51982e);
            }
            if (i11 < 6) {
                sQLiteDatabase.execSQL(f51983f);
                sQLiteDatabase.execSQL(f51984g);
            }
            sQLiteDatabase.setTransactionSuccessful();
        } catch (Exception e12) {
            aethna.b(Log.getStackTraceString(e12));
        } catch (Throwable th2) {
            sQLiteDatabase.endTransaction();
            throw th2;
        }
        sQLiteDatabase.endTransaction();
    }

    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
    }
}
