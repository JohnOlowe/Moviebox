/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.transsion.player.orplayer.a0;
import com.transsion.player.orplayer.b0;
import com.transsion.player.orplayer.c0;
import com.transsion.player.orplayer.w;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

public final class w$h
implements TextureView.SurfaceTextureListener {
    final /* synthetic */ w a;

    w$h(w w8) {
        this.a = w8;
    }

    public static /* synthetic */ Unit a(TextureView textureView, w w8) {
        return w$h.e(textureView, w8);
    }

    public static /* synthetic */ Unit b(TextureView textureView, w w8, SurfaceTexture surfaceTexture) {
        return w$h.d(textureView, w8, surfaceTexture);
    }

    public static /* synthetic */ Unit c(TextureView textureView, w w8, SurfaceTexture surfaceTexture) {
        return w$h.f(textureView, w8, surfaceTexture);
    }

    private static final Unit d(TextureView object, w object2, SurfaceTexture surfaceTexture) {
        boolean bl;
        TextureView textureView;
        if (object != null && object == (textureView = w.z((w)object2)) && (object = ((TextureView)object).getSurfaceTexture()) == surfaceTexture && !(bl = ((AtomicBoolean)(object = w.A((w)object2))).get())) {
            object = new Surface(surfaceTexture);
            boolean bl2 = ((Surface)object).isValid();
            if (bl2) {
                w.r((w)object2);
                w.E((w)object2, (Surface)object);
                object2 = w.s((w)object2);
                if (object2 != null) {
                    object2.setSurface((Surface)object);
                }
            } else {
                ((Surface)object).release();
            }
            return Unit.a;
        }
        return Unit.a;
    }

    private static final Unit e(TextureView object, w w8) {
        boolean bl;
        TextureView textureView;
        if (object != null && object == (textureView = w.z(w8)) && !(bl = ((AtomicBoolean)(object = w.A(w8))).get())) {
            object = w.s(w8);
            textureView = null;
            if (object != null) {
                object.setSurface(null);
            }
            if ((object = w.y(w8)) != null) {
                ((Surface)object).release();
            }
            w.E(w8, null);
            return Unit.a;
        }
        return Unit.a;
    }

    private static final Unit f(TextureView object, w w8, SurfaceTexture surfaceTexture) {
        boolean bl;
        TextureView textureView;
        if (object != null && object == (textureView = w.z(w8)) && (object = ((TextureView)object).getSurfaceTexture()) == surfaceTexture && !(bl = ((AtomicBoolean)(object = w.A(w8))).get())) {
            object = w.s(w8);
            if (object != null) {
                object.surfaceChanged();
            }
            return Unit.a;
        }
        return Unit.a;
    }

    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int n8, int n9) {
        Intrinsics.h(surfaceTexture, "surfaceTexture");
        TextureView textureView = w.z(this.a);
        w w8 = this.a;
        b0 b02 = new b0(textureView, w8, surfaceTexture);
        w.B(w8, b02);
    }

    public boolean onSurfaceTextureDestroyed(SurfaceTexture object) {
        Intrinsics.h(object, "surfaceTexture");
        object = w.z(this.a);
        w w8 = this.a;
        c0 c02 = new c0((TextureView)object, w8);
        w.B(w8, c02);
        return false;
    }

    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int n8, int n9) {
        Intrinsics.h(surfaceTexture, "surfaceTexture");
        TextureView textureView = w.z(this.a);
        w w8 = this.a;
        a0 a02 = new a0(textureView, w8, surfaceTexture);
        w.B(w8, a02);
    }

    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        Intrinsics.h(surfaceTexture, "surfaceTexture");
    }
}

