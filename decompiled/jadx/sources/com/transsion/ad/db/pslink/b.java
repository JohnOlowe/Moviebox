package com.transsion.ad.db.pslink;

import androidx.room.RoomDatabase;
import androidx.room.e;
import androidx.room.g;
import com.transsion.ad.db.pslink.AttributionPoint;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import mi.h;
import mi.i;
import mi.j;
import mi.k;

/* compiled from: source */
public final class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f51444a;

    /* renamed from: b  reason: collision with root package name */
    private final g f51445b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final AttributionPoint.b f51446c = new AttributionPoint.b();

    /* renamed from: d  reason: collision with root package name */
    private final e f51447d;

    /* renamed from: e  reason: collision with root package name */
    private final e f51448e;

    /* compiled from: source */
    class a extends g {
        a() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "INSERT OR ABORT INTO `attribution_points` (`id`,`psId`,`failCount`,`reportUrl`,`type`,`updateTimestamp`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }

        /* access modifiers changed from: protected */
        /* renamed from: f */
        public void a(z3.e eVar, AttributionPoint attributionPoint) {
            eVar.c(1, (long) attributionPoint.getId());
            if (attributionPoint.getPsId() == null) {
                eVar.g(2);
            } else {
                eVar.j(2, attributionPoint.getPsId());
            }
            eVar.c(3, (long) attributionPoint.getFailCount());
            if (attributionPoint.getReportUrl() == null) {
                eVar.g(4);
            } else {
                eVar.j(4, attributionPoint.getReportUrl());
            }
            String a11 = b.this.f51446c.a(attributionPoint.getType());
            if (a11 == null) {
                eVar.g(5);
            } else {
                eVar.j(5, a11);
            }
            eVar.c(6, attributionPoint.getUpdateTimestamp());
        }
    }

    /* renamed from: com.transsion.ad.db.pslink.b$b  reason: collision with other inner class name */
    /* compiled from: source */
    class C0656b extends e {
        C0656b() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "DELETE FROM `attribution_points` WHERE `id` = ?";
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public void a(z3.e eVar, AttributionPoint attributionPoint) {
            eVar.c(1, (long) attributionPoint.getId());
        }
    }

    /* compiled from: source */
    class c extends e {
        c() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "UPDATE OR ABORT `attribution_points` SET `id` = ?,`psId` = ?,`failCount` = ?,`reportUrl` = ?,`type` = ?,`updateTimestamp` = ? WHERE `id` = ?";
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public void a(z3.e eVar, AttributionPoint attributionPoint) {
            eVar.c(1, (long) attributionPoint.getId());
            if (attributionPoint.getPsId() == null) {
                eVar.g(2);
            } else {
                eVar.j(2, attributionPoint.getPsId());
            }
            eVar.c(3, (long) attributionPoint.getFailCount());
            if (attributionPoint.getReportUrl() == null) {
                eVar.g(4);
            } else {
                eVar.j(4, attributionPoint.getReportUrl());
            }
            String a11 = b.this.f51446c.a(attributionPoint.getType());
            if (a11 == null) {
                eVar.g(5);
            } else {
                eVar.j(5, a11);
            }
            eVar.c(6, attributionPoint.getUpdateTimestamp());
            eVar.c(7, (long) attributionPoint.getId());
        }
    }

    public b(RoomDatabase roomDatabase) {
        this.f51444a = roomDatabase;
        this.f51445b = new a();
        this.f51447d = new C0656b();
        this.f51448e = new c();
    }

    public static List l() {
        return Collections.emptyList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit m(AttributionPoint attributionPoint, z3.b bVar) {
        this.f51447d.c(bVar, attributionPoint);
        return Unit.f74408a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: com.transsion.ad.db.pslink.AttributionPoint} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r8v0 */
    /* JADX WARNING: type inference failed for: r8v4 */
    /* JADX WARNING: type inference failed for: r11v1, types: [com.transsion.ad.db.pslink.AttributionPoint] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ com.transsion.ad.db.pslink.AttributionPoint n(long r20, long r22, z3.b r24) {
        /*
            r19 = this;
            java.lang.String r0 = "SELECT * FROM attribution_points WHERE ? - updateTimestamp >= ? ORDER BY CASE type WHEN 'CLICK' THEN 0 ELSE 1 END, failCount ASC, updateTimestamp DESC LIMIT 1"
            r1 = r24
            z3.e r1 = r1.D0(r0)
            r0 = 1
            r2 = r20
            r1.c(r0, r2)     // Catch:{ all -> 0x0084 }
            r0 = 2
            r2 = r22
            r1.c(r0, r2)     // Catch:{ all -> 0x0084 }
            java.lang.String r0 = "id"
            int r0 = androidx.room.util.k.d(r1, r0)     // Catch:{ all -> 0x0084 }
            java.lang.String r2 = "psId"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0084 }
            java.lang.String r3 = "failCount"
            int r3 = androidx.room.util.k.d(r1, r3)     // Catch:{ all -> 0x0084 }
            java.lang.String r4 = "reportUrl"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x0084 }
            java.lang.String r5 = "type"
            int r5 = androidx.room.util.k.d(r1, r5)     // Catch:{ all -> 0x0084 }
            java.lang.String r6 = "updateTimestamp"
            int r6 = androidx.room.util.k.d(r1, r6)     // Catch:{ all -> 0x0084 }
            boolean r7 = r1.A0()     // Catch:{ all -> 0x0084 }
            r8 = 0
            if (r7 == 0) goto L_0x0088
            long r9 = r1.getLong(r0)     // Catch:{ all -> 0x0084 }
            int r12 = (int) r9     // Catch:{ all -> 0x0084 }
            boolean r0 = r1.isNull(r2)     // Catch:{ all -> 0x0084 }
            if (r0 == 0) goto L_0x004c
            r13 = r8
            goto L_0x0051
        L_0x004c:
            java.lang.String r0 = r1.n0(r2)     // Catch:{ all -> 0x0084 }
            r13 = r0
        L_0x0051:
            long r2 = r1.getLong(r3)     // Catch:{ all -> 0x0084 }
            int r14 = (int) r2     // Catch:{ all -> 0x0084 }
            boolean r0 = r1.isNull(r4)     // Catch:{ all -> 0x0084 }
            if (r0 == 0) goto L_0x005e
            r15 = r8
            goto L_0x0063
        L_0x005e:
            java.lang.String r0 = r1.n0(r4)     // Catch:{ all -> 0x0084 }
            r15 = r0
        L_0x0063:
            boolean r0 = r1.isNull(r5)     // Catch:{ all -> 0x0084 }
            if (r0 == 0) goto L_0x006c
        L_0x0069:
            r2 = r19
            goto L_0x0071
        L_0x006c:
            java.lang.String r8 = r1.n0(r5)     // Catch:{ all -> 0x0084 }
            goto L_0x0069
        L_0x0071:
            com.transsion.ad.db.pslink.AttributionPoint$b r0 = r2.f51446c     // Catch:{ all -> 0x0082 }
            com.transsion.ad.db.pslink.AttributionPoint$AttributionType r16 = r0.b(r8)     // Catch:{ all -> 0x0082 }
            long r17 = r1.getLong(r6)     // Catch:{ all -> 0x0082 }
            com.transsion.ad.db.pslink.AttributionPoint r8 = new com.transsion.ad.db.pslink.AttributionPoint     // Catch:{ all -> 0x0082 }
            r11 = r8
            r11.<init>(r12, r13, r14, r15, r16, r17)     // Catch:{ all -> 0x0082 }
            goto L_0x008a
        L_0x0082:
            r0 = move-exception
            goto L_0x008e
        L_0x0084:
            r0 = move-exception
            r2 = r19
            goto L_0x008e
        L_0x0088:
            r2 = r19
        L_0x008a:
            r1.close()
            return r8
        L_0x008e:
            r1.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.db.pslink.b.n(long, long, z3.b):com.transsion.ad.db.pslink.AttributionPoint");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit o(AttributionPoint attributionPoint, z3.b bVar) {
        this.f51445b.d(bVar, attributionPoint);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean p(String str, AttributionPoint.AttributionType attributionType, String str2, z3.b bVar) {
        Integer num;
        z3.e D0 = bVar.D0("SELECT EXISTS(SELECT 1 FROM attribution_points WHERE psId = ? AND type = ? AND reportUrl = ?)");
        boolean z10 = true;
        if (str == null) {
            try {
                D0.g(1);
            } catch (Throwable th2) {
                D0.close();
                throw th2;
            }
        } else {
            D0.j(1, str);
        }
        String a11 = this.f51446c.a(attributionType);
        if (a11 == null) {
            D0.g(2);
        } else {
            D0.j(2, a11);
        }
        if (str2 == null) {
            D0.g(3);
        } else {
            D0.j(3, str2);
        }
        Boolean bool = null;
        if (D0.A0()) {
            if (D0.isNull(0)) {
                num = null;
            } else {
                num = Integer.valueOf((int) D0.getLong(0));
            }
            if (num != null) {
                if (num.intValue() == 0) {
                    z10 = false;
                }
                bool = Boolean.valueOf(z10);
            }
        }
        D0.close();
        return bool;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit q(AttributionPoint attributionPoint, z3.b bVar) {
        this.f51448e.c(bVar, attributionPoint);
        return Unit.f74408a;
    }

    public Object a(AttributionPoint attributionPoint, Continuation continuation) {
        attributionPoint.getClass();
        return androidx.room.util.b.f(this.f51444a, false, true, new i(this, attributionPoint), continuation);
    }

    public Object b(AttributionPoint attributionPoint, Continuation continuation) {
        attributionPoint.getClass();
        return androidx.room.util.b.f(this.f51444a, false, true, new k(this, attributionPoint), continuation);
    }

    public Object c(String str, AttributionPoint.AttributionType attributionType, String str2, Continuation continuation) {
        return androidx.room.util.b.f(this.f51444a, true, false, new mi.g(this, str, attributionType, str2), continuation);
    }

    public Object d(long j11, long j12, Continuation continuation) {
        return androidx.room.util.b.f(this.f51444a, true, false, new j(this, j11, j12), continuation);
    }

    public Object e(AttributionPoint attributionPoint, Continuation continuation) {
        attributionPoint.getClass();
        return androidx.room.util.b.f(this.f51444a, false, true, new h(this, attributionPoint), continuation);
    }
}
