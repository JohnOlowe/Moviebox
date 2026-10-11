/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.ui.longvideo;

import android.view.MotionEvent;
import com.transsion.player.ui.longvideo.ORLongVodPlayerView;
import com.transsion.player.ui.longvideo.a$b;
import eo.e$a;
import eo.n;
import kotlin.jvm.internal.Intrinsics;

public final class ORLongVodPlayerView$a
implements e$a {
    private boolean a;
    private boolean b;
    private int c;
    private float d;
    final /* synthetic */ ORLongVodPlayerView e;

    ORLongVodPlayerView$a(ORLongVodPlayerView oRLongVodPlayerView) {
        this.e = oRLongVodPlayerView;
    }

    public void a() {
        a$b a$b = ORLongVodPlayerView.access$getGestureListener$p(this.e);
        if (a$b != null) {
            a$b.a();
        }
    }

    public void b(float f9, float f10) {
        a$b a$b = ORLongVodPlayerView.access$getGestureListener$p(this.e);
        if (a$b != null) {
            a$b.b(f9, f10);
        }
    }

    public void c(float f9, float f10) {
        boolean bl = this.b;
        n n8 = null;
        String string2 = "volumeControl";
        if (!bl) {
            float f11;
            n n9 = ORLongVodPlayerView.access$getVolumeControl$p(this.e);
            if (n9 == null) {
                Intrinsics.z(string2);
                bl = false;
                n9 = null;
                f11 = 0.0f;
            }
            n9.f(false);
            n9 = ORLongVodPlayerView.access$getVolumeControl$p(this.e);
            if (n9 == null) {
                Intrinsics.z(string2);
                bl = false;
                n9 = null;
                f11 = 0.0f;
            }
            this.d = f11 = n9.b();
            bl = true;
            f11 = Float.MIN_VALUE;
            this.b = bl;
        }
        f9 -= f10;
        f10 = 2;
        f9 *= f10;
        int n10 = this.e.getHeight();
        f10 = n10;
        f9 /= f10;
        n n11 = ORLongVodPlayerView.access$getVolumeControl$p(this.e);
        if (n11 == null) {
            Intrinsics.z(string2);
        } else {
            n8 = n11;
        }
        f10 = this.d;
        n8.a(f10, f9);
    }

    public void d(float f9, float f10) {
        n n8;
        int n9 = this.a;
        n n10 = null;
        String string2 = "volumeControl";
        if (n9 == 0) {
            n8 = ORLongVodPlayerView.access$getVolumeControl$p(this.e);
            if (n8 == null) {
                Intrinsics.z(string2);
                n9 = 0;
                n8 = null;
            }
            n8.f(false);
            n8 = ORLongVodPlayerView.access$getVolumeControl$p(this.e);
            if (n8 == null) {
                Intrinsics.z(string2);
                n9 = 0;
                n8 = null;
            }
            this.c = n9 = n8.c();
            n9 = 1;
            this.a = n9;
        }
        if ((n8 = ORLongVodPlayerView.access$getVolumeControl$p(this.e)) == null) {
            Intrinsics.z(string2);
        } else {
            n10 = n8;
        }
        n9 = this.e.getHeight();
        n10.d(f9, f10, n9);
    }

    public void e() {
        a$b a$b = ORLongVodPlayerView.access$getGestureListener$p(this.e);
        if (a$b != null) {
            a$b.c();
        }
        this.a = false;
        this.b = false;
    }

    public void onDoubleTap(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        a$b a$b = ORLongVodPlayerView.access$getGestureListener$p(this.e);
        if (a$b != null) {
            a$b.onDoubleTap(motionEvent);
        }
    }

    public void onLongPress(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        a$b a$b = ORLongVodPlayerView.access$getGestureListener$p(this.e);
        if (a$b != null) {
            a$b.onLongPress(motionEvent);
        }
    }
}

