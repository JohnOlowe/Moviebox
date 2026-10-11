package com.transsnet.downloader.util;

import com.blankj.utilcode.util.c0;
import com.transsion.baselib.report.launch.b;
import com.transsion.mb.config.manager.ConfigBean;
import kotlin.text.StringsKt;
import sm.f;

/* compiled from: source */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public static final k f71919a = new k();

    private k() {
    }

    public final boolean a() {
        long j11;
        String value;
        Long x10;
        b bVar = b.f1681a;
        long j12 = bVar.b().getLong("key_download_st_show_last_time", 0);
        long j13 = bVar.b().getLong("key_download_st_showed_times", 0);
        ConfigBean d11 = f.d(f.f2508c.a(), "key_storage_per_total_show_times", false, 2, (Object) null);
        long j14 = 3;
        if (d11 == null || (value = d11.getValue()) == null || (x10 = StringsKt.x(value)) == null) {
            j11 = 3;
        } else {
            j11 = x10.longValue();
        }
        if (j11 > 0) {
            j14 = j11;
        }
        if (c0.f(j12) || j14 <= j13) {
            return false;
        }
        return true;
    }
}
