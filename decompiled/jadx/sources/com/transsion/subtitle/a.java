package com.transsion.subtitle;

import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f66886a = new a();

    private a() {
    }

    public final void a(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        lg.a.f27369a.c("ORSubtitle_v", str, true);
    }

    public final void b(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        lg.a.f27369a.x("ORSubtitle_v", str, true);
    }
}
