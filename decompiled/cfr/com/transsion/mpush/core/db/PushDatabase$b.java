/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.db;

import a4.d;
import android.content.Context;
import androidx.room.RoomDatabase$a;
import androidx.room.q;
import com.transsion.mpush.core.db.PushDatabase;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class PushDatabase$b {
    private PushDatabase$b() {
    }

    public /* synthetic */ PushDatabase$b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final /* synthetic */ boolean a(PushDatabase$b pushDatabase$b, d d9, String string2, String string3) {
        return pushDatabase$b.c(d9, string2, string3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean c(d closeable, String object, String string2) {
        Throwable throwable2;
        block8: {
            int n8;
            int n9;
            CharSequence charSequence;
            block7: {
                charSequence = new StringBuilder();
                String string3 = "PRAGMA table_info(";
                charSequence.append(string3);
                charSequence.append((String)object);
                charSequence.append(")");
                object = charSequence.toString();
                closeable = closeable.i0((String)object);
                object = "name";
                n9 = closeable.getColumnIndex((String)object);
                n8 = -1;
                string3 = null;
                if (n9 != n8) break block7;
                CloseableKt.a(closeable, null);
                return false;
            }
            try {
                while ((n8 = (int)(closeable.moveToNext() ? 1 : 0)) != 0) {
                    charSequence = closeable.getString(n9);
                    n8 = Intrinsics.c(string2, charSequence) ? 1 : 0;
                    if (n8 == 0) continue;
                }
            }
            catch (Throwable throwable2) {}
            {
                CloseableKt.a(closeable, null);
                return true;
            }
            object = Unit.a;
            break block8;
            CloseableKt.a(closeable, null);
            return false;
        }
        try {
            throw throwable2;
        }
        catch (Throwable throwable3) {
            CloseableKt.a(closeable, throwable2);
            throw throwable3;
        }
    }

    public final PushDatabase b(Context object) {
        Object object2;
        block14: {
            Intrinsics.h(object, "context");
            object2 = PushDatabase.g0();
            if (object2 != null) break block14;
            synchronized (this) {
                Throwable throwable2;
                block15: {
                    block13: {
                        try {
                            object2 = PushDatabase.g0();
                            if (object2 != null) break block13;
                        }
                        catch (Throwable throwable2) {}
                        object = ((Context)object).getApplicationContext();
                        object2 = "getApplicationContext(...)";
                        Intrinsics.g(object, (String)object2);
                        object2 = PushDatabase.class;
                        c[] cArray = "new_sdk_push_db";
                        object = q.a((Context)object, object2, (String)cArray);
                        object2 = PushDatabase.h0();
                        int n8 = 1;
                        cArray = new c[n8];
                        cArray[0] = object2;
                        object = ((RoomDatabase$a)object).b(cArray);
                        object2 = object = ((RoomDatabase$a)object).d();
                        object2 = (PushDatabase)object;
                        PushDatabase.i0((PushDatabase)object2);
                        object2 = object = (PushDatabase)object;
                        break block15;
                    }
                    break block14;
                }
                throw throwable2;
            }
        }
        return object2;
    }
}

