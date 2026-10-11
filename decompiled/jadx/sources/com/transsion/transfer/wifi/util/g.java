package com.transsion.transfer.wifi.util;

import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public static final g f68105a = new g();

    private g() {
    }

    public static /* synthetic */ void b(g gVar, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        gVar.a(str, z10);
    }

    public static /* synthetic */ void d(g gVar, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        gVar.c(str, z10);
    }

    public static /* synthetic */ void f(g gVar, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        gVar.e(str, z10);
    }

    public static /* synthetic */ void h(g gVar, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        gVar.g(str, z10);
    }

    public final void a(String str, boolean z10) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        a.f27369a.c("mb_wifi", str, z10);
    }

    public final void c(String str, boolean z10) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        a.f27369a.i("mb_wifi", str, z10);
    }

    public final void e(String str, boolean z10) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        a.f27369a.x("mb_wifi_r", str, z10);
    }

    public final void g(String str, boolean z10) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        a.f27369a.x("mb_wifi", str, z10);
    }
}
