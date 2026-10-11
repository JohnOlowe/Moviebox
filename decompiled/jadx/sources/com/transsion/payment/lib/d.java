package com.transsion.payment.lib;

import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final d f56668a = new d();

    private d() {
    }

    public final void a(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        a.f27369a.c("co_pay", str, true);
    }

    public final void b(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        a.f27369a.i("co_pay", str, true);
    }

    public final void c(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        a.f27369a.x("co_pay", str, true);
    }
}
