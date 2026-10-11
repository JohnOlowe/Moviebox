/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.transsion.player.control.BaseVideoController;
import com.transsion.player.enum.PipStatus;
import com.transsion.player.enum.ScaleMode;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.player.ui.ORVideoView$a;
import com.transsion.player.ui.a;
import com.transsion.player.ui.a$a;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import mo.b;
import mo.d;
import oo.c;
import oo.e;

public final class ORVideoView
extends FrameLayout
implements a {
    private final String a;
    private g b;
    private FrameLayout c;
    private final View d;
    private final View e;
    private LinearLayout f;
    private BaseVideoController g;
    private final c h;
    private boolean i;
    private boolean j;
    private PipStatus k;
    private CopyOnWriteArrayList l;
    private float m;
    private boolean n;
    private float o;
    private boolean p;
    private ScaleMode q;
    private Function0 r;

    public ORVideoView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public ORVideoView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public ORVideoView(Context object, AttributeSet object2, int n8) {
        float f9;
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        this.a = "ORVideoView-player";
        object2 = this.getContext();
        this.c = object = new FrameLayout((Context)object2);
        object2 = this.getContext();
        object = new View((Context)object2);
        int n9 = -16777216;
        ((View)object).setBackgroundColor(n9);
        this.d = object;
        Context context = this.getContext();
        View view = new View(context);
        view.setBackgroundColor(n9);
        this.e = view;
        context = this.getContext();
        this.f = object2 = new LinearLayout(context);
        this.j = true;
        object2 = PipStatus.DEFAULT;
        this.k = object2;
        object2 = new CopyOnWriteArrayList();
        this.l = object2;
        this.m = f9 = 1.0f;
        this.o = f9;
        object2 = ScaleMode.SCALE_ASPECT_FIT;
        this.q = object2;
        object2 = new c((View)object, view);
        this.h = object2;
    }

    private final void a(ORPlayerView oRPlayerView) {
        Object object = this.f;
        int n8 = -1;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(n8, n8);
        this.addView((View)object, layoutParams);
        this.f.setOrientation(0);
        object = this.f;
        View view = this.d;
        Object object2 = new LinearLayout.LayoutParams(0, n8);
        ((ViewGroup)object).addView(view, (ViewGroup.LayoutParams)object2);
        object = new LinearLayout.LayoutParams(0, n8);
        ((LinearLayout.LayoutParams)object).weight = 1.0f;
        view = this.f;
        object2 = this.c;
        ((ViewGroup)view).addView((View)object2, (ViewGroup.LayoutParams)object);
        object = this.f;
        view = this.e;
        object2 = new LinearLayout.LayoutParams(0, n8);
        ((ViewGroup)object).addView(view, (ViewGroup.LayoutParams)object2);
        object = new FrameLayout.LayoutParams(n8, n8);
        ((FrameLayout.LayoutParams)object).gravity = 17;
        this.c.addView((View)oRPlayerView, 0, (ViewGroup.LayoutParams)object);
    }

    public void addPlayerListener(f f9) {
        Intrinsics.h(f9, "listener");
        Object object = this.l;
        boolean bl = ((CopyOnWriteArrayList)object).contains(f9);
        if (!bl) {
            object = this.l;
            ((CopyOnWriteArrayList)object).add(f9);
        }
        if ((object = this.b) != null) {
            object.addPlayerListener(f9);
        }
    }

    public void changeFullscreen(boolean bl, boolean bl2) {
        Object object = this.r;
        if (object != null && (object = (ViewGroup)object.invoke()) != null) {
            boolean bl3;
            Iterator iterator;
            ViewParent viewParent;
            boolean bl4;
            this.i = bl;
            FrameLayout.LayoutParams layoutParams = null;
            if (!bl) {
                bl4 = false;
                viewParent = null;
            }
            this.j = bl4;
            Object object2 = oo.e.a;
            String string2 = this.a;
            Object object3 = this.k;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("changeFullscreen, isFullscreen:");
            stringBuilder.append(bl);
            String string3 = ", isLand:";
            stringBuilder.append(string3);
            stringBuilder.append(bl4);
            stringBuilder.append(", curPipStatus:");
            stringBuilder.append(object3);
            object3 = stringBuilder.toString();
            int n8 = 4;
            stringBuilder = null;
            oo.e.b((e)object2, string2, (String)object3, false, n8, null);
            viewParent = this.f.getParent();
            boolean bl5 = viewParent instanceof ViewGroup;
            string2 = null;
            if (bl5) {
                viewParent = (ViewGroup)viewParent;
            } else {
                boolean bl6 = false;
                viewParent = null;
            }
            if (viewParent != null) {
                object2 = this.f;
                ((ViewGroup)viewParent).removeView((View)object2);
            }
            int n9 = -1;
            if (bl) {
                iterator = this.f;
                layoutParams = new FrameLayout.LayoutParams(n9, n9);
                ((ViewGroup)object).addView((View)((Object)iterator), layoutParams);
            } else {
                iterator = this.f;
                object = new FrameLayout.LayoutParams(n9, n9);
                this.addView((View)((Object)iterator), 0, (ViewGroup.LayoutParams)object);
            }
            iterator = this.g;
            if (iterator != null && (iterator = ((BaseVideoController)((Object)iterator)).getControlComponentMap()) != null && (bl3 = (iterator = iterator.entrySet().iterator()).hasNext())) {
                android.support.v4.media.session.c.a(iterator.next().getKey());
                throw null;
            }
            iterator = this.h;
            boolean bl7 = this.j;
            ((c)((Object)iterator)).f(bl7);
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
        g g9 = this.b;
        if (g9 != null) {
            g9.clearScreen();
        }
    }

    public void enableHardwareDecoder(boolean bl) {
        g g9 = this.b;
        if (g9 != null) {
            g9.enableHardwareDecoder(bl);
        }
    }

    public PipStatus getCurPipStatus() {
        return this.k;
    }

    public long getDuration() {
        g g9 = this.b;
        long l8 = g9 != null ? g9.getDuration() : 0L;
        return l8;
    }

    public ao.e getMediaData() {
        Object object = this.b;
        object = object != null ? object.currentMediaSource() : null;
        return object;
    }

    public long getPosition() {
        g g9 = this.b;
        long l8 = g9 != null ? g9.getCurrentPosition() : 0L;
        return l8;
    }

    public b getVideoFormat() {
        Object object = this.b;
        object = object != null ? object.getCurrentVideoFormat() : null;
        return object;
    }

    public int getVideoHeight() {
        int n8;
        g g9 = this.b;
        if (g9 != null) {
            n8 = g9.getVideoHeight();
        } else {
            n8 = 0;
            g9 = null;
        }
        return n8;
    }

    public int getVideoWidth() {
        int n8;
        g g9 = this.b;
        if (g9 != null) {
            n8 = g9.getVideoWidth();
        } else {
            n8 = 0;
            g9 = null;
        }
        return n8;
    }

    public final void initCreatePlayer(Context object, g object2) {
        Intrinsics.h(object, "context");
        String string2 = "player";
        Intrinsics.h(object2, string2);
        this.b = object2;
        object2 = new ORPlayerView((Context)object);
        this.a((ORPlayerView)object2);
        object = this.b;
        if (object != null) {
            object2 = ((ORPlayerView)object2).getSurface();
            object.setSurfaceView((SurfaceView)object2);
        }
    }

    public boolean isBuffering() {
        boolean bl;
        g g9 = this.b;
        if (g9 != null) {
            bl = g9.isLoading();
        } else {
            bl = false;
            g9 = null;
        }
        return bl;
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

    public boolean isFullscreen() {
        return this.i;
    }

    public boolean isLand() {
        return this.j;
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
        boolean bl;
        g g9 = this.b;
        if (g9 != null) {
            bl = g9.isPrepared();
        } else {
            bl = false;
            g9 = null;
        }
        return bl;
    }

    public void pause() {
        g g9 = this.b;
        if (g9 != null) {
            g9.pause();
        }
        this.h.c();
        this.setKeepScreenOn(false);
    }

    public void pipChangeFullscreen(PipStatus object) {
        boolean bl;
        Intrinsics.h(object, "pipStatus");
        this.k = object;
        Object object2 = this.g;
        if (object2 != null && (object2 = ((BaseVideoController)object2).getControlComponentMap()) != null && (bl = (object2 = object2.entrySet().iterator()).hasNext())) {
            android.support.v4.media.session.c.a(object2.next().getKey());
            throw null;
        }
        object2 = ORVideoView$a.a;
        int n8 = ((Enum)object).ordinal();
        Object object3 = object2[n8];
        boolean bl2 = true;
        LinearLayout linearLayout = null;
        if (object3 != bl2) {
            int n9;
            int n10 = 2;
            if (object3 != n10 && object3 != (n9 = 3)) {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            this.h.c();
            object2 = this.h;
            ((c)object2).f(false);
        } else {
            object2 = this.h;
            ((c)object2).d();
        }
        object2 = this.r;
        if (object2 != null && (object2 = (ViewGroup)object2.invoke()) != null) {
            Object object4 = oo.e.a;
            Object object5 = this.a;
            boolean bl3 = this.j;
            Object object6 = this.k;
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "pipChangeFullscreen, isLand:";
            stringBuilder.append(string2);
            stringBuilder.append(bl3);
            stringBuilder.append(", curPipStatus:");
            stringBuilder.append(object6);
            object6 = stringBuilder.toString();
            int n11 = 4;
            stringBuilder = null;
            oo.e.b((e)object4, (String)object5, (String)object6, false, n11, null);
            Object object7 = this.f.getParent();
            int n12 = object7 instanceof ViewGroup;
            if (n12 != 0) {
                object7 = (ViewGroup)object7;
            } else {
                boolean bl4 = false;
                object7 = null;
            }
            if (object7 != null) {
                object4 = this.f;
                ((ViewGroup)object7).removeView((View)object4);
            }
            object7 = PipStatus.PIP;
            n12 = -1;
            if (object == object7) {
                linearLayout = this.f;
                object5 = new FrameLayout.LayoutParams(n12, n12);
                ((ViewGroup)object2).addView((View)linearLayout, (ViewGroup.LayoutParams)object5);
            } else {
                object2 = this.f;
                object5 = new FrameLayout.LayoutParams(n12, n12);
                this.addView((View)object2, 0, (ViewGroup.LayoutParams)object5);
            }
            object3 = this.i;
            if (object3 != false && object == object7 && (object = this.g) != null && (object = ((BaseVideoController)object).getControlComponentMap()) != null && (object3 = (Object)(object = object.entrySet().iterator()).hasNext()) != false) {
                android.support.v4.media.session.c.a(((Map.Entry)object.next()).getKey());
                throw null;
            }
        }
    }

    public void play() {
        g g9 = this.b;
        if (g9 != null) {
            g9.play();
        }
        this.h.d();
        this.setKeepScreenOn(true);
    }

    public void prepare() {
        g g9 = this.b;
        if (g9 != null) {
            g9.prepare();
        }
    }

    public void release() {
        boolean bl;
        Object object = this.b;
        if (object != null) {
            object.release();
        }
        if ((object = this.g) != null && (object = ((BaseVideoController)object).getControlComponentMap()) != null && (bl = (object = object.entrySet().iterator()).hasNext())) {
            android.support.v4.media.session.c.a(object.next().getKey());
            throw null;
        }
        this.h.c();
        this.setKeepScreenOn(false);
    }

    public void release(String string2) {
        a$a.a(this, string2);
    }

    public void removePayerListener(f f9) {
        Intrinsics.h(f9, "listener");
        this.l.remove(f9);
        g g9 = this.b;
        if (g9 != null) {
            g9.removePlayerListener(f9);
        }
    }

    public void reset() {
        g g9 = this.b;
        if (g9 != null) {
            g9.reset();
        }
        this.h.c();
        this.setKeepScreenOn(false);
    }

    public void seekTo(long l8) {
        g g9 = this.b;
        if (g9 != null) {
            g9.seekTo(l8);
        }
    }

    public final void setActivityContainerCallback(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.r = function0;
    }

    public void setLooping(boolean bl) {
        this.n = bl;
        g g9 = this.b;
        if (g9 != null) {
            g9.setLooping(bl);
        }
    }

    public void setMediaData(ao.e e9) {
        Intrinsics.h(e9, "data");
        Object object = oo.e.a;
        String string2 = this.a;
        String string3 = e9.k();
        StringBuilder stringBuilder = new StringBuilder();
        String string4 = "setMediaData, url:";
        stringBuilder.append(string4);
        stringBuilder.append(string3);
        stringBuilder.append(" ");
        string3 = stringBuilder.toString();
        boolean bl = true;
        ((e)object).a(string2, string3, bl);
        object = this.b;
        if (object != null) {
            object.setDataSource(e9);
        }
        this.h.d();
        this.setKeepScreenOn(bl);
    }

    public void setMute(boolean bl) {
        this.p = bl;
        g g9 = this.b;
        if (g9 != null) {
            g9.setMute(bl);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public void setPipStatus(PipStatus object) {
        int n8;
        boolean bl;
        Intrinsics.h(object, "pipStatus");
        this.k = object;
        Iterator iterator = this.g;
        if (iterator != null) {
            ((BaseVideoController)((Object)iterator)).onPipStatusChange((PipStatus)((Object)object));
        }
        if ((iterator = this.g) != null && (iterator = ((BaseVideoController)((Object)iterator)).getControlComponentMap()) != null && (bl = (iterator = iterator.entrySet().iterator()).hasNext())) {
            android.support.v4.media.session.c.a(iterator.next().getKey());
            throw null;
        }
        iterator = (Iterator)ORVideoView$a.a;
        int n9 = ((Enum)object).ordinal();
        Object object2 = iterator[n9];
        if (object2 == (n8 = 1)) {
            object = this.h;
            ((c)object).d();
            return;
        }
        n8 = 2;
        if (object2 == n8) {
            object = this.h;
            ((c)object).c();
            return;
        }
        n8 = 3;
        if (object2 == n8) {
            object = this.h;
            ((c)object).c();
            return;
        }
        object = new NoWhenBranchMatchedException();
        throw object;
    }

    public void setScaleMode(ScaleMode scaleMode) {
        Intrinsics.h((Object)scaleMode, "scaleMode");
        this.q = scaleMode;
        g g9 = this.b;
        if (g9 != null) {
            g9.setScaleMode(scaleMode);
        }
    }

    public void setSpeed(float f9) {
        this.m = f9;
        g g9 = this.b;
        if (g9 != null) {
            g9.setSpeed(f9);
        }
    }

    public final void setVideoController(BaseVideoController baseVideoController) {
        FrameLayout frameLayout = this.c;
        Object object = this.g;
        frameLayout.removeView((View)object);
        this.g = baseVideoController;
        if (baseVideoController != null) {
            baseVideoController.setPayerView(this);
            frameLayout = this.c;
            int n8 = -1;
            object = new FrameLayout.LayoutParams(n8, n8);
            frameLayout.addView((View)baseVideoController, (ViewGroup.LayoutParams)object);
        }
    }

    public void setVolume(float f9) {
        this.o = f9;
        g g9 = this.b;
        if (g9 != null) {
            g9.setVolume(f9);
        }
    }
}

