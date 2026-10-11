package com.transsion.baselib.db.video;

import androidx.room.RoomDatabase;
import androidx.room.e;
import androidx.room.g;
import com.transsion.baselib.db.video.IShortTvFavoriteStateDao;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: source */
public final class d implements IShortTvFavoriteStateDao {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f52383a;

    /* renamed from: b  reason: collision with root package name */
    private final g f52384b = new a();

    /* renamed from: c  reason: collision with root package name */
    private final e f52385c = new b();

    /* compiled from: source */
    class a extends g {
        a() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "INSERT OR REPLACE INTO `ShortTvFavoriteState` (`subjectId`,`favoriteNum`,`hasFavorite`,`favoriteTime`) VALUES (?,?,?,?)";
        }

        /* access modifiers changed from: protected */
        /* renamed from: f */
        public void a(z3.e eVar, ShortTvFavoriteState shortTvFavoriteState) {
            if (shortTvFavoriteState.getSubjectId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, shortTvFavoriteState.getSubjectId());
            }
            if (shortTvFavoriteState.getFavoriteNum() == null) {
                eVar.g(2);
            } else {
                eVar.j(2, shortTvFavoriteState.getFavoriteNum());
            }
            eVar.c(3, shortTvFavoriteState.getHasFavorite() ? 1 : 0);
            if (shortTvFavoriteState.getFavoriteTime() == null) {
                eVar.g(4);
            } else {
                eVar.j(4, shortTvFavoriteState.getFavoriteTime());
            }
        }
    }

    /* compiled from: source */
    class b extends e {
        b() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "UPDATE OR ABORT `ShortTvFavoriteState` SET `subjectId` = ?,`favoriteNum` = ?,`hasFavorite` = ?,`favoriteTime` = ? WHERE `subjectId` = ?";
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public void a(z3.e eVar, ShortTvFavoriteState shortTvFavoriteState) {
            if (shortTvFavoriteState.getSubjectId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, shortTvFavoriteState.getSubjectId());
            }
            if (shortTvFavoriteState.getFavoriteNum() == null) {
                eVar.g(2);
            } else {
                eVar.j(2, shortTvFavoriteState.getFavoriteNum());
            }
            eVar.c(3, shortTvFavoriteState.getHasFavorite() ? 1 : 0);
            if (shortTvFavoriteState.getFavoriteTime() == null) {
                eVar.g(4);
            } else {
                eVar.j(4, shortTvFavoriteState.getFavoriteTime());
            }
            if (shortTvFavoriteState.getSubjectId() == null) {
                eVar.g(5);
            } else {
                eVar.j(5, shortTvFavoriteState.getSubjectId());
            }
        }
    }

    public d(RoomDatabase roomDatabase) {
        this.f52383a = roomDatabase;
    }

    public static List h() {
        return Collections.emptyList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit i(ShortTvFavoriteState shortTvFavoriteState, z3.b bVar) {
        this.f52384b.d(bVar, shortTvFavoriteState);
        return Unit.f74408a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: com.transsion.baselib.db.video.ShortTvFavoriteState} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r5v0 */
    /* JADX WARNING: type inference failed for: r5v3 */
    /* JADX WARNING: type inference failed for: r5v5 */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ com.transsion.baselib.db.video.ShortTvFavoriteState j(java.lang.String r7, z3.b r8) {
        /*
            java.lang.String r0 = "SELECT * FROM ShortTvFavoriteState WHERE subjectId=?"
            z3.e r8 = r8.D0(r0)
            r0 = 1
            if (r7 != 0) goto L_0x000f
            r8.g(r0)     // Catch:{ all -> 0x000d }
            goto L_0x0012
        L_0x000d:
            r7 = move-exception
            goto L_0x0073
        L_0x000f:
            r8.j(r0, r7)     // Catch:{ all -> 0x000d }
        L_0x0012:
            java.lang.String r7 = "subjectId"
            int r7 = androidx.room.util.k.d(r8, r7)     // Catch:{ all -> 0x000d }
            java.lang.String r1 = "favoriteNum"
            int r1 = androidx.room.util.k.d(r8, r1)     // Catch:{ all -> 0x000d }
            java.lang.String r2 = "hasFavorite"
            int r2 = androidx.room.util.k.d(r8, r2)     // Catch:{ all -> 0x000d }
            java.lang.String r3 = "favoriteTime"
            int r3 = androidx.room.util.k.d(r8, r3)     // Catch:{ all -> 0x000d }
            boolean r4 = r8.A0()     // Catch:{ all -> 0x000d }
            r5 = 0
            if (r4 == 0) goto L_0x006f
            com.transsion.baselib.db.video.ShortTvFavoriteState r4 = new com.transsion.baselib.db.video.ShortTvFavoriteState     // Catch:{ all -> 0x000d }
            r4.<init>()     // Catch:{ all -> 0x000d }
            boolean r6 = r8.isNull(r7)     // Catch:{ all -> 0x000d }
            if (r6 == 0) goto L_0x003e
            r7 = r5
            goto L_0x0042
        L_0x003e:
            java.lang.String r7 = r8.n0(r7)     // Catch:{ all -> 0x000d }
        L_0x0042:
            r4.setSubjectId(r7)     // Catch:{ all -> 0x000d }
            boolean r7 = r8.isNull(r1)     // Catch:{ all -> 0x000d }
            if (r7 == 0) goto L_0x004d
            r7 = r5
            goto L_0x0051
        L_0x004d:
            java.lang.String r7 = r8.n0(r1)     // Catch:{ all -> 0x000d }
        L_0x0051:
            r4.setFavoriteNum(r7)     // Catch:{ all -> 0x000d }
            long r1 = r8.getLong(r2)     // Catch:{ all -> 0x000d }
            int r7 = (int) r1     // Catch:{ all -> 0x000d }
            if (r7 == 0) goto L_0x005c
            goto L_0x005d
        L_0x005c:
            r0 = 0
        L_0x005d:
            r4.setHasFavorite(r0)     // Catch:{ all -> 0x000d }
            boolean r7 = r8.isNull(r3)     // Catch:{ all -> 0x000d }
            if (r7 == 0) goto L_0x0067
            goto L_0x006b
        L_0x0067:
            java.lang.String r5 = r8.n0(r3)     // Catch:{ all -> 0x000d }
        L_0x006b:
            r4.setFavoriteTime(r5)     // Catch:{ all -> 0x000d }
            r5 = r4
        L_0x006f:
            r8.close()
            return r5
        L_0x0073:
            r8.close()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.d.j(java.lang.String, z3.b):com.transsion.baselib.db.video.ShortTvFavoriteState");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit k(ShortTvFavoriteState shortTvFavoriteState, z3.b bVar) {
        this.f52385c.c(bVar, shortTvFavoriteState);
        return Unit.f74408a;
    }

    public Object a(String str, Continuation continuation) {
        return androidx.room.util.b.f(this.f52383a, true, false, new b(str), continuation);
    }

    public Object b(ShortTvFavoriteState shortTvFavoriteState, Continuation continuation) {
        shortTvFavoriteState.getClass();
        return androidx.room.util.b.f(this.f52383a, false, true, new a(this, shortTvFavoriteState), continuation);
    }

    public Object c(ShortTvFavoriteState shortTvFavoriteState, Continuation continuation) {
        shortTvFavoriteState.getClass();
        return androidx.room.util.b.f(this.f52383a, false, true, new c(this, shortTvFavoriteState), continuation);
    }

    public Object d(ShortTvFavoriteState shortTvFavoriteState, Continuation continuation) {
        return IShortTvFavoriteStateDao.DefaultImpls.a(this, shortTvFavoriteState, continuation);
    }
}
