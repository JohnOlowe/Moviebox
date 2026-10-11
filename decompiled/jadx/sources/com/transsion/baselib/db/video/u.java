package com.transsion.baselib.db.video;

import androidx.room.RoomDatabase;
import androidx.room.g;
import androidx.room.util.k;
import com.transsion.baselib.db.video.UGCCollectionVideoGroupDao;
import ij.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import z3.e;

/* compiled from: source */
public final class u implements UGCCollectionVideoGroupDao {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f52477a;

    /* renamed from: b  reason: collision with root package name */
    private final g f52478b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final b f52479c = new b();

    /* compiled from: source */
    class a extends g {
        a() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "INSERT OR REPLACE INTO `ugc_collection_video_group` (`collectionId`,`ugcVideoIds`) VALUES (?,?)";
        }

        /* access modifiers changed from: protected */
        /* renamed from: f */
        public void a(e eVar, UGCCollectionVideoGroup uGCCollectionVideoGroup) {
            if (uGCCollectionVideoGroup.getCollectionId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, uGCCollectionVideoGroup.getCollectionId());
            }
            String a11 = u.this.f52479c.a(uGCCollectionVideoGroup.getUgcVideoIds());
            if (a11 == null) {
                eVar.g(2);
            } else {
                eVar.j(2, a11);
            }
        }
    }

    public u(RoomDatabase roomDatabase) {
        this.f52477a = roomDatabase;
        this.f52478b = new a();
    }

    public static List j() {
        return Collections.emptyList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List k(z3.b bVar) {
        String str;
        e D0 = bVar.D0("SELECT * FROM ugc_collection_video_group");
        try {
            int d11 = k.d(D0, "collectionId");
            int d12 = k.d(D0, "ugcVideoIds");
            ArrayList arrayList = new ArrayList();
            while (D0.A0()) {
                String str2 = null;
                if (D0.isNull(d11)) {
                    str = null;
                } else {
                    str = D0.n0(d11);
                }
                if (!D0.isNull(d12)) {
                    str2 = D0.n0(d12);
                }
                arrayList.add(new UGCCollectionVideoGroup(str, this.f52479c.b(str2)));
            }
            return arrayList;
        } finally {
            D0.close();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: com.transsion.baselib.db.video.UGCCollectionVideoGroup} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v5 */
    /* JADX WARNING: type inference failed for: r2v6 */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ com.transsion.baselib.db.video.UGCCollectionVideoGroup l(java.lang.String r4, z3.b r5) {
        /*
            r3 = this;
            java.lang.String r0 = "SELECT * FROM ugc_collection_video_group WHERE collectionId = ? LIMIT 1"
            z3.e r5 = r5.D0(r0)
            r0 = 1
            if (r4 != 0) goto L_0x000f
            r5.g(r0)     // Catch:{ all -> 0x000d }
            goto L_0x0012
        L_0x000d:
            r4 = move-exception
            goto L_0x004b
        L_0x000f:
            r5.j(r0, r4)     // Catch:{ all -> 0x000d }
        L_0x0012:
            java.lang.String r4 = "collectionId"
            int r4 = androidx.room.util.k.d(r5, r4)     // Catch:{ all -> 0x000d }
            java.lang.String r0 = "ugcVideoIds"
            int r0 = androidx.room.util.k.d(r5, r0)     // Catch:{ all -> 0x000d }
            boolean r1 = r5.A0()     // Catch:{ all -> 0x000d }
            r2 = 0
            if (r1 == 0) goto L_0x0047
            boolean r1 = r5.isNull(r4)     // Catch:{ all -> 0x000d }
            if (r1 == 0) goto L_0x002d
            r4 = r2
            goto L_0x0031
        L_0x002d:
            java.lang.String r4 = r5.n0(r4)     // Catch:{ all -> 0x000d }
        L_0x0031:
            boolean r1 = r5.isNull(r0)     // Catch:{ all -> 0x000d }
            if (r1 == 0) goto L_0x0038
            goto L_0x003c
        L_0x0038:
            java.lang.String r2 = r5.n0(r0)     // Catch:{ all -> 0x000d }
        L_0x003c:
            ij.b r0 = r3.f52479c     // Catch:{ all -> 0x000d }
            java.util.ArrayList r0 = r0.b(r2)     // Catch:{ all -> 0x000d }
            com.transsion.baselib.db.video.UGCCollectionVideoGroup r2 = new com.transsion.baselib.db.video.UGCCollectionVideoGroup     // Catch:{ all -> 0x000d }
            r2.<init>(r4, r0)     // Catch:{ all -> 0x000d }
        L_0x0047:
            r5.close()
            return r2
        L_0x004b:
            r5.close()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.u.l(java.lang.String, z3.b):com.transsion.baselib.db.video.UGCCollectionVideoGroup");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit m(UGCCollectionVideoGroup uGCCollectionVideoGroup, z3.b bVar) {
        this.f52478b.d(bVar, uGCCollectionVideoGroup);
        return Unit.f74408a;
    }

    public Object a(String str, List list, Continuation continuation) {
        return UGCCollectionVideoGroupDao.DefaultImpls.a(this, str, list, continuation);
    }

    public Object b(UGCCollectionVideoGroup uGCCollectionVideoGroup, Continuation continuation) {
        uGCCollectionVideoGroup.getClass();
        return androidx.room.util.b.f(this.f52477a, false, true, new t(this, uGCCollectionVideoGroup), continuation);
    }

    public Object c(String str, Continuation continuation) {
        return UGCCollectionVideoGroupDao.DefaultImpls.b(this, str, continuation);
    }

    public Object d(String str, Continuation continuation) {
        return androidx.room.util.b.f(this.f52477a, true, false, new s(this, str), continuation);
    }

    public Object e(Continuation continuation) {
        return androidx.room.util.b.f(this.f52477a, true, false, new r(this), continuation);
    }
}
