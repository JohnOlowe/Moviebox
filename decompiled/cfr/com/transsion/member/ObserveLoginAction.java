/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.therouter.TheRouter;
import com.transsion.member.ObserveLoginAction$a;
import com.transsion.member.ObserveLoginAction$getMemberSuccess$1;
import com.transsion.member.ObserveLoginAction$refresh$1;
import com.transsion.member.a;
import com.transsion.member.c0;
import com.transsion.member.x0;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a$a;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import zm.e;

public final class ObserveLoginAction
implements dz.a {
    public static final ObserveLoginAction$a c;
    public static final int d;
    private static final ObserveLoginAction e;
    private final Lazy a;
    private final CopyOnWriteArrayList b;

    static {
        Object object = new ObserveLoginAction$a(null);
        c = object;
        d = 8;
        e = object = new ObserveLoginAction();
    }

    private ObserveLoginAction() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList = LazyKt.b((Function0)((Object)copyOnWriteArrayList));
        this.a = copyOnWriteArrayList;
        this.b = copyOnWriteArrayList = new CopyOnWriteArrayList();
    }

    public static /* synthetic */ ILoginApi a() {
        return ObserveLoginAction.k();
    }

    public static /* synthetic */ Unit b(ObserveLoginAction observeLoginAction) {
        return ObserveLoginAction.l(observeLoginAction);
    }

    public static final /* synthetic */ ObserveLoginAction c() {
        return e;
    }

    public static final /* synthetic */ CopyOnWriteArrayList d(ObserveLoginAction observeLoginAction) {
        return observeLoginAction.b;
    }

    private final void f() {
        Object object = com.transsion.member.a.a;
        String string2 = this.g();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> addLoginListener() --> \u8bbe\u7f6e\u7528\u6237\u767b\u5f55\u72b6\u6001\u76d1\u542c");
        string2 = stringBuilder.toString();
        ((a)object).c(string2);
        object = this.h();
        if (object != null) {
            object.g(this);
        }
    }

    private final String g() {
        String string2 = ObserveLoginAction.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final ILoginApi h() {
        return (ILoginApi)this.a.getValue();
    }

    private static final ILoginApi k() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private static final Unit l(ObserveLoginAction observeLoginAction) {
        observeLoginAction.m();
        return Unit.a;
    }

    private final void m() {
        a a9 = com.transsion.member.a.a;
        Object object = this.g();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> onLogin() --> \u76d1\u542c\u5230\u7528\u6237\u767b\u5f55\u884c\u4e3a --> \u83b7\u53d6\u4f1a\u5458\u6743\u76ca --> refresh() --> \u5237\u65b0UI");
        object = stringBuilder.toString();
        a9.a((String)object);
        object = o0.a(y0.c());
        ObserveLoginAction$refresh$1 observeLoginAction$refresh$1 = new ObserveLoginAction$refresh$1(this, null);
        i.d((n0)object, null, null, observeLoginAction$refresh$1, 3, null);
    }

    public final void e(e e9) {
        Intrinsics.h(e9, "listener");
        this.b.add(e9);
    }

    public final void i() {
        n0 n02 = o0.a(y0.c());
        ObserveLoginAction$getMemberSuccess$1 observeLoginAction$getMemberSuccess$1 = new ObserveLoginAction$getMemberSuccess$1(this, null);
        i.d(n02, null, null, observeLoginAction$getMemberSuccess$1, 3, null);
    }

    public final void j() {
        e.f();
    }

    public final void n(e e9) {
        Intrinsics.h(e9, "listener");
        this.b.remove(e9);
    }

    public void onLogin(UserInfo object) {
        Intrinsics.h(object, "user");
        a$a.a(this, (UserInfo)object);
        object = com.transsion.member.a.a;
        Object object2 = this.g();
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" --> onLogin() --> \u76d1\u542c\u5230\u7528\u6237\u767b\u5f55\u884c\u4e3a --> \u83b7\u53d6\u4f1a\u5458\u6743\u76ca");
        object2 = ((StringBuilder)object3).toString();
        ((a)object).a((String)object2);
        object = null;
        object2 = new Object[]{};
        object3 = IMemberApi.class;
        object2 = (IMemberApi)TheRouter.d((Class)object3, (Object[])object2);
        if (object2 != null) {
            object3 = new x0(this);
            object2.C((Function0)object3);
        }
        object2 = IPremiumApi.class;
        object = new Object[]{};
        if ((object = (IPremiumApi)TheRouter.d((Class)object2, (Object[])object)) != null) {
            object2 = null;
            object.g(null);
        }
    }

    public void onLogout() {
        a$a.b(this);
        a a9 = com.transsion.member.a.a;
        String string2 = this.g();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onLogout() --> \u76d1\u542c\u5230\u7528\u6237\u767b\u51fa\u884c\u4e3a --> \u83b7\u53d6\u4f1a\u5458\u6743\u76ca");
        string2 = stringBuilder.toString();
        a9.a(string2);
        c0.a.b().putBoolean("kv_is_skip_ad", false);
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        a$a.c(this, userInfo);
    }
}

