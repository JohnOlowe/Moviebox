/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.therouter.TheRouter;
import com.transsion.usercenter.profile.viewmodel.UserProfileVideoViewModel$a;
import com.transsion.usercenter.profile.viewmodel.UserProfileVideoViewModel$requestPage$1;
import com.transsion.usercenter.profile.viewmodel.a;
import com.transsion.usercenter.profile.viewmodel.b;
import com.transsnet.loginapi.ILoginApi;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lg.a$a;
import tw.c;

public final class UserProfileVideoViewModel
extends t0 {
    public static final UserProfileVideoViewModel$a o;
    private final Lazy a;
    private final Lazy b;
    private String c;
    private String d;
    private int e;
    private boolean f;
    private final List g;
    private final b0 h;
    private final LiveData i;
    private boolean j;
    private final b0 k;
    private final LiveData l;
    private final b0 m;
    private final LiveData n;

    static {
        UserProfileVideoViewModel$a userProfileVideoViewModel$a;
        o = userProfileVideoViewModel$a = new UserProfileVideoViewModel$a(null);
    }

    public UserProfileVideoViewModel() {
        Object object = LazyThreadSafetyMode.NONE;
        Object object2 = new a();
        this.a = object2 = LazyKt.a(object, (Function0)object2);
        object2 = new b();
        object = LazyKt.a(object, (Function0)object2);
        this.b = object;
        this.d = "";
        this.e = 12;
        this.f = true;
        this.g = object;
        object2 = Boolean.FALSE;
        super(object2);
        this.h = object;
        this.i = object;
        super();
        this.k = object;
        this.l = object;
        super(null);
        this.m = object;
        this.n = object;
    }

    public static /* synthetic */ c b() {
        return UserProfileVideoViewModel.n();
    }

    public static /* synthetic */ ILoginApi c() {
        return UserProfileVideoViewModel.v();
    }

    public static final /* synthetic */ List d(UserProfileVideoViewModel userProfileVideoViewModel) {
        return userProfileVideoViewModel.g;
    }

    public static final /* synthetic */ c e(UserProfileVideoViewModel userProfileVideoViewModel) {
        return userProfileVideoViewModel.o();
    }

    public static final /* synthetic */ boolean f(UserProfileVideoViewModel userProfileVideoViewModel) {
        return userProfileVideoViewModel.f;
    }

    public static final /* synthetic */ int g(UserProfileVideoViewModel userProfileVideoViewModel) {
        return userProfileVideoViewModel.e;
    }

    public static final /* synthetic */ b0 h(UserProfileVideoViewModel userProfileVideoViewModel) {
        return userProfileVideoViewModel.m;
    }

    public static final /* synthetic */ b0 i(UserProfileVideoViewModel userProfileVideoViewModel) {
        return userProfileVideoViewModel.k;
    }

    public static final /* synthetic */ b0 j(UserProfileVideoViewModel userProfileVideoViewModel) {
        return userProfileVideoViewModel.h;
    }

    public static final /* synthetic */ void k(UserProfileVideoViewModel userProfileVideoViewModel, String string2) {
        userProfileVideoViewModel.d = string2;
    }

    public static final /* synthetic */ void l(UserProfileVideoViewModel userProfileVideoViewModel, boolean bl) {
        userProfileVideoViewModel.f = bl;
    }

    public static final /* synthetic */ void m(UserProfileVideoViewModel userProfileVideoViewModel, boolean bl) {
        userProfileVideoViewModel.j = bl;
    }

    private static final c n() {
        return (c)zg.c.e.a().h(c.class);
    }

    private final c o() {
        return (c)this.a.getValue();
    }

    private final ILoginApi r() {
        return (ILoginApi)this.b.getValue();
    }

    private static final ILoginApi v() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    /*
     * Unable to fully structure code
     */
    private final void x(boolean var1_1) {
        var2_2 = this;
        var3_3 = var1_1;
        var4_4 = true;
        var5_5 = 1.4E-45f;
        if (var1_1) {
            var6_6 = this.h;
            var7_7 = Boolean.TRUE;
            var6_6.q(var7_7);
        } else {
            this.j = var4_4;
        }
        var6_6 = var2_2.c;
        var7_7 = null;
        if (var6_6 != null) ** GOTO lbl17
        var6_6 = this.r();
        if (var6_6 != null && (var6_6 = var6_6.i()) != null && (var6_6 = var6_6.getUserId()) != null) {
            var6_6 = var6_6.toString();
lbl17:
            // 2 sources

            var8_8 = var6_6;
        } else {
            var8_8 = null;
        }
        if (var3_3) {
            var6_6 = "";
lbl22:
            // 2 sources

            while (true) {
                continue;
                break;
            }
        }
        var6_6 = var2_2.d;
        ** while (true)
        var9_9 = var6_6;
        var6_6 = this.r();
        if (var6_6 != null && (var6_6 = var6_6.i()) != null && (var6_6 = var6_6.getUserId()) != null) {
            var7_7 = var6_6.toString();
        }
        var11_11 = (var6_6 = var2_2.c) != null && (var10_10 = StringsKt.q0((CharSequence)var6_6)) == false && (var10_10 = Intrinsics.c(var6_6 = var2_2.c, var7_7)) != false ? var4_4 : false;
        var12_12 = lg.a.a;
        var6_6 = var2_2.c;
        var13_13 = new StringBuilder();
        var13_13.append("requestPage isRefresh=");
        var13_13.append(var3_3);
        var13_13.append(", isSelf=");
        var13_13.append(var11_11);
        var13_13.append(", target=");
        var13_13.append((String)var6_6);
        var13_13.append(", current=");
        var13_13.append((String)var7_7);
        var6_6 = var13_13.toString();
        var12_12.c("UserProfileVideoVM", (String)var6_6, false);
        var13_13 = u0.a(this);
        var12_12 = var14_14;
        var6_6 = this;
        var3_3 = var1_1;
        var14_14 = new UserProfileVideoViewModel$requestPage$1(this, var1_1, var11_11, (String)var9_9, (String)var8_8, null);
        kotlinx.coroutines.i.d((n0)var13_13, null, null, var14_14, 3, null);
    }

    public final LiveData p() {
        return this.n;
    }

    public final LiveData q() {
        return this.l;
    }

    public final LiveData s() {
        return this.i;
    }

    public final void t(String string2) {
        this.c = string2;
    }

    public final void u() {
        Object object;
        boolean bl = this.f;
        if (!bl) {
            return;
        }
        Object object2 = this.h.f();
        bl = Intrinsics.c(object2, object = Boolean.TRUE);
        if (!bl && !(bl = this.j)) {
            object2 = lg.a.a;
            object = this.d;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("loadMore start nextPage=");
            charSequence.append((String)object);
            object = charSequence.toString();
            charSequence = "UserProfileVideoVM";
            ((a$a)object2).c((String)charSequence, (String)object, false);
            this.x(false);
        }
    }

    public final void w() {
        Object object;
        Object object2 = this.h.f();
        boolean bl = Intrinsics.c(object2, object = Boolean.TRUE);
        if (!bl && !(bl = this.j)) {
            object2 = lg.a.a;
            object = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("refresh start userId=");
            stringBuilder.append((String)object);
            object = stringBuilder.toString();
            stringBuilder = null;
            String string2 = "UserProfileVideoVM";
            ((a$a)object2).c(string2, (String)object, false);
            this.d = object2 = "";
            this.f = bl = true;
            object = this.g;
            object.clear();
            this.x(bl);
        }
    }
}

