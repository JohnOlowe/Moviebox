/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.factory;

import android.content.Context;
import android.content.Intent;
import com.therouter.TheRouter;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.jvm.internal.Intrinsics;
import qs.i;

public final class h
implements i {
    private final ILoginApi c() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    public boolean a() {
        boolean bl;
        boolean bl2;
        ILoginApi iLoginApi = this.c();
        boolean bl3 = false;
        if (iLoginApi != null && (bl2 = iLoginApi.a()) == (bl = true)) {
            bl3 = bl;
        }
        return bl3;
    }

    public Intent b(Context object) {
        Intrinsics.h(object, "context");
        ILoginApi iLoginApi = this.c();
        object = iLoginApi != null ? iLoginApi.o((Context)object) : null;
        return object;
    }

    public String getUserId() {
        Object object = this.c();
        object = object != null && (object = object.i()) != null ? ((UserInfo)object).getUserId() : null;
        return object;
    }
}

