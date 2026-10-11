/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.therouter.TheRouter;
import com.transsion.usercenter.profile.b;
import com.transsion.usercenter.profile.c;
import com.transsion.usercenter.profile.viewmodel.UserProfileViewModel$a;
import com.transsion.usercenter.profile.viewmodel.UserProfileViewModel$fetchSubscriptionStatus$1;
import com.transsion.usercenter.profile.viewmodel.UserProfileViewModel$fetchUserProfileV3$1;
import com.transsion.usercenter.profile.viewmodel.UserProfileViewModel$toggleSubscription$1;
import com.transsion.usercenter.profile.viewmodel.d;
import com.transsion.usercenter.profile.viewmodel.e;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

public final class UserProfileViewModel
extends t0 {
    public static final UserProfileViewModel$a l;
    private final Lazy a;
    private final Lazy b;
    private final Lazy c;
    private final b0 d;
    private final LiveData e;
    private final b0 f;
    private final LiveData g;
    private final b0 h;
    private final LiveData i;
    private final b0 j;
    private final LiveData k;

    static {
        UserProfileViewModel$a userProfileViewModel$a;
        l = userProfileViewModel$a = new UserProfileViewModel$a(null);
    }

    public UserProfileViewModel() {
        Object object = new com.transsion.usercenter.profile.viewmodel.c();
        this.a = object = LazyKt.b((Function0)object);
        object = new d();
        this.b = object = LazyKt.b((Function0)object);
        object = new e();
        this.c = object = LazyKt.b((Function0)object);
        this.d = object = new b0();
        this.e = object;
        Boolean bl = Boolean.FALSE;
        this.f = object = new b0(bl);
        this.g = object;
        this.h = object = new b0();
        this.i = object;
        this.j = object = new b0();
        this.k = object;
    }

    public static /* synthetic */ ILoginApi b() {
        return UserProfileViewModel.r();
    }

    public static /* synthetic */ b c() {
        return UserProfileViewModel.s();
    }

    public static /* synthetic */ c d() {
        return UserProfileViewModel.t();
    }

    public static final /* synthetic */ b e(UserProfileViewModel userProfileViewModel) {
        return userProfileViewModel.l();
    }

    public static final /* synthetic */ c f(UserProfileViewModel userProfileViewModel) {
        return userProfileViewModel.m();
    }

    public static final /* synthetic */ b0 g(UserProfileViewModel userProfileViewModel) {
        return userProfileViewModel.h;
    }

    public static final /* synthetic */ b0 h(UserProfileViewModel userProfileViewModel) {
        return userProfileViewModel.j;
    }

    private final ILoginApi k() {
        return (ILoginApi)this.a.getValue();
    }

    private final b l() {
        return (b)this.c.getValue();
    }

    private final c m() {
        return (c)this.b.getValue();
    }

    private static final ILoginApi r() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private static final b s() {
        return (b)zg.c.e.a().h(b.class);
    }

    private static final c t() {
        return (c)zg.c.e.a().h(c.class);
    }

    public final void i(String string2) {
        Intrinsics.h(string2, "targetUID");
        n0 n02 = u0.a(this);
        UserProfileViewModel$fetchSubscriptionStatus$1 userProfileViewModel$fetchSubscriptionStatus$1 = new UserProfileViewModel$fetchSubscriptionStatus$1(this, string2, null);
        kotlinx.coroutines.i.d(n02, null, null, userProfileViewModel$fetchSubscriptionStatus$1, 3, null);
    }

    public final void j(String string2) {
        n0 n02 = u0.a(this);
        UserProfileViewModel$fetchUserProfileV3$1 userProfileViewModel$fetchUserProfileV3$1 = new UserProfileViewModel$fetchUserProfileV3$1(this, string2, null);
        kotlinx.coroutines.i.d(n02, null, null, userProfileViewModel$fetchUserProfileV3$1, 3, null);
    }

    public final LiveData n() {
        return this.i;
    }

    public final LiveData o() {
        return this.k;
    }

    public final void p(String object) {
        boolean bl;
        boolean bl2;
        this.d.q(object);
        Object object2 = this.k();
        if (object2 != null && (object2 = object2.i()) != null && (object2 = ((UserInfo)object2).getUserId()) != null) {
            object2 = ((String)object2).toString();
        } else {
            bl2 = false;
            object2 = null;
        }
        Boolean bl3 = null;
        bl = object == null || (bl = StringsKt.q0((CharSequence)object)) || (bl = Intrinsics.c(object, object2));
        a$a a$a = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("initProfile target=");
        charSequence.append((String)object);
        String string2 = ", current=";
        charSequence.append(string2);
        charSequence.append((String)object2);
        charSequence.append(", isSelf=");
        charSequence.append(bl);
        object2 = charSequence.toString();
        charSequence = "UserProfileVM";
        a$a.c((String)charSequence, (String)object2, false);
        object2 = this.f;
        bl3 = bl;
        ((b0)object2).q(bl3);
        this.j((String)object);
        if (!bl && object != null && !(bl2 = StringsKt.q0((CharSequence)object))) {
            this.i((String)object);
        } else {
            object = this.h;
            ((b0)object).q(null);
        }
    }

    public final LiveData q() {
        return this.g;
    }

    public final void u(String string2, boolean bl) {
        Intrinsics.h(string2, "targetUID");
        n0 n02 = u0.a(this);
        UserProfileViewModel$toggleSubscription$1 userProfileViewModel$toggleSubscription$1 = new UserProfileViewModel$toggleSubscription$1(string2, bl, this, null);
        kotlinx.coroutines.i.d(n02, null, null, userProfileViewModel$toggleSubscription$1, 3, null);
    }
}

