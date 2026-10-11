/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback;

import com.therouter.TheRouter;
import com.transsion.usercenter.setting.labelsfeedback.UploadInit$init$1;
import com.transsion.usercenter.setting.labelsfeedback.q;
import com.transsion.usercenter.setting.labelsfeedback.r;
import com.transsnet.loginapi.ILoginApi;
import cw.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import yw.a;

public final class UploadInit {
    public static final UploadInit a;
    private static boolean b;
    private static final Lazy c;
    private static final Lazy d;

    static {
        Object object = new UploadInit();
        a = object;
        object = new q();
        c = LazyKt.b((Function0)object);
        object = new r();
        d = LazyKt.b((Function0)object);
    }

    private UploadInit() {
    }

    public static /* synthetic */ a a() {
        return UploadInit.i();
    }

    public static /* synthetic */ ILoginApi b() {
        return UploadInit.h();
    }

    public static final /* synthetic */ ILoginApi c(UploadInit uploadInit) {
        return uploadInit.e();
    }

    public static final /* synthetic */ a d(UploadInit uploadInit) {
        return uploadInit.f();
    }

    private final ILoginApi e() {
        return (ILoginApi)d.getValue();
    }

    private final a f() {
        return (a)c.getValue();
    }

    private static final ILoginApi h() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private static final a i() {
        return (a)zg.c.e.a().h(a.class);
    }

    public final void g() {
        boolean bl = b;
        if (bl) {
            return;
        }
        b = true;
        c c9 = cw.c.a;
        UploadInit$init$1 uploadInit$init$1 = new UploadInit$init$1();
        c9.e(uploadInit$init$1);
    }
}

