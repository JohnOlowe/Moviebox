package com.transsion.baselib.db.member;

import androidx.room.RoomDatabase;
import androidx.room.util.j;
import com.transsion.baselib.db.member.MemberResolutionDao;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import z3.b;
import z3.e;

/* compiled from: source */
public final class g implements MemberResolutionDao {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f52349a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.room.g f52350b = new a();

    /* compiled from: source */
    class a extends androidx.room.g {
        a() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "INSERT OR ABORT INTO `member_resolution` (`subjectId`,`ep`,`se`,`vipResolutionTip`,`isUnlock`) VALUES (?,?,?,?,?)";
        }

        /* access modifiers changed from: protected */
        /* renamed from: f */
        public void a(e eVar, MemberResolutionBean memberResolutionBean) {
            Integer num;
            if (memberResolutionBean.getSubjectId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, memberResolutionBean.getSubjectId());
            }
            eVar.c(2, (long) memberResolutionBean.getEp());
            eVar.c(3, (long) memberResolutionBean.getSe());
            Integer num2 = null;
            if (memberResolutionBean.getVipResolutionTip() == null) {
                num = null;
            } else {
                num = Integer.valueOf(memberResolutionBean.getVipResolutionTip().booleanValue() ? 1 : 0);
            }
            if (num == null) {
                eVar.g(4);
            } else {
                eVar.c(4, (long) num.intValue());
            }
            if (memberResolutionBean.isUnlock() != null) {
                num2 = Integer.valueOf(memberResolutionBean.isUnlock().booleanValue() ? 1 : 0);
            }
            if (num2 == null) {
                eVar.g(5);
            } else {
                eVar.c(5, (long) num2.intValue());
            }
        }
    }

    public g(RoomDatabase roomDatabase) {
        this.f52349a = roomDatabase;
    }

    public static List m() {
        return Collections.emptyList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit n(MemberResolutionBean memberResolutionBean, b bVar) {
        this.f52350b.d(bVar, memberResolutionBean);
        return Unit.f74408a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: com.transsion.baselib.db.member.MemberResolutionBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: com.transsion.baselib.db.member.MemberResolutionBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: com.transsion.baselib.db.member.MemberResolutionBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v0, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: com.transsion.baselib.db.member.MemberResolutionBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: com.transsion.baselib.db.member.MemberResolutionBean} */
    /* JADX WARNING: type inference failed for: r4v2, types: [java.lang.Boolean] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ com.transsion.baselib.db.member.MemberResolutionBean o(java.lang.String r11, int r12, int r13, z3.b r14) {
        /*
            java.lang.String r0 = "\n        SELECT * FROM member_resolution\n        WHERE subjectId = ?\n          AND se = ?\n          AND ep = ?\n        LIMIT 1\n    "
            z3.e r14 = r14.D0(r0)
            r0 = 1
            if (r11 != 0) goto L_0x0010
            r14.g(r0)     // Catch:{ all -> 0x000d }
            goto L_0x0013
        L_0x000d:
            r11 = move-exception
            goto L_0x00a9
        L_0x0010:
            r14.j(r0, r11)     // Catch:{ all -> 0x000d }
        L_0x0013:
            r11 = 2
            long r1 = (long) r12     // Catch:{ all -> 0x000d }
            r14.c(r11, r1)     // Catch:{ all -> 0x000d }
            r11 = 3
            long r12 = (long) r13     // Catch:{ all -> 0x000d }
            r14.c(r11, r12)     // Catch:{ all -> 0x000d }
            java.lang.String r11 = "subjectId"
            int r11 = androidx.room.util.k.d(r14, r11)     // Catch:{ all -> 0x000d }
            java.lang.String r12 = "ep"
            int r12 = androidx.room.util.k.d(r14, r12)     // Catch:{ all -> 0x000d }
            java.lang.String r13 = "se"
            int r13 = androidx.room.util.k.d(r14, r13)     // Catch:{ all -> 0x000d }
            java.lang.String r1 = "vipResolutionTip"
            int r1 = androidx.room.util.k.d(r14, r1)     // Catch:{ all -> 0x000d }
            java.lang.String r2 = "isUnlock"
            int r2 = androidx.room.util.k.d(r14, r2)     // Catch:{ all -> 0x000d }
            boolean r3 = r14.A0()     // Catch:{ all -> 0x000d }
            r4 = 0
            if (r3 == 0) goto L_0x00a5
            boolean r3 = r14.isNull(r11)     // Catch:{ all -> 0x000d }
            if (r3 == 0) goto L_0x004a
            r6 = r4
            goto L_0x004f
        L_0x004a:
            java.lang.String r11 = r14.n0(r11)     // Catch:{ all -> 0x000d }
            r6 = r11
        L_0x004f:
            long r11 = r14.getLong(r12)     // Catch:{ all -> 0x000d }
            int r7 = (int) r11     // Catch:{ all -> 0x000d }
            long r11 = r14.getLong(r13)     // Catch:{ all -> 0x000d }
            int r8 = (int) r11     // Catch:{ all -> 0x000d }
            boolean r11 = r14.isNull(r1)     // Catch:{ all -> 0x000d }
            if (r11 == 0) goto L_0x0061
            r11 = r4
            goto L_0x006a
        L_0x0061:
            long r11 = r14.getLong(r1)     // Catch:{ all -> 0x000d }
            int r11 = (int) r11     // Catch:{ all -> 0x000d }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ all -> 0x000d }
        L_0x006a:
            r12 = 0
            if (r11 != 0) goto L_0x006f
            r9 = r4
            goto L_0x007d
        L_0x006f:
            int r11 = r11.intValue()     // Catch:{ all -> 0x000d }
            if (r11 == 0) goto L_0x0077
            r11 = r0
            goto L_0x0078
        L_0x0077:
            r11 = r12
        L_0x0078:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)     // Catch:{ all -> 0x000d }
            r9 = r11
        L_0x007d:
            boolean r11 = r14.isNull(r2)     // Catch:{ all -> 0x000d }
            if (r11 == 0) goto L_0x0085
            r11 = r4
            goto L_0x008e
        L_0x0085:
            long r1 = r14.getLong(r2)     // Catch:{ all -> 0x000d }
            int r11 = (int) r1     // Catch:{ all -> 0x000d }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ all -> 0x000d }
        L_0x008e:
            if (r11 != 0) goto L_0x0092
        L_0x0090:
            r10 = r4
            goto L_0x009f
        L_0x0092:
            int r11 = r11.intValue()     // Catch:{ all -> 0x000d }
            if (r11 == 0) goto L_0x0099
            goto L_0x009a
        L_0x0099:
            r0 = r12
        L_0x009a:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)     // Catch:{ all -> 0x000d }
            goto L_0x0090
        L_0x009f:
            com.transsion.baselib.db.member.MemberResolutionBean r4 = new com.transsion.baselib.db.member.MemberResolutionBean     // Catch:{ all -> 0x000d }
            r5 = r4
            r5.<init>(r6, r7, r8, r9, r10)     // Catch:{ all -> 0x000d }
        L_0x00a5:
            r14.close()
            return r4
        L_0x00a9:
            r14.close()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.member.g.o(java.lang.String, int, int, z3.b):com.transsion.baselib.db.member.MemberResolutionBean");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Integer p(boolean z10, String str, int i11, int i12, b bVar) {
        e D0 = bVar.D0("\n        UPDATE member_resolution\n        SET isUnlock = ?\n        WHERE subjectId = ?\n          AND se = ?\n          AND ep = ?\n    ");
        try {
            D0.c(1, z10 ? 1 : 0);
            if (str == null) {
                D0.g(2);
            } else {
                D0.j(2, str);
            }
            D0.c(3, (long) i11);
            D0.c(4, (long) i12);
            D0.A0();
            Integer valueOf = Integer.valueOf(j.b(bVar));
            D0.close();
            return valueOf;
        } catch (Throwable th2) {
            D0.close();
            throw th2;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object q(String str, int i11, int i12, boolean z10, Continuation continuation) {
        return MemberResolutionDao.DefaultImpls.a(this, str, i11, i12, z10, continuation);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Integer r(boolean z10, String str, int i11, int i12, b bVar) {
        e D0 = bVar.D0("\n        UPDATE member_resolution\n        SET vipResolutionTip = ?\n        WHERE subjectId = ?\n          AND se = ?\n          AND ep = ?\n    ");
        try {
            D0.c(1, z10 ? 1 : 0);
            if (str == null) {
                D0.g(2);
            } else {
                D0.j(2, str);
            }
            D0.c(3, (long) i11);
            D0.c(4, (long) i12);
            D0.A0();
            Integer valueOf = Integer.valueOf(j.b(bVar));
            D0.close();
            return valueOf;
        } catch (Throwable th2) {
            D0.close();
            throw th2;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object s(String str, int i11, int i12, boolean z10, Continuation continuation) {
        return MemberResolutionDao.DefaultImpls.b(this, str, i11, i12, z10, continuation);
    }

    public Object a(String str, int i11, int i12, boolean z10, Continuation continuation) {
        return androidx.room.util.b.e(this.f52349a, new b(this, str, i11, i12, z10), continuation);
    }

    public Object b(String str, int i11, int i12, Continuation continuation) {
        return androidx.room.util.b.f(this.f52349a, true, false, new a(str, i11, i12), continuation);
    }

    public Object c(String str, int i11, int i12, boolean z10, Continuation continuation) {
        return androidx.room.util.b.f(this.f52349a, false, true, new f(z10, str, i11, i12), continuation);
    }

    public Object d(MemberResolutionBean memberResolutionBean, Continuation continuation) {
        memberResolutionBean.getClass();
        return androidx.room.util.b.f(this.f52349a, false, true, new e(this, memberResolutionBean), continuation);
    }

    public Object e(String str, int i11, int i12, boolean z10, Continuation continuation) {
        return androidx.room.util.b.f(this.f52349a, false, true, new d(z10, str, i11, i12), continuation);
    }

    public Object f(String str, int i11, int i12, boolean z10, Continuation continuation) {
        return androidx.room.util.b.e(this.f52349a, new c(this, str, i11, i12, z10), continuation);
    }
}
