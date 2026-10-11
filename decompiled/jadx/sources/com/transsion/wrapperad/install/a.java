package com.transsion.wrapperad.install;

import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f70280a = new a();

    private a() {
    }

    public final void a(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        a.C0299a.f(lg.a.f27369a, "app_install", str, false, 4, (Object) null);
    }
}
