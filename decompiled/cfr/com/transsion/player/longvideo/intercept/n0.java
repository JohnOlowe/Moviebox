/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.view.View;
import com.transsion.player.longvideo.intercept.VideoPremiumInterceptView;

public final class n0
implements View.OnClickListener {
    public final /* synthetic */ VideoPremiumInterceptView a;

    public /* synthetic */ n0(VideoPremiumInterceptView videoPremiumInterceptView) {
        this.a = videoPremiumInterceptView;
    }

    public final void onClick(View view) {
        VideoPremiumInterceptView.a(this.a, view);
    }
}

