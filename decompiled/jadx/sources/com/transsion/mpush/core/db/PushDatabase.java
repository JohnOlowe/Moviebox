package com.transsion.mpush.core.db;

import a4.d;
import android.content.Context;
import androidx.room.RoomDatabase;
import androidx.room.q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mn.j;
import y3.c;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/transsion/mpush/core/db/PushDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Lmn/a;", "j0", "()Lmn/a;", "Lmn/j;", "k0", "()Lmn/j;", "p", "b", "MBPush_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class PushDatabase extends RoomDatabase {

    /* renamed from: p  reason: collision with root package name */
    public static final b f56369p = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public static final a f56370q = new a();
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public static volatile PushDatabase f56371r;

    /* compiled from: source */
    public static final class a extends c {
        a() {
            super(1, 2);
        }

        public void a(d dVar) {
            Intrinsics.h(dVar, "database");
            if (!PushDatabase.f56369p.c(dVar, "msg_standard", "push_time")) {
                dVar.E("ALTER TABLE msg_standard ADD COLUMN push_time TEXT");
            }
        }
    }

    /* compiled from: source */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0047, code lost:
            r6 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0048, code lost:
            kotlin.io.CloseableKt.a(r4, r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x004b, code lost:
            throw r6;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean c(a4.d r4, java.lang.String r5, java.lang.String r6) {
            /*
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "PRAGMA table_info("
                r0.append(r1)
                r0.append(r5)
                java.lang.String r5 = ")"
                r0.append(r5)
                java.lang.String r5 = r0.toString()
                android.database.Cursor r4 = r4.i0(r5)
                java.lang.String r5 = "name"
                int r5 = r4.getColumnIndex(r5)     // Catch:{ all -> 0x003e }
                r0 = -1
                r1 = 0
                r2 = 0
                if (r5 != r0) goto L_0x0029
                kotlin.io.CloseableKt.a(r4, r2)
                return r1
            L_0x0029:
                boolean r0 = r4.moveToNext()     // Catch:{ all -> 0x003e }
                if (r0 == 0) goto L_0x0040
                java.lang.String r0 = r4.getString(r5)     // Catch:{ all -> 0x003e }
                boolean r0 = kotlin.jvm.internal.Intrinsics.c(r6, r0)     // Catch:{ all -> 0x003e }
                if (r0 == 0) goto L_0x0029
                kotlin.io.CloseableKt.a(r4, r2)
                r4 = 1
                return r4
            L_0x003e:
                r5 = move-exception
                goto L_0x0046
            L_0x0040:
                kotlin.Unit r5 = kotlin.Unit.f74408a     // Catch:{ all -> 0x003e }
                kotlin.io.CloseableKt.a(r4, r2)
                return r1
            L_0x0046:
                throw r5     // Catch:{ all -> 0x0047 }
            L_0x0047:
                r6 = move-exception
                kotlin.io.CloseableKt.a(r4, r5)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.mpush.core.db.PushDatabase.b.c(a4.d, java.lang.String, java.lang.String):boolean");
        }

        public final PushDatabase b(Context context) {
            Intrinsics.h(context, "context");
            PushDatabase g02 = PushDatabase.f56371r;
            if (g02 == null) {
                synchronized (this) {
                    g02 = PushDatabase.f56371r;
                    if (g02 == null) {
                        Context applicationContext = context.getApplicationContext();
                        Intrinsics.g(applicationContext, "getApplicationContext(...)");
                        RoomDatabase d11 = q.a(applicationContext, PushDatabase.class, "new_sdk_push_db").b(PushDatabase.f56370q).d();
                        PushDatabase.f56371r = (PushDatabase) d11;
                        g02 = (PushDatabase) d11;
                    }
                }
            }
            return g02;
        }

        private b() {
        }
    }

    public abstract mn.a j0();

    public abstract j k0();
}
