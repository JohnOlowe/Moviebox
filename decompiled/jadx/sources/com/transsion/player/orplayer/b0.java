package com.transsion.player.orplayer;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.transsion.player.orplayer.w;
import kotlin.jvm.functions.Function0;

/* compiled from: source */
public final /* synthetic */ class b0 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TextureView f57313a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ w f57314b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f57315c;

    public /* synthetic */ b0(TextureView textureView, w wVar, SurfaceTexture surfaceTexture) {
        this.f57313a = textureView;
        this.f57314b = wVar;
        this.f57315c = surfaceTexture;
    }

    public final Object invoke() {
        return w.h.d(this.f57313a, this.f57314b, this.f57315c);
    }
}
