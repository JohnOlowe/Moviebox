/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import com.blankj.utilcode.util.c0;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.mb.config.manager.ConfigBean;
import kotlin.text.StringsKt;
import sm.f;

public final class k {
    public static final k a;

    static {
        k k8;
        a = k8 = new k();
    }

    private k() {
    }

    public final boolean a() {
        Object object = b.a;
        MMKV mMKV = ((b)object).b();
        String string2 = "key_download_st_show_last_time";
        long l8 = 0L;
        long l9 = mMKV.getLong(string2, l8);
        object = ((b)object).b();
        String string3 = "key_download_st_showed_times";
        long l10 = ((MMKV)object).getLong(string3, l8);
        object = f.c.a();
        int n8 = 2;
        String string4 = "key_storage_per_total_show_times";
        boolean bl = false;
        object = f.d((f)object, string4, false, n8, null);
        long l11 = 3;
        long l12 = object != null && (object = ((ConfigBean)object).getValue()) != null && (object = StringsKt.x((String)object)) != null ? (Long)object : l11;
        long l13 = l12 - l8;
        long l14 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
        if (l14 > 0) {
            l11 = l12;
        }
        l14 = (long)c0.f(l9);
        if (l14 == false && (l14 = l11 == l10 ? 0 : (l11 < l10 ? -1 : 1)) > 0) {
            bl = true;
        }
        return bl;
    }
}

