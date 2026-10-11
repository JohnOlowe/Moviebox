package com.transsion.postdetail.shorttv.factory;

import android.content.Context;
import android.content.Intent;
import com.therouter.TheRouter;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.jvm.internal.Intrinsics;
import qs.i;

/* compiled from: source */
public final class h implements i {
    private final ILoginApi c() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    public boolean a() {
        ILoginApi c11 = c();
        if (c11 == null || !c11.a()) {
            return false;
        }
        return true;
    }

    public Intent b(Context context) {
        Intrinsics.h(context, "context");
        ILoginApi c11 = c();
        if (c11 != null) {
            return c11.o(context);
        }
        return null;
    }

    public String getUserId() {
        UserInfo i11;
        ILoginApi c11 = c();
        if (c11 == null || (i11 = c11.i()) == null) {
            return null;
        }
        return i11.getUserId();
    }
}
