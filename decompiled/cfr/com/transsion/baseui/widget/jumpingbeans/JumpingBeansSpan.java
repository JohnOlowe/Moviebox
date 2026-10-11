/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget.jumpingbeans;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.TextPaint;
import android.text.style.SuperscriptSpan;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import com.transsion.baseui.widget.jumpingbeans.JumpingBeansSpan$a;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

final class JumpingBeansSpan
extends SuperscriptSpan
implements ValueAnimator.AnimatorUpdateListener {
    private final float animatedRange;
    private final int delay;
    private ValueAnimator jumpAnimator;
    private final int loopDuration;
    private int shift;
    private final WeakReference textView;

    public JumpingBeansSpan(TextView textView, int n8, int n9, int n10, float f9) {
        WeakReference<TextView> weakReference;
        this.textView = weakReference = new WeakReference<TextView>(textView);
        this.delay = n10 *= n9;
        this.loopDuration = n8;
        this.animatedRange = f9;
    }

    private void a() {
        this.d();
        Log.w("JumpingBeans", "!!! Remember to call JumpingBeans.stopJumping() when appropriate !!!");
    }

    private void b(float f9) {
        ValueAnimator valueAnimator;
        Object object = this.jumpAnimator;
        if (object != null) {
            return;
        }
        this.shift = 0;
        int n8 = (int)f9 / 2;
        this.jumpAnimator = valueAnimator = ValueAnimator.ofInt(0, n8);
        long l8 = this.loopDuration;
        valueAnimator = valueAnimator.setDuration(l8);
        l8 = this.delay;
        valueAnimator.setStartDelay(l8);
        valueAnimator = this.jumpAnimator;
        float f10 = this.animatedRange;
        object = new JumpingBeansSpan$a(f10);
        valueAnimator.setInterpolator((TimeInterpolator)object);
        this.jumpAnimator.setRepeatCount(-1);
        this.jumpAnimator.setRepeatMode(1);
        this.jumpAnimator.addUpdateListener(this);
        this.jumpAnimator.start();
    }

    private static boolean c(View view) {
        return view.isAttachedToWindow();
    }

    private void e(ValueAnimator object, TextView textView) {
        boolean bl = JumpingBeansSpan.c(textView);
        if (bl) {
            int n8;
            object = (Integer)((ValueAnimator)object).getAnimatedValue();
            this.shift = n8 = ((Integer)object).intValue();
            textView.invalidate();
        }
    }

    public void d() {
        Object object = this.jumpAnimator;
        if (object != null) {
            ((ValueAnimator)object).cancel();
            object = this.jumpAnimator;
            ((Animator)object).removeAllListeners();
        }
        if ((object = this.textView.get()) != null) {
            object = this.textView;
            ((Reference)object).clear();
        }
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        TextView textView = (TextView)this.textView.get();
        if (textView != null) {
            this.e(valueAnimator, textView);
        } else {
            this.a();
        }
    }

    public void updateDrawState(TextPaint textPaint) {
        int n8;
        float f9 = textPaint.ascent();
        this.b(f9);
        textPaint.baselineShift = n8 = this.shift;
    }

    public void updateMeasureState(TextPaint textPaint) {
        int n8;
        float f9 = textPaint.ascent();
        this.b(f9);
        textPaint.baselineShift = n8 = this.shift;
    }
}

