package com.transsion.player.orplayer;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.transsion.player.orplayer.w;
import kotlin.jvm.functions.Function0;

/* compiled from: source */
public final /* synthetic */ class a0 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TextureView f57308a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ w f57309b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f57310c;

    public /* synthetic */ a0(TextureView textureView, w wVar, SurfaceTexture surfaceTexture) {
        this.f57308a = textureView;
        this.f57309b = wVar;
        this.f57310c = surfaceTexture;
    }

    public final Object invoke() {
        return w.h.f(this.f57308a, this.f57309b, this.f57310c);
    }
}
