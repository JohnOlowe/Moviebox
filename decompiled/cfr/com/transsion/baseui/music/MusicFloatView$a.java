/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.music;

import android.os.Handler;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import com.transsion.baseui.music.MusicFloatView;
import kotlin.jvm.internal.Intrinsics;

public final class MusicFloatView$a
implements f {
    final /* synthetic */ MusicFloatView a;

    MusicFloatView$a(MusicFloatView musicFloatView) {
        this.a = musicFloatView;
    }

    public /* synthetic */ void onCreate(u u8) {
        e.a(this, u8);
    }

    public void onDestroy(u u8) {
        Intrinsics.h(u8, "owner");
        e.b(this, u8);
        u8.getLifecycle().d(this);
        MusicFloatView.access$getMHandler(this.a).removeCallbacksAndMessages(null);
    }

    public void onPause(u object) {
        Intrinsics.h(object, "owner");
        e.c(this, (u)object);
        object = MusicFloatView.access$getMHandler(this.a);
        Runnable runnable2 = MusicFloatView.access$getRefreshTimedTask$p(this.a);
        ((Handler)object).removeCallbacks(runnable2);
    }

    public void onResume(u u8) {
        Intrinsics.h(u8, "owner");
        e.d(this, u8);
        this.a.refresh();
    }

    public /* synthetic */ void onStart(u u8) {
        e.e(this, u8);
    }

    public /* synthetic */ void onStop(u u8) {
        e.f(this, u8);
    }
}

