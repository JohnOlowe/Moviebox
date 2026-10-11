/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.transsion.player.orplayer.w;
import com.transsion.player.orplayer.w$h;
import kotlin.jvm.functions.Function0;

public final class a0
implements Function0 {
    public final /* synthetic */ TextureView a;
    public final /* synthetic */ w b;
    public final /* synthetic */ SurfaceTexture c;

    public /* synthetic */ a0(TextureView textureView, w w8, SurfaceTexture surfaceTexture) {
        this.a = textureView;
        this.b = w8;
        this.c = surfaceTexture;
    }

    public final Object invoke() {
        TextureView textureView = this.a;
        w w8 = this.b;
        SurfaceTexture surfaceTexture = this.c;
        return w$h.c(textureView, w8, surfaceTexture);
    }
}

