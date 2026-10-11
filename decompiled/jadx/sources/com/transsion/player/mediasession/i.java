package com.transsion.player.mediasession;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public static final i f57297a = new i();

    private i() {
    }

    public final void a(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
    }

    public final void b(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        Log.e("m_log", str);
    }
}
