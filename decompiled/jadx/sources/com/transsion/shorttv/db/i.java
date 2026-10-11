package com.transsion.shorttv.db;

import androidx.room.RoomDatabase;
import androidx.room.e;
import androidx.room.g;
import com.transsion.shorttv.db.ShortTvFavoriteDao;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: source */
public final class i implements ShortTvFavoriteDao {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f65237a;

    /* renamed from: b  reason: collision with root package name */
    private final g f65238b = new a();

    /* renamed from: c  reason: collision with root package name */
    private final e f65239c = new b();

    /* compiled from: source */
    class a extends g {
        a() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "INSERT OR REPLACE INTO `short_tv_favorite_state` (`subjectId`,`favoriteNum`,`hasFavorite`,`favoriteTime`) VALUES (?,?,?,?)";
        }

        /* access modifiers changed from: protected */
        /* renamed from: f */
        public void a(z3.e eVar, ShortTvFavoriteStateBean shortTvFavoriteStateBean) {
            if (shortTvFavoriteStateBean.getSubjectId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, shortTvFavoriteStateBean.getSubjectId());
            }
            if (shortTvFavoriteStateBean.getFavoriteNum() == null) {
                eVar.g(2);
            } else {
                eVar.j(2, shortTvFavoriteStateBean.getFavoriteNum());
            }
            eVar.c(3, shortTvFavoriteStateBean.getHasFavorite() ? 1 : 0);
            if (shortTvFavoriteStateBean.getFavoriteTime() == null) {
                eVar.g(4);
            } else {
                eVar.j(4, shortTvFavoriteStateBean.getFavoriteTime());
            }
        }
    }

    /* compiled from: source */
    class b extends e {
        b() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "UPDATE OR ABORT `short_tv_favorite_state` SET `subjectId` = ?,`favoriteNum` = ?,`hasFavorite` = ?,`favoriteTime` = ? WHERE `subjectId` = ?";
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public void a(z3.e eVar, ShortTvFavoriteStateBean shortTvFavoriteStateBean) {
            if (shortTvFavoriteStateBean.getSubjectId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, shortTvFavoriteStateBean.getSubjectId());
            }
            if (shortTvFavoriteStateBean.getFavoriteNum() == null) {
                eVar.g(2);
            } else {
                eVar.j(2, shortTvFavoriteStateBean.getFavoriteNum());
            }
            eVar.c(3, shortTvFavoriteStateBean.getHasFavorite() ? 1 : 0);
            if (shortTvFavoriteStateBean.getFavoriteTime() == null) {
                eVar.g(4);
            } else {
                eVar.j(4, shortTvFavoriteStateBean.getFavoriteTime());
            }
            if (shortTvFavoriteStateBean.getSubjectId() == null) {
                eVar.g(5);
            } else {
                eVar.j(5, shortTvFavoriteStateBean.getSubjectId());
            }
        }
    }

    public i(RoomDatabase roomDatabase) {
        this.f65237a = roomDatabase;
    }

    public static List h() {
        return Collections.emptyList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit i(ShortTvFavoriteStateBean shortTvFavoriteStateBean, z3.b bVar) {
        this.f65238b.d(bVar, shortTvFavoriteStateBean);
        return Unit.f74408a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: com.transsion.shorttv.db.ShortTvFavoriteStateBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r5v0 */
    /* JADX WARNING: type inference failed for: r5v3 */
    /* JADX WARNING: type inference failed for: r5v5 */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ com.transsion.shorttv.db.ShortTvFavoriteStateBean j(java.lang.String r8, z3.b r9) {
        /*
            java.lang.String r0 = "SELECT * FROM short_tv_favorite_state WHERE subjectId=?"
            z3.e r9 = r9.D0(r0)
            r0 = 1
            if (r8 != 0) goto L_0x000f
            r9.g(r0)     // Catch:{ all -> 0x000d }
            goto L_0x0012
        L_0x000d:
            r8 = move-exception
            goto L_0x0067
        L_0x000f:
            r9.j(r0, r8)     // Catch:{ all -> 0x000d }
        L_0x0012:
            java.lang.String r8 = "subjectId"
            int r8 = androidx.room.util.k.d(r9, r8)     // Catch:{ all -> 0x000d }
            java.lang.String r1 = "favoriteNum"
            int r1 = androidx.room.util.k.d(r9, r1)     // Catch:{ all -> 0x000d }
            java.lang.String r2 = "hasFavorite"
            int r2 = androidx.room.util.k.d(r9, r2)     // Catch:{ all -> 0x000d }
            java.lang.String r3 = "favoriteTime"
            int r3 = androidx.room.util.k.d(r9, r3)     // Catch:{ all -> 0x000d }
            boolean r4 = r9.A0()     // Catch:{ all -> 0x000d }
            r5 = 0
            if (r4 == 0) goto L_0x0063
            boolean r4 = r9.isNull(r8)     // Catch:{ all -> 0x000d }
            if (r4 == 0) goto L_0x0039
            r8 = r5
            goto L_0x003d
        L_0x0039:
            java.lang.String r8 = r9.n0(r8)     // Catch:{ all -> 0x000d }
        L_0x003d:
            boolean r4 = r9.isNull(r1)     // Catch:{ all -> 0x000d }
            if (r4 == 0) goto L_0x0045
            r1 = r5
            goto L_0x0049
        L_0x0045:
            java.lang.String r1 = r9.n0(r1)     // Catch:{ all -> 0x000d }
        L_0x0049:
            long r6 = r9.getLong(r2)     // Catch:{ all -> 0x000d }
            int r2 = (int) r6     // Catch:{ all -> 0x000d }
            if (r2 == 0) goto L_0x0051
            goto L_0x0052
        L_0x0051:
            r0 = 0
        L_0x0052:
            boolean r2 = r9.isNull(r3)     // Catch:{ all -> 0x000d }
            if (r2 == 0) goto L_0x0059
            goto L_0x005d
        L_0x0059:
            java.lang.String r5 = r9.n0(r3)     // Catch:{ all -> 0x000d }
        L_0x005d:
            com.transsion.shorttv.db.ShortTvFavoriteStateBean r2 = new com.transsion.shorttv.db.ShortTvFavoriteStateBean     // Catch:{ all -> 0x000d }
            r2.<init>(r8, r1, r0, r5)     // Catch:{ all -> 0x000d }
            r5 = r2
        L_0x0063:
            r9.close()
            return r5
        L_0x0067:
            r9.close()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.db.i.j(java.lang.String, z3.b):com.transsion.shorttv.db.ShortTvFavoriteStateBean");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit k(ShortTvFavoriteStateBean shortTvFavoriteStateBean, z3.b bVar) {
        this.f65239c.c(bVar, shortTvFavoriteStateBean);
        return Unit.f74408a;
    }

    public Object a(String str, Continuation continuation) {
        return androidx.room.util.b.f(this.f65237a, true, false, new f(str), continuation);
    }

    public Object b(ShortTvFavoriteStateBean shortTvFavoriteStateBean, Continuation continuation) {
        shortTvFavoriteStateBean.getClass();
        return androidx.room.util.b.f(this.f65237a, false, true, new g(this, shortTvFavoriteStateBean), continuation);
    }

    public Object c(ShortTvFavoriteStateBean shortTvFavoriteStateBean, Continuation continuation) {
        shortTvFavoriteStateBean.getClass();
        return androidx.room.util.b.f(this.f65237a, false, true, new h(this, shortTvFavoriteStateBean), continuation);
    }

    public Object d(ShortTvFavoriteStateBean shortTvFavoriteStateBean, Continuation continuation) {
        return ShortTvFavoriteDao.DefaultImpls.a(this, shortTvFavoriteStateBean, continuation);
    }
}
