/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsnet.downloader.manager.StartDownloadHelper$startDownloadResource$1;
import com.transsnet.downloader.manager.x;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import qy.a;
import zg.c;

public final class StartDownloadHelper {
    private final String a;
    private final Lazy b;

    public StartDownloadHelper() {
        this.a = "StartDownloadHelper";
        Object object = new x();
        this.b = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ a a() {
        return StartDownloadHelper.e();
    }

    public static final /* synthetic */ a b(StartDownloadHelper startDownloadHelper) {
        return startDownloadHelper.d();
    }

    public static final /* synthetic */ String c(StartDownloadHelper startDownloadHelper) {
        return startDownloadHelper.a;
    }

    private final a d() {
        return (a)this.b.getValue();
    }

    private static final a e() {
        return (a)c.e.a().h(a.class);
    }

    public final void f(List list2) {
        n0 n02 = o0.a(y0.b());
        StartDownloadHelper$startDownloadResource$1 startDownloadHelper$startDownloadResource$1 = new StartDownloadHelper$startDownloadResource$1(list2, this, null);
        i.d(n02, null, null, startDownloadHelper$startDownloadResource$1, 3, null);
    }
}

