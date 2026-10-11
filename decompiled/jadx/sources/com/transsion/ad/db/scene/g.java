package com.transsion.ad.db.scene;

import androidx.room.RoomDatabase;
import androidx.room.e;
import com.transsion.ad.db.scene.AdSceneLimitDao;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: source */
public final class g implements AdSceneLimitDao {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f51470a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.room.g f51471b = new a();

    /* renamed from: c  reason: collision with root package name */
    private final e f51472c = new b();

    /* compiled from: source */
    class a extends androidx.room.g {
        a() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "INSERT OR REPLACE INTO `ad_scene_limit_table` (`sceneId`,`lastDisplayAdDate`,`lastDisplayAdTimestamp`,`displayTimes`) VALUES (?,?,?,?)";
        }

        /* access modifiers changed from: protected */
        /* renamed from: f */
        public void a(z3.e eVar, AdSceneLimit adSceneLimit) {
            if (adSceneLimit.getSceneId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, adSceneLimit.getSceneId());
            }
            if (adSceneLimit.getLastDisplayAdDate() == null) {
                eVar.g(2);
            } else {
                eVar.j(2, adSceneLimit.getLastDisplayAdDate());
            }
            eVar.c(3, adSceneLimit.getLastDisplayAdTimestamp());
            eVar.c(4, (long) adSceneLimit.getDisplayTimes());
        }
    }

    /* compiled from: source */
    class b extends e {
        b() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "UPDATE OR ABORT `ad_scene_limit_table` SET `sceneId` = ?,`lastDisplayAdDate` = ?,`lastDisplayAdTimestamp` = ?,`displayTimes` = ? WHERE `sceneId` = ?";
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public void a(z3.e eVar, AdSceneLimit adSceneLimit) {
            if (adSceneLimit.getSceneId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, adSceneLimit.getSceneId());
            }
            if (adSceneLimit.getLastDisplayAdDate() == null) {
                eVar.g(2);
            } else {
                eVar.j(2, adSceneLimit.getLastDisplayAdDate());
            }
            eVar.c(3, adSceneLimit.getLastDisplayAdTimestamp());
            eVar.c(4, (long) adSceneLimit.getDisplayTimes());
            if (adSceneLimit.getSceneId() == null) {
                eVar.g(5);
            } else {
                eVar.j(5, adSceneLimit.getSceneId());
            }
        }
    }

    public g(RoomDatabase roomDatabase) {
        this.f51470a = roomDatabase;
    }

    public static List m() {
        return Collections.emptyList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object n(String str, String str2, long j11, long j12, int i11, Continuation continuation) {
        return AdSceneLimitDao.DefaultImpls.a(this, str, str2, j11, j12, i11, continuation);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object o(String str, String str2, Continuation continuation) {
        return AdSceneLimitDao.DefaultImpls.b(this, str, str2, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: com.transsion.ad.db.scene.AdSceneLimit} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: com.transsion.ad.db.scene.AdSceneLimit} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: com.transsion.ad.db.scene.AdSceneLimit} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: com.transsion.ad.db.scene.AdSceneLimit} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: com.transsion.ad.db.scene.AdSceneLimit} */
    /* JADX WARNING: type inference failed for: r4v2, types: [java.lang.String] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ com.transsion.ad.db.scene.AdSceneLimit p(java.lang.String r11, z3.b r12) {
        /*
            java.lang.String r0 = "SELECT * FROM ad_scene_limit_table WHERE sceneId = ? LIMIT 1"
            z3.e r12 = r12.D0(r0)
            r0 = 1
            if (r11 != 0) goto L_0x000f
            r12.g(r0)     // Catch:{ all -> 0x000d }
            goto L_0x0012
        L_0x000d:
            r11 = move-exception
            goto L_0x005e
        L_0x000f:
            r12.j(r0, r11)     // Catch:{ all -> 0x000d }
        L_0x0012:
            java.lang.String r11 = "sceneId"
            int r11 = androidx.room.util.k.d(r12, r11)     // Catch:{ all -> 0x000d }
            java.lang.String r0 = "lastDisplayAdDate"
            int r0 = androidx.room.util.k.d(r12, r0)     // Catch:{ all -> 0x000d }
            java.lang.String r1 = "lastDisplayAdTimestamp"
            int r1 = androidx.room.util.k.d(r12, r1)     // Catch:{ all -> 0x000d }
            java.lang.String r2 = "displayTimes"
            int r2 = androidx.room.util.k.d(r12, r2)     // Catch:{ all -> 0x000d }
            boolean r3 = r12.A0()     // Catch:{ all -> 0x000d }
            r4 = 0
            if (r3 == 0) goto L_0x005a
            boolean r3 = r12.isNull(r11)     // Catch:{ all -> 0x000d }
            if (r3 == 0) goto L_0x0039
            r6 = r4
            goto L_0x003e
        L_0x0039:
            java.lang.String r11 = r12.n0(r11)     // Catch:{ all -> 0x000d }
            r6 = r11
        L_0x003e:
            boolean r11 = r12.isNull(r0)     // Catch:{ all -> 0x000d }
            if (r11 == 0) goto L_0x0046
        L_0x0044:
            r7 = r4
            goto L_0x004b
        L_0x0046:
            java.lang.String r4 = r12.n0(r0)     // Catch:{ all -> 0x000d }
            goto L_0x0044
        L_0x004b:
            long r8 = r12.getLong(r1)     // Catch:{ all -> 0x000d }
            long r0 = r12.getLong(r2)     // Catch:{ all -> 0x000d }
            int r10 = (int) r0     // Catch:{ all -> 0x000d }
            com.transsion.ad.db.scene.AdSceneLimit r4 = new com.transsion.ad.db.scene.AdSceneLimit     // Catch:{ all -> 0x000d }
            r5 = r4
            r5.<init>(r6, r7, r8, r10)     // Catch:{ all -> 0x000d }
        L_0x005a:
            r12.close()
            return r4
        L_0x005e:
            r12.close()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.db.scene.g.p(java.lang.String, z3.b):com.transsion.ad.db.scene.AdSceneLimit");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit q(AdSceneLimit adSceneLimit, z3.b bVar) {
        this.f51471b.d(bVar, adSceneLimit);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object r(String str, String str2, long j11, Continuation continuation) {
        return AdSceneLimitDao.DefaultImpls.c(this, str, str2, j11, continuation);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit s(AdSceneLimit adSceneLimit, z3.b bVar) {
        this.f51472c.c(bVar, adSceneLimit);
        return Unit.f74408a;
    }

    public Object a(String str, Continuation continuation) {
        return androidx.room.util.b.f(this.f51470a, true, false, new e(str), continuation);
    }

    public Object b(String str, String str2, long j11, long j12, int i11, Continuation continuation) {
        return androidx.room.util.b.e(this.f51470a, new a(this, str, str2, j11, j12, i11), continuation);
    }

    public Object c(String str, String str2, long j11, Continuation continuation) {
        return androidx.room.util.b.e(this.f51470a, new b(this, str, str2, j11), continuation);
    }

    public Object d(String str, String str2, Continuation continuation) {
        return androidx.room.util.b.e(this.f51470a, new d(this, str, str2), continuation);
    }

    public Object e(AdSceneLimit adSceneLimit, Continuation continuation) {
        adSceneLimit.getClass();
        return androidx.room.util.b.f(this.f51470a, false, true, new f(this, adSceneLimit), continuation);
    }

    public Object f(AdSceneLimit adSceneLimit, Continuation continuation) {
        adSceneLimit.getClass();
        return androidx.room.util.b.f(this.f51470a, false, true, new c(this, adSceneLimit), continuation);
    }
}
