/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.share;

import android.os.SystemClock;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import com.blankj.utilcode.util.c;
import com.transsion.web.share.k;
import kotlin.jvm.internal.Intrinsics;

public final class k$a
implements f {
    final /* synthetic */ k a;

    k$a(k k8) {
        this.a = k8;
    }

    public /* synthetic */ void onCreate(u u8) {
        e.a(this, u8);
    }

    public /* synthetic */ void onDestroy(u u8) {
        e.b(this, u8);
    }

    public /* synthetic */ void onPause(u u8) {
        e.c(this, u8);
    }

    public void onResume(u u8) {
        Intrinsics.h(u8, "owner");
        e.d(this, u8);
        k.e(this.a, 0L);
    }

    public /* synthetic */ void onStart(u u8) {
        e.e(this, u8);
    }

    public void onStop(u object) {
        String string2 = "owner";
        Intrinsics.h(object, string2);
        e.f(this, (u)object);
        boolean bl = c.l();
        if (!bl) {
            object = this.a;
            long l8 = SystemClock.elapsedRealtime();
            k.e((k)object, l8);
        }
    }
}

