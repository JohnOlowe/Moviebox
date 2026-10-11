package com.transsion.search_pugc.speech;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public static final f f64732a = new f();

    private f() {
    }

    public final void a(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
    }

    public final void b(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        Log.w("sr_log", str);
    }
}
