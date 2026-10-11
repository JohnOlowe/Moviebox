/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.data.anateh;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.transsion.athena.config.data.model.TidConfigBean;
import com.transsion.athena.config.data.model.aatnhe;
import com.transsion.athena.data.AppIdData;
import com.transsion.athena.data.Track;
import com.transsion.athena.data.anateh.anehat$athena;
import com.transsion.athena.data.anateh.athena;
import com.transsion.athena.data.anateh.enatha;
import com.transsion.athena.taaneh.aethna;
import com.transsion.ga.anateh;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class anehat {
    private static volatile anehat a;
    private athena b;
    private Context c;

    private anehat(Context object) {
        this.c = object;
        String string2 = "athena.db";
        athena athena2 = new athena((Context)object, string2);
        try {
            this.b = athena2;
        }
        catch (Exception exception) {
            object = exception.getMessage();
            aethna.b((String)object);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static anehat a(Context object) {
        Class<anehat> clazz = anehat.class;
        synchronized (clazz) {
            Throwable throwable2;
            block9: {
                try {
                    Object object2 = a;
                    if (object2 != null) return a;
                    object2 = anehat.class;
                    synchronized (object2) {
                    }
                }
                catch (Throwable throwable2) {
                    break block9;
                }
                {
                    Throwable throwable32;
                    block8: {
                        try {
                            anehat anehat2 = a;
                            if (anehat2 != null) return a;
                            a = anehat2 = new anehat((Context)object);
                        }
                        catch (Throwable throwable32) {
                            break block8;
                        }
                        return a;
                    }
                    throw throwable32;
                }
            }
            throw throwable2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(SQLiteException object) {
        Exception exception2;
        boolean bl = object instanceof SQLiteFullException;
        if (bl) {
            try {
                object = this.b;
                ((SQLiteOpenHelper)object).close();
                return;
            }
            catch (Exception exception2) {}
        } else {
            object = this.b;
            ((SQLiteOpenHelper)object).close();
            object = this.b;
            ((athena)object).a();
            return;
        }
        exception2.printStackTrace();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private SQLiteDatabase b() {
        SQLiteException sQLiteException2;
        block3: {
            Object object;
            block2: {
                try {
                    object = this.c;
                    String string2 = "athena.db";
                    object = ((Context)object).getDatabasePath(string2);
                    boolean bl = ((File)object).exists();
                    if (bl) break block2;
                    object = this.b;
                    ((SQLiteOpenHelper)object).close();
                }
                catch (SQLiteException sQLiteException2) {
                    break block3;
                }
            }
            object = this.b;
            return ((SQLiteOpenHelper)object).getWritableDatabase();
        }
        aethna.b(Log.getStackTraceString(sQLiteException2));
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int a(anehat$athena object, int n8, enatha object2) {
        Throwable throwable2;
        Cursor cursor;
        block11: {
            SQLiteException sQLiteException2;
            int n9;
            block10: {
                CharSequence charSequence = "_id";
                object = ((anehat$athena)((Object)object)).a();
                LongSparseArray<Object> longSparseArray = new LongSparseArray<Object>();
                cursor = null;
                try {
                    SQLiteDatabase sQLiteDatabase = this.b();
                    String string2 = null;
                    if (sQLiteDatabase == null) {
                        return 0;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    String string3 = "SELECT _id,tid FROM ";
                    stringBuilder.append(string3);
                    stringBuilder.append((String)object);
                    string3 = " ORDER BY ";
                    stringBuilder.append(string3);
                    stringBuilder.append((String)charSequence);
                    string3 = " LIMIT ";
                    stringBuilder.append(string3);
                    stringBuilder.append(n8);
                    Object object3 = stringBuilder.toString();
                    cursor = sQLiteDatabase.rawQuery((String)object3, null);
                    long l8 = 0L;
                    while (true) {
                        boolean bl;
                        object3 = "tid";
                        if (cursor == null || !(bl = cursor.moveToNext())) break;
                        n8 = cursor.getColumnIndex((String)object3);
                        l8 = cursor.getLong(n8);
                        object3 = 0;
                        object3 = longSparseArray.get(l8, object3);
                        object3 = (Integer)object3;
                        n8 = (Integer)object3 + 1;
                        object3 = n8;
                        longSparseArray.put(l8, object3);
                        n8 = cursor.getColumnIndex((String)charSequence);
                        l8 = cursor.getLong(n8);
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    charSequence = new StringBuilder();
                    string2 = "_id<=";
                    ((StringBuilder)charSequence).append(string2);
                    ((StringBuilder)charSequence).append(l8);
                    string2 = " AND CAST(";
                    ((StringBuilder)charSequence).append(string2);
                    ((StringBuilder)charSequence).append((String)object3);
                    object3 = " AS TEXT) NOT LIKE ?";
                    ((StringBuilder)charSequence).append((String)object3);
                    object3 = ((StringBuilder)charSequence).toString();
                    charSequence = "9999%";
                    charSequence = new String[]{charSequence};
                    n9 = sQLiteDatabase.delete((String)object, (String)object3, (String[])charSequence);
                    if (object2 != null && (n8 = longSparseArray.size()) > 0) {
                        object3 = longSparseArray.toString();
                        object2.a(object3);
                    }
                    if (cursor == null) break block10;
                }
                catch (Throwable throwable2) {
                    break block11;
                }
                catch (SQLiteException sQLiteException2) {}
                cursor.close();
            }
            return n9;
            Object object4 = Log.getStackTraceString(sQLiteException2);
            aethna.b((String)object4);
            if (cursor != null) {
                cursor.close();
            }
            this.a(sQLiteException2);
            object2 = "cleanupEvents_oom_sql";
            object4 = new anateh((String)object2, sQLiteException2);
            throw object4;
        }
        if (cursor != null) {
            cursor.close();
        }
        throw throwable2;
    }

    /*
     * Exception decompiling
     */
    public int a(anehat$athena var1_1, Track var2_2, int var3_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 20[TRYBLOCK] [65, 64, 63 : 412->415)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    public com.transsion.athena.data.anehat a(anehat$athena var1_1, long var2_2, long var4_3, String var6_4, int var7_5, int var8_6) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 49[TRYBLOCK] [155, 154, 153 : 708->715)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List a(anehat$athena object) {
        Throwable throwable2;
        Cursor cursor;
        block9: {
            SQLiteException sQLiteException2;
            Object object2;
            block8: {
                object = ((anehat$athena)((Object)object)).a();
                object2 = new ArrayList();
                cursor = null;
                try {
                    boolean bl;
                    Object object3 = this.b();
                    if (object3 == null) {
                        return object2;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    String string2 = "SELECT * FROM ";
                    stringBuilder.append(string2);
                    stringBuilder.append((String)object);
                    object = stringBuilder.toString();
                    cursor = ((SQLiteDatabase)object3).rawQuery((String)object, null);
                    while (cursor != null && (bl = cursor.moveToNext())) {
                        object = new AppIdData();
                        object3 = "appid";
                        int n8 = cursor.getColumnIndex((String)object3);
                        ((AppIdData)object).a = n8 = cursor.getInt(n8);
                        object3 = "base";
                        n8 = cursor.getColumnIndex((String)object3);
                        ((AppIdData)object).b = object3 = cursor.getString(n8);
                        object3 = "uid";
                        n8 = cursor.getColumnIndex((String)object3);
                        ((AppIdData)object).c = object3 = cursor.getString(n8);
                        object3 = "try";
                        n8 = cursor.getColumnIndex((String)object3);
                        ((AppIdData)object).d = n8 = cursor.getInt(n8);
                        ((ArrayList)object2).add(object);
                    }
                    if (cursor == null) break block8;
                }
                catch (Throwable throwable2) {
                    break block9;
                }
                catch (SQLiteException sQLiteException2) {}
                cursor.close();
            }
            return object2;
            {
                object2 = Log.getStackTraceString(sQLiteException2);
                aethna.b((String)object2);
                if (cursor != null) {
                    cursor.close();
                }
                this.a(sQLiteException2);
                String string3 = "getAppIdList_sql";
                object2 = new anateh(string3, sQLiteException2);
                throw object2;
            }
        }
        if (cursor != null) {
            cursor.close();
        }
        throw throwable2;
    }

    public void a() {
        Object object = "deleteDB";
        aethna.a((String)object);
        object = this.b;
        try {
            ((athena)object).a();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(anehat$athena var1_1, com.transsion.athena.config.data.model.athena var2_8, boolean var3_10) {
        block25: {
            block28: {
                block26: {
                    block29: {
                        block27: {
                            block23: {
                                block24: {
                                    var4_11 = "ext";
                                    var1_1 = var1_1.a();
                                    var5_12 = null;
                                    try {
                                        var6_13 = this.b();
                                        if (var6_13 != null) break block23;
                                        if (var6_13 == null) break block24;
                                    }
                                    catch (Throwable var1_4) {
                                        var6_13 = null;
                                        break block25;
                                    }
                                    catch (SQLiteException var1_5) {
                                        var2_8 = null;
                                        var6_13 = null;
                                        break block26;
                                    }
                                    var6_13.endTransaction();
                                }
                                return;
                            }
                            try {
                                var6_13.beginTransaction();
                                var7_14 = new ContentValues();
                                var8_15 = "cfg";
                                var9_16 = var2_8.m();
                                var7_14.put((String)var8_15, (String)var9_16);
                                var8_15 = new StringBuilder();
                                var9_16 = "appid=";
                                var8_15.append((String)var9_16);
                                var10_17 = var2_8.b();
                                var8_15.append(var10_17);
                                var8_15 = var8_15.toString();
                                var6_13.update((String)var1_1, var7_14, (String)var8_15, null);
                                if (!var3_10) break block27;
                                var1_1 = anehat$athena.c;
                                var1_1 = var1_1.a();
                                var11_18 = "CAST(tid AS TEXT) LIKE ?";
                                var8_15 = new StringBuilder();
                                var10_17 = var2_8.b();
                                var8_15.append(var10_17);
                                var9_16 = "%";
                                var8_15.append((String)var9_16);
                                var8_15 = var8_15.toString();
                                var8_15 = new String[]{var8_15};
                                var6_13.delete((String)var1_1, (String)var11_18, (String[])var8_15);
                                var1_1 = var2_8.j();
                                var11_18 = new HashMap<Object, Object>();
                                var1_1 = var1_1.iterator();
                                while (true) {
                                    var12_19 = var1_1.hasNext();
                                    var9_16 = "tid";
                                    if (var12_19 != 0) {
                                        var8_15 = var1_1.next();
                                        var8_15 = (TidConfigBean)var8_15;
                                        var13_20 = var8_15.getTidConfig();
                                        var7_14.clear();
                                        var14_21 = var8_15.getTid();
                                        var16_22 = var14_21;
                                        var7_14.put((String)var9_16, (Long)var16_22);
                                        var9_16 = "ev";
                                        var16_22 = var8_15.getEvent();
                                        var7_14.put((String)var9_16, (String)var16_22);
                                        var9_16 = "pt";
                                        var14_21 = var13_20.j();
                                        var16_22 = var14_21;
                                        var7_14.put((String)var9_16, (Long)var16_22);
                                        var9_16 = "cf";
                                        var13_20 = var13_20.o();
                                        var7_14.put((String)var9_16, (String)var13_20);
                                        var9_16 = anehat$athena.c;
                                        var9_16 = var9_16.a();
                                        var6_13.insert((String)var9_16, null, var7_14);
                                        var9_16 = var8_15.getEvent();
                                        if (var9_16 == null) continue;
                                        var9_16 = var8_15.getEvent();
                                        var17_23 = var8_15.getTid();
                                        var8_15 = var17_23;
                                        var11_18.put(var9_16, var8_15);
                                        continue;
                                    }
                                    break;
                                }
                            }
                            catch (Throwable var1_2) {
                                break block25;
                            }
                            catch (SQLiteException var1_3) {
                                var2_8 = null;
                                break block26;
                            }
                            var1_1 = new StringBuilder();
                            var8_15 = "SELECT DISTINCT ext FROM ";
                            var1_1.append((String)var8_15);
                            var8_15 = anehat$athena.a;
                            var8_15 = var8_15.a();
                            var1_1.append((String)var8_15);
                            var8_15 = " WHERE ";
                            var1_1.append((String)var8_15);
                            var1_1.append((String)var9_16);
                            var8_15 = "=";
                            var1_1.append((String)var8_15);
                            var12_19 = var2_8.b();
                            var1_1.append(var12_19);
                            var1_1 = var1_1.toString();
                            var1_1 = var6_13.rawQuery((String)var1_1, null);
                            while (var1_1 != null) {
                                try {
                                    var12_19 = (int)var1_1.moveToNext();
                                    if (var12_19 == 0) break;
                                    var12_19 = var1_1.getColumnIndex(var4_11);
                                    var8_15 = var1_1.getString(var12_19);
                                    var19_24 = var11_18.containsKey(var8_15);
                                    if (!var19_24) continue;
                                    var7_14.clear();
                                    var13_20 = var11_18.get(var8_15);
                                    var13_20 = (Long)var13_20;
                                    var7_14.put((String)var9_16, (Long)var13_20);
                                    var13_20 = anehat$athena.a;
                                    var13_20 = var13_20.a();
                                    var16_22 = new StringBuilder();
                                    var20_25 = "tid=";
                                    var16_22.append(var20_25);
                                    var21_26 = var2_8.b();
                                    var16_22.append(var21_26);
                                    var20_25 = " AND ";
                                    var16_22.append(var20_25);
                                    var16_22.append(var4_11);
                                    var20_25 = "=?";
                                    var16_22.append(var20_25);
                                    var16_22 = var16_22.toString();
                                    var8_15 = new String[]{var8_15};
                                    var6_13.update((String)var13_20, var7_14, (String)var16_22, (String[])var8_15);
                                }
                                catch (Throwable var2_9) {
                                    var5_12 = var1_1;
                                    var1_1 = var2_9;
                                    break block25;
                                }
                                catch (SQLiteException var22_27) {
                                    var2_8 = var1_1;
                                    var1_1 = var22_27;
                                    break block26;
                                }
                            }
                            if (var1_1 != null) {
                                var1_1.close();
                            }
                            break block29;
                        }
                        var1_1 = null;
                    }
                    var6_13.setTransactionSuccessful();
                    if (var1_1 != null) {
                        var1_1.close();
                    }
                    var6_13.endTransaction();
                    return;
                }
                try {
                    var11_18 = Log.getStackTraceString((Throwable)var1_1);
                    aethna.b((String)var11_18);
                    if (var2_8 == null) break block28;
                    var2_8.close();
                }
                catch (Throwable var1_6) lbl-1000:
                // 2 sources

                {
                    while (true) {
                        var5_12 = var2_8;
                        break block25;
                        break;
                    }
                }
            }
            if (var6_13 != null) {
                var6_13.endTransaction();
            } else {
                var5_12 = var6_13;
            }
            try {
                this.a((SQLiteException)var1_1);
                var4_11 = "updateAppConfig_sql";
                var11_18 = new HashMap<Object, Object>(var4_11, (Throwable)var1_1);
                throw var11_18;
            }
            catch (Throwable var1_7) {
                var6_13 = var5_12;
                ** continue;
            }
        }
        if (var5_12 != null) {
            var5_12.close();
        }
        if (var6_13 != null) {
            var6_13.endTransaction();
        }
        throw var1_1;
    }

    public void a(anehat$athena object, AppIdData object2) {
        SQLiteException sQLiteException2;
        block16: {
            block15: {
                SQLiteDatabase sQLiteDatabase;
                block14: {
                    object = object.a();
                    try {
                        sQLiteDatabase = this.b();
                        if (sQLiteDatabase != null) break block14;
                        return;
                    }
                    catch (SQLiteException sQLiteException2) {}
                }
                ContentValues contentValues = new ContentValues();
                CharSequence charSequence = "appid";
                int n8 = ((AppIdData)object2).a;
                Object object3 = n8;
                contentValues.put((String)charSequence, (Integer)object3);
                charSequence = "base";
                object3 = ((AppIdData)object2).b;
                contentValues.put((String)charSequence, (String)object3);
                charSequence = new StringBuilder();
                object3 = "appid=";
                ((StringBuilder)charSequence).append((String)object3);
                int n9 = ((AppIdData)object2).a;
                ((StringBuilder)charSequence).append(n9);
                object2 = ((StringBuilder)charSequence).toString();
                charSequence = null;
                n9 = sQLiteDatabase.update((String)object, contentValues, (String)object2, null);
                n8 = 1;
                if (n9 == n8) break block15;
                sQLiteDatabase.insert((String)object, null, contentValues);
                break block16;
            }
            return;
        }
        aethna.b(Log.getStackTraceString(sQLiteException2));
        this.a(sQLiteException2);
        object2 = new anateh("addAppId_sql", sQLiteException2);
        throw object2;
    }

    public void a(anehat$athena object, String object2, long l8) {
        SQLiteDatabase sQLiteDatabase;
        String string2;
        block20: {
            string2 = "boot_id";
            object = object.a();
            try {
                sQLiteDatabase = this.b();
                if (sQLiteDatabase != null) break block20;
                return;
            }
            catch (SQLiteException sQLiteException) {
                aethna.b(Log.getStackTraceString(sQLiteException));
                this.a(sQLiteException);
                object2 = new anateh("updateEvents_sql", sQLiteException);
                throw object2;
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "UPDATE ";
        stringBuilder.append(string3);
        stringBuilder.append((String)object);
        object = " SET ";
        stringBuilder.append((String)object);
        object = "created_at";
        stringBuilder.append((String)object);
        object = " = ";
        stringBuilder.append((String)object);
        object = "er_ts";
        stringBuilder.append((String)object);
        object = " + ";
        stringBuilder.append((String)object);
        stringBuilder.append(l8);
        object = ", ";
        stringBuilder.append((String)object);
        stringBuilder.append(string2);
        object = " = '' WHERE ";
        stringBuilder.append((String)object);
        stringBuilder.append(string2);
        object = " = '";
        stringBuilder.append((String)object);
        stringBuilder.append((String)object2);
        object = "'";
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        sQLiteDatabase.execSQL((String)object);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(anehat$athena var1_1, List var2_7) {
        block12: {
            block10: {
                block11: {
                    var1_1 = var1_1.a();
                    var3_8 = new StringBuilder();
                    var4_9 = null;
                    try {
                        var5_10 = this.b();
                        if (var5_10 != null) break block10;
                        if (var5_10 == null) break block11;
                    }
                    catch (Throwable var1_4) {
                        break block12;
                    }
                    catch (SQLiteException var1_5) {
                        var5_10 = null;
                        ** GOTO lbl-1000
                    }
                    var5_10.endTransaction();
                }
                return;
            }
            try {
                var5_10.beginTransaction();
                var6_11 = new ContentValues();
                var7_12 = "uid";
                var8_13 = "";
                var6_11.put((String)var7_12, (String)var8_13);
                var2_7 = var2_7.iterator();
                while ((var9_14 = var2_7.hasNext()) != 0) {
                    var7_12 = var2_7.next();
                    var7_12 = (AppIdData)var7_12;
                    var8_13 = anehat$athena.a;
                    var8_13 = var8_13.a();
                    var10_15 = "CAST(tid AS TEXT) LIKE ? AND uid=?";
                    var11_16 = new StringBuilder();
                    var12_17 = var7_12.a;
                    var11_16.append(var12_17);
                    var13_18 = "%";
                    var11_16.append(var13_18);
                    var11_16 = var11_16.toString();
                    var13_18 = var7_12.c;
                    var11_16 = new String[]{var11_16, var13_18};
                    var5_10.update((String)var8_13, var6_11, var10_15, var11_16);
                    var9_14 = var7_12.a;
                    var7_12 = var9_14;
                    com.transsion.athena.config.data.model.anehat.a((StringBuilder)var3_8, var7_12);
                }
            }
            catch (Throwable var1_2) {
                var4_9 = var5_10;
                break block12;
            }
            catch (SQLiteException var1_3) {
                ** GOTO lbl-1000
            }
            var2_7 = "try";
            var9_14 = 0;
            var7_12 = null;
            var7_12 = 0;
            var6_11.put((String)var2_7, (Integer)var7_12);
            var2_7 = new StringBuilder();
            var7_12 = "appid IN (";
            var2_7.append((String)var7_12);
            var3_8 = var3_8.toString();
            var2_7.append((String)var3_8);
            var3_8 = ")";
            var2_7.append((String)var3_8);
            var2_7 = var2_7.toString();
            var5_10.update((String)var1_1, var6_11, (String)var2_7, null);
            var5_10.setTransactionSuccessful();
            var5_10.endTransaction();
            return;
lbl-1000:
            // 2 sources

            {
                block13: {
                    var2_7 = Log.getStackTraceString((Throwable)var1_1);
                    aethna.b((String)var2_7);
                    if (var5_10 == null) break block13;
                    var5_10.endTransaction();
                    ** GOTO lbl-1000
                }
                var4_9 = var5_10;
            }
lbl-1000:
            // 2 sources

            {
                this.a((SQLiteException)var1_1);
                var3_8 = "updateAppIdList_sql";
                var2_7 = new anateh((String)var3_8, (Throwable)var1_1);
                throw var2_7;
            }
        }
        if (var4_9 != null) {
            var4_9.endTransaction();
        }
        throw var1_6;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(anehat$athena object, List object2, int n8) {
        SQLiteException sQLiteException2;
        block4: {
            Object object3;
            Object object4;
            object = object.a();
            CharSequence charSequence = new StringBuilder();
            try {
                boolean bl;
                object2 = object2.iterator();
                while (bl = object2.hasNext()) {
                    object4 = object2.next();
                    object4 = (AppIdData)object4;
                    int n9 = ((AppIdData)object4).a;
                    object3 = n9;
                    com.transsion.athena.config.data.model.anehat.a(charSequence, object3);
                    ((AppIdData)object4).d = n8;
                }
            }
            catch (SQLiteException sQLiteException2) {
                break block4;
            }
            object2 = this.b();
            if (object2 == null) {
                return;
            }
            object4 = new ContentValues();
            object3 = "try";
            Object object5 = n8;
            ((ContentValues)object4).put((String)object3, (Integer)object5);
            object5 = new StringBuilder();
            object3 = "appid IN (";
            ((StringBuilder)object5).append((String)object3);
            charSequence = charSequence.toString();
            ((StringBuilder)object5).append((String)charSequence);
            charSequence = ")";
            ((StringBuilder)object5).append((String)charSequence);
            object5 = ((StringBuilder)object5).toString();
            charSequence = null;
            ((SQLiteDatabase)object2).update((String)object, (ContentValues)object4, (String)object5, null);
            return;
        }
        aethna.b(Log.getStackTraceString(sQLiteException2));
        this.a(sQLiteException2);
        object2 = new anateh("updateEvents_sql", sQLiteException2);
        throw object2;
    }

    /*
     * Exception decompiling
     */
    public void a(anehat$athena var1_1, List var2_2, long var3_3, String var5_4, enatha var6_5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 30[TRYBLOCK] [67, 66 : 489->497)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(anehat$athena var1_1, List var2_7, enatha var3_8) {
        block14: {
            var4_9 = ")";
            var1_1 = var1_1.a();
            var2_7 = com.transsion.athena.config.data.model.anehat.a((Collection)var2_7, ",");
            var5_10 = null;
            try {
                var6_11 = this.b();
                if (var6_11 == null) {
                    return;
                }
                var7_12 = new LongSparseArray<Object>();
                var8_13 = new StringBuilder();
                var9_14 = "SELECT tid FROM ";
                var8_13.append((String)var9_14);
                var8_13.append((String)var1_1);
                var9_14 = " WHERE ";
                var8_13.append((String)var9_14);
                var9_14 = "tid";
                var8_13.append((String)var9_14);
                var9_14 = " IN (";
                var8_13.append((String)var9_14);
                var8_13.append((String)var2_7);
                var8_13.append(var4_9);
                var8_13 = var8_13.toString();
                var8_13 = var6_11.rawQuery((String)var8_13, null);
            }
            catch (Throwable var1_4) {
                break block14;
            }
            catch (SQLiteException var1_5) {
                // empty catch block
                ** GOTO lbl-1000
            }
            while (var8_13 != null) {
                try {
                    var10_15 = var8_13.moveToNext();
                    if (var10_15 == 0) break;
                    var10_15 = 0;
                    var9_14 = null;
                    var11_16 = var8_13.getLong(0);
                    var9_14 = 0;
                    var9_14 = var7_12.get(var11_16, var9_14);
                    var9_14 = (Integer)var9_14;
                    var10_15 = var9_14.intValue() + 1;
                    var9_14 = var10_15;
                    var7_12.put(var11_16, var9_14);
                }
                catch (Throwable var1_2) {
                    var5_10 = var8_13;
                    break block14;
                }
                catch (SQLiteException var1_3) {
                    var5_10 = var8_13;
                    ** GOTO lbl-1000
                }
            }
            if (var8_13 != null) {
                var8_13.close();
            }
            var9_14 = new StringBuilder();
            var13_17 = "tid IN (";
            var9_14.append(var13_17);
            var9_14.append((String)var2_7);
            var9_14.append(var4_9);
            var2_7 = var9_14.toString();
            var6_11.delete((String)var1_1, (String)var2_7, null);
            if (var3_8 != null && (var14_18 = var7_12.size()) > 0) {
                var1_1 = var7_12.toString();
                var3_8.a((Object)var1_1);
            }
            if (var8_13 != null) {
                var8_13.close();
            }
            return;
lbl-1000:
            // 2 sources

            {
                var2_7 = Log.getStackTraceString((Throwable)var1_1);
                aethna.b((String)var2_7);
                if (var5_10 != null) {
                    var5_10.close();
                }
                this.a((SQLiteException)var1_1);
                var3_8 = "cleanupEvents_off_sql";
                var2_7 = new anateh((String)var3_8, (Throwable)var1_1);
                throw var2_7;
            }
        }
        if (var5_10 != null) {
            var5_10.close();
        }
        throw var1_6;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(anehat$athena var1_1, List var2_7, String var3_8) {
        block13: {
            block15: {
                block14: {
                    block11: {
                        block12: {
                            var4_9 = "_id";
                            var5_10 = " AND ";
                            var1_1 = var1_1.a();
                            var6_11 = new StringBuilder();
                            var7_12 = null;
                            try {
                                var8_13 = this.b();
                                if (var8_13 != null) break block11;
                                if (var8_13 == null) break block12;
                            }
                            catch (Throwable var1_4) {
                                break block13;
                            }
                            catch (SQLiteException var1_5) {
                                var8_13 = null;
                                ** GOTO lbl-1000
                            }
                            var8_13.endTransaction();
                        }
                        return;
                    }
                    try {
                        var9_14 = new ContentValues();
                        var10_15 = "uid";
                        var9_14.put((String)var10_15, (String)var3_8);
                        var8_13.beginTransaction();
                        var2_7 = var2_7.iterator();
lbl26:
                        // 2 sources

                        while ((var11_16 = var2_7.hasNext()) != 0) {
                            var3_8 = var2_7.next();
                            var3_8 = (AppIdData)var3_8;
                            var10_15 = var3_8.e;
                            var10_15 = var10_15.iterator();
                            while (var12_17 = var10_15.hasNext()) {
                                var13_18 /* !! */  = var10_15.next();
                                var13_18 /* !! */  = (com.transsion.athena.data.anehat)var13_18 /* !! */ ;
                                var14_19 = new StringBuilder();
                                var15_20 = "tid=";
                                var14_19.append(var15_20);
                                var16_21 = var13_18 /* !! */ .a;
                                var14_19.append(var16_21);
                                var14_19.append(var5_10);
                                var14_19.append(var4_9);
                                var15_20 = ">=";
                                var14_19.append(var15_20);
                                var16_21 = var13_18 /* !! */ .d;
                                var14_19.append(var16_21);
                                var14_19.append(var5_10);
                                var14_19.append(var4_9);
                                var15_20 = "<=";
                                var14_19.append(var15_20);
                                var16_21 = var13_18 /* !! */ .e;
                                var14_19.append(var16_21);
                                var13_18 /* !! */  = var14_19.toString();
                                var8_13.update((String)var1_1, var9_14, (String)var13_18 /* !! */ , null);
                            }
                            break block14;
                        }
                        break block15;
                    }
                    catch (Throwable var1_2) {
                        var7_12 = var8_13;
                        break block13;
                    }
                    catch (SQLiteException var1_3) {
                        ** GOTO lbl-1000
                    }
                }
                var11_16 = var3_8.a;
                var3_8 = var11_16;
                com.transsion.athena.config.data.model.anehat.a(var6_11, var3_8);
                ** GOTO lbl26
            }
            var1_1 = "try";
            var2_7 = null;
            var2_7 = 0;
            var9_14.put((String)var1_1, (Integer)var2_7);
            var1_1 = anehat$athena.d;
            var1_1 = var1_1.a();
            var2_7 = new StringBuilder();
            var3_8 = "appid IN (";
            var2_7.append((String)var3_8);
            var3_8 = var6_11.toString();
            var2_7.append((String)var3_8);
            var3_8 = ")";
            var2_7.append((String)var3_8);
            var2_7 = var2_7.toString();
            var8_13.update((String)var1_1, var9_14, (String)var2_7, null);
            var8_13.setTransactionSuccessful();
            var8_13.endTransaction();
            return;
lbl-1000:
            // 2 sources

            {
                block16: {
                    var2_7 = Log.getStackTraceString((Throwable)var1_1);
                    aethna.b((String)var2_7);
                    if (var8_13 == null) break block16;
                    var8_13.endTransaction();
                    ** GOTO lbl-1000
                }
                var7_12 = var8_13;
            }
lbl-1000:
            // 2 sources

            {
                this.a((SQLiteException)var1_1);
                var3_8 = "updateEvents_sql";
                var2_7 = new anateh((String)var3_8, (Throwable)var1_1);
                throw var2_7;
            }
        }
        if (var7_12 != null) {
            var7_12.endTransaction();
        }
        throw var1_6;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(enatha var1_1) {
        block16: {
            var2_7 = "SELECT * FROM ";
            var3_8 = new SparseArray();
            var4_9 = null;
            try {
                var5_10 = this.b();
                if (var5_10 == null) {
                    return;
                }
                var6_11 = new StringBuilder();
                var6_11.append((String)var2_7);
                var7_12 = anehat$athena.d;
                var7_12 = var7_12.a();
                var6_11.append((String)var7_12);
                var6_11 = var6_11.toString();
                var6_11 = var5_10.rawQuery((String)var6_11, null);
            }
            catch (Throwable var1_4) {
                break block16;
            }
            catch (SQLiteException var1_5) {
                ** GOTO lbl-1000
            }
            while (var6_11 != null) {
                try {
                    var8_13 = var6_11.moveToNext();
                    if (var8_13 == 0) break;
                    var7_12 = "cfg";
                    var8_13 = var6_11.getColumnIndex((String)var7_12);
                    var9_14 = TextUtils.isEmpty((CharSequence)(var7_12 = var6_11.getString(var8_13)));
                    if (var9_14 != 0 || (var7_12 = com.transsion.athena.config.data.model.athena.a((String)var7_12)) == null) continue;
                    var10_15 = "appid";
                    var9_14 = var6_11.getColumnIndex((String)var10_15);
                    var9_14 = var6_11.getInt(var9_14);
                    var7_12.a(var9_14);
                    var9_14 = var7_12.b();
                    var3_8.put(var9_14, var7_12);
                }
                catch (Throwable var1_2) {
                    var4_9 = var6_11;
                    break block16;
                }
                catch (SQLiteException var1_3) {
                    var4_9 = var6_11;
                    ** GOTO lbl-1000
                }
            }
            if (var6_11 != null) {
                var6_11.close();
            }
            var7_12 = new StringBuilder();
            var7_12.append((String)var2_7);
            var2_7 = anehat$athena.c;
            var2_7 = var2_7.a();
            var7_12.append((String)var2_7);
            var2_7 = var7_12.toString();
            var4_9 = var5_10.rawQuery((String)var2_7, null);
            while (var4_9 != null && (var11_16 = var4_9.moveToNext()) != 0) {
                var2_7 = "tid";
                var11_16 = var4_9.getColumnIndex((String)var2_7);
                var12_17 = var4_9.getLong(var11_16);
                var2_7 = "ev";
                var11_16 = var4_9.getColumnIndex((String)var2_7);
                var2_7 = var4_9.getString(var11_16);
                var7_12 = new aatnhe();
                var10_15 = "pt";
                var9_14 = var4_9.getColumnIndex((String)var10_15);
                var14_18 = var4_9.getLong(var9_14);
                var7_12.c(var14_18);
                var10_15 = "cf";
                var9_14 = var4_9.getColumnIndex((String)var10_15);
                var10_15 = var4_9.getString(var9_14);
                var7_12.a((String)var10_15);
                var9_14 = com.transsion.athena.taaneh.anehat.a(var12_17);
                var10_15 = var3_8.get(var9_14);
                if ((var10_15 = (com.transsion.athena.config.data.model.athena)var10_15) == null) continue;
                var16_19 = new TidConfigBean(var12_17, (String)var2_7, (aatnhe)var7_12);
                var10_15.a(var16_19);
            }
            if (var1_1 != null) {
                var1_1.a(var3_8);
            }
            if (var4_9 != null) {
                var4_9.close();
            }
            return;
lbl-1000:
            // 2 sources

            {
                var2_7 = Log.getStackTraceString((Throwable)var1_1);
                aethna.b((String)var2_7);
                if (var4_9 != null) {
                    var4_9.close();
                }
                this.a((SQLiteException)var1_1);
                var3_8 = "getAPPIDApp_sql";
                var2_7 = new anateh((String)var3_8, (Throwable)var1_1);
                throw var2_7;
            }
        }
        if (var4_9 != null) {
            var4_9.close();
        }
        throw var1_6;
    }

    public void a(boolean bl) {
        if (bl) {
            athena athena2 = this.b;
            try {
                athena2.close();
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public boolean a(anehat$athena object, int n8) {
        String[] stringArray;
        String string2;
        SQLiteDatabase sQLiteDatabase;
        object = object.a();
        try {
            sQLiteDatabase = this.b();
            if (sQLiteDatabase == null) {
                return false;
            }
            string2 = "CAST(tid AS TEXT) LIKE ?";
        }
        catch (SQLiteException sQLiteException) {
            aethna.b(Log.getStackTraceString(sQLiteException));
            this.a(sQLiteException);
            stringArray = new anateh("cleanupEvents_del_sql", sQLiteException);
            throw stringArray;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n8);
        stringArray = "%";
        stringBuilder.append((String)stringArray);
        stringArray = stringBuilder.toString();
        stringArray = new String[]{stringArray};
        sQLiteDatabase.delete((String)object, string2, stringArray);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int b(anehat$athena var1_1, List var2_2, enatha var3_3) {
        block30: {
            block31: {
                block33: {
                    block32: {
                        block29: {
                            block27: {
                                block28: {
                                    var4_4 = this;
                                    var5_5 = var3_3;
                                    var6_17 = "There is not enough space left";
                                    var7_18 = var1_1.a();
                                    var8_19 = new HashSet();
                                    var9_20 = null;
                                    var10_21 = this.b();
                                    var11_22 = 0;
                                    if (var10_21 != null) break block27;
                                    if (var10_21 == null) break block28;
                                    var10_21.endTransaction();
                                }
                                if ((var12_23 = (var5_5 = var4_4.b).b()) == false) return 0;
                                aethna.b(var6_17);
                                return 0;
                            }
                            try {}
                            catch (Exception var5_7) {}
                            catch (SQLiteException var5_8) {
                                var25_39 = false;
                                var7_18 = null;
                                return (int)var7_18;
                            }
                            finally {
                                break block29;
                            }
                            catch (Throwable var5_13) {
                                var10_21 = null;
                                break block30;
                            }
                            catch (Exception var5_14) {
                                var10_21 = null;
                                ** GOTO lbl-1000
                            }
                            catch (SQLiteException var5_15) {
                                var25_39 = false;
                                var7_18 = null;
                                var10_21 = null;
                                ** GOTO lbl-1000
                            }
                        }
                        var10_21.beginTransaction();
                        var13_25 = new LongSparseArray<Object>();
                        var14_26 = var2_2.iterator();
                        while (true) {
                            var15_27 = var14_26.hasNext();
                            var16_28 = "tid";
                            if (!var15_27) break;
                            var17_29 = var14_26.next();
                            var17_29 = (Track)var17_29;
                            var18_30 = var17_29.getJsonData();
                            var19_31 = com.transsion.athena.aethna.athena.c();
                            var19_31 = var19_31.i();
                            var20_32 = var19_31.first;
                            var20_32 = (Integer)var20_32;
                            var20_32.intValue();
                            var18_30 = var18_30.toString();
                            var19_31 = var19_31.second;
                            if ((var18_30 = com.transsion.athena.anateh.anehat.a((String)var18_30, (byte[])(var19_31 = (Object)((byte[])var19_31)))) == null) continue;
                            var13_25.clear();
                            var21_33 = var17_29.getTid();
                            var19_31 = var21_33;
                            var13_25.put((String)var16_28, (Long)var19_31);
                            var16_28 = "event";
                            var13_25.put((String)var16_28, (String)var18_30);
                            var16_28 = "et";
                            var18_30 = 0;
                            var13_25.put((String)var16_28, (Integer)var18_30);
                            var16_28 = "pi";
                            var13_25.put((String)var16_28, (Integer)var20_32);
                            var16_28 = "created_at";
                            var23_34 = var17_29.getTrackTs();
                            var18_30 = var23_34;
                            var13_25.put((String)var16_28, (Long)var18_30);
                            var16_28 = var17_29.getBootId();
                            if (var16_28 != null) {
                                var16_28 = "er_ts";
                                var23_34 = var17_29.getTrackErTs();
                                var18_30 = var23_34;
                                var13_25.put((String)var16_28, (Long)var18_30);
                                var16_28 = "boot_id";
                                var18_30 = var17_29.getBootId();
                                var13_25.put((String)var16_28, (String)var18_30);
                            }
                            if ((var30_37 = (int)((cfr_temp_0 = (var26_35 = var10_21.insert((String)var7_18, null, (ContentValues)var13_25)) - (var28_36 = 0L)) == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1))) <= 0) continue;
                            var31_38 = var17_29.getTid();
                            var17_29 = var31_38;
                            var8_19.add(var17_29);
                        }
                        var33_41 = var8_19.size();
                        if (var33_41 <= 0) break block32;
                        var13_25 = new LongSparseArray<Object>();
                        var14_26 = new StringBuilder();
                        var17_29 = "SELECT tid,COUNT(*) FROM ";
                        var14_26.append((String)var17_29);
                        var14_26.append((String)var7_18);
                        var7_18 = " WHERE ";
                        var14_26.append((String)var7_18);
                        var14_26.append((String)var16_28);
                        var7_18 = " IN (";
                        var14_26.append((String)var7_18);
                        var7_18 = ",";
                        var7_18 = com.transsion.athena.config.data.model.anehat.a((Collection)var8_19, (String)var7_18);
                        var14_26.append((String)var7_18);
                        var7_18 = ") GROUP BY ";
                        var14_26.append((String)var7_18);
                        var14_26.append((String)var16_28);
                        var7_18 = var14_26.toString();
                        var7_18 = var10_21.rawQuery((String)var7_18, null);
                        var34_42 = 0;
                        var8_19 = null;
                        while (var7_18 != null) {
                            try {
                                var35_43 = var7_18.moveToNext();
                                if (!var35_43) break;
                                var36_44 = var7_18.getLong(0);
                                var30_37 = 1;
                                var30_37 = var7_18.getInt(var30_37);
                                var16_28 = var30_37;
                                var13_25.put(var36_44, var16_28);
                                ++var34_42;
                            }
                            catch (Throwable var5_9) lbl-1000:
                            // 2 sources

                            {
                                while (true) {
                                    var9_20 = var7_18;
                                    break block30;
                                    break;
                                }
                            }
                            catch (Exception var5_11) {
                                var9_20 = var7_18;
                                ** GOTO lbl-1000
                            }
                            catch (SQLiteException var5_12) {
                                ** GOTO lbl-1000
                            }
                        }
                        if (var5_5 != null && (var11_22 = var13_25.size()) > 0) {
                            var5_5.a(var13_25);
                        }
                        var11_22 = var34_42;
                        break block33;
                    }
                    var25_40 = false;
                    var7_18 = null;
                }
                var10_21.setTransactionSuccessful();
                if (var7_18 != null) {
                    var7_18.close();
                }
                var10_21.endTransaction();
                var5_5 = var4_4.b;
                var12_24 = var5_5.b();
                if (var12_24 == false) return var11_22;
                aethna.b(var6_17);
                return -2;
lbl-1000:
                // 2 sources

                {
                    var7_18 = Log.getStackTraceString((Throwable)var5_5);
                    aethna.b((String)var7_18);
                    var8_19 = "addJSON";
                    var7_18 = new anateh((String)var8_19, (Throwable)var5_5);
                    throw var7_18;
                }
lbl-1000:
                // 2 sources

                {
                    var8_19 = Log.getStackTraceString((Throwable)var5_5);
                    aethna.b((String)var8_19);
                    if (var7_18 != null) {
                        var7_18.close();
                    }
                    if (var10_21 != null) {
                        var10_21.endTransaction();
                        break block31;
                    }
                    var9_20 = var10_21;
                }
            }
            try {
                var4_4.a((SQLiteException)var5_5);
                var10_21 = "addJSON_sql";
                var8_19 = new anateh((String)var10_21, (Throwable)var5_5);
                throw var8_19;
            }
            catch (Throwable var5_16) {
                var10_21 = var9_20;
                ** continue;
            }
        }
        if (var9_20 != null) {
            var9_20.close();
        }
        if (var10_21 != null) {
            var10_21.endTransaction();
        }
        if ((var25_39 = (var7_18 = var4_4.b).b()) == false) throw var5_10;
        aethna.b(var6_17);
        throw var5_10;
    }
}

