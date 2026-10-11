/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.ui.longvideo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import ao.e;
import com.transsion.player.enum.ScaleMode;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.player.ui.longvideo.ORLongVodPlayerView$a;
import com.transsion.player.ui.longvideo.a;
import com.transsion.player.ui.longvideo.a$a;
import com.transsion.player.ui.longvideo.a$b;
import eo.e$a;
import eo.n;
import eo.n$a;
import ko.e0;
import ko.l0;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import mo.b;
import mo.c;
import mo.d;

public final class ORLongVodPlayerView
extends FrameLayout
implements a {
    private a$b a;
    private g b;
    private bo.a c;
    private eo.e d;
    private n e;

    public ORLongVodPlayerView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public ORLongVodPlayerView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public ORLongVodPlayerView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        this.c(this);
    }

    public static final /* synthetic */ a$b access$getGestureListener$p(ORLongVodPlayerView oRLongVodPlayerView) {
        return oRLongVodPlayerView.a;
    }

    public static final /* synthetic */ n access$getVolumeControl$p(ORLongVodPlayerView oRLongVodPlayerView) {
        return oRLongVodPlayerView.e;
    }

    private final void c(View object) {
        Object object2 = n.a;
        Context context = this.getContext();
        Intrinsics.g(context, "getContext(...)");
        this.e = object2 = ((n$a)object2).a(context, this);
        context = this.getContext();
        this.d = object2 = new eo.e(context, (View)object);
        object = new ORLongVodPlayerView$a(this);
        ((eo.e)object2).s((e$a)object);
    }

    private final boolean d() {
        int n8 = this.getChildCount();
        n8 = n8 == 0 ? 1 : 0;
        return n8 != 0;
    }

    public boolean addDataSource(e e9) {
        return a$a.a(this, e9);
    }

    public void addPlayerListener(f f9) {
        Intrinsics.h(f9, "listener");
        g g9 = this.b;
        if (g9 != null) {
            g9.addPlayerListener(f9);
        }
    }

    public void changeTrackSelection(d d9, int n8) {
        Intrinsics.h(d9, "mediaTrackGroup");
        g g9 = this.b;
        if (g9 != null) {
            g9.changeTrackSelection(d9, n8);
        }
    }

    public void clearScreen() {
        a$a.b(this);
    }

    public void clearSurfaceOnly() {
        g g9 = this.b;
        if (g9 != null) {
            g9.clearSurfaceOnly();
        }
    }

    public e currentMediaSource() {
        return a$a.c(this);
    }

    public void enableGesture(boolean bl) {
        eo.e e9 = this.d;
        if (e9 == null) {
            Intrinsics.z("gestureControl");
            e9 = null;
        }
        e9.l(bl);
    }

    public void enableHardwareDecoder(boolean bl) {
        g g9 = this.b;
        if (g9 != null) {
            g9.enableHardwareDecoder(bl);
        }
    }

    public Pair getBitrate() {
        Object object = this.b;
        if (object == null || (object = object.getBitrate()) == null) {
            Integer n8 = 0;
            Integer n9 = 0;
            object = new Pair(n8, n9);
        }
        return object;
    }

    public long getCurrentPosition() {
        g g9 = this.b;
        long l8 = g9 != null ? g9.getCurrentPosition() : 0L;
        return l8;
    }

    public c getCurrentTracks() {
        Object object = this.b;
        object = object != null ? object.getCurrentTracks() : null;
        return object;
    }

    public b getCurrentVideoFormat() {
        Object object = this.b;
        object = object != null ? object.getCurrentVideoFormat() : null;
        return object;
    }

    public Object getDownloadBitrate() {
        Object object = this.b;
        object = object != null ? object.getDownloadBitrate() : null;
        return object;
    }

    public long getDuration() {
        g g9 = this.b;
        long l8 = g9 != null ? g9.getDuration() : 0L;
        return l8;
    }

    public g getOrPlayer() {
        return this.b;
    }

    public int getVideoHeight() {
        return a$a.d(this);
    }

    public int getVideoWidth() {
        return a$a.e(this);
    }

    public Float getVolume() {
        Object object = this.b;
        object = object != null ? object.getVolume() : null;
        return object;
    }

    public void initLongVodPlayer(bo.a object, ORPlayerView oRPlayerView) {
        Intrinsics.h(object, "config");
        Intrinsics.h(oRPlayerView, "playerView");
        this.c = object;
        g g9 = l0.a.s();
        float f9 = ((bo.a)object).b();
        g9.setSpeed(f9);
        Object object2 = ((bo.a)object).a();
        g9.setScaleMode((ScaleMode)((Object)object2));
        object2 = ((bo.a)object).d();
        g9.setPlayerConfig((bo.d)object2);
        f9 = 1.0f;
        g9.setVolume(f9);
        boolean bl = ((bo.a)object).c();
        if (bl) {
            object = oRPlayerView.getSurface();
            g9.setSurfaceView((SurfaceView)object);
        } else {
            object = oRPlayerView.getTextureView();
            g9.setTextureView((TextureView)object);
        }
        this.b = g9;
        object = this.e;
        if (object == null) {
            Intrinsics.z("volumeControl");
            bl = false;
            object = null;
        }
        g9 = this.b;
        object.e(g9);
        this.addView((View)oRPlayerView, 0);
    }

    public boolean isComplete() {
        boolean bl;
        g g9 = this.b;
        if (g9 != null) {
            bl = g9.isComplete();
        } else {
            bl = false;
            g9 = null;
        }
        return bl;
    }

    public boolean isLoading() {
        return a$a.f(this);
    }

    public boolean isMute() {
        boolean bl;
        g g9 = this.b;
        if (g9 != null) {
            bl = g9.isMute();
        } else {
            bl = false;
            g9 = null;
        }
        return bl;
    }

    public boolean isPlaying() {
        boolean bl;
        g g9 = this.b;
        if (g9 != null) {
            bl = g9.isPlaying();
        } else {
            bl = false;
            g9 = null;
        }
        return bl;
    }

    public boolean isPrepared() {
        return a$a.g(this);
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.setFocusableInTouchMode(true);
        this.requestFocus();
    }

    public void pause() {
        boolean bl = this.d();
        if (bl) {
            return;
        }
        g g9 = this.b;
        if (g9 != null) {
            g9.pause();
        }
    }

    public void play() {
        boolean bl = this.d();
        if (bl) {
            return;
        }
        g g9 = this.b;
        if (g9 != null) {
            g9.play();
        }
    }

    public void prepare() {
        g g9 = this.b;
        if (g9 != null) {
            g9.prepare();
        }
    }

    public void release() {
        g g9;
        boolean bl = this.d();
        if (!bl && (g9 = this.b) != null) {
            g9.release();
        }
        bl = false;
        g9 = null;
        View view = this.getChildAt(0);
        boolean bl2 = view instanceof ORPlayerView;
        if (bl2) {
            this.removeViewAt(0);
        }
    }

    public void release(String string2) {
        Object object;
        a$a.h(this, string2);
        boolean bl = this.d();
        if (!bl && (object = this.b) != null) {
            object.release(string2);
        }
        string2 = null;
        object = this.getChildAt(0);
        bl = object instanceof ORPlayerView;
        if (bl) {
            this.removeViewAt(0);
        }
    }

    public boolean removeDataSource(e e9) {
        return a$a.i(this, e9);
    }

    public void removePlayerListener(f f9) {
        Intrinsics.h(f9, "listener");
        g g9 = this.b;
        if (g9 != null) {
            g9.removePlayerListener(f9);
        }
    }

    public boolean requestForce() {
        boolean bl;
        g g9 = this.b;
        if (g9 != null) {
            bl = g9.requestForce();
        } else {
            bl = false;
            g9 = null;
        }
        return bl;
    }

    public void reset() {
        boolean bl = this.d();
        if (bl) {
            return;
        }
        g g9 = this.b;
        if (g9 != null) {
            g9.reset();
        }
    }

    public void seekTo(long l8) {
        g g9 = this.b;
        if (g9 != null) {
            g9.seekTo(l8);
        }
    }

    public void seekTo(String string2, long l8) {
        a$a.j(this, string2, l8);
    }

    public void seekToDefaultPosition() {
        a$a.k(this);
    }

    public void setAutoPlay(boolean bl) {
        g g9 = this.b;
        if (g9 != null) {
            g9.setAutoPlay(bl);
        }
    }

    public void setDataSource(e e9) {
        Intrinsics.h(e9, "mediaSource");
        g g9 = this.b;
        if (g9 != null) {
            g9.setDataSource(e9);
        }
    }

    public void setErrorInterceptor(e0 e02) {
        a$a.l(this, e02);
    }

    public void setExistPlayer(bo.a object, g g9, ORPlayerView oRPlayerView) {
        Intrinsics.h(object, "config");
        Intrinsics.h(g9, "orPlayer");
        String string2 = "playerView";
        Intrinsics.h(oRPlayerView, string2);
        this.b = g9;
        boolean bl = ((bo.a)object).c();
        if (bl) {
            object = oRPlayerView.getSurface();
            g9.setSurfaceView((SurfaceView)object);
        } else {
            object = oRPlayerView.getTextureView();
            g9.setTextureView((TextureView)object);
        }
        object = this.e;
        if (object == null) {
            Intrinsics.z("volumeControl");
            bl = false;
            object = null;
        }
        object.e(g9);
        this.addView((View)oRPlayerView, 0);
    }

    public void setGestureListener(a$b a$b) {
        Intrinsics.h(a$b, "listener");
        this.a = a$b;
    }

    public void setLooping(boolean bl) {
        g g9 = this.b;
        if (g9 != null) {
            g9.setLooping(bl);
        }
    }

    public void setMute(boolean bl) {
        a$a.m(this, bl);
    }

    public void setPlayerConfig(bo.d d9) {
        a$a.n(this, d9);
    }

    public void setPlayerListener(f f9) {
        Intrinsics.h(f9, "listener");
        g g9 = this.b;
        if (g9 != null) {
            g9.setPlayerListener(f9);
        }
    }

    public void setScaleMode(ScaleMode scaleMode) {
        Intrinsics.h((Object)scaleMode, "scaleMode");
        a$a.o(this, scaleMode);
        g g9 = this.b;
        if (g9 != null) {
            g9.setScaleMode(scaleMode);
        }
    }

    public void setSpeed(float f9) {
        g g9 = this.b;
        if (g9 != null) {
            g9.setSpeed(f9);
        }
    }

    public void setSurfaceView(SurfaceView surfaceView) {
        g g9 = this.b;
        if (g9 != null) {
            g9.setSurfaceView(surfaceView);
        }
    }

    public void setTextureView(TextureView textureView) {
        g g9 = this.b;
        if (g9 != null) {
            g9.setTextureView(textureView);
        }
    }

    public void setVipResolution(boolean bl, int n8) {
        g g9 = this.b;
        if (g9 != null) {
            g9.setVipResolution(bl, n8);
        }
    }

    public void setVolume(float f9) {
        g g9 = this.b;
        if (g9 != null) {
            g9.setVolume(f9);
        }
    }

    public void stop() {
        boolean bl = this.d();
        if (bl) {
            return;
        }
        g g9 = this.b;
        if (g9 != null) {
            g9.stop();
        }
    }
}

