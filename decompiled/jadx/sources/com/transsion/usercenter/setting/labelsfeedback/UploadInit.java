package com.transsion.usercenter.setting.labelsfeedback;

import com.therouter.TheRouter;
import com.transsnet.loginapi.ILoginApi;
import kotlin.Lazy;
import kotlin.LazyKt;
import yw.a;
import zg.c;

/* compiled from: source */
public final class UploadInit {

    /* renamed from: a  reason: collision with root package name */
    public static final UploadInit f69527a = new UploadInit();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f69528b;

    /* renamed from: c  reason: collision with root package name */
    private static final Lazy f69529c = LazyKt.b(new q());

    /* renamed from: d  reason: collision with root package name */
    private static final Lazy f69530d = LazyKt.b(new r());

    private UploadInit() {
    }

    /* access modifiers changed from: private */
    public final ILoginApi e() {
        return (ILoginApi) f69530d.getValue();
    }

    /* access modifiers changed from: private */
    public final a f() {
        return (a) f69529c.getValue();
    }

    /* access modifiers changed from: private */
    public static final ILoginApi h() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final a i() {
        return (a) c.f2522e.a().h(a.class);
    }

    public final void g() {
        if (!f69528b) {
            f69528b = true;
            cw.c.f72861a.e(new UploadInit$init$1());
        }
    }
}
