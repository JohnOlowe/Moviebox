/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import com.transsion.videodetail.music.ui.BaseMusicLikedFragment;
import kotlin.jvm.internal.Intrinsics;

public final class BaseMusicLikedFragment$a
implements f {
    final /* synthetic */ BaseMusicLikedFragment a;

    BaseMusicLikedFragment$a(BaseMusicLikedFragment baseMusicLikedFragment) {
        this.a = baseMusicLikedFragment;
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
        this.a.u0().y("Activity_onResume()");
    }

    public /* synthetic */ void onStart(u u8) {
        e.e(this, u8);
    }

    public /* synthetic */ void onStop(u u8) {
        e.f(this, u8);
    }
}

