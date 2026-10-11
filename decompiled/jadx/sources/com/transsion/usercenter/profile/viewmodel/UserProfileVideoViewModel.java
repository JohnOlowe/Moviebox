package com.transsion.usercenter.profile.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import com.therouter.TheRouter;
import com.transsnet.loginapi.ILoginApi;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import tw.c;

/* compiled from: source */
public final class UserProfileVideoViewModel extends t0 {

    /* renamed from: o  reason: collision with root package name */
    public static final a f69404o = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f69405a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f69406b;

    /* renamed from: c  reason: collision with root package name */
    private String f69407c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f69408d = "";
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f69409e = 12;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public boolean f69410f = true;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final List f69411g = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final b0 f69412h;

    /* renamed from: i  reason: collision with root package name */
    private final LiveData f69413i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f69414j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public final b0 f69415k;

    /* renamed from: l  reason: collision with root package name */
    private final LiveData f69416l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final b0 f69417m;

    /* renamed from: n  reason: collision with root package name */
    private final LiveData f69418n;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public UserProfileVideoViewModel() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f69405a = LazyKt.a(lazyThreadSafetyMode, new a());
        this.f69406b = LazyKt.a(lazyThreadSafetyMode, new b());
        b0 b0Var = new b0(Boolean.FALSE);
        this.f69412h = b0Var;
        this.f69413i = b0Var;
        b0 b0Var2 = new b0();
        this.f69415k = b0Var2;
        this.f69416l = b0Var2;
        b0 b0Var3 = new b0((Object) null);
        this.f69417m = b0Var3;
        this.f69418n = b0Var3;
    }

    /* access modifiers changed from: private */
    public static final c n() {
        return (c) zg.c.f2522e.a().h(c.class);
    }

    /* access modifiers changed from: private */
    public final c o() {
        return (c) this.f69405a.getValue();
    }

    private final ILoginApi r() {
        return (ILoginApi) this.f69406b.getValue();
    }

    /* access modifiers changed from: private */
    public static final ILoginApi v() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0030  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0063  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void x(boolean r16) {
        /*
            r15 = this;
            r7 = r15
            r2 = r16
            r0 = 1
            if (r2 == 0) goto L_0x000e
            androidx.lifecycle.b0 r1 = r7.f69412h
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r1.q(r3)
            goto L_0x0010
        L_0x000e:
            r7.f69414j = r0
        L_0x0010:
            java.lang.String r1 = r7.f69407c
            r3 = 0
            if (r1 != 0) goto L_0x002b
            com.transsnet.loginapi.ILoginApi r1 = r15.r()
            if (r1 == 0) goto L_0x002d
            com.transsnet.loginapi.bean.UserInfo r1 = r1.i()
            if (r1 == 0) goto L_0x002d
            java.lang.String r1 = r1.getUserId()
            if (r1 == 0) goto L_0x002d
            java.lang.String r1 = r1.toString()
        L_0x002b:
            r5 = r1
            goto L_0x002e
        L_0x002d:
            r5 = r3
        L_0x002e:
            if (r2 == 0) goto L_0x0034
            java.lang.String r1 = ""
        L_0x0032:
            r4 = r1
            goto L_0x0037
        L_0x0034:
            java.lang.String r1 = r7.f69408d
            goto L_0x0032
        L_0x0037:
            com.transsnet.loginapi.ILoginApi r1 = r15.r()
            if (r1 == 0) goto L_0x004d
            com.transsnet.loginapi.bean.UserInfo r1 = r1.i()
            if (r1 == 0) goto L_0x004d
            java.lang.String r1 = r1.getUserId()
            if (r1 == 0) goto L_0x004d
            java.lang.String r3 = r1.toString()
        L_0x004d:
            java.lang.String r1 = r7.f69407c
            r6 = 0
            if (r1 == 0) goto L_0x0063
            boolean r1 = kotlin.text.StringsKt.q0(r1)
            if (r1 == 0) goto L_0x0059
            goto L_0x0063
        L_0x0059:
            java.lang.String r1 = r7.f69407c
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r3)
            if (r1 == 0) goto L_0x0063
            r8 = r0
            goto L_0x0064
        L_0x0063:
            r8 = r6
        L_0x0064:
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r1 = r7.f69407c
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "requestPage isRefresh="
            r9.append(r10)
            r9.append(r2)
            java.lang.String r10 = ", isSelf="
            r9.append(r10)
            r9.append(r8)
            java.lang.String r10 = ", target="
            r9.append(r10)
            r9.append(r1)
            java.lang.String r1 = ", current="
            r9.append(r1)
            r9.append(r3)
            java.lang.String r1 = r9.toString()
            java.lang.String r3 = "UserProfileVideoVM"
            r0.c(r3, r1, r6)
            kotlinx.coroutines.n0 r9 = androidx.lifecycle.u0.a(r15)
            com.transsion.usercenter.profile.viewmodel.UserProfileVideoViewModel$requestPage$1 r12 = new com.transsion.usercenter.profile.viewmodel.UserProfileVideoViewModel$requestPage$1
            r6 = 0
            r0 = r12
            r1 = r15
            r2 = r16
            r3 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r13 = 3
            r14 = 0
            r10 = 0
            r11 = 0
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.profile.viewmodel.UserProfileVideoViewModel.x(boolean):void");
    }

    public final LiveData p() {
        return this.f69418n;
    }

    public final LiveData q() {
        return this.f69416l;
    }

    public final LiveData s() {
        return this.f69413i;
    }

    public final void t(String str) {
        this.f69407c = str;
    }

    public final void u() {
        if (this.f69410f && !Intrinsics.c(this.f69412h.f(), Boolean.TRUE) && !this.f69414j) {
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f69408d;
            aVar.c("UserProfileVideoVM", "loadMore start nextPage=" + str, false);
            x(false);
        }
    }

    public final void w() {
        if (!Intrinsics.c(this.f69412h.f(), Boolean.TRUE) && !this.f69414j) {
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f69407c;
            aVar.c("UserProfileVideoVM", "refresh start userId=" + str, false);
            this.f69408d = "";
            this.f69410f = true;
            this.f69411g.clear();
            x(true);
        }
    }
}
