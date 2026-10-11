package com.transsion.shorttv.db;

import androidx.room.RoomDatabase;
import androidx.room.e;
import androidx.room.g;
import com.transsion.shorttv.db.ShortTvAdUnlockDao;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: source */
public final class d implements ShortTvAdUnlockDao {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f65225a;

    /* renamed from: b  reason: collision with root package name */
    private final g f65226b = new a();

    /* renamed from: c  reason: collision with root package name */
    private final e f65227c = new b();

    /* compiled from: source */
    class a extends g {
        a() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "INSERT OR REPLACE INTO `short_tv_ad_unlock_state` (`subjectId`,`unlockedEps`) VALUES (?,?)";
        }

        /* access modifiers changed from: protected */
        /* renamed from: f */
        public void a(z3.e eVar, e eVar2) {
            if (eVar2.a() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, eVar2.a());
            }
            if (eVar2.b() == null) {
                eVar.g(2);
            } else {
                eVar.j(2, eVar2.b());
            }
        }
    }

    /* compiled from: source */
    class b extends e {
        b() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "UPDATE OR ABORT `short_tv_ad_unlock_state` SET `subjectId` = ?,`unlockedEps` = ? WHERE `subjectId` = ?";
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public void a(z3.e eVar, e eVar2) {
            if (eVar2.a() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, eVar2.a());
            }
            if (eVar2.b() == null) {
                eVar.g(2);
            } else {
                eVar.j(2, eVar2.b());
            }
            if (eVar2.a() == null) {
                eVar.g(3);
            } else {
                eVar.j(3, eVar2.a());
            }
        }
    }

    public d(RoomDatabase roomDatabase) {
        this.f65225a = roomDatabase;
    }

    public static List h() {
        return Collections.emptyList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit i(e eVar, z3.b bVar) {
        this.f65226b.d(bVar, eVar);
        return Unit.f74408a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: com.transsion.shorttv.db.e} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v3 */
    /* JADX WARNING: type inference failed for: r2v5 */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ com.transsion.shorttv.db.e j(java.lang.String r3, z3.b r4) {
        /*
            java.lang.String r0 = "SELECT * FROM short_tv_ad_unlock_state WHERE subjectId=?"
            z3.e r4 = r4.D0(r0)
            r0 = 1
            if (r3 != 0) goto L_0x000f
            r4.g(r0)     // Catch:{ all -> 0x000d }
            goto L_0x0012
        L_0x000d:
            r3 = move-exception
            goto L_0x0046
        L_0x000f:
            r4.j(r0, r3)     // Catch:{ all -> 0x000d }
        L_0x0012:
            java.lang.String r3 = "subjectId"
            int r3 = androidx.room.util.k.d(r4, r3)     // Catch:{ all -> 0x000d }
            java.lang.String r0 = "unlockedEps"
            int r0 = androidx.room.util.k.d(r4, r0)     // Catch:{ all -> 0x000d }
            boolean r1 = r4.A0()     // Catch:{ all -> 0x000d }
            r2 = 0
            if (r1 == 0) goto L_0x0042
            boolean r1 = r4.isNull(r3)     // Catch:{ all -> 0x000d }
            if (r1 == 0) goto L_0x002d
            r3 = r2
            goto L_0x0031
        L_0x002d:
            java.lang.String r3 = r4.n0(r3)     // Catch:{ all -> 0x000d }
        L_0x0031:
            boolean r1 = r4.isNull(r0)     // Catch:{ all -> 0x000d }
            if (r1 == 0) goto L_0x0038
            goto L_0x003c
        L_0x0038:
            java.lang.String r2 = r4.n0(r0)     // Catch:{ all -> 0x000d }
        L_0x003c:
            com.transsion.shorttv.db.e r0 = new com.transsion.shorttv.db.e     // Catch:{ all -> 0x000d }
            r0.<init>(r3, r2)     // Catch:{ all -> 0x000d }
            r2 = r0
        L_0x0042:
            r4.close()
            return r2
        L_0x0046:
            r4.close()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.db.d.j(java.lang.String, z3.b):com.transsion.shorttv.db.e");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit k(e eVar, z3.b bVar) {
        this.f65227c.c(bVar, eVar);
        return Unit.f74408a;
    }

    public Object a(String str, Continuation continuation) {
        return androidx.room.util.b.f(this.f65225a, true, false, new a(str), continuation);
    }

    public Object b(e eVar, Continuation continuation) {
        return ShortTvAdUnlockDao.DefaultImpls.a(this, eVar, continuation);
    }

    public Object c(e eVar, Continuation continuation) {
        eVar.getClass();
        return androidx.room.util.b.f(this.f65225a, false, true, new b(this, eVar), continuation);
    }

    public Object d(e eVar, Continuation continuation) {
        eVar.getClass();
        return androidx.room.util.b.f(this.f65225a, false, true, new c(this, eVar), continuation);
    }
}
