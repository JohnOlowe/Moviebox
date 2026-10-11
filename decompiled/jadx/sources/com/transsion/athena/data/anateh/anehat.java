package com.transsion.athena.data.anateh;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.util.Log;
import android.util.LongSparseArray;
import com.cloud.config.utils.CommonUtils;
import com.transsion.api.gateway.utils.SafeStringUtils;
import com.transsion.athena.data.AppIdData;
import com.transsion.athena.taaneh.aethna;
import com.transsion.ga.anateh;
import java.util.ArrayList;
import java.util.List;

/* compiled from: source */
public class anehat {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a  reason: collision with root package name */
    private static volatile anehat f51970a;

    /* renamed from: b  reason: collision with root package name */
    private athena f51971b;

    /* renamed from: c  reason: collision with root package name */
    private Context f51972c;

    /* compiled from: source */
    public enum athena {
        EVENTS("events"),
        COUNTER("counter"),
        TID_CONFIG("tidconfig"),
        APPID_CONFIG("appidconfig");
        

        /* renamed from: e  reason: collision with root package name */
        private final String f51977e;

        static {
            EVENTS = new athena("EVENTS", 0, "events");
            COUNTER = new athena("COUNTER", 1, "counter");
            TID_CONFIG = new athena("TID_CONFIG", 2, "tidconfig");
            APPID_CONFIG = new athena("APPID_CONFIG", 3, "appidconfig");
        }

        private athena(String str) {
            this.f51977e = str;
        }

        public String a() {
            return this.f51977e;
        }
    }

    private anehat(Context context) {
        try {
            this.f51972c = context;
            this.f51971b = new athena(context, "athena.db");
        } catch (Exception e11) {
            aethna.b(e11.getMessage());
        }
    }

    public static synchronized anehat a(Context context) {
        anehat anehat;
        synchronized (anehat.class) {
            try {
                if (f51970a == null) {
                    synchronized (anehat.class) {
                        if (f51970a == null) {
                            f51970a = new anehat(context);
                        }
                    }
                }
                anehat = f51970a;
            } catch (Throwable th2) {
                while (true) {
                    throw th2;
                }
            } finally {
            }
        }
        return anehat;
    }

