/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.c0;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.manager.e;
import com.transsnet.downloader.manager.f$a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class f {
    public static final f$a a;
    private static final Lazy b;
    private static final String c;
    private static final String d;
    private static final String e;
    private static final int f;
    private static final int g;
    private static final int h;
    private static final int i;
    private static final int j;

    static {
        int n8;
        int n9;
        Object object = new f$a(null);
        a = object;
        object = new e();
        b = LazyKt.b((Function0)object);
        c = "key_next_dl_type";
        d = "key_last_download_time";
        e = "key_today_downloaded_times";
        f = n9 = 1;
        g = n8 = 2;
        i = n9;
        j = n8;
    }

    public static /* synthetic */ f a() {
        return com.transsnet.downloader.manager.f.i();
    }

    public static final /* synthetic */ Lazy b() {
        return b;
    }

    public static final /* synthetic */ String c() {
        return d;
    }

    public static final /* synthetic */ int d() {
        return f;
    }

    public static final /* synthetic */ int e() {
        return g;
    }

    private static final f i() {
        f f9 = new f();
        return f9;
    }

    public final int f() {
        return h;
    }

    public final void g() {
        Object object = com.transsion.baselib.report.launch.b.a;
        Object object2 = ((b)object).b();
        String string2 = d;
        long l8 = 0L;
        long l9 = ((MMKV)object2).getLong(string2, l8);
        int n8 = c0.f(l9);
        int n9 = 1;
        if (n8 == 0) {
            object = ((b)object).b();
            object2 = e;
            ((MMKV)object).putInt((String)object2, n9);
        } else {
            object2 = ((b)object).b();
            String string3 = e;
            n8 = ((MMKV)object2).getInt(string3, 0);
            object = ((b)object).b();
            ((MMKV)object).putInt(string3, n8 += n9);
        }
    }

    public final void h() {
        this.f();
    }

    public final void j(FragmentActivity object, Subject subject, Function0 function0) {
        String string2 = "activity";
        Intrinsics.h(object, string2);
        object = "subject";
        Intrinsics.h(subject, (String)object);
        int n8 = this.f();
        int n9 = h;
        if (n8 == n9 && function0 != null) {
            function0.invoke();
        }
    }
}

