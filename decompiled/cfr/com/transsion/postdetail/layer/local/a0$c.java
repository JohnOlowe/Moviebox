/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import android.os.Handler;
import android.view.View;
import com.tn.lib.view.SecondariesSeekBar;
import com.tn.lib.view.v;
import com.transsion.postdetail.layer.local.a0;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$LongRef;
import lg.a;
import lg.a$a;

public final class a0$c
implements v {
    final /* synthetic */ a0 a;
    final /* synthetic */ Ref$LongRef b;
    final /* synthetic */ Ref$FloatRef c;

    a0$c(a0 a02, Ref$LongRef ref$LongRef, Ref$FloatRef ref$FloatRef) {
        this.a = a02;
        this.b = ref$LongRef;
        this.c = ref$FloatRef;
    }

    public void a(SecondariesSeekBar secondariesSeekBar) {
        boolean bl;
        boolean bl2;
        long l8;
        Intrinsics.h(secondariesSeekBar, "seekBar");
        a$a a$a = lg.a.a;
        Object object = this.a.m1();
        Intrinsics.g(object, "<get-TAG>(...)");
        long l9 = this.b.element;
        Object object2 = new StringBuilder();
        String string2 = "onStopTrackingTouch targetProgress:";
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(l9);
        ((StringBuilder)object2).append(" ");
        String string3 = ((StringBuilder)object2).toString();
        int n8 = 4;
        float f9 = 0.0f;
        Ref$FloatRef ref$FloatRef = null;
        a$a.f(a$a, (String)object, string3, false, n8, null);
        object2 = this.a;
        a$a = null;
        a0.w0((a0)object2, false);
        object2 = a0.s0(this.a);
        if (object2 != null) {
            object = this.b;
            l8 = ((Ref$LongRef)object).element;
            object2.seekTo(l8);
        }
        if ((object2 = a0.s0(this.a)) != null && !(bl2 = object2.isPlaying()) && (object2 = a0.s0(this.a)) != null) {
            object2.play();
        }
        if (bl = (object2 = a0.q0(this.a)) instanceof LocalVideoDetailFragment) {
            object2 = (LocalVideoDetailFragment)object2;
        } else {
            bl2 = false;
            object2 = null;
        }
        if (object2 != null) {
            object = this.b;
            l8 = ((Ref$LongRef)object).element;
            ref$FloatRef = this.c;
            f9 = ref$FloatRef.element;
            ((LocalVideoDetailFragment)object2).z3(l8, f9);
        }
        object2 = this.a;
        l8 = secondariesSeekBar.getProgress();
        a0.v0((a0)object2, l8);
        a0.x0(this.a, false, 0L);
        this.a.v1(false);
    }

    public void b(SecondariesSeekBar object, long l8, boolean bl) {
        String string2 = "seekBar";
        Intrinsics.h(object, string2);
        if (bl) {
            boolean bl2;
            object = this.a.g1();
            boolean bl3 = true;
            if (object != null && (bl2 = jg.c.i((View)object)) == bl3 && (object = this.a.g1()) != null) {
                jg.c.g((View)object);
            }
            a0.w0(this.a, bl);
            object = a0.r0(this.a);
            Runnable runnable2 = a0.t0(this.a);
            ((Handler)object).removeCallbacks(runnable2);
            float f9 = l8;
            float f10 = 10000L;
            f9 /= f10;
            Object object2 = this.a;
            l8 = ((a0)object2).n1();
            long l9 = 0L;
            long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
            if (l10 > 0) {
                long l11;
                object2 = this.b;
                a0 a02 = this.a;
                float f11 = (float)a02.n1() * f9;
                ((Ref$LongRef)object2).element = l11 = (long)f11;
            } else {
                object2 = this.c;
                ((Ref$FloatRef)object2).element = f9;
            }
            object = this.a;
            l8 = this.b.element;
            a0.v0((a0)object, l8);
            object = this.a;
            object2 = this.b;
            l8 = ((Ref$LongRef)object2).element;
            a0.x0((a0)object, bl3, l8);
        }
    }

    public void c(SecondariesSeekBar secondariesSeekBar) {
        Intrinsics.h(secondariesSeekBar, "seekBar");
        a$a a$a = lg.a.a;
        String string2 = this.a.m1();
        Intrinsics.g(string2, "<get-TAG>(...)");
        a$a.f(a$a, string2, "onStartTrackingTouch ", false, 4, null);
    }
}