    private SQLiteDatabase b() {
        try {
            if (!this.f51972c.getDatabasePath("athena.db").exists()) {
                this.f51971b.close();
            }
            return this.f51971b.getWritableDatabase();
        } catch (SQLiteException e11) {
            aethna.b(Log.getStackTraceString(e11));
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v10, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v11, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v12, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v13, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v15, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0178 A[Catch:{ all -> 0x0129 }] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x017d A[Catch:{ all -> 0x0129 }] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0181  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0192  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0197  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01a2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int b(com.transsion.athena.data.anateh.anehat.athena r18, java.util.List<com.transsion.athena.data.Track> r19, com.transsion.athena.data.anateh.enatha<android.util.LongSparseArray<java.lang.Integer>> r20) throws com.transsion.ga.anateh {
        /*
            r17 = this;
            r1 = r17
            r0 = r20
            java.lang.String r2 = "There is not enough space left"
            java.lang.String r3 = r18.a()
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>()
            r5 = 0
            android.database.sqlite.SQLiteDatabase r6 = r17.b()     // Catch:{ SQLiteException -> 0x016c, Exception -> 0x015b, all -> 0x0158 }
            r7 = 0
            if (r6 != 0) goto L_0x0028
            if (r6 == 0) goto L_0x001c
            r6.endTransaction()
        L_0x001c:
            com.transsion.athena.data.anateh.athena r0 = r1.f51971b
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x0027
            com.transsion.athena.taaneh.aethna.b(r2)
        L_0x0027:
            return r7
        L_0x0028:
            r6.beginTransaction()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            android.content.ContentValues r8 = new android.content.ContentValues     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            r8.<init>()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.util.Iterator r9 = r19.iterator()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
        L_0x0034:
            boolean r10 = r9.hasNext()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.String r11 = "tid"
            if (r10 == 0) goto L_0x00cf
            java.lang.Object r10 = r9.next()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            com.transsion.athena.data.Track r10 = (com.transsion.athena.data.Track) r10     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            org.json.JSONObject r12 = r10.getJsonData()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            com.transsion.athena.aethna.athena r13 = com.transsion.athena.aethna.athena.c()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            android.util.Pair r13 = r13.i()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.Object r14 = r13.first     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.Integer r14 = (java.lang.Integer) r14     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            r14.intValue()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.String r12 = r12.toString()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.Object r13 = r13.second     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            byte[] r13 = (byte[]) r13     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.String r12 = com.transsion.athena.anateh.anehat.a((java.lang.String) r12, (byte[]) r13)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            if (r12 == 0) goto L_0x0034
            r8.clear()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            long r15 = r10.getTid()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.Long r13 = java.lang.Long.valueOf(r15)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            r8.put(r11, r13)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.String r11 = "event"
            r8.put(r11, r12)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.String r11 = "et"
            java.lang.Integer r12 = java.lang.Integer.valueOf(r7)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            r8.put(r11, r12)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.String r11 = "pi"
            r8.put(r11, r14)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.String r11 = "created_at"
            long r12 = r10.getTrackTs()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.Long r12 = java.lang.Long.valueOf(r12)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            r8.put(r11, r12)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.String r11 = r10.getBootId()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            if (r11 == 0) goto L_0x00b8
            java.lang.String r11 = "er_ts"
            long r12 = r10.getTrackErTs()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.Long r12 = java.lang.Long.valueOf(r12)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            r8.put(r11, r12)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.String r11 = "boot_id"
            java.lang.String r12 = r10.getBootId()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            r8.put(r11, r12)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            goto L_0x00b8
        L_0x00ae:
            r0 = move-exception
            goto L_0x0190
        L_0x00b1:
            r0 = move-exception
            goto L_0x015d
        L_0x00b4:
            r0 = move-exception
            r3 = r5
            goto L_0x016f
        L_0x00b8:
            long r11 = r6.insert(r3, r5, r8)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            r13 = 0
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 <= 0) goto L_0x0034
            long r10 = r10.getTid()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.Long r10 = java.lang.Long.valueOf(r10)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            r4.add(r10)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            goto L_0x0034
        L_0x00cf:
            int r8 = r4.size()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            if (r8 <= 0) goto L_0x013f
            android.util.LongSparseArray r8 = new android.util.LongSparseArray     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            r8.<init>()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            r9.<init>()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.String r10 = "SELECT tid,COUNT(*) FROM "
            r9.append(r10)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            r9.append(r3)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.String r3 = " WHERE "
            r9.append(r3)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            r9.append(r11)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.String r3 = " IN ("
            r9.append(r3)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.String r3 = ","
            java.lang.String r3 = com.transsion.athena.config.data.model.anehat.a((java.util.Collection<? extends java.lang.Object>) r4, (java.lang.String) r3)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            r9.append(r3)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.String r3 = ") GROUP BY "
            r9.append(r3)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            r9.append(r11)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            java.lang.String r3 = r9.toString()     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            android.database.Cursor r3 = r6.rawQuery(r3, r5)     // Catch:{ SQLiteException -> 0x00b4, Exception -> 0x00b1 }
            r4 = r7
        L_0x010e:
            if (r3 == 0) goto L_0x0132
            boolean r9 = r3.moveToNext()     // Catch:{ SQLiteException -> 0x0130, Exception -> 0x012d }
            if (r9 == 0) goto L_0x0132
            long r9 = r3.getLong(r7)     // Catch:{ SQLiteException -> 0x0130, Exception -> 0x012d }
            r11 = 1
            int r11 = r3.getInt(r11)     // Catch:{ SQLiteException -> 0x0130, Exception -> 0x012d }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ SQLiteException -> 0x0130, Exception -> 0x012d }
            r8.put(r9, r11)     // Catch:{ SQLiteException -> 0x0130, Exception -> 0x012d }
            int r4 = r4 + 1
            goto L_0x010e
        L_0x0129:
            r0 = move-exception
        L_0x012a:
            r5 = r3
            goto L_0x0190
        L_0x012d:
            r0 = move-exception
            r5 = r3
            goto L_0x015d
        L_0x0130:
            r0 = move-exception
            goto L_0x016f
        L_0x0132:
            if (r0 == 0) goto L_0x013d
            int r7 = r8.size()     // Catch:{ SQLiteException -> 0x0130, Exception -> 0x012d }
            if (r7 <= 0) goto L_0x013d
            r0.a(r8)     // Catch:{ SQLiteException -> 0x0130, Exception -> 0x012d }
        L_0x013d:
            r7 = r4
            goto L_0x0140
        L_0x013f:
            r3 = r5
        L_0x0140:
            r6.setTransactionSuccessful()     // Catch:{ SQLiteException -> 0x0130, Exception -> 0x012d }
            if (r3 == 0) goto L_0x0148
            r3.close()
        L_0x0148:
            r6.endTransaction()
            com.transsion.athena.data.anateh.athena r0 = r1.f51971b
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x0157
            com.transsion.athena.taaneh.aethna.b(r2)
            r7 = -2
        L_0x0157:
            return r7
        L_0x0158:
            r0 = move-exception
            r6 = r5
            goto L_0x0190
        L_0x015b:
            r0 = move-exception
            r6 = r5
        L_0x015d:
            java.lang.String r3 = android.util.Log.getStackTraceString(r0)     // Catch:{ all -> 0x00ae }
            com.transsion.athena.taaneh.aethna.b(r3)     // Catch:{ all -> 0x00ae }
            com.transsion.ga.anateh r3 = new com.transsion.ga.anateh     // Catch:{ all -> 0x00ae }
            java.lang.String r4 = "addJSON"
            r3.<init>((java.lang.String) r4, (java.lang.Throwable) r0)     // Catch:{ all -> 0x00ae }
            throw r3     // Catch:{ all -> 0x00ae }
        L_0x016c:
            r0 = move-exception
            r3 = r5
            r6 = r3
        L_0x016f:
            java.lang.String r4 = android.util.Log.getStackTraceString(r0)     // Catch:{ all -> 0x0129 }
            com.transsion.athena.taaneh.aethna.b(r4)     // Catch:{ all -> 0x0129 }
            if (r3 == 0) goto L_0x017b
            r3.close()     // Catch:{ all -> 0x0129 }
        L_0x017b:
            if (r6 == 0) goto L_0x0181
            r6.endTransaction()     // Catch:{ all -> 0x0129 }
            goto L_0x0182
        L_0x0181:
            r5 = r6
        L_0x0182:
            r1.a((android.database.sqlite.SQLiteException) r0)     // Catch:{ all -> 0x018d }
            com.transsion.ga.anateh r4 = new com.transsion.ga.anateh     // Catch:{ all -> 0x018d }
            java.lang.String r6 = "addJSON_sql"
            r4.<init>((java.lang.String) r6, (java.lang.Throwable) r0)     // Catch:{ all -> 0x018d }
            throw r4     // Catch:{ all -> 0x018d }
        L_0x018d:
            r0 = move-exception
            r6 = r5
            goto L_0x012a
        L_0x0190:
            if (r5 == 0) goto L_0x0195
            r5.close()
        L_0x0195:
            if (r6 == 0) goto L_0x019a
            r6.endTransaction()
        L_0x019a:
            com.transsion.athena.data.anateh.athena r3 = r1.f51971b
            boolean r3 = r3.b()
            if (r3 == 0) goto L_0x01a5
            com.transsion.athena.taaneh.aethna.b(r2)
        L_0x01a5:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.data.anateh.anehat.b(com.transsion.athena.data.anateh.anehat$athena, java.util.List, com.transsion.athena.data.anateh.enatha):int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x00e9 A[Catch:{ all -> 0x00d1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00f9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.transsion.athena.data.anateh.enatha<android.util.SparseArray<com.transsion.athena.config.data.model.athena>> r9) throws com.transsion.ga.anateh {
        /*
            r8 = this;
            java.lang.String r0 = "SELECT * FROM "
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r8.b()     // Catch:{ SQLiteException -> 0x00d3 }
            if (r3 != 0) goto L_0x000f
            return
        L_0x000f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x00d3 }
            r4.<init>()     // Catch:{ SQLiteException -> 0x00d3 }
            r4.append(r0)     // Catch:{ SQLiteException -> 0x00d3 }
            com.transsion.athena.data.anateh.anehat$athena r5 = com.transsion.athena.data.anateh.anehat.athena.APPID_CONFIG     // Catch:{ SQLiteException -> 0x00d3 }
            java.lang.String r5 = r5.a()     // Catch:{ SQLiteException -> 0x00d3 }
            r4.append(r5)     // Catch:{ SQLiteException -> 0x00d3 }
            java.lang.String r4 = r4.toString()     // Catch:{ SQLiteException -> 0x00d3 }
            android.database.Cursor r4 = r3.rawQuery(r4, r2)     // Catch:{ SQLiteException -> 0x00d3 }
        L_0x0028:
            if (r4 == 0) goto L_0x0063
            boolean r5 = r4.moveToNext()     // Catch:{ SQLiteException -> 0x005f, all -> 0x005b }
            if (r5 == 0) goto L_0x0063
            java.lang.String r5 = "cfg"
            int r5 = r4.getColumnIndex(r5)     // Catch:{ SQLiteException -> 0x005f, all -> 0x005b }
            java.lang.String r5 = r4.getString(r5)     // Catch:{ SQLiteException -> 0x005f, all -> 0x005b }
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch:{ SQLiteException -> 0x005f, all -> 0x005b }
            if (r6 != 0) goto L_0x0028
            com.transsion.athena.config.data.model.athena r5 = com.transsion.athena.config.data.model.athena.a((java.lang.String) r5)     // Catch:{ SQLiteException -> 0x005f, all -> 0x005b }
            if (r5 == 0) goto L_0x0028
            java.lang.String r6 = "appid"
            int r6 = r4.getColumnIndex(r6)     // Catch:{ SQLiteException -> 0x005f, all -> 0x005b }
            int r6 = r4.getInt(r6)     // Catch:{ SQLiteException -> 0x005f, all -> 0x005b }
            r5.a((int) r6)     // Catch:{ SQLiteException -> 0x005f, all -> 0x005b }
            int r6 = r5.b()     // Catch:{ SQLiteException -> 0x005f, all -> 0x005b }
            r1.put(r6, r5)     // Catch:{ SQLiteException -> 0x005f, all -> 0x005b }
            goto L_0x0028
        L_0x005b:
            r9 = move-exception
            r2 = r4
            goto L_0x00f7
        L_0x005f:
            r9 = move-exception
            r2 = r4
            goto L_0x00e0
        L_0x0063:
            if (r4 == 0) goto L_0x0068
            r4.close()     // Catch:{ SQLiteException -> 0x005f, all -> 0x005b }
        L_0x0068:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x005f, all -> 0x005b }
            r5.<init>()     // Catch:{ SQLiteException -> 0x005f, all -> 0x005b }
            r5.append(r0)     // Catch:{ SQLiteException -> 0x005f, all -> 0x005b }
            com.transsion.athena.data.anateh.anehat$athena r0 = com.transsion.athena.data.anateh.anehat.athena.TID_CONFIG     // Catch:{ SQLiteException -> 0x005f, all -> 0x005b }
            java.lang.String r0 = r0.a()     // Catch:{ SQLiteException -> 0x005f, all -> 0x005b }
            r5.append(r0)     // Catch:{ SQLiteException -> 0x005f, all -> 0x005b }
            java.lang.String r0 = r5.toString()     // Catch:{ SQLiteException -> 0x005f, all -> 0x005b }
            android.database.Cursor r2 = r3.rawQuery(r0, r2)     // Catch:{ SQLiteException -> 0x005f, all -> 0x005b }
        L_0x0081:
            if (r2 == 0) goto L_0x00d5
            boolean r0 = r2.moveToNext()     // Catch:{ SQLiteException -> 0x00d3 }
            if (r0 == 0) goto L_0x00d5
            java.lang.String r0 = "tid"
            int r0 = r2.getColumnIndex(r0)     // Catch:{ SQLiteException -> 0x00d3 }
            long r3 = r2.getLong(r0)     // Catch:{ SQLiteException -> 0x00d3 }
            java.lang.String r0 = "ev"
            int r0 = r2.getColumnIndex(r0)     // Catch:{ SQLiteException -> 0x00d3 }
            java.lang.String r0 = r2.getString(r0)     // Catch:{ SQLiteException -> 0x00d3 }
            com.transsion.athena.config.data.model.aatnhe r5 = new com.transsion.athena.config.data.model.aatnhe     // Catch:{ SQLiteException -> 0x00d3 }
            r5.<init>()     // Catch:{ SQLiteException -> 0x00d3 }
            java.lang.String r6 = "pt"
            int r6 = r2.getColumnIndex(r6)     // Catch:{ SQLiteException -> 0x00d3 }
            long r6 = r2.getLong(r6)     // Catch:{ SQLiteException -> 0x00d3 }
            r5.c((long) r6)     // Catch:{ SQLiteException -> 0x00d3 }
            java.lang.String r6 = "cf"
            int r6 = r2.getColumnIndex(r6)     // Catch:{ SQLiteException -> 0x00d3 }
            java.lang.String r6 = r2.getString(r6)     // Catch:{ SQLiteException -> 0x00d3 }
            r5.a((java.lang.String) r6)     // Catch:{ SQLiteException -> 0x00d3 }
            int r6 = com.transsion.athena.taaneh.anehat.a((long) r3)     // Catch:{ SQLiteException -> 0x00d3 }
            java.lang.Object r6 = r1.get(r6)     // Catch:{ SQLiteException -> 0x00d3 }
            com.transsion.athena.config.data.model.athena r6 = (com.transsion.athena.config.data.model.athena) r6     // Catch:{ SQLiteException -> 0x00d3 }
            if (r6 == 0) goto L_0x0081
            com.transsion.athena.config.data.model.TidConfigBean r7 = new com.transsion.athena.config.data.model.TidConfigBean     // Catch:{ SQLiteException -> 0x00d3 }
            r7.<init>(r3, r0, r5)     // Catch:{ SQLiteException -> 0x00d3 }
            r6.a((com.transsion.athena.config.data.model.TidConfigBean) r7)     // Catch:{ SQLiteException -> 0x00d3 }
            goto L_0x0081
        L_0x00d1:
            r9 = move-exception
            goto L_0x00f7
        L_0x00d3:
            r9 = move-exception
            goto L_0x00e0
        L_0x00d5:
            if (r9 == 0) goto L_0x00da
            r9.a(r1)     // Catch:{ SQLiteException -> 0x00d3 }
        L_0x00da:
            if (r2 == 0) goto L_0x00df
            r2.close()
        L_0x00df:
            return
        L_0x00e0:
            java.lang.String r0 = android.util.Log.getStackTraceString(r9)     // Catch:{ all -> 0x00d1 }
            com.transsion.athena.taaneh.aethna.b(r0)     // Catch:{ all -> 0x00d1 }
            if (r2 == 0) goto L_0x00ec
            r2.close()     // Catch:{ all -> 0x00d1 }
        L_0x00ec:
            r8.a((android.database.sqlite.SQLiteException) r9)     // Catch:{ all -> 0x00d1 }
            com.transsion.ga.anateh r0 = new com.transsion.ga.anateh     // Catch:{ all -> 0x00d1 }
            java.lang.String r1 = "getAPPIDApp_sql"
            r0.<init>((java.lang.String) r1, (java.lang.Throwable) r9)     // Catch:{ all -> 0x00d1 }
            throw r0     // Catch:{ all -> 0x00d1 }
        L_0x00f7:
            if (r2 == 0) goto L_0x00fc
            r2.close()
        L_0x00fc:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.data.anateh.anehat.a(com.transsion.athena.data.anateh.enatha):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: android.database.Cursor} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0180 A[Catch:{ all -> 0x0184 }] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0189 A[Catch:{ all -> 0x0184 }] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x018d  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x019e  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x01a3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.transsion.athena.data.anateh.anehat.athena r11, com.transsion.athena.config.data.model.athena r12, boolean r13) throws com.transsion.ga.anateh {
        /*
            r10 = this;
            java.lang.String r0 = "ext"
            java.lang.String r11 = r11.a()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r10.b()     // Catch:{ SQLiteException -> 0x0174, all -> 0x0171 }
            if (r2 != 0) goto L_0x0013
            if (r2 == 0) goto L_0x0012
            r2.endTransaction()
        L_0x0012:
            return
        L_0x0013:
            r2.beginTransaction()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            android.content.ContentValues r3 = new android.content.ContentValues     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r3.<init>()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.String r4 = "cfg"
            java.lang.String r5 = r12.m()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r3.put(r4, r5)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r4.<init>()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.String r5 = "appid="
            r4.append(r5)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            int r5 = r12.b()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r4.append(r5)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.String r4 = r4.toString()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r2.update(r11, r3, r4, r1)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            if (r13 == 0) goto L_0x0164
            com.transsion.athena.data.anateh.anehat$athena r11 = com.transsion.athena.data.anateh.anehat.athena.TID_CONFIG     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.String r11 = r11.a()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.String r13 = "CAST(tid AS TEXT) LIKE ?"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r4.<init>()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            int r5 = r12.b()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r4.append(r5)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.String r5 = "%"
            r4.append(r5)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.String r4 = r4.toString()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r2.delete(r11, r13, r4)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.util.List r11 = r12.j()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.util.HashMap r13 = new java.util.HashMap     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r13.<init>()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.util.Iterator r11 = r11.iterator()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
        L_0x006f:
            boolean r4 = r11.hasNext()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.String r5 = "tid"
            if (r4 == 0) goto L_0x00d4
            java.lang.Object r4 = r11.next()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            com.transsion.athena.config.data.model.TidConfigBean r4 = (com.transsion.athena.config.data.model.TidConfigBean) r4     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            com.transsion.athena.config.data.model.aatnhe r6 = r4.getTidConfig()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r3.clear()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            long r7 = r4.getTid()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r3.put(r5, r7)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.String r5 = "ev"
            java.lang.String r7 = r4.getEvent()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r3.put(r5, r7)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.String r5 = "pt"
            long r7 = r6.j()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r3.put(r5, r7)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.String r5 = "cf"
            java.lang.String r6 = r6.o()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r3.put(r5, r6)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            com.transsion.athena.data.anateh.anehat$athena r5 = com.transsion.athena.data.anateh.anehat.athena.TID_CONFIG     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.String r5 = r5.a()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r2.insert(r5, r1, r3)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.String r5 = r4.getEvent()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            if (r5 == 0) goto L_0x006f
            java.lang.String r5 = r4.getEvent()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            long r6 = r4.getTid()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.Long r4 = java.lang.Long.valueOf(r6)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r13.put(r5, r4)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            goto L_0x006f
        L_0x00cd:
            r11 = move-exception
            goto L_0x019c
        L_0x00d0:
            r11 = move-exception
            r12 = r1
            goto L_0x0177
        L_0x00d4:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r11.<init>()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.String r4 = "SELECT DISTINCT ext FROM "
            r11.append(r4)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            com.transsion.athena.data.anateh.anehat$athena r4 = com.transsion.athena.data.anateh.anehat.athena.EVENTS     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.String r4 = r4.a()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r11.append(r4)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.String r4 = " WHERE "
            r11.append(r4)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r11.append(r5)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.String r4 = "="
            r11.append(r4)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            int r4 = r12.b()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            r11.append(r4)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            java.lang.String r11 = r11.toString()     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
            android.database.Cursor r11 = r2.rawQuery(r11, r1)     // Catch:{ SQLiteException -> 0x00d0, all -> 0x00cd }
        L_0x0103:
            if (r11 == 0) goto L_0x015e
            boolean r4 = r11.moveToNext()     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            if (r4 == 0) goto L_0x015e
            int r4 = r11.getColumnIndex(r0)     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            java.lang.String r4 = r11.getString(r4)     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            boolean r6 = r13.containsKey(r4)     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            if (r6 == 0) goto L_0x0103
            r3.clear()     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            java.lang.Object r6 = r13.get(r4)     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            r3.put(r5, r6)     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            com.transsion.athena.data.anateh.anehat$athena r6 = com.transsion.athena.data.anateh.anehat.athena.EVENTS     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            java.lang.String r6 = r6.a()     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            r7.<init>()     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            java.lang.String r8 = "tid="
            r7.append(r8)     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            int r8 = r12.b()     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            r7.append(r8)     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            java.lang.String r8 = " AND "
            r7.append(r8)     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            r7.append(r0)     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            java.lang.String r8 = "=?"
            r7.append(r8)     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            java.lang.String r7 = r7.toString()     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            r2.update(r6, r3, r7, r4)     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            goto L_0x0103
        L_0x0155:
            r12 = move-exception
            r1 = r11
            r11 = r12
            goto L_0x019c
        L_0x0159:
            r12 = move-exception
            r9 = r12
            r12 = r11
            r11 = r9
            goto L_0x0177
        L_0x015e:
            if (r11 == 0) goto L_0x0165
            r11.close()     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            goto L_0x0165
        L_0x0164:
            r11 = r1
        L_0x0165:
            r2.setTransactionSuccessful()     // Catch:{ SQLiteException -> 0x0159, all -> 0x0155 }
            if (r11 == 0) goto L_0x016d
            r11.close()
        L_0x016d:
            r2.endTransaction()
            return
        L_0x0171:
            r11 = move-exception
            r2 = r1
            goto L_0x019c
        L_0x0174:
            r11 = move-exception
            r12 = r1
            r2 = r12
        L_0x0177:
            java.lang.String r13 = android.util.Log.getStackTraceString(r11)     // Catch:{ all -> 0x0184 }
            com.transsion.athena.taaneh.aethna.b(r13)     // Catch:{ all -> 0x0184 }
            if (r12 == 0) goto L_0x0187
            r12.close()     // Catch:{ all -> 0x0184 }
            goto L_0x0187
        L_0x0184:
            r11 = move-exception
        L_0x0185:
            r1 = r12
            goto L_0x019c
        L_0x0187:
            if (r2 == 0) goto L_0x018d
            r2.endTransaction()     // Catch:{ all -> 0x0184 }
            goto L_0x018e
        L_0x018d:
            r1 = r2
        L_0x018e:
            r10.a((android.database.sqlite.SQLiteException) r11)     // Catch:{ all -> 0x0199 }
            com.transsion.ga.anateh r13 = new com.transsion.ga.anateh     // Catch:{ all -> 0x0199 }
            java.lang.String r0 = "updateAppConfig_sql"
            r13.<init>((java.lang.String) r0, (java.lang.Throwable) r11)     // Catch:{ all -> 0x0199 }
            throw r13     // Catch:{ all -> 0x0199 }
        L_0x0199:
            r11 = move-exception
            r2 = r1
            goto L_0x0185
        L_0x019c:
            if (r1 == 0) goto L_0x01a1
            r1.close()
        L_0x01a1:
            if (r2 == 0) goto L_0x01a6
            r2.endTransaction()
        L_0x01a6:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.data.anateh.anehat.a(com.transsion.athena.data.anateh.anehat$athena, com.transsion.athena.config.data.model.athena, boolean):void");
    }

    public void a(athena athena2, AppIdData appIdData) throws anateh {
        String a11 = athena2.a();
        try {
            SQLiteDatabase b11 = b();
            if (b11 != null) {
                ContentValues contentValues = new ContentValues();
                contentValues.put(SafeStringUtils.SP_APPID, Integer.valueOf(appIdData.f1583a));
                contentValues.put("base", appIdData.f1584b);
                if (b11.update(a11, contentValues, "appid=" + appIdData.f1583a, (String[]) null) != 1) {
                    b11.insert(a11, (String) null, contentValues);
                }
            }
        } catch (SQLiteException e11) {
            aethna.b(Log.getStackTraceString(e11));
            a(e11);
            throw new anateh("addAppId_sql", (Throwable) e11);
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.String[], android.database.Cursor] */
    public List<AppIdData> a(athena athena2) throws anateh {
        String a11 = athena2.a();
        ArrayList arrayList = new ArrayList();
        ? r12 = 0;
        try {
            SQLiteDatabase b11 = b();
            if (b11 == null) {
                return arrayList;
            }
            Cursor rawQuery = b11.rawQuery("SELECT * FROM " + a11, r12);
            while (rawQuery != null && rawQuery.moveToNext()) {
                AppIdData appIdData = new AppIdData();
                appIdData.f1583a = rawQuery.getInt(rawQuery.getColumnIndex(SafeStringUtils.SP_APPID));
                appIdData.f1584b = rawQuery.getString(rawQuery.getColumnIndex("base"));
                appIdData.f1585c = rawQuery.getString(rawQuery.getColumnIndex(CommonUtils.PARAM_UID));
                appIdData.f1586d = rawQuery.getInt(rawQuery.getColumnIndex("try"));
                arrayList.add(appIdData);
            }
            if (rawQuery != null) {
                rawQuery.close();
            }
            return arrayList;
        } catch (SQLiteException e11) {
            aethna.b(Log.getStackTraceString(e11));
            if (r12 != 0) {
                r12.close();
            }
            a(e11);
            throw new anateh("getAppIdList_sql", (Throwable) e11);
        } catch (Throwable th2) {
            if (r12 != 0) {
                r12.close();
            }
            throw th2;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x00b5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.transsion.athena.data.anateh.anehat.athena r10, java.util.List<com.transsion.athena.data.AppIdData> r11) throws com.transsion.ga.anateh {
        /*
            r9 = this;
            java.lang.String r10 = r10.a()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r9.b()     // Catch:{ SQLiteException -> 0x0098 }
            if (r2 != 0) goto L_0x0016
            if (r2 == 0) goto L_0x0015
            r2.endTransaction()
        L_0x0015:
            return
        L_0x0016:
            r2.beginTransaction()     // Catch:{ SQLiteException -> 0x0066 }
            android.content.ContentValues r3 = new android.content.ContentValues     // Catch:{ SQLiteException -> 0x0066 }
            r3.<init>()     // Catch:{ SQLiteException -> 0x0066 }
            java.lang.String r4 = "uid"
            java.lang.String r5 = ""
            r3.put(r4, r5)     // Catch:{ SQLiteException -> 0x0066 }
            java.util.Iterator r11 = r11.iterator()     // Catch:{ SQLiteException -> 0x0066 }
        L_0x0029:
            boolean r4 = r11.hasNext()     // Catch:{ SQLiteException -> 0x0066 }
            if (r4 == 0) goto L_0x0068
            java.lang.Object r4 = r11.next()     // Catch:{ SQLiteException -> 0x0066 }
            com.transsion.athena.data.AppIdData r4 = (com.transsion.athena.data.AppIdData) r4     // Catch:{ SQLiteException -> 0x0066 }
            com.transsion.athena.data.anateh.anehat$athena r5 = com.transsion.athena.data.anateh.anehat.athena.EVENTS     // Catch:{ SQLiteException -> 0x0066 }
            java.lang.String r5 = r5.a()     // Catch:{ SQLiteException -> 0x0066 }
            java.lang.String r6 = "CAST(tid AS TEXT) LIKE ? AND uid=?"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0066 }
            r7.<init>()     // Catch:{ SQLiteException -> 0x0066 }
            int r8 = r4.f1583a     // Catch:{ SQLiteException -> 0x0066 }
            r7.append(r8)     // Catch:{ SQLiteException -> 0x0066 }
            java.lang.String r8 = "%"
            r7.append(r8)     // Catch:{ SQLiteException -> 0x0066 }
            java.lang.String r7 = r7.toString()     // Catch:{ SQLiteException -> 0x0066 }
            java.lang.String r8 = r4.f1585c     // Catch:{ SQLiteException -> 0x0066 }
            java.lang.String[] r7 = new java.lang.String[]{r7, r8}     // Catch:{ SQLiteException -> 0x0066 }
            r2.update(r5, r3, r6, r7)     // Catch:{ SQLiteException -> 0x0066 }
            int r4 = r4.f1583a     // Catch:{ SQLiteException -> 0x0066 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ SQLiteException -> 0x0066 }
            com.transsion.athena.config.data.model.anehat.a((java.lang.StringBuilder) r0, (java.lang.Object) r4)     // Catch:{ SQLiteException -> 0x0066 }
            goto L_0x0029
        L_0x0063:
            r10 = move-exception
            r1 = r2
            goto L_0x00b3
        L_0x0066:
            r10 = move-exception
            goto L_0x009a
        L_0x0068:
            java.lang.String r11 = "try"
            r4 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ SQLiteException -> 0x0066 }
            r3.put(r11, r4)     // Catch:{ SQLiteException -> 0x0066 }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0066 }
            r11.<init>()     // Catch:{ SQLiteException -> 0x0066 }
            java.lang.String r4 = "appid IN ("
            r11.append(r4)     // Catch:{ SQLiteException -> 0x0066 }
            java.lang.String r0 = r0.toString()     // Catch:{ SQLiteException -> 0x0066 }
            r11.append(r0)     // Catch:{ SQLiteException -> 0x0066 }
            java.lang.String r0 = ")"
            r11.append(r0)     // Catch:{ SQLiteException -> 0x0066 }
            java.lang.String r11 = r11.toString()     // Catch:{ SQLiteException -> 0x0066 }
            r2.update(r10, r3, r11, r1)     // Catch:{ SQLiteException -> 0x0066 }
            r2.setTransactionSuccessful()     // Catch:{ SQLiteException -> 0x0066 }
            r2.endTransaction()
            return
        L_0x0096:
            r10 = move-exception
            goto L_0x00b3
        L_0x0098:
            r10 = move-exception
            r2 = r1
        L_0x009a:
            java.lang.String r11 = android.util.Log.getStackTraceString(r10)     // Catch:{ all -> 0x0063 }
            com.transsion.athena.taaneh.aethna.b(r11)     // Catch:{ all -> 0x0063 }
            if (r2 == 0) goto L_0x00a7
            r2.endTransaction()     // Catch:{ all -> 0x0063 }
            goto L_0x00a8
        L_0x00a7:
            r1 = r2
        L_0x00a8:
            r9.a((android.database.sqlite.SQLiteException) r10)     // Catch:{ all -> 0x0096 }
            com.transsion.ga.anateh r11 = new com.transsion.ga.anateh     // Catch:{ all -> 0x0096 }
            java.lang.String r0 = "updateAppIdList_sql"
            r11.<init>((java.lang.String) r0, (java.lang.Throwable) r10)     // Catch:{ all -> 0x0096 }
            throw r11     // Catch:{ all -> 0x0096 }
        L_0x00b3:
            if (r1 == 0) goto L_0x00b8
            r1.endTransaction()
        L_0x00b8:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.data.anateh.anehat.a(com.transsion.athena.data.anateh.anehat$athena, java.util.List):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:110:0x01ba, code lost:
        r1 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x01bb, code lost:
        if (r0 == -1) goto L_0x01d2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:?, code lost:
        r0 = com.transsion.athena.anateh.anehat.a(r4.toString(), r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x01c6, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x01cc, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x01d2, code lost:
        r0 = r4.toString();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x01d6, code lost:
        if (r0 == null) goto L_0x01f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x01d8, code lost:
        r4 = new android.content.ContentValues();
        r4.put(androidx.core.app.NotificationCompat.CATEGORY_EVENT, r0);
        r13.update(r7, r4, "_id=" + r11, (java.lang.String[]) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x01f3, code lost:
        r17 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x0239, code lost:
        r18 = r1;
        r26 = r8;
        r25 = r15;
        r15 = r16;
        r16 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:213:0x03ca, code lost:
        r12.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:216:0x03d5, code lost:
        com.transsion.athena.taaneh.aethna.b(r23);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:?, code lost:
        return -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:227:?, code lost:
        return -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00df, code lost:
        if (r1.f51971b.b() == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00e1, code lost:
        com.transsion.athena.taaneh.aethna.b(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0108, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x010e, code lost:
        r24 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0110, code lost:
        r26 = r8;
        r25 = r15;
        r15 = r16;
        r16 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0163, code lost:
        r26 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x017d, code lost:
        r20 = r4;
        r19 = r18;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x0196  */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x0366 A[SYNTHETIC, Splitter:B:183:0x0366] */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x037e  */
    /* JADX WARNING: Removed duplicated region for block: B:195:0x038b  */
    /* JADX WARNING: Removed duplicated region for block: B:209:0x03ba A[Catch:{ SQLiteException -> 0x03ac, Exception -> 0x0396, all -> 0x0390, all -> 0x03aa }] */
    /* JADX WARNING: Removed duplicated region for block: B:213:0x03ca  */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x03d5  */
    /* JADX WARNING: Removed duplicated region for block: B:229:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0108 A[ExcHandler: all (th java.lang.Throwable), PHI: r23 
      PHI: (r23v23 java.lang.String) = (r23v25 java.lang.String), (r23v27 java.lang.String), (r23v27 java.lang.String), (r23v27 java.lang.String), (r23v27 java.lang.String), (r23v27 java.lang.String), (r23v27 java.lang.String), (r23v27 java.lang.String), (r23v27 java.lang.String), (r23v27 java.lang.String), (r23v27 java.lang.String), (r23v27 java.lang.String), (r23v28 java.lang.String), (r23v28 java.lang.String) binds: [B:15:0x0079, B:61:0x0123, B:102:0x0198, B:106:0x01aa, B:107:?, B:112:0x01bd, B:66:0x0133, B:91:0x0175, B:72:0x0145, B:75:0x014e, B:76:?, B:78:0x0154, B:48:0x00f2, B:51:0x00f9] A[DONT_GENERATE, DONT_INLINE], Splitter:B:48:0x00f2] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int a(com.transsion.athena.data.anateh.anehat.athena r30, com.transsion.athena.data.Track r31, int r32) throws com.transsion.ga.anateh {
        /*
            r29 = this;
            r1 = r29
            r0 = r32
            r3 = 1
            java.lang.String r5 = "_eid"
            java.lang.String r6 = "There is not enough space left"
            java.lang.String r7 = r30.a()
            long r8 = r31.getTid()
            org.json.JSONObject r10 = r31.getJsonData()
            com.transsion.athena.aethna.athena r11 = com.transsion.athena.aethna.athena.c()
            java.util.List r11 = r11.d()
            android.database.sqlite.SQLiteDatabase r13 = r29.b()     // Catch:{ SQLiteException -> 0x03ac, Exception -> 0x0396, all -> 0x0390 }
            r14 = -1
            if (r13 != 0) goto L_0x0030
            com.transsion.athena.data.anateh.athena r0 = r1.f51971b
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x002f
            com.transsion.athena.taaneh.aethna.b(r6)
        L_0x002f:
            return r14
        L_0x0030:
            java.lang.String r15 = "pi"
            java.lang.String r4 = " WHERE "
            java.lang.String r2 = "et"
            java.lang.String r14 = "="
            java.lang.String r12 = "tid"
            r16 = r5
            java.lang.String r5 = "event"
            if (r0 != r3) goto L_0x029e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0296, Exception -> 0x028e, all -> 0x0286 }
            r3.<init>()     // Catch:{ SQLiteException -> 0x0296, Exception -> 0x028e, all -> 0x0286 }
            r18 = r10
            java.lang.String r10 = "SELECT * FROM "
            r3.append(r10)     // Catch:{ SQLiteException -> 0x0296, Exception -> 0x028e, all -> 0x0286 }
            r3.append(r7)     // Catch:{ SQLiteException -> 0x0296, Exception -> 0x028e, all -> 0x0286 }
            r3.append(r4)     // Catch:{ SQLiteException -> 0x0296, Exception -> 0x028e, all -> 0x0286 }
            r3.append(r12)     // Catch:{ SQLiteException -> 0x0296, Exception -> 0x028e, all -> 0x0286 }
            r3.append(r14)     // Catch:{ SQLiteException -> 0x0296, Exception -> 0x028e, all -> 0x0286 }
            r3.append(r8)     // Catch:{ SQLiteException -> 0x0296, Exception -> 0x028e, all -> 0x0286 }
            java.lang.String r10 = " AND "
            r3.append(r10)     // Catch:{ SQLiteException -> 0x0296, Exception -> 0x028e, all -> 0x0286 }
            r3.append(r2)     // Catch:{ SQLiteException -> 0x0296, Exception -> 0x028e, all -> 0x0286 }
            r3.append(r14)     // Catch:{ SQLiteException -> 0x0296, Exception -> 0x028e, all -> 0x0286 }
            r3.append(r0)     // Catch:{ SQLiteException -> 0x0296, Exception -> 0x028e, all -> 0x0286 }
            java.lang.String r3 = r3.toString()     // Catch:{ SQLiteException -> 0x0296, Exception -> 0x028e, all -> 0x0286 }
            r10 = 0
            android.database.Cursor r3 = r13.rawQuery(r3, r10)     // Catch:{ SQLiteException -> 0x0296, Exception -> 0x028e, all -> 0x0286 }
            r10 = 0
            r19 = 0
            r20 = 0
        L_0x0077:
            if (r3 == 0) goto L_0x026c
            boolean r21 = r3.moveToNext()     // Catch:{ SQLiteException -> 0x0267, Exception -> 0x0262, all -> 0x025d }
            if (r21 == 0) goto L_0x026c
            int r0 = r3.getColumnIndex(r15)     // Catch:{ SQLiteException -> 0x0267, Exception -> 0x0262, all -> 0x025d }
            int r0 = r3.getInt(r0)     // Catch:{ SQLiteException -> 0x0267, Exception -> 0x0262, all -> 0x025d }
            r21 = r10
            int r10 = r3.getColumnIndex(r5)     // Catch:{ SQLiteException -> 0x0267, Exception -> 0x0262, all -> 0x025d }
            java.lang.String r10 = r3.getString(r10)     // Catch:{ SQLiteException -> 0x0267, Exception -> 0x0262, all -> 0x025d }
            r22 = r14
            r14 = -1
            if (r0 == r14) goto L_0x00e6
            if (r0 == 0) goto L_0x00b5
            boolean r14 = com.transsion.athena.config.data.model.anehat.b((java.util.Collection<?>) r11)     // Catch:{ SQLiteException -> 0x00af, Exception -> 0x00a9, all -> 0x00a3 }
            if (r14 == 0) goto L_0x009f
            goto L_0x00b5
        L_0x009f:
            r14 = r10
            r10 = r21
            goto L_0x00c9
        L_0x00a3:
            r0 = move-exception
            r12 = r3
            r23 = r6
            goto L_0x03c8
        L_0x00a9:
            r0 = move-exception
            r12 = r3
            r23 = r6
            goto L_0x039b
        L_0x00af:
            r0 = move-exception
            r12 = r3
            r23 = r6
            goto L_0x03b1
        L_0x00b5:
            if (r0 != 0) goto L_0x00ba
            byte[] r14 = com.transsion.athena.config.data.model.ehanat.f51923n     // Catch:{ SQLiteException -> 0x00af, Exception -> 0x00a9, all -> 0x00a3 }
            goto L_0x00c0
        L_0x00ba:
            java.lang.Object r14 = r11.get(r0)     // Catch:{ SQLiteException -> 0x00af, Exception -> 0x00a9, all -> 0x00a3 }
            byte[] r14 = (byte[]) r14     // Catch:{ SQLiteException -> 0x00af, Exception -> 0x00a9, all -> 0x00a3 }
        L_0x00c0:
            java.lang.String r10 = com.transsion.athena.anateh.anehat.a((java.lang.String) r10, (byte[]) r14, (int) r0)     // Catch:{ SQLiteException -> 0x00af, Exception -> 0x00a9, all -> 0x00a3 }
            r28 = r14
            r14 = r10
            r10 = r28
        L_0x00c9:
            if (r10 == 0) goto L_0x00d6
            if (r14 != 0) goto L_0x00ce
            goto L_0x00d6
        L_0x00ce:
            r21 = r11
            r28 = r14
            r14 = r10
            r10 = r28
            goto L_0x00ea
        L_0x00d6:
            r3.close()
            com.transsion.athena.data.anateh.athena r0 = r1.f51971b
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x00e4
            com.transsion.athena.taaneh.aethna.b(r6)
        L_0x00e4:
            r0 = -1
            return r0
        L_0x00e6:
            r14 = r21
            r21 = r11
        L_0x00ea:
            java.lang.String r11 = "\"%s\":\"%s\""
            if (r19 != 0) goto L_0x011c
            r23 = r6
            r6 = r18
            java.lang.String r18 = r6.getString(r5)     // Catch:{ Exception -> 0x010e, all -> 0x0108 }
            r24 = r4
            r1 = 2
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x0110, all -> 0x0108 }
            r1 = 0
            r4[r1] = r5     // Catch:{ Exception -> 0x0110, all -> 0x0108 }
            r1 = 1
            r4[r1] = r18     // Catch:{ Exception -> 0x0110, all -> 0x0108 }
            java.lang.String r19 = java.lang.String.format(r11, r4)     // Catch:{ Exception -> 0x0110, all -> 0x0108 }
        L_0x0105:
            r1 = r19
            goto L_0x0123
        L_0x0108:
            r0 = move-exception
        L_0x0109:
            r1 = r29
            r12 = r3
            goto L_0x03c8
        L_0x010e:
            r24 = r4
        L_0x0110:
            r26 = r8
            r25 = r15
            r15 = r16
            r1 = -1
            r4 = 2
            r16 = r12
            goto L_0x0247
        L_0x011c:
            r24 = r4
            r23 = r6
            r6 = r18
            goto L_0x0105
        L_0x0123:
            boolean r4 = r10.contains(r1)     // Catch:{ Exception -> 0x0239, all -> 0x0108 }
            r18 = r1
            java.lang.String r1 = "_eparam"
            r19 = r4
            if (r4 == 0) goto L_0x018d
            java.lang.String r4 = "ev_athena"
            r25 = r15
            java.lang.String r15 = r31.getEventName()     // Catch:{ Exception -> 0x0168, all -> 0x0108 }
            boolean r4 = r4.equals(r15)     // Catch:{ Exception -> 0x0168, all -> 0x0108 }
            if (r4 == 0) goto L_0x0185
            if (r20 != 0) goto L_0x016d
            org.json.JSONObject r4 = r6.getJSONObject(r1)     // Catch:{ Exception -> 0x0168, all -> 0x0108 }
            r15 = r16
            java.lang.String r4 = r4.optString(r15)     // Catch:{ Exception -> 0x0163, all -> 0x0108 }
            r26 = r8
            r16 = r12
            r12 = 2
            java.lang.Object[] r8 = new java.lang.Object[r12]     // Catch:{ Exception -> 0x0161, all -> 0x0108 }
            r9 = 0
            r8[r9] = r15     // Catch:{ Exception -> 0x0161, all -> 0x0108 }
            r9 = 1
            r8[r9] = r4     // Catch:{ Exception -> 0x015d, all -> 0x0108 }
            java.lang.String r20 = java.lang.String.format(r11, r8)     // Catch:{ Exception -> 0x015d, all -> 0x0108 }
        L_0x015a:
            r4 = r20
            goto L_0x0175
        L_0x015d:
            r1 = -1
            r4 = 2
            goto L_0x0245
        L_0x0161:
            r9 = 1
            goto L_0x015d
        L_0x0163:
            r26 = r8
        L_0x0165:
            r16 = r12
            goto L_0x015d
        L_0x0168:
            r26 = r8
            r15 = r16
            goto L_0x0165
        L_0x016d:
            r26 = r8
            r15 = r16
            r9 = 1
            r16 = r12
            goto L_0x015a
        L_0x0175:
            boolean r8 = r10.contains(r4)     // Catch:{ Exception -> 0x017d, all -> 0x0108 }
            r20 = r4
            r4 = r8
            goto L_0x0194
        L_0x017d:
            r20 = r4
            r19 = r18
            r1 = -1
            r4 = 2
            goto L_0x0247
        L_0x0185:
            r26 = r8
        L_0x0187:
            r15 = r16
            r9 = 1
            r16 = r12
            goto L_0x0192
        L_0x018d:
            r26 = r8
            r25 = r15
            goto L_0x0187
        L_0x0192:
            r4 = r19
        L_0x0194:
            if (r4 == 0) goto L_0x021c
            java.lang.String r4 = "_id"
            int r4 = r3.getColumnIndex(r4)     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            long r11 = r3.getLong(r4)     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            int r4 = r10.length()     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            r8 = 131072(0x20000, float:1.83671E-40)
            java.lang.String r9 = "_id="
            if (r4 >= r8) goto L_0x01f9
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            r4.<init>(r10)     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            org.json.JSONObject r8 = r6.getJSONObject(r1)     // Catch:{ JSONException -> 0x021c }
            org.json.JSONObject r1 = r4.getJSONObject(r1)     // Catch:{ JSONException -> 0x021c }
            com.transsion.athena.config.data.model.anehat.a((org.json.JSONObject) r8, (org.json.JSONObject) r1)     // Catch:{ JSONException -> 0x021c }
            r1 = -1
            if (r0 == r1) goto L_0x01d2
            java.lang.String r0 = r4.toString()     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            java.lang.String r0 = com.transsion.athena.anateh.anehat.a((java.lang.String) r0, (byte[]) r14)     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            goto L_0x01d6
        L_0x01c6:
            r0 = move-exception
        L_0x01c7:
            r1 = r29
            r12 = r3
            goto L_0x039b
        L_0x01cc:
            r0 = move-exception
        L_0x01cd:
            r1 = r29
            r12 = r3
            goto L_0x03b1
        L_0x01d2:
            java.lang.String r0 = r4.toString()     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
        L_0x01d6:
            if (r0 == 0) goto L_0x01f3
            android.content.ContentValues r4 = new android.content.ContentValues     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            r4.<init>()     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            r4.put(r5, r0)     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            r0.<init>()     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            r0.append(r9)     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            r0.append(r11)     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            java.lang.String r0 = r0.toString()     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            r8 = 0
            r13.update(r7, r4, r0, r8)     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
        L_0x01f3:
            r17 = 0
            goto L_0x027d
        L_0x01f7:
            r4 = 2
            goto L_0x021e
        L_0x01f9:
            r1 = -1
            android.content.ContentValues r0 = new android.content.ContentValues     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            r0.<init>()     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            r4 = 2
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            r0.put(r2, r4)     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            r4.<init>()     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            r4.append(r9)     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            r4.append(r11)     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            java.lang.String r4 = r4.toString()     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            r8 = 0
            r13.update(r7, r0, r4, r8)     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
            goto L_0x027b
        L_0x021c:
            r1 = -1
            goto L_0x01f7
        L_0x021e:
            r1 = r29
            r0 = r32
            r10 = r14
            r12 = r16
            r19 = r18
            r11 = r21
            r14 = r22
            r4 = r24
            r8 = r26
            r18 = r6
            r16 = r15
            r6 = r23
        L_0x0235:
            r15 = r25
            goto L_0x0077
        L_0x0239:
            r18 = r1
            r26 = r8
            r25 = r15
            r15 = r16
            r1 = -1
            r4 = 2
            r16 = r12
        L_0x0245:
            r19 = r18
        L_0x0247:
            r1 = r29
            r0 = r32
            r18 = r6
            r10 = r14
            r12 = r16
            r11 = r21
            r14 = r22
            r6 = r23
            r4 = r24
            r8 = r26
            r16 = r15
            goto L_0x0235
        L_0x025d:
            r0 = move-exception
            r23 = r6
            goto L_0x0109
        L_0x0262:
            r0 = move-exception
            r23 = r6
            goto L_0x01c7
        L_0x0267:
            r0 = move-exception
            r23 = r6
            goto L_0x01cd
        L_0x026c:
            r24 = r4
            r23 = r6
            r26 = r8
            r16 = r12
            r22 = r14
            r25 = r15
            r6 = r18
            r1 = -1
        L_0x027b:
            r17 = 1
        L_0x027d:
            if (r3 == 0) goto L_0x0282
            r3.close()     // Catch:{ SQLiteException -> 0x01cc, Exception -> 0x01c6, all -> 0x0108 }
        L_0x0282:
            r10 = r3
            r3 = r17
            goto L_0x02ae
        L_0x0286:
            r0 = move-exception
            r23 = r6
            r12 = 0
        L_0x028a:
            r1 = r29
            goto L_0x03c8
        L_0x028e:
            r0 = move-exception
            r23 = r6
            r12 = 0
        L_0x0292:
            r1 = r29
            goto L_0x039b
        L_0x0296:
            r0 = move-exception
            r23 = r6
            r12 = 0
        L_0x029a:
            r1 = r29
            goto L_0x03b1
        L_0x029e:
            r24 = r4
            r23 = r6
            r26 = r8
            r6 = r10
            r16 = r12
            r22 = r14
            r25 = r15
            r1 = -1
            r3 = 1
            r10 = 0
        L_0x02ae:
            if (r3 == 0) goto L_0x033a
            com.transsion.athena.aethna.athena r0 = com.transsion.athena.aethna.athena.c()     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            android.util.Pair r0 = r0.i()     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            java.lang.Object r3 = r0.first     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            r3.intValue()     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            java.lang.String r4 = r6.toString()     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            java.lang.Object r0 = r0.second     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            byte[] r0 = (byte[]) r0     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            java.lang.String r0 = com.transsion.athena.anateh.anehat.a((java.lang.String) r4, (byte[]) r0)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            if (r0 == 0) goto L_0x033a
            android.content.ContentValues r4 = new android.content.ContentValues     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            r4.<init>()     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            java.lang.Long r6 = java.lang.Long.valueOf(r26)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            r8 = r16
            r4.put(r8, r6)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            r4.put(r5, r0)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r32)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            r4.put(r2, r0)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            r0 = r25
            r4.put(r0, r3)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            java.lang.String r0 = "created_at"
            long r2 = r31.getTrackTs()     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            r4.put(r0, r2)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            boolean r0 = com.transsion.athena.taaneh.anehat.b((long) r26)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            if (r0 == 0) goto L_0x0319
            java.lang.String r0 = "ext"
            java.lang.String r2 = r31.getEventName()     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            r4.put(r0, r2)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            goto L_0x0319
        L_0x0307:
            r0 = move-exception
            r1 = r29
            r12 = r10
            goto L_0x03c8
        L_0x030d:
            r0 = move-exception
            r1 = r29
            r12 = r10
            goto L_0x039b
        L_0x0313:
            r0 = move-exception
            r1 = r29
            r12 = r10
            goto L_0x03b1
        L_0x0319:
            java.lang.String r0 = r31.getBootId()     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            if (r0 == 0) goto L_0x0335
            java.lang.String r0 = "er_ts"
            long r2 = r31.getTrackErTs()     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            r4.put(r0, r2)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            java.lang.String r0 = "boot_id"
            java.lang.String r2 = r31.getBootId()     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            r4.put(r0, r2)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
        L_0x0335:
            r2 = 0
            r13.insert(r7, r2, r4)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            goto L_0x033c
        L_0x033a:
            r8 = r16
        L_0x033c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            r0.<init>()     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            java.lang.String r2 = "SELECT COUNT(*) FROM "
            r0.append(r2)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            r0.append(r7)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            r2 = r24
            r0.append(r2)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            r0.append(r8)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            r2 = r22
            r0.append(r2)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            r2 = r26
            r0.append(r2)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            java.lang.String r0 = r0.toString()     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            r2 = 0
            android.database.Cursor r12 = r13.rawQuery(r0, r2)     // Catch:{ SQLiteException -> 0x0313, Exception -> 0x030d, all -> 0x0307 }
            if (r12 == 0) goto L_0x037b
            boolean r0 = r12.moveToNext()     // Catch:{ SQLiteException -> 0x0378, Exception -> 0x0375, all -> 0x0372 }
            if (r0 == 0) goto L_0x037b
            r0 = 0
            int r14 = r12.getInt(r0)     // Catch:{ SQLiteException -> 0x0378, Exception -> 0x0375, all -> 0x0372 }
            goto L_0x037c
        L_0x0372:
            r0 = move-exception
            goto L_0x028a
        L_0x0375:
            r0 = move-exception
            goto L_0x0292
        L_0x0378:
            r0 = move-exception
            goto L_0x029a
        L_0x037b:
            r14 = r1
        L_0x037c:
            if (r12 == 0) goto L_0x0381
            r12.close()
        L_0x0381:
            r1 = r29
            com.transsion.athena.data.anateh.athena r0 = r1.f51971b
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x038f
            com.transsion.athena.taaneh.aethna.b(r23)
            r14 = -2
        L_0x038f:
            return r14
        L_0x0390:
            r0 = move-exception
            r23 = r6
            r2 = 0
            r12 = r2
            goto L_0x03c8
        L_0x0396:
            r0 = move-exception
            r23 = r6
            r2 = 0
            r12 = r2
        L_0x039b:
            java.lang.String r2 = android.util.Log.getStackTraceString(r0)     // Catch:{ all -> 0x03aa }
            com.transsion.athena.taaneh.aethna.b(r2)     // Catch:{ all -> 0x03aa }
            com.transsion.ga.anateh r2 = new com.transsion.ga.anateh     // Catch:{ all -> 0x03aa }
            java.lang.String r3 = "addJSON"
            r2.<init>((java.lang.String) r3, (java.lang.Throwable) r0)     // Catch:{ all -> 0x03aa }
            throw r2     // Catch:{ all -> 0x03aa }
        L_0x03aa:
            r0 = move-exception
            goto L_0x03c8
        L_0x03ac:
            r0 = move-exception
            r23 = r6
            r2 = 0
            r12 = r2
        L_0x03b1:
            java.lang.String r2 = android.util.Log.getStackTraceString(r0)     // Catch:{ all -> 0x03aa }
            com.transsion.athena.taaneh.aethna.b(r2)     // Catch:{ all -> 0x03aa }
            if (r12 == 0) goto L_0x03bd
            r12.close()     // Catch:{ all -> 0x03aa }
        L_0x03bd:
            r1.a((android.database.sqlite.SQLiteException) r0)     // Catch:{ all -> 0x03aa }
            com.transsion.ga.anateh r2 = new com.transsion.ga.anateh     // Catch:{ all -> 0x03aa }
            java.lang.String r3 = "addJSON_sql"
            r2.<init>((java.lang.String) r3, (java.lang.Throwable) r0)     // Catch:{ all -> 0x03aa }
            throw r2     // Catch:{ all -> 0x03aa }
        L_0x03c8:
            if (r12 == 0) goto L_0x03cd
            r12.close()
        L_0x03cd:
            com.transsion.athena.data.anateh.athena r2 = r1.f51971b
            boolean r2 = r2.b()
            if (r2 == 0) goto L_0x03d8
            com.transsion.athena.taaneh.aethna.b(r23)
        L_0x03d8:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.data.anateh.anehat.a(com.transsion.athena.data.anateh.anehat$athena, com.transsion.athena.data.Track, int):int");
    }

    public void a(athena athena2, List<AppIdData> list, int i11) throws anateh {
        String a11 = athena2.a();
        StringBuilder sb2 = new StringBuilder();
        try {
            for (AppIdData next : list) {
                com.transsion.athena.config.data.model.anehat.a(sb2, (Object) Integer.valueOf(next.f1583a));
                next.f1586d = i11;
            }
            SQLiteDatabase b11 = b();
            if (b11 != null) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("try", Integer.valueOf(i11));
                b11.update(a11, contentValues, "appid IN (" + sb2.toString() + ")", (String[]) null);
            }
        } catch (SQLiteException e11) {
            aethna.b(Log.getStackTraceString(e11));
            a(e11);
            throw new anateh("updateEvents_sql", (Throwable) e11);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x00d0 A[Catch:{ all -> 0x0080 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00e2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.transsion.athena.data.anateh.anehat.athena r12, java.util.List<com.transsion.athena.data.AppIdData> r13, java.lang.String r14) throws com.transsion.ga.anateh {
        /*
            r11 = this;
            java.lang.String r0 = "_id"
            java.lang.String r1 = " AND "
            java.lang.String r12 = r12.a()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = 0
            android.database.sqlite.SQLiteDatabase r4 = r11.b()     // Catch:{ SQLiteException -> 0x00c5 }
            if (r4 != 0) goto L_0x001a
            if (r4 == 0) goto L_0x0019
            r4.endTransaction()
        L_0x0019:
            return
        L_0x001a:
            android.content.ContentValues r5 = new android.content.ContentValues     // Catch:{ SQLiteException -> 0x0083 }
            r5.<init>()     // Catch:{ SQLiteException -> 0x0083 }
            java.lang.String r6 = "uid"
            r5.put(r6, r14)     // Catch:{ SQLiteException -> 0x0083 }
            r4.beginTransaction()     // Catch:{ SQLiteException -> 0x0083 }
            java.util.Iterator r13 = r13.iterator()     // Catch:{ SQLiteException -> 0x0083 }
        L_0x002b:
            boolean r14 = r13.hasNext()     // Catch:{ SQLiteException -> 0x0083 }
            if (r14 == 0) goto L_0x008f
            java.lang.Object r14 = r13.next()     // Catch:{ SQLiteException -> 0x0083 }
            com.transsion.athena.data.AppIdData r14 = (com.transsion.athena.data.AppIdData) r14     // Catch:{ SQLiteException -> 0x0083 }
            java.util.List<com.transsion.athena.data.anehat> r6 = r14.f1587e     // Catch:{ SQLiteException -> 0x0083 }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ SQLiteException -> 0x0083 }
        L_0x003d:
            boolean r7 = r6.hasNext()     // Catch:{ SQLiteException -> 0x0083 }
            if (r7 == 0) goto L_0x0085
            java.lang.Object r7 = r6.next()     // Catch:{ SQLiteException -> 0x0083 }
            com.transsion.athena.data.anehat r7 = (com.transsion.athena.data.anehat) r7     // Catch:{ SQLiteException -> 0x0083 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0083 }
            r8.<init>()     // Catch:{ SQLiteException -> 0x0083 }
            java.lang.String r9 = "tid="
            r8.append(r9)     // Catch:{ SQLiteException -> 0x0083 }
            long r9 = r7.f51988a     // Catch:{ SQLiteException -> 0x0083 }
            r8.append(r9)     // Catch:{ SQLiteException -> 0x0083 }
            r8.append(r1)     // Catch:{ SQLiteException -> 0x0083 }
            r8.append(r0)     // Catch:{ SQLiteException -> 0x0083 }
            java.lang.String r9 = ">="
            r8.append(r9)     // Catch:{ SQLiteException -> 0x0083 }
            long r9 = r7.f51991d     // Catch:{ SQLiteException -> 0x0083 }
            r8.append(r9)     // Catch:{ SQLiteException -> 0x0083 }
            r8.append(r1)     // Catch:{ SQLiteException -> 0x0083 }
            r8.append(r0)     // Catch:{ SQLiteException -> 0x0083 }
            java.lang.String r9 = "<="
            r8.append(r9)     // Catch:{ SQLiteException -> 0x0083 }
            long r9 = r7.f51992e     // Catch:{ SQLiteException -> 0x0083 }
            r8.append(r9)     // Catch:{ SQLiteException -> 0x0083 }
            java.lang.String r7 = r8.toString()     // Catch:{ SQLiteException -> 0x0083 }
            r4.update(r12, r5, r7, r3)     // Catch:{ SQLiteException -> 0x0083 }
            goto L_0x003d
        L_0x0080:
            r12 = move-exception
            r3 = r4
            goto L_0x00e0
        L_0x0083:
            r12 = move-exception
            goto L_0x00c7
        L_0x0085:
            int r14 = r14.f1583a     // Catch:{ SQLiteException -> 0x0083 }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ SQLiteException -> 0x0083 }
            com.transsion.athena.config.data.model.anehat.a((java.lang.StringBuilder) r2, (java.lang.Object) r14)     // Catch:{ SQLiteException -> 0x0083 }
            goto L_0x002b
        L_0x008f:
            java.lang.String r12 = "try"
            r13 = 0
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch:{ SQLiteException -> 0x0083 }
            r5.put(r12, r13)     // Catch:{ SQLiteException -> 0x0083 }
            com.transsion.athena.data.anateh.anehat$athena r12 = com.transsion.athena.data.anateh.anehat.athena.APPID_CONFIG     // Catch:{ SQLiteException -> 0x0083 }
            java.lang.String r12 = r12.a()     // Catch:{ SQLiteException -> 0x0083 }
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0083 }
            r13.<init>()     // Catch:{ SQLiteException -> 0x0083 }
            java.lang.String r14 = "appid IN ("
            r13.append(r14)     // Catch:{ SQLiteException -> 0x0083 }
            java.lang.String r14 = r2.toString()     // Catch:{ SQLiteException -> 0x0083 }
            r13.append(r14)     // Catch:{ SQLiteException -> 0x0083 }
            java.lang.String r14 = ")"
            r13.append(r14)     // Catch:{ SQLiteException -> 0x0083 }
            java.lang.String r13 = r13.toString()     // Catch:{ SQLiteException -> 0x0083 }
            r4.update(r12, r5, r13, r3)     // Catch:{ SQLiteException -> 0x0083 }
            r4.setTransactionSuccessful()     // Catch:{ SQLiteException -> 0x0083 }
            r4.endTransaction()
            return
        L_0x00c3:
            r12 = move-exception
            goto L_0x00e0
        L_0x00c5:
            r12 = move-exception
            r4 = r3
        L_0x00c7:
            java.lang.String r13 = android.util.Log.getStackTraceString(r12)     // Catch:{ all -> 0x0080 }
            com.transsion.athena.taaneh.aethna.b(r13)     // Catch:{ all -> 0x0080 }
            if (r4 == 0) goto L_0x00d4
            r4.endTransaction()     // Catch:{ all -> 0x0080 }
            goto L_0x00d5
        L_0x00d4:
            r3 = r4
        L_0x00d5:
            r11.a((android.database.sqlite.SQLiteException) r12)     // Catch:{ all -> 0x00c3 }
            com.transsion.ga.anateh r13 = new com.transsion.ga.anateh     // Catch:{ all -> 0x00c3 }
            java.lang.String r14 = "updateEvents_sql"
            r13.<init>((java.lang.String) r14, (java.lang.Throwable) r12)     // Catch:{ all -> 0x00c3 }
            throw r13     // Catch:{ all -> 0x00c3 }
        L_0x00e0:
            if (r3 == 0) goto L_0x00e5
            r3.endTransaction()
        L_0x00e5:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.data.anateh.anehat.a(com.transsion.athena.data.anateh.anehat$athena, java.util.List, java.lang.String):void");
    }

    public void a(athena athena2, String str, long j11) throws anateh {
        String a11 = athena2.a();
        try {
            SQLiteDatabase b11 = b();
            if (b11 != null) {
                b11.execSQL("UPDATE " + a11 + " SET " + "created_at" + " = " + "er_ts" + " + " + j11 + ", " + "boot_id" + " = '' WHERE " + "boot_id" + " = '" + str + "'");
            }
        } catch (SQLiteException e11) {
            aethna.b(Log.getStackTraceString(e11));
            a(e11);
            throw new anateh("updateEvents_sql", (Throwable) e11);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x00ab A[Catch:{ all -> 0x009f }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00bb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.transsion.athena.data.anateh.anehat.athena r9, java.util.List<java.lang.Long> r10, com.transsion.athena.data.anateh.enatha<java.lang.String> r11) throws com.transsion.ga.anateh {
        /*
            r8 = this;
            java.lang.String r0 = ")"
            java.lang.String r9 = r9.a()
            java.lang.String r1 = ","
            java.lang.String r10 = com.transsion.athena.config.data.model.anehat.a((java.util.Collection<? extends java.lang.Object>) r10, (java.lang.String) r1)
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r8.b()     // Catch:{ SQLiteException -> 0x00a1 }
            if (r2 != 0) goto L_0x0014
            return
        L_0x0014:
            android.util.LongSparseArray r3 = new android.util.LongSparseArray     // Catch:{ SQLiteException -> 0x00a1 }
            r3.<init>()     // Catch:{ SQLiteException -> 0x00a1 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x00a1 }
            r4.<init>()     // Catch:{ SQLiteException -> 0x00a1 }
            java.lang.String r5 = "SELECT tid FROM "
            r4.append(r5)     // Catch:{ SQLiteException -> 0x00a1 }
            r4.append(r9)     // Catch:{ SQLiteException -> 0x00a1 }
            java.lang.String r5 = " WHERE "
            r4.append(r5)     // Catch:{ SQLiteException -> 0x00a1 }
            java.lang.String r5 = "tid"
            r4.append(r5)     // Catch:{ SQLiteException -> 0x00a1 }
            java.lang.String r5 = " IN ("
            r4.append(r5)     // Catch:{ SQLiteException -> 0x00a1 }
            r4.append(r10)     // Catch:{ SQLiteException -> 0x00a1 }
            r4.append(r0)     // Catch:{ SQLiteException -> 0x00a1 }
            java.lang.String r4 = r4.toString()     // Catch:{ SQLiteException -> 0x00a1 }
            android.database.Cursor r4 = r2.rawQuery(r4, r1)     // Catch:{ SQLiteException -> 0x00a1 }
        L_0x0043:
            if (r4 == 0) goto L_0x006e
            boolean r5 = r4.moveToNext()     // Catch:{ SQLiteException -> 0x006b, all -> 0x0068 }
            if (r5 == 0) goto L_0x006e
            r5 = 0
            long r6 = r4.getLong(r5)     // Catch:{ SQLiteException -> 0x006b, all -> 0x0068 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ SQLiteException -> 0x006b, all -> 0x0068 }
            java.lang.Object r5 = r3.get(r6, r5)     // Catch:{ SQLiteException -> 0x006b, all -> 0x0068 }
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch:{ SQLiteException -> 0x006b, all -> 0x0068 }
            int r5 = r5.intValue()     // Catch:{ SQLiteException -> 0x006b, all -> 0x0068 }
            int r5 = r5 + 1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ SQLiteException -> 0x006b, all -> 0x0068 }
            r3.put(r6, r5)     // Catch:{ SQLiteException -> 0x006b, all -> 0x0068 }
            goto L_0x0043
        L_0x0068:
            r9 = move-exception
            r1 = r4
            goto L_0x00b9
        L_0x006b:
            r9 = move-exception
            r1 = r4
            goto L_0x00a2
        L_0x006e:
            if (r4 == 0) goto L_0x0073
            r4.close()     // Catch:{ SQLiteException -> 0x006b, all -> 0x0068 }
        L_0x0073:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x006b, all -> 0x0068 }
            r5.<init>()     // Catch:{ SQLiteException -> 0x006b, all -> 0x0068 }
            java.lang.String r6 = "tid IN ("
            r5.append(r6)     // Catch:{ SQLiteException -> 0x006b, all -> 0x0068 }
            r5.append(r10)     // Catch:{ SQLiteException -> 0x006b, all -> 0x0068 }
            r5.append(r0)     // Catch:{ SQLiteException -> 0x006b, all -> 0x0068 }
            java.lang.String r10 = r5.toString()     // Catch:{ SQLiteException -> 0x006b, all -> 0x0068 }
            r2.delete(r9, r10, r1)     // Catch:{ SQLiteException -> 0x006b, all -> 0x0068 }
            if (r11 == 0) goto L_0x0099
            int r9 = r3.size()     // Catch:{ SQLiteException -> 0x006b, all -> 0x0068 }
            if (r9 <= 0) goto L_0x0099
            java.lang.String r9 = r3.toString()     // Catch:{ SQLiteException -> 0x006b, all -> 0x0068 }
            r11.a(r9)     // Catch:{ SQLiteException -> 0x006b, all -> 0x0068 }
        L_0x0099:
            if (r4 == 0) goto L_0x009e
            r4.close()
        L_0x009e:
            return
        L_0x009f:
            r9 = move-exception
            goto L_0x00b9
        L_0x00a1:
            r9 = move-exception
        L_0x00a2:
            java.lang.String r10 = android.util.Log.getStackTraceString(r9)     // Catch:{ all -> 0x009f }
            com.transsion.athena.taaneh.aethna.b(r10)     // Catch:{ all -> 0x009f }
            if (r1 == 0) goto L_0x00ae
            r1.close()     // Catch:{ all -> 0x009f }
        L_0x00ae:
            r8.a((android.database.sqlite.SQLiteException) r9)     // Catch:{ all -> 0x009f }
            com.transsion.ga.anateh r10 = new com.transsion.ga.anateh     // Catch:{ all -> 0x009f }
            java.lang.String r11 = "cleanupEvents_off_sql"
            r10.<init>((java.lang.String) r11, (java.lang.Throwable) r9)     // Catch:{ all -> 0x009f }
            throw r10     // Catch:{ all -> 0x009f }
        L_0x00b9:
            if (r1 == 0) goto L_0x00be
            r1.close()
        L_0x00be:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.data.anateh.anehat.a(com.transsion.athena.data.anateh.anehat$athena, java.util.List, com.transsion.athena.data.anateh.enatha):void");
    }

    public int a(athena athena2, int i11, enatha<String> enatha) throws anateh {
        String a11 = athena2.a();
        LongSparseArray longSparseArray = new LongSparseArray();
        Cursor cursor = null;
        try {
            SQLiteDatabase b11 = b();
            if (b11 == null) {
                return 0;
            }
            cursor = b11.rawQuery("SELECT _id,tid FROM " + a11 + " ORDER BY " + "_id" + " LIMIT " + i11, (String[]) null);
            long j11 = 0;
            while (cursor != null) {
                if (!cursor.moveToNext()) {
                    break;
                }
                long j12 = cursor.getLong(cursor.getColumnIndex("tid"));
                longSparseArray.put(j12, Integer.valueOf(((Integer) longSparseArray.get(j12, 0)).intValue() + 1));
                j11 = cursor.getLong(cursor.getColumnIndex("_id"));
            }
            if (cursor != null) {
                cursor.close();
            }
            int delete = b11.delete(a11, "_id<=" + j11 + " AND CAST(" + "tid" + " AS TEXT) NOT LIKE ?", new String[]{"9999%"});
            if (enatha != null && longSparseArray.size() > 0) {
                enatha.a(longSparseArray.toString());
            }
            if (cursor != null) {
                cursor.close();
            }
            return delete;
        } catch (SQLiteException e11) {
            aethna.b(Log.getStackTraceString(e11));
            if (cursor != null) {
                cursor.close();
            }
            a(e11);
            throw new anateh("cleanupEvents_oom_sql", (Throwable) e11);
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            throw th2;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v12, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v17, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v22, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v26, resolved type: android.database.sqlite.SQLiteDatabase} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v31, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v32, resolved type: java.lang.String} */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x023c, code lost:
        r0 = e;
        r12 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0178, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0179, code lost:
        r1 = r21;
        r9 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x017f, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0180, code lost:
        r11 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0182, code lost:
        r12 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x019a, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x019b, code lost:
        r17 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x019e, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x019f, code lost:
        r17 = r11;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0276 A[Catch:{ all -> 0x00c6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x027b A[Catch:{ all -> 0x00c6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x0282  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x0296  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x029b  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0178 A[Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }, ExcHandler: all (th java.lang.Throwable), PHI: r17 
      PHI: (r17v5 android.database.Cursor) = (r17v8 android.database.Cursor), (r17v8 android.database.Cursor), (r17v8 android.database.Cursor), (r17v8 android.database.Cursor), (r17v8 android.database.Cursor), (r17v8 android.database.Cursor), (r17v8 android.database.Cursor), (r17v12 android.database.Cursor), (r17v12 android.database.Cursor) binds: [B:77:0x01ac, B:78:?, B:95:0x0206, B:96:?, B:98:0x020c, B:101:0x022d, B:80:0x01bb, B:57:0x0119, B:62:0x0151] A[DONT_GENERATE, DONT_INLINE], Splitter:B:57:0x0119] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x019a A[ExcHandler: all (th java.lang.Throwable), PHI: r11 
      PHI: (r11v7 android.database.Cursor) = (r11v5 android.database.Cursor), (r11v9 android.database.Cursor), (r11v9 android.database.Cursor) binds: [B:47:0x00e5, B:54:0x0103, B:55:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:47:0x00e5] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.transsion.athena.data.anateh.anehat.athena r22, java.util.List<com.transsion.athena.data.AppIdData> r23, long r24, java.lang.String r26, com.transsion.athena.data.anateh.enatha<android.util.SparseArray<com.transsion.athena.data.enatha>> r27) throws com.transsion.ga.anateh {
        /*
            r21 = this;
            r1 = r26
            r2 = r27
            java.lang.String r3 = "_id"
            java.lang.String r4 = " AND "
            java.lang.String r5 = "tid="
            java.lang.String r6 = "appid"
            java.lang.String r7 = r22.a()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.util.SparseArray r8 = new android.util.SparseArray
            r8.<init>()
            r9 = 0
            java.util.Iterator r10 = r23.iterator()     // Catch:{ SQLiteException -> 0x0269, all -> 0x0265 }
        L_0x001f:
            boolean r11 = r10.hasNext()     // Catch:{ SQLiteException -> 0x0269, all -> 0x0265 }
            if (r11 == 0) goto L_0x0041
            java.lang.Object r11 = r10.next()     // Catch:{ SQLiteException -> 0x003b, all -> 0x0035 }
            com.transsion.athena.data.AppIdData r11 = (com.transsion.athena.data.AppIdData) r11     // Catch:{ SQLiteException -> 0x003b, all -> 0x0035 }
            int r11 = r11.f1583a     // Catch:{ SQLiteException -> 0x003b, all -> 0x0035 }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ SQLiteException -> 0x003b, all -> 0x0035 }
            com.transsion.athena.config.data.model.anehat.a((java.lang.StringBuilder) r0, (java.lang.Object) r11)     // Catch:{ SQLiteException -> 0x003b, all -> 0x0035 }
            goto L_0x001f
        L_0x0035:
            r0 = move-exception
        L_0x0036:
            r1 = r21
            r10 = r9
            goto L_0x0294
        L_0x003b:
            r0 = move-exception
            r10 = r9
            r11 = r10
            r12 = r11
            goto L_0x026d
        L_0x0041:
            android.database.sqlite.SQLiteDatabase r10 = r21.b()     // Catch:{ SQLiteException -> 0x0269, all -> 0x0265 }
            if (r10 != 0) goto L_0x004d
            if (r10 == 0) goto L_0x004c
            r10.endTransaction()
        L_0x004c:
            return
        L_0x004d:
            r10.beginTransaction()     // Catch:{ SQLiteException -> 0x0261, all -> 0x025c }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0261, all -> 0x025c }
            r11.<init>()     // Catch:{ SQLiteException -> 0x0261, all -> 0x025c }
            java.lang.String r12 = "SELECT * FROM "
            r11.append(r12)     // Catch:{ SQLiteException -> 0x0261, all -> 0x025c }
            com.transsion.athena.data.anateh.anehat$athena r12 = com.transsion.athena.data.anateh.anehat.athena.APPID_CONFIG     // Catch:{ SQLiteException -> 0x0261, all -> 0x025c }
            java.lang.String r12 = r12.a()     // Catch:{ SQLiteException -> 0x0261, all -> 0x025c }
            r11.append(r12)     // Catch:{ SQLiteException -> 0x0261, all -> 0x025c }
            java.lang.String r12 = " WHERE "
            r11.append(r12)     // Catch:{ SQLiteException -> 0x0261, all -> 0x025c }
            r11.append(r6)     // Catch:{ SQLiteException -> 0x0261, all -> 0x025c }
            java.lang.String r12 = " IN ("
            r11.append(r12)     // Catch:{ SQLiteException -> 0x0261, all -> 0x025c }
            r11.append(r0)     // Catch:{ SQLiteException -> 0x0261, all -> 0x025c }
            java.lang.String r0 = ")"
            r11.append(r0)     // Catch:{ SQLiteException -> 0x0261, all -> 0x025c }
            java.lang.String r0 = r11.toString()     // Catch:{ SQLiteException -> 0x0261, all -> 0x025c }
            android.database.Cursor r11 = r10.rawQuery(r0, r9)     // Catch:{ SQLiteException -> 0x0261, all -> 0x025c }
        L_0x0080:
            java.lang.String r0 = "date"
            java.lang.String r12 = "ext"
            java.lang.String r14 = "cnt"
            if (r11 == 0) goto L_0x00e0
            boolean r15 = r11.moveToNext()     // Catch:{ SQLiteException -> 0x00d2 }
            if (r15 == 0) goto L_0x00e0
            int r15 = r11.getColumnIndex(r6)     // Catch:{ SQLiteException -> 0x00d2 }
            int r15 = r11.getInt(r15)     // Catch:{ SQLiteException -> 0x00d2 }
            r13 = 9999(0x270f, float:1.4012E-41)
            if (r15 == r13) goto L_0x0080
            r13 = 1031(0x407, float:1.445E-42)
            if (r15 == r13) goto L_0x0080
            r13 = 1041(0x411, float:1.459E-42)
            if (r15 != r13) goto L_0x00a3
            goto L_0x0080
        L_0x00a3:
            int r13 = r11.getColumnIndex(r14)     // Catch:{ SQLiteException -> 0x00d2 }
            int r13 = r11.getInt(r13)     // Catch:{ SQLiteException -> 0x00d2 }
            int r0 = r11.getColumnIndex(r0)     // Catch:{ SQLiteException -> 0x00d2 }
            java.lang.String r14 = r11.getString(r0)     // Catch:{ SQLiteException -> 0x00d2 }
            int r0 = r11.getColumnIndex(r12)     // Catch:{ SQLiteException -> 0x00d2 }
            java.lang.String r0 = r11.getString(r0)     // Catch:{ SQLiteException -> 0x00d2 }
            boolean r12 = android.text.TextUtils.isEmpty(r0)     // Catch:{ SQLiteException -> 0x00d2 }
            if (r12 != 0) goto L_0x00d6
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ Exception -> 0x00cc }
            goto L_0x00d7
        L_0x00c6:
            r0 = move-exception
            r1 = r21
        L_0x00c9:
            r9 = r11
            goto L_0x0294
        L_0x00cc:
            r0 = move-exception
            r12 = r0
            r12.printStackTrace()     // Catch:{ SQLiteException -> 0x00d2 }
            goto L_0x00d6
        L_0x00d2:
            r0 = move-exception
            r12 = r9
            goto L_0x026d
        L_0x00d6:
            r0 = 0
        L_0x00d7:
            com.transsion.athena.data.enatha r12 = new com.transsion.athena.data.enatha     // Catch:{ SQLiteException -> 0x00d2 }
            r12.<init>(r15, r14, r13, r0)     // Catch:{ SQLiteException -> 0x00d2 }
            r8.put(r15, r12)     // Catch:{ SQLiteException -> 0x00d2 }
            goto L_0x0080
        L_0x00e0:
            if (r11 == 0) goto L_0x00e5
            r11.close()     // Catch:{ SQLiteException -> 0x00d2 }
        L_0x00e5:
            java.util.Iterator r6 = r23.iterator()     // Catch:{ SQLiteException -> 0x0243, all -> 0x019a }
        L_0x00e9:
            boolean r13 = r6.hasNext()     // Catch:{ SQLiteException -> 0x0243, all -> 0x019a }
            if (r13 == 0) goto L_0x0248
            java.lang.Object r13 = r6.next()     // Catch:{ SQLiteException -> 0x0243, all -> 0x019a }
            com.transsion.athena.data.AppIdData r13 = (com.transsion.athena.data.AppIdData) r13     // Catch:{ SQLiteException -> 0x0243, all -> 0x019a }
            java.util.List<com.transsion.athena.data.anehat> r15 = r13.f1587e     // Catch:{ SQLiteException -> 0x0243, all -> 0x019a }
            java.util.Iterator r15 = r15.iterator()     // Catch:{ SQLiteException -> 0x0243, all -> 0x019a }
            r16 = 0
        L_0x00fd:
            boolean r17 = r15.hasNext()     // Catch:{ SQLiteException -> 0x0243, all -> 0x019a }
            if (r17 == 0) goto L_0x01a2
            java.lang.Object r17 = r15.next()     // Catch:{ SQLiteException -> 0x019e, all -> 0x019a }
            r9 = r17
            com.transsion.athena.data.anehat r9 = (com.transsion.athena.data.anehat) r9     // Catch:{ SQLiteException -> 0x019e, all -> 0x019a }
            r23 = r6
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x019e, all -> 0x019a }
            r6.<init>()     // Catch:{ SQLiteException -> 0x019e, all -> 0x019a }
            r6.append(r5)     // Catch:{ SQLiteException -> 0x019e, all -> 0x019a }
            r17 = r11
            r18 = r12
            long r11 = r9.f51988a     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            r6.append(r11)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            r6.append(r4)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            r6.append(r3)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            java.lang.String r11 = ">="
            r6.append(r11)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            long r11 = r9.f51991d     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            r6.append(r11)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            r6.append(r4)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            r6.append(r3)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            java.lang.String r11 = "<="
            r6.append(r11)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            long r11 = r9.f51992e     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            r6.append(r11)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            java.lang.String r6 = r6.toString()     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            r11 = 0
            r10.delete(r7, r6, r11)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            boolean r6 = r9.f51995h     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            if (r6 == 0) goto L_0x0185
            android.content.ContentValues r6 = new android.content.ContentValues     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            r6.<init>()     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            java.lang.String r11 = "pt"
            java.lang.Long r12 = java.lang.Long.valueOf(r24)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            r6.put(r11, r12)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            com.transsion.athena.data.anateh.anehat$athena r11 = com.transsion.athena.data.anateh.anehat.athena.TID_CONFIG     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            java.lang.String r11 = r11.a()     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            r12.<init>()     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            r12.append(r5)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            r19 = r3
            r20 = r4
            long r3 = r9.f51988a     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            r12.append(r3)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            java.lang.String r3 = r12.toString()     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            r4 = 0
            r10.update(r11, r6, r3, r4)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            goto L_0x0189
        L_0x0178:
            r0 = move-exception
        L_0x0179:
            r1 = r21
            r9 = r17
            goto L_0x0294
        L_0x017f:
            r0 = move-exception
            r11 = r17
        L_0x0182:
            r12 = 0
            goto L_0x026d
        L_0x0185:
            r19 = r3
            r20 = r4
        L_0x0189:
            int r3 = r9.f51993f     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            int r16 = r16 + r3
            r6 = r23
            r11 = r17
            r12 = r18
            r3 = r19
            r4 = r20
            r9 = 0
            goto L_0x00fd
        L_0x019a:
            r0 = move-exception
            r17 = r11
            goto L_0x0179
        L_0x019e:
            r0 = move-exception
            r17 = r11
            goto L_0x0182
        L_0x01a2:
            r19 = r3
            r20 = r4
            r23 = r6
            r17 = r11
            r18 = r12
            android.content.ContentValues r3 = new android.content.ContentValues     // Catch:{ SQLiteException -> 0x0240, all -> 0x0178 }
            r3.<init>()     // Catch:{ SQLiteException -> 0x0240, all -> 0x0178 }
            int r4 = r13.f1583a     // Catch:{ SQLiteException -> 0x0240, all -> 0x0178 }
            java.lang.Object r4 = r8.get(r4)     // Catch:{ SQLiteException -> 0x0240, all -> 0x0178 }
            com.transsion.athena.data.enatha r4 = (com.transsion.athena.data.enatha) r4     // Catch:{ SQLiteException -> 0x0240, all -> 0x0178 }
            if (r4 == 0) goto L_0x0200
            java.lang.String r6 = r4.f52003b     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            if (r6 == 0) goto L_0x01c5
            boolean r6 = r6.equals(r1)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            if (r6 == 0) goto L_0x01ca
        L_0x01c5:
            int r6 = r13.f1583a     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            r8.remove(r6)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
        L_0x01ca:
            java.lang.String r6 = r4.f52003b     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            if (r6 == 0) goto L_0x01d4
            boolean r6 = r6.equals(r1)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            if (r6 != 0) goto L_0x01d7
        L_0x01d4:
            r6 = r18
            goto L_0x01f0
        L_0x01d7:
            int r6 = r4.f52004c     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            int r6 = r6 + r16
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            r3.put(r14, r6)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            int r4 = r4.f52005d     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            int r4 = r4 + 1
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            r6 = r18
            r3.put(r6, r4)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            goto L_0x0202
        L_0x01f0:
            r3.put(r0, r1)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r16)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            r3.put(r14, r4)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            java.lang.String r4 = "1"
            r3.put(r6, r4)     // Catch:{ SQLiteException -> 0x017f, all -> 0x0178 }
            goto L_0x0202
        L_0x0200:
            r6 = r18
        L_0x0202:
            java.lang.String r4 = "uid"
            java.lang.String r9 = ""
            r3.put(r4, r9)     // Catch:{ SQLiteException -> 0x0240, all -> 0x0178 }
            java.lang.String r4 = "try"
            r9 = 0
            java.lang.Integer r11 = java.lang.Integer.valueOf(r9)     // Catch:{ SQLiteException -> 0x0240, all -> 0x0178 }
            r3.put(r4, r11)     // Catch:{ SQLiteException -> 0x0240, all -> 0x0178 }
            com.transsion.athena.data.anateh.anehat$athena r4 = com.transsion.athena.data.anateh.anehat.athena.APPID_CONFIG     // Catch:{ SQLiteException -> 0x0240, all -> 0x0178 }
            java.lang.String r4 = r4.a()     // Catch:{ SQLiteException -> 0x0240, all -> 0x0178 }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0240, all -> 0x0178 }
            r11.<init>()     // Catch:{ SQLiteException -> 0x0240, all -> 0x0178 }
            java.lang.String r12 = "appid="
            r11.append(r12)     // Catch:{ SQLiteException -> 0x0240, all -> 0x0178 }
            int r12 = r13.f1583a     // Catch:{ SQLiteException -> 0x0240, all -> 0x0178 }
            r11.append(r12)     // Catch:{ SQLiteException -> 0x0240, all -> 0x0178 }
            java.lang.String r11 = r11.toString()     // Catch:{ SQLiteException -> 0x0240, all -> 0x0178 }
            r12 = 0
            r10.update(r4, r3, r11, r12)     // Catch:{ SQLiteException -> 0x023c, all -> 0x0178 }
            r9 = r12
            r11 = r17
            r3 = r19
            r4 = r20
            r12 = r6
            r6 = r23
            goto L_0x00e9
        L_0x023c:
            r0 = move-exception
        L_0x023d:
            r11 = r17
            goto L_0x026d
        L_0x0240:
            r0 = move-exception
            r12 = 0
            goto L_0x023d
        L_0x0243:
            r0 = move-exception
            r12 = r9
            r17 = r11
            goto L_0x026d
        L_0x0248:
            r12 = r9
            r17 = r11
            r10.setTransactionSuccessful()     // Catch:{ SQLiteException -> 0x023c, all -> 0x0178 }
            if (r2 == 0) goto L_0x0253
            r2.a(r8)     // Catch:{ SQLiteException -> 0x023c, all -> 0x0178 }
        L_0x0253:
            if (r17 == 0) goto L_0x0258
            r17.close()
        L_0x0258:
            r10.endTransaction()
            return
        L_0x025c:
            r0 = move-exception
            r12 = r9
            r1 = r21
            goto L_0x0294
        L_0x0261:
            r0 = move-exception
            r12 = r9
            r11 = r12
            goto L_0x026d
        L_0x0265:
            r0 = move-exception
            r12 = r9
            goto L_0x0036
        L_0x0269:
            r0 = move-exception
            r12 = r9
            r10 = r12
            r11 = r10
        L_0x026d:
            java.lang.String r1 = android.util.Log.getStackTraceString(r0)     // Catch:{ all -> 0x00c6 }
            com.transsion.athena.taaneh.aethna.b(r1)     // Catch:{ all -> 0x00c6 }
            if (r11 == 0) goto L_0x0279
            r11.close()     // Catch:{ all -> 0x00c6 }
        L_0x0279:
            if (r10 == 0) goto L_0x0282
            r10.endTransaction()     // Catch:{ all -> 0x00c6 }
            r1 = r21
            r9 = r12
            goto L_0x0285
        L_0x0282:
            r1 = r21
            r9 = r10
        L_0x0285:
            r1.a((android.database.sqlite.SQLiteException) r0)     // Catch:{ all -> 0x0290 }
            com.transsion.ga.anateh r2 = new com.transsion.ga.anateh     // Catch:{ all -> 0x0290 }
            java.lang.String r3 = "cleanupEvents_sql"
            r2.<init>((java.lang.String) r3, (java.lang.Throwable) r0)     // Catch:{ all -> 0x0290 }
            throw r2     // Catch:{ all -> 0x0290 }
        L_0x0290:
            r0 = move-exception
            r10 = r9
            goto L_0x00c9
        L_0x0294:
            if (r9 == 0) goto L_0x0299
            r9.close()
        L_0x0299:
            if (r10 == 0) goto L_0x029e
            r10.endTransaction()
        L_0x029e:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.data.anateh.anehat.a(com.transsion.athena.data.anateh.anehat$athena, java.util.List, long, java.lang.String, com.transsion.athena.data.anateh.enatha):void");
    }

    public boolean a(athena athena2, int i11) throws anateh {
        String a11 = athena2.a();
        try {
            SQLiteDatabase b11 = b();
            if (b11 == null) {
                return false;
            }
            b11.delete(a11, "CAST(tid AS TEXT) LIKE ?", new String[]{i11 + "%"});
            return true;
        } catch (SQLiteException e11) {
            aethna.b(Log.getStackTraceString(e11));
            a(e11);
            throw new anateh("cleanupEvents_del_sql", (Throwable) e11);
        }
    }

    public void a() {
        aethna.a("deleteDB");
        try {
            this.f51971b.a();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v4, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v5, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v7, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v8, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v9, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v10, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v12, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v14, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v15, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v16, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v17, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v21, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v8, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v12, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v22, resolved type: java.lang.Object} */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x0211, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0212, code lost:
        r21 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0226, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0227, code lost:
        r3 = r39;
        r31 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x011b, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x011c, code lost:
        r1 = r32;
        r8 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0165, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0166, code lost:
        r3 = r39;
        r31 = r6;
        r22 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x016c, code lost:
        r15 = r16;
        r16 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0183, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0184, code lost:
        r3 = r39;
        r16 = r5;
        r31 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x01cf, code lost:
        r0 = e;
        r16 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01d0, code lost:
        r3 = r39;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01d3, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01d4, code lost:
        r31 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x01dc, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01dd, code lost:
        r16 = r5;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x02b4 A[Catch:{ all -> 0x02a8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x02c7  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x011b A[Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }, ExcHandler: all (th java.lang.Throwable), Splitter:B:32:0x00e1] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.transsion.athena.data.anehat a(com.transsion.athena.data.anateh.anehat.athena r33, long r34, long r36, java.lang.String r38, int r39, int r40) throws com.transsion.ga.anateh {
        /*
            r32 = this;
            r2 = r34
            r1 = r40
            java.lang.String r4 = "_eparam"
            java.lang.String r5 = "net"
            java.lang.String r6 = "event"
            com.transsion.athena.aethna.athena r0 = com.transsion.athena.aethna.athena.c()
            java.util.List r7 = r0.d()
            boolean r0 = com.transsion.athena.config.data.model.anehat.a((java.util.Collection<?>) r7)
            r8 = 0
            if (r0 == 0) goto L_0x001a
            return r8
        L_0x001a:
            java.lang.String r0 = r33.a()
            android.database.sqlite.SQLiteDatabase r9 = r32.b()     // Catch:{ SQLiteException -> 0x0289, Exception -> 0x0286, all -> 0x0282 }
            if (r9 != 0) goto L_0x0025
            return r8
        L_0x0025:
            boolean r10 = android.text.TextUtils.isEmpty(r38)     // Catch:{ SQLiteException -> 0x0289, Exception -> 0x0286, all -> 0x0282 }
            java.lang.String r11 = "created_at"
            java.lang.String r12 = " AND "
            java.lang.String r13 = "="
            java.lang.String r14 = "tid"
            java.lang.String r15 = " WHERE "
            java.lang.String r8 = "SELECT * FROM "
            r16 = r4
            java.lang.String r4 = "_id"
            if (r10 == 0) goto L_0x0086
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0082, Exception -> 0x007e, all -> 0x0078 }
            r10.<init>()     // Catch:{ SQLiteException -> 0x0082, Exception -> 0x007e, all -> 0x0078 }
            r10.append(r8)     // Catch:{ SQLiteException -> 0x0082, Exception -> 0x007e, all -> 0x0078 }
            r10.append(r0)     // Catch:{ SQLiteException -> 0x0082, Exception -> 0x007e, all -> 0x0078 }
            r10.append(r15)     // Catch:{ SQLiteException -> 0x0082, Exception -> 0x007e, all -> 0x0078 }
            r10.append(r14)     // Catch:{ SQLiteException -> 0x0082, Exception -> 0x007e, all -> 0x0078 }
            r10.append(r13)     // Catch:{ SQLiteException -> 0x0082, Exception -> 0x007e, all -> 0x0078 }
            r10.append(r2)     // Catch:{ SQLiteException -> 0x0082, Exception -> 0x007e, all -> 0x0078 }
            r10.append(r12)     // Catch:{ SQLiteException -> 0x0082, Exception -> 0x007e, all -> 0x0078 }
            r10.append(r11)     // Catch:{ SQLiteException -> 0x0082, Exception -> 0x007e, all -> 0x0078 }
            java.lang.String r0 = "<="
            r10.append(r0)     // Catch:{ SQLiteException -> 0x0082, Exception -> 0x007e, all -> 0x0078 }
            r12 = r36
            r10.append(r12)     // Catch:{ SQLiteException -> 0x0082, Exception -> 0x007e, all -> 0x0078 }
            java.lang.String r0 = " ORDER BY "
            r10.append(r0)     // Catch:{ SQLiteException -> 0x0082, Exception -> 0x007e, all -> 0x0078 }
            r10.append(r4)     // Catch:{ SQLiteException -> 0x0082, Exception -> 0x007e, all -> 0x0078 }
            java.lang.String r0 = " LIMIT "
            r10.append(r0)     // Catch:{ SQLiteException -> 0x0082, Exception -> 0x007e, all -> 0x0078 }
            r10.append(r1)     // Catch:{ SQLiteException -> 0x0082, Exception -> 0x007e, all -> 0x0078 }
            java.lang.String r0 = r10.toString()     // Catch:{ SQLiteException -> 0x0082, Exception -> 0x007e, all -> 0x0078 }
        L_0x0076:
            r8 = 0
            goto L_0x00bc
        L_0x0078:
            r0 = move-exception
            r8 = 0
        L_0x007a:
            r1 = r32
            goto L_0x02c5
        L_0x007e:
            r0 = move-exception
            r8 = 0
            goto L_0x0299
        L_0x0082:
            r0 = move-exception
            r8 = 0
            goto L_0x02ab
        L_0x0086:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x0295, Exception -> 0x0291, all -> 0x028c }
            r10.<init>()     // Catch:{ SQLiteException -> 0x0295, Exception -> 0x0291, all -> 0x028c }
            r10.append(r8)     // Catch:{ SQLiteException -> 0x0295, Exception -> 0x0291, all -> 0x028c }
            r10.append(r0)     // Catch:{ SQLiteException -> 0x0295, Exception -> 0x0291, all -> 0x028c }
            r10.append(r15)     // Catch:{ SQLiteException -> 0x0295, Exception -> 0x0291, all -> 0x028c }
            r10.append(r14)     // Catch:{ SQLiteException -> 0x0295, Exception -> 0x0291, all -> 0x028c }
            r10.append(r13)     // Catch:{ SQLiteException -> 0x0295, Exception -> 0x0291, all -> 0x028c }
            r10.append(r2)     // Catch:{ SQLiteException -> 0x0295, Exception -> 0x0291, all -> 0x028c }
            r10.append(r12)     // Catch:{ SQLiteException -> 0x0295, Exception -> 0x0291, all -> 0x028c }
            java.lang.String r0 = "uid"
            r10.append(r0)     // Catch:{ SQLiteException -> 0x0295, Exception -> 0x0291, all -> 0x028c }
            java.lang.String r0 = "='"
            r10.append(r0)     // Catch:{ SQLiteException -> 0x0295, Exception -> 0x0291, all -> 0x028c }
            r0 = r38
            r10.append(r0)     // Catch:{ SQLiteException -> 0x0295, Exception -> 0x0291, all -> 0x028c }
            java.lang.String r0 = "' ORDER BY "
            r10.append(r0)     // Catch:{ SQLiteException -> 0x0295, Exception -> 0x0291, all -> 0x028c }
            r10.append(r4)     // Catch:{ SQLiteException -> 0x0295, Exception -> 0x0291, all -> 0x028c }
            java.lang.String r0 = r10.toString()     // Catch:{ SQLiteException -> 0x0295, Exception -> 0x0291, all -> 0x028c }
            goto L_0x0076
        L_0x00bc:
            android.database.Cursor r13 = r9.rawQuery(r0, r8)     // Catch:{ SQLiteException -> 0x0289, Exception -> 0x0286, all -> 0x0282 }
            if (r13 == 0) goto L_0x027b
            int r0 = r13.getCount()     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            if (r0 != 0) goto L_0x00ca
            goto L_0x027b
        L_0x00ca:
            int r8 = r13.getCount()     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            r9.<init>()     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            java.lang.String r10 = ""
            r22 = r10
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
        L_0x00e1:
            boolean r0 = r13.moveToNext()     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            if (r0 == 0) goto L_0x024d
            int r0 = r13.getColumnIndex(r6)     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            java.lang.String r0 = r13.getString(r0)     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            int r12 = r13.getColumnIndex(r11)     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            long r25 = r13.getLong(r12)     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            java.lang.String r12 = "pi"
            int r12 = r13.getColumnIndex(r12)     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            int r12 = r13.getInt(r12)     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            java.lang.String r14 = "et"
            int r14 = r13.getColumnIndex(r14)     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            int r14 = r13.getInt(r14)     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            r15 = -1
            if (r12 == r15) goto L_0x0118
            java.lang.Object r15 = r7.get(r12)     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            byte[] r15 = (byte[]) r15     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            java.lang.String r0 = com.transsion.athena.anateh.anehat.a((java.lang.String) r0, (byte[]) r15, (int) r12)     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
        L_0x0118:
            r29 = 0
            goto L_0x0129
        L_0x011b:
            r0 = move-exception
            r1 = r32
            r8 = r13
            goto L_0x02c5
        L_0x0121:
            r0 = move-exception
            r8 = r13
            goto L_0x0299
        L_0x0125:
            r0 = move-exception
            r8 = r13
            goto L_0x02ab
        L_0x0129:
            int r12 = (r17 > r29 ? 1 : (r17 == r29 ? 0 : -1))
            if (r12 != 0) goto L_0x0135
            int r12 = r13.getColumnIndex(r4)     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            long r17 = r13.getLong(r12)     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
        L_0x0135:
            if (r0 == 0) goto L_0x0231
            if (r14 == 0) goto L_0x0145
            java.lang.String r12 = "&add"
            java.lang.String r0 = r0.replace(r12, r10)     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            java.lang.String r12 = "&append"
            java.lang.String r0 = r0.replace(r12, r10)     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
        L_0x0145:
            org.json.JSONObject r12 = new org.json.JSONObject     // Catch:{ Exception -> 0x0226, all -> 0x011b }
            r12.<init>(r0)     // Catch:{ Exception -> 0x0226, all -> 0x011b }
            java.lang.Object r14 = r12.remove(r6)     // Catch:{ Exception -> 0x0226, all -> 0x011b }
            java.lang.String r14 = (java.lang.String) r14     // Catch:{ Exception -> 0x0226, all -> 0x011b }
            boolean r15 = r12.has(r5)     // Catch:{ Exception -> 0x021b, all -> 0x011b }
            if (r15 == 0) goto L_0x0172
            java.lang.Object r15 = r12.remove(r5)     // Catch:{ Exception -> 0x0165, all -> 0x011b }
            java.lang.Integer r15 = (java.lang.Integer) r15     // Catch:{ Exception -> 0x0165, all -> 0x011b }
            int r15 = r15.intValue()     // Catch:{ Exception -> 0x0165, all -> 0x011b }
            r27 = r15
            r15 = r16
            goto L_0x0176
        L_0x0165:
            r0 = move-exception
            r3 = r39
            r31 = r6
            r22 = r14
        L_0x016c:
            r15 = r16
            r16 = r5
            goto L_0x022d
        L_0x0172:
            r15 = r16
            r27 = 0
        L_0x0176:
            boolean r16 = r12.has(r15)     // Catch:{ Exception -> 0x0183, all -> 0x011b }
            if (r16 == 0) goto L_0x018e
            java.lang.Object r16 = r12.remove(r15)     // Catch:{ Exception -> 0x0183, all -> 0x011b }
        L_0x0180:
            r2 = r16
            goto L_0x0194
        L_0x0183:
            r0 = move-exception
            r3 = r39
            r16 = r5
            r31 = r6
        L_0x018a:
            r22 = r14
            goto L_0x022d
        L_0x018e:
            org.json.JSONObject r16 = new org.json.JSONObject     // Catch:{ Exception -> 0x0183, all -> 0x011b }
            r16.<init>()     // Catch:{ Exception -> 0x0183, all -> 0x011b }
            goto L_0x0180
        L_0x0194:
            boolean r3 = r2 instanceof org.json.JSONObject     // Catch:{ Exception -> 0x0183, all -> 0x011b }
            if (r3 == 0) goto L_0x01e0
            int r3 = r12.length()     // Catch:{ Exception -> 0x01dc, all -> 0x011b }
            if (r3 <= 0) goto L_0x01e0
            java.util.Iterator r3 = r12.keys()     // Catch:{ Exception -> 0x01dc, all -> 0x011b }
        L_0x01a2:
            boolean r16 = r3.hasNext()     // Catch:{ Exception -> 0x01dc, all -> 0x011b }
            if (r16 == 0) goto L_0x01e0
            java.lang.Object r16 = r3.next()     // Catch:{ Exception -> 0x01dc, all -> 0x011b }
            r36 = r3
            r3 = r16
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x01dc, all -> 0x011b }
            r16 = r5
            java.lang.String r5 = "_"
            boolean r5 = r3.startsWith(r5)     // Catch:{ Exception -> 0x01d3, all -> 0x011b }
            if (r5 == 0) goto L_0x01d7
            r5 = r2
            org.json.JSONObject r5 = (org.json.JSONObject) r5     // Catch:{ Exception -> 0x01d3, all -> 0x011b }
            r31 = r6
            java.lang.Object r6 = r12.get(r3)     // Catch:{ Exception -> 0x01cf, all -> 0x011b }
            r5.put(r3, r6)     // Catch:{ Exception -> 0x01cf, all -> 0x011b }
            r3 = r36
            r5 = r16
            r6 = r31
            goto L_0x01a2
        L_0x01cf:
            r0 = move-exception
        L_0x01d0:
            r3 = r39
            goto L_0x018a
        L_0x01d3:
            r0 = move-exception
        L_0x01d4:
            r31 = r6
            goto L_0x01d0
        L_0x01d7:
            r3 = r36
            r5 = r16
            goto L_0x01a2
        L_0x01dc:
            r0 = move-exception
            r16 = r5
            goto L_0x01d4
        L_0x01e0:
            r16 = r5
            r31 = r6
            com.transsion.athena.data.anehat$athena r3 = new com.transsion.athena.data.anehat$athena     // Catch:{ Exception -> 0x01cf, all -> 0x011b }
            java.lang.String r28 = r2.toString()     // Catch:{ Exception -> 0x01cf, all -> 0x011b }
            r23 = r3
            r24 = r14
            r23.<init>(r24, r25, r27, r28)     // Catch:{ Exception -> 0x01cf, all -> 0x011b }
            r9.add(r3)     // Catch:{ Exception -> 0x01cf, all -> 0x011b }
            int r20 = r20 + 1
            int r0 = r0.length()     // Catch:{ Exception -> 0x01cf, all -> 0x011b }
            int r2 = r21 + r0
            r3 = r39
            if (r2 < r3) goto L_0x0216
            int r0 = r13.getColumnIndex(r4)     // Catch:{ Exception -> 0x0211, all -> 0x011b }
            long r3 = r13.getLong(r0)     // Catch:{ Exception -> 0x0211, all -> 0x011b }
            r11 = r2
            r23 = r3
            r4 = r14
            r6 = r17
            r10 = r20
            goto L_0x0255
        L_0x0211:
            r0 = move-exception
            r21 = r2
            goto L_0x018a
        L_0x0216:
            r21 = r2
            r22 = r14
            goto L_0x023b
        L_0x021b:
            r0 = move-exception
            r3 = r39
            r31 = r6
            r15 = r16
            r16 = r5
            goto L_0x018a
        L_0x0226:
            r0 = move-exception
            r3 = r39
            r31 = r6
            goto L_0x016c
        L_0x022d:
            r0.printStackTrace()     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            goto L_0x0239
        L_0x0231:
            r3 = r39
            r31 = r6
            r15 = r16
            r16 = r5
        L_0x0239:
            int r19 = r19 + 1
        L_0x023b:
            int r0 = r13.getColumnIndex(r4)     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            long r23 = r13.getLong(r0)     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            r2 = r34
            r5 = r16
            r6 = r31
            r16 = r15
            goto L_0x00e1
        L_0x024d:
            r6 = r17
            r10 = r20
            r11 = r21
            r4 = r22
        L_0x0255:
            r13.close()     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            if (r10 <= 0) goto L_0x0276
            int r0 = r10 + r19
            if (r8 > r0) goto L_0x0266
            if (r8 != r1) goto L_0x0263
            if (r8 != r0) goto L_0x0263
            goto L_0x0266
        L_0x0263:
            r0 = 1
            r12 = r0
            goto L_0x0267
        L_0x0266:
            r12 = 0
        L_0x0267:
            com.transsion.athena.data.anehat r0 = new com.transsion.athena.data.anehat     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            r1 = r0
            r2 = r34
            r5 = r9
            r8 = r23
            r1.<init>(r2, r4, r5, r6, r8, r10, r11, r12)     // Catch:{ SQLiteException -> 0x0125, Exception -> 0x0121, all -> 0x011b }
            r13.close()
            return r0
        L_0x0276:
            r13.close()
            r1 = 0
            return r1
        L_0x027b:
            if (r13 == 0) goto L_0x0280
            r13.close()
        L_0x0280:
            r1 = 0
            return r1
        L_0x0282:
            r0 = move-exception
            r1 = r8
            goto L_0x007a
        L_0x0286:
            r0 = move-exception
            r1 = r8
            goto L_0x0299
        L_0x0289:
            r0 = move-exception
            r1 = r8
            goto L_0x02ab
        L_0x028c:
            r0 = move-exception
            r1 = 0
            r8 = r1
            goto L_0x007a
        L_0x0291:
            r0 = move-exception
            r1 = 0
            r8 = r1
            goto L_0x0299
        L_0x0295:
            r0 = move-exception
            r1 = 0
            r8 = r1
            goto L_0x02ab
        L_0x0299:
            java.lang.String r1 = android.util.Log.getStackTraceString(r0)     // Catch:{ all -> 0x02a8 }
            com.transsion.athena.taaneh.aethna.b(r1)     // Catch:{ all -> 0x02a8 }
            com.transsion.ga.anateh r1 = new com.transsion.ga.anateh     // Catch:{ all -> 0x02a8 }
            java.lang.String r2 = "queryEventList"
            r1.<init>((java.lang.String) r2, (java.lang.Throwable) r0)     // Catch:{ all -> 0x02a8 }
            throw r1     // Catch:{ all -> 0x02a8 }
        L_0x02a8:
            r0 = move-exception
            goto L_0x007a
        L_0x02ab:
            java.lang.String r1 = android.util.Log.getStackTraceString(r0)     // Catch:{ all -> 0x02a8 }
            com.transsion.athena.taaneh.aethna.b(r1)     // Catch:{ all -> 0x02a8 }
            if (r8 == 0) goto L_0x02b7
            r8.close()     // Catch:{ all -> 0x02a8 }
        L_0x02b7:
            r1 = r32
            r1.a((android.database.sqlite.SQLiteException) r0)     // Catch:{ all -> 0x02c4 }
            com.transsion.ga.anateh r2 = new com.transsion.ga.anateh     // Catch:{ all -> 0x02c4 }
            java.lang.String r3 = "queryEventList_sql"
            r2.<init>((java.lang.String) r3, (java.lang.Throwable) r0)     // Catch:{ all -> 0x02c4 }
            throw r2     // Catch:{ all -> 0x02c4 }
        L_0x02c4:
            r0 = move-exception
        L_0x02c5:
            if (r8 == 0) goto L_0x02ca
            r8.close()
        L_0x02ca:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.data.anateh.anehat.a(com.transsion.athena.data.anateh.anehat$athena, long, long, java.lang.String, int, int):com.transsion.athena.data.anehat");
    }

    private void a(SQLiteException sQLiteException) {
        try {
            if (sQLiteException instanceof SQLiteFullException) {
                this.f51971b.close();
                return;
            }
            this.f51971b.close();
            this.f51971b.a();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void a(boolean z10) {
        if (z10) {
            try {
                this.f51971b.close();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
