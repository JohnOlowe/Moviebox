/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.net;

import com.tencent.mmkv.MMKV;
import com.transsion.baselib.net.AppLifeStatusInterceptor;
import com.transsion.baselib.net.f;
import com.transsion.baselib.report.l$a;
import com.transsion.baselib.report.launch.b;
import java.util.concurrent.atomic.AtomicBoolean;

public final class AppLifeStatusInterceptor$b
implements l$a {
    final /* synthetic */ AppLifeStatusInterceptor a;

    AppLifeStatusInterceptor$b(AppLifeStatusInterceptor appLifeStatusInterceptor) {
        this.a = appLifeStatusInterceptor;
    }

    public void onBackgroundStatusChange(boolean bl) {
        if (!bl) {
            Object object = b.a.b();
            String string2 = "record_latest_foreground_time";
            long l8 = System.currentTimeMillis();
            ((MMKV)object).putLong(string2, l8);
            object = f.a.b();
            boolean bl2 = true;
            ((AtomicBoolean)object).set(bl2);
            object = this.a;
            AppLifeStatusInterceptor.e((AppLifeStatusInterceptor)object);
        }
    }
}

