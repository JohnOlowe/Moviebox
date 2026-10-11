/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import com.tn.lib.view.SecondariesSeekBar;
import com.transsion.baseui.widget.f$a;
import com.transsion.postdetail.layer.local.a0;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import eo.n;
import kotlin.jvm.internal.Intrinsics;

public final class a0$b
implements f$a {
    private long a;
    private float b;
    private boolean c;
    private boolean d;
    private boolean e;
    private long f;
    private float g;
    final /* synthetic */ a0 h;
    final /* synthetic */ boolean i;
    final /* synthetic */ int j;
    final /* synthetic */ int k;

    a0$b(a0 a02, boolean bl, int n8, int n9) {
        this.h = a02;
        this.i = bl;
        this.j = n8;
        this.k = n9;
    }

    public void a() {
        int n8;
        int n9;
        Object object = this.h.Z2();
        int n10 = 1;
        if (object != null && (n9 = ((View)object).getVisibility()) == (n8 = 8)) {
            object = this.h;
            n8 = 0;
            a0.B2((a0)object, false, n10, null);
        } else {
            object = this.h;
            ((a0)object).v1(n10 != 0);
        }
    }

    public void b(float f9, float f10) {
        long l8;
        Object object;
        boolean bl;
        Object object2;
        int n8 = this.c;
        long l9 = 0L;
        if (n8 == 0) {
            object2 = this.h.q2();
            long l10 = object2 != null ? ((SecondariesSeekBar)object2).getProgress() : l9;
            this.f = l10;
            object2 = this.h;
            bl = false;
            ((a0)object2).A2(false);
        }
        object2 = this.h;
        bl = true;
        a0.w0((a0)object2, bl);
        this.c = bl;
        object2 = a0.r0(this.h);
        Runnable runnable2 = a0.t0(this.h);
        ((Handler)object2).removeCallbacks(runnable2);
        n8 = this.i;
        f9 = n8 != 0 ? (f9 -= f10) : f10 - f9;
        long l11 = 10000L;
        double d9 = 4.9407E-320;
        f10 = l11;
        f9 *= f10;
        n8 = this.j * 4;
        float f11 = n8;
        f9 /= f11;
        f11 = (float)this.f + f9;
        long l12 = (long)f11;
        long l13 = l12 == l9 ? 0 : (l12 < l9 ? -1 : 1);
        if (l13 >= 0) {
            l13 = l12 == l11 ? 0 : (l12 < l11 ? -1 : 1);
            l9 = l13 > 0 ? l11 : l12;
        }
        if ((object = this.h.q2()) != null) {
            ((SecondariesSeekBar)object).setProgress(l9);
        }
        this.b = f9 = (float)l9 * 1.0f / f10;
        f9 = this.h.n1();
        f10 = this.b;
        this.a = l8 = (long)(f9 * f10);
        a0.v0(this.h, l8);
        object = this.h;
        long l14 = this.a;
        a0.x0((a0)object, bl, l14);
    }

    public void c(float f9, float f10) {
        boolean bl = this.e;
        n n8 = null;
        String string2 = "volumeControl";
        if (!bl) {
            float f11;
            n n9 = a0.u0(this.h);
            if (n9 == null) {
                Intrinsics.z(string2);
                bl = false;
                n9 = null;
                f11 = 0.0f;
            }
            n9.f(false);
            n9 = a0.u0(this.h);
            if (n9 == null) {
                Intrinsics.z(string2);
                bl = false;
                n9 = null;
                f11 = 0.0f;
            }
            this.g = f11 = n9.b();
            bl = true;
            f11 = Float.MIN_VALUE;
            this.e = bl;
        }
        f9 -= f10;
        f10 = 2;
        f9 *= f10;
        int n10 = this.k;
        f10 = n10;
        f9 /= f10;
        n n11 = a0.u0(this.h);
        if (n11 == null) {
            Intrinsics.z(string2);
        } else {
            n8 = n11;
        }
        f10 = this.g;
        n8.a(f10, f9);
    }

    public void d(float f9, float f10) {
        n n8;
        int n9 = this.d;
        n n10 = null;
        String string2 = "volumeControl";
        if (n9 == 0) {
            n8 = a0.u0(this.h);
            if (n8 == null) {
                Intrinsics.z(string2);
                n9 = 0;
                n8 = null;
            }
            n8.f(false);
            n9 = 1;
            this.d = n9;
        }
        if ((n8 = a0.u0(this.h)) == null) {
            Intrinsics.z(string2);
        } else {
            n10 = n8;
        }
        n9 = this.k;
        n10.d(f9, f10, n9);
    }

    public void e() {
        boolean bl = this.c;
        if (bl) {
            boolean bl2;
            long l8;
            Object object = a0.s0(this.h);
            if (object != null) {
                l8 = this.a;
                object.seekTo(l8);
            }
            if ((object = a0.s0(this.h)) != null && !(bl = object.isPlaying()) && (object = a0.s0(this.h)) != null) {
                object.play();
            }
            if (bl2 = (object = a0.q0(this.h)) instanceof LocalVideoDetailFragment) {
                object = (LocalVideoDetailFragment)object;
            } else {
                bl = false;
                object = null;
            }
            if (object != null) {
                l8 = this.a;
                float f9 = this.b;
                ((LocalVideoDetailFragment)object).z3(l8, f9);
            }
            object = this.h;
            l8 = 0L;
            a0.x0((a0)object, false, l8);
            object = this.h;
            ((a0)object).v1(false);
        }
        a0.w0(this.h, false);
        this.c = false;
        this.d = false;
        this.e = false;
        this.h.M0();
    }

    public void onDoubleTap(MotionEvent motionEvent) {
        boolean bl;
        Intrinsics.h(motionEvent, "e");
        View view = this.h.b1();
        boolean bl2 = true;
        if (view != null && (bl = view.isSelected()) == bl2) {
            return;
        }
        this.h.d2(motionEvent, bl2);
    }

    public void onLongPress(MotionEvent object) {
        boolean bl;
        boolean bl2;
        String string2 = "e";
        Intrinsics.h(object, string2);
        object = this.h.b1();
        if (object != null && (bl2 = ((View)object).isSelected()) == (bl = true)) {
            return;
        }
        this.h.L2();
    }
}

