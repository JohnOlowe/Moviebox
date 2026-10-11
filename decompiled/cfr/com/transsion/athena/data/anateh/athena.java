/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.data.anateh;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.data.anateh.anehat$athena;
import com.transsion.athena.taaneh.aethna;
import java.io.File;

public class athena
extends SQLiteOpenHelper {
    private static final String a;
    private static final String b;
    private static final String c;
    private static final String d;
    private static final String e;
    private static final String f;
    private static final String g;
    private static final String h;
    private static final String i;
    private final File j;

    static {
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "CREATE TABLE ";
        stringBuilder.append(string2);
        anehat$athena anehat$athena = anehat$athena.a;
        String string3 = anehat$athena.a();
        stringBuilder.append(string3);
        string3 = " (_id INTEGER PRIMARY KEY AUTOINCREMENT, ";
        stringBuilder.append(string3);
        String string4 = "tid";
        stringBuilder.append(string4);
        String string5 = " INTEGER NOT NULL,";
        stringBuilder.append(string5);
        stringBuilder.append("event");
        stringBuilder.append(" TEXT NOT NULL,");
        stringBuilder.append("et");
        stringBuilder.append(string5);
        stringBuilder.append("pi");
        stringBuilder.append(string5);
        String string6 = "created_at";
        stringBuilder.append(string6);
        stringBuilder.append(string5);
        string5 = "uid";
        stringBuilder.append(string5);
        String string7 = " TEXT,";
        stringBuilder.append(string7);
        String string8 = "ext";
        stringBuilder.append(string8);
        stringBuilder.append(string7);
        String string9 = "er_ts";
        stringBuilder.append(string9);
        String string10 = " INTEGER DEFAULT 0,";
        stringBuilder.append(string10);
        String string11 = "boot_id";
        stringBuilder.append(string11);
        String string12 = " TEXT)";
        stringBuilder.append(string12);
        a = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        String string13 = anehat$athena.c.a();
        stringBuilder.append(string13);
        stringBuilder.append(string3);
        stringBuilder.append(string4);
        string13 = " INTEGER NOT NULL UNIQUE,";
        stringBuilder.append(string13);
        stringBuilder.append("ev");
        stringBuilder.append(string7);
        stringBuilder.append("pt");
        stringBuilder.append(string10);
        stringBuilder.append("cf");
        stringBuilder.append(string7);
        stringBuilder.append(string8);
        stringBuilder.append(string12);
        b = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        string2 = anehat$athena.d.a();
        stringBuilder.append(string2);
        stringBuilder.append(string3);
        stringBuilder.append("appid");
        stringBuilder.append(string13);
        stringBuilder.append("base");
        stringBuilder.append(string7);
        stringBuilder.append("cfg");
        stringBuilder.append(string7);
        stringBuilder.append(string5);
        stringBuilder.append(string7);
        stringBuilder.append("try");
        stringBuilder.append(string10);
        stringBuilder.append("date");
        stringBuilder.append(string7);
        stringBuilder.append("cnt");
        stringBuilder.append(string10);
        stringBuilder.append(string8);
        stringBuilder.append(string12);
        c = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        string2 = "ALTER TABLE ";
        stringBuilder.append(string2);
        string3 = anehat$athena.a();
        stringBuilder.append(string3);
        string3 = " ADD COLUMN ";
        stringBuilder.append(string3);
        stringBuilder.append(string5);
        string5 = " TEXT";
        stringBuilder.append(string5);
        d = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        string7 = anehat$athena.a();
        stringBuilder.append(string7);
        stringBuilder.append(string3);
        stringBuilder.append(string8);
        stringBuilder.append(string5);
        e = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        string7 = anehat$athena.a();
        stringBuilder.append(string7);
        stringBuilder.append(string3);
        stringBuilder.append(string9);
        stringBuilder.append(" INTEGER");
        f = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        string2 = anehat$athena.a();
        stringBuilder.append(string2);
        stringBuilder.append(string3);
        stringBuilder.append(string11);
        stringBuilder.append(string5);
        g = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append("CREATE INDEX IF NOT EXISTS t_idx ON ");
        string2 = anehat$athena.a();
        stringBuilder.append(string2);
        stringBuilder.append(" (");
        stringBuilder.append(string4);
        stringBuilder.append(",");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        h = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append("DROP TABLE ");
        string2 = anehat$athena.a();
        stringBuilder.append(string2);
        i = stringBuilder.toString();
    }

    athena(Context object, String string2) {
        super((Context)object, string2, null, 6);
        this.j = object = ((Context)object).getDatabasePath(string2);
    }

    public void a() {
        this.close();
        Object object = this.j;
        boolean bl = ((File)object).delete();
        if (bl) {
            object = "mDatabaseFile deleted";
            aethna.a((String)object);
        }
    }

    public boolean b() {
        long l8;
        long l9;
        long l10;
        File file = this.j;
        int n8 = file.exists();
        boolean bl = false;
        if (n8 != 0 && (n8 = (l10 = (l9 = (file = this.j).length()) - (l8 = (long)ehanat.k())) == 0L ? 0 : (l10 < 0L ? -1 : 1)) > 0) {
            bl = true;
        }
        return bl;
    }

    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        super.onConfigure(sQLiteDatabase);
        sQLiteDatabase.enableWriteAheadLogging();
        Cursor cursor = null;
        String string2 = "PRAGMA mmap_size=0;";
        try {
            cursor = sQLiteDatabase.rawQuery(string2, null);
        }
        catch (Throwable throwable) {
            if (cursor != null) {
                cursor.close();
            }
            throw throwable;
        }
        cursor.moveToFirst();
        cursor.close();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        Throwable throwable2;
        block4: {
            String string2 = "Creating a new Athena DB";
            aethna.a(string2);
            try {
                try {
                    sQLiteDatabase.beginTransaction();
                    string2 = a;
                    sQLiteDatabase.execSQL(string2);
                    string2 = h;
                    sQLiteDatabase.execSQL(string2);
                    string2 = b;
                    sQLiteDatabase.execSQL(string2);
                    string2 = c;
                    sQLiteDatabase.execSQL(string2);
                    sQLiteDatabase.setTransactionSuccessful();
                }
                catch (Exception exception) {
                    String string3 = Log.getStackTraceString(exception);
                    aethna.a(string3);
                }
            }
            catch (Throwable throwable2) {
                break block4;
            }
            sQLiteDatabase.endTransaction();
            return;
        }
        sQLiteDatabase.endTransaction();
        throw throwable2;
    }

    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int n8, int n9) {
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive exception aggregation
     */
    public void onUpgrade(SQLiteDatabase var1_1, int var2_2, int var3_3) {
        block8: {
            block12: {
                block9: {
                    block11: {
                        block10: {
                            block14: {
                                block13: {
                                    var4_4 /* !! */  = new StringBuilder();
                                    var5_5 = "Upgrading app, replacing Athena DB oldVersion = ";
                                    var4_4 /* !! */ .append(var5_5);
                                    var4_4 /* !! */ .append(var2_2);
                                    var4_4 /* !! */  = var4_4 /* !! */ .toString();
                                    aethna.a((String)var4_4 /* !! */ );
                                    var1_1.beginTransaction();
                                    var3_3 = 4;
                                    if (var2_2 >= var3_3) break block13;
                                    var4_4 /* !! */  = athena.b;
                                    var1_1.execSQL((String)var4_4 /* !! */ );
                                    var4_4 /* !! */  = athena.c;
                                    var1_1.execSQL((String)var4_4 /* !! */ );
                                    break block13;
                                    catch (Throwable var6_6) {
                                        break block8;
                                    }
                                    catch (Exception var6_7) {
                                        break block9;
                                    }
                                }
                                if (var2_2 >= (var3_3 = 3)) ** GOTO lbl31
                                var4_4 /* !! */  = athena.d;
                                var1_1.execSQL((String)var4_4 /* !! */ );
                                break block14;
                                catch (SQLiteException var6_8) {
                                    break block10;
                                }
                            }
                            if (var2_2 < (var3_3 = 5)) {
                                var4_4 /* !! */  = athena.e;
                                var1_1.execSQL((String)var4_4 /* !! */ );
                            }
                            if (var2_2 < (var3_3 = 6)) {
                                var6_9 = athena.f;
                                var1_1.execSQL(var6_9);
                                var6_9 = athena.g;
                                var1_1.execSQL(var6_9);
                            }
                            break block11;
                        }
                        var6_10 = Log.getStackTraceString(var6_8);
                        aethna.b(var6_10);
                        var6_10 = athena.i;
                        var1_1.execSQL(var6_10);
                        var6_10 = athena.a;
                        var1_1.execSQL(var6_10);
                    }
                    var1_1.setTransactionSuccessful();
                    break block12;
                }
                var6_11 = Log.getStackTraceString(var6_7);
                aethna.b(var6_11);
            }
            var1_1.endTransaction();
            return;
        }
        var1_1.endTransaction();
        throw var6_6;
    }
}

