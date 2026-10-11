/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import android.os.SystemClock;
import com.transsion.ad.monopoly.intercept.AdResourceDownloadedHandler;
import com.transsion.ad.monopoly.intercept.c;
import com.transsion.ad.monopoly.intercept.d;
import com.transsion.ad.monopoly.intercept.e;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ti.h;

public final class AdResourceDownloadedHandler$a {
    private AdResourceDownloadedHandler$a() {
    }

    public /* synthetic */ AdResourceDownloadedHandler$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ Boolean a(Function1 function1, Object object) {
        return AdResourceDownloadedHandler$a.f(function1, object);
    }

    public static /* synthetic */ Boolean b(String string2) {
        return AdResourceDownloadedHandler$a.e(string2);
    }

    public static final /* synthetic */ boolean c(AdResourceDownloadedHandler$a adResourceDownloadedHandler$a, String string2) {
        return adResourceDownloadedHandler$a.d(string2);
    }

    private final boolean d(String object) {
        Object object2;
        long l8 = SystemClock.elapsedRealtime();
        long l9 = AdResourceDownloadedHandler.g();
        long l10 = 5000L;
        long l11 = (l9 = l8 - l9) - l10;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 > 0) {
            object2 = AdResourceDownloadedHandler.h();
            ((ConcurrentHashMap)object2).clear();
            AdResourceDownloadedHandler.i(l8);
        }
        ConcurrentHashMap concurrentHashMap = AdResourceDownloadedHandler.h();
        d d9 = new d();
        object2 = new e(d9);
        object = c.a(concurrentHashMap, object, (Function)object2);
        Intrinsics.g(object, "computeIfAbsent(...)");
        return (Boolean)object;
    }

    private static final Boolean e(String string2) {
        Intrinsics.h(string2, "it");
        return h.a.h(string2);
    }

    private static final Boolean f(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }
}

