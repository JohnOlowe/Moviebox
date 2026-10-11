package com.transsion.baseui.widget.jumpingbeans;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.TextPaint;
import android.text.style.SuperscriptSpan;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* compiled from: source */
final class JumpingBeansSpan extends SuperscriptSpan implements ValueAnimator.AnimatorUpdateListener {
    private final float animatedRange;
    private final int delay;
    private ValueAnimator jumpAnimator;
    private final int loopDuration;
    private int shift;
    private final WeakReference<TextView> textView;

    /* compiled from: source */
    private static class a implements TimeInterpolator {

        /* renamed from: a  reason: collision with root package name */
        private final float f52844a;

        public a(float f11) {
            this.f52844a = Math.abs(f11);
        }

        public float getInterpolation(float f11) {
            float f12 = this.f52844a;
            if (f11 > f12) {
                return 0.0f;
            }
            return (float) Math.sin(((double) (f11 / f12)) * 3.141592653589793d);
        }
    }

    public JumpingBeansSpan(TextView textView2, int i11, int i12, int i13, float f11) {
        this.textView = new WeakReference<>(textView2);
        this.delay = i13 * i12;
        this.loopDuration = i11;
        this.animatedRange = f11;
    }

    private void a() {
        d();
        Log.w("JumpingBeans", "!!! Remember to call JumpingBeans.stopJumping() when appropriate !!!");
    }

    private void b(float f11) {
        if (this.jumpAnimator == null) {
            this.shift = 0;
            ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{0, ((int) f11) / 2});
            this.jumpAnimator = ofInt;
            ofInt.setDuration((long) this.loopDuration).setStartDelay((long) this.delay);
            this.jumpAnimator.setInterpolator(new a(this.animatedRange));
            this.jumpAnimator.setRepeatCount(-1);
            this.jumpAnimator.setRepeatMode(1);
            this.jumpAnimator.addUpdateListener(this);
            this.jumpAnimator.start();
        }
    }

    private static boolean c(View view) {
        return view.isAttachedToWindow();
    }

    private void e(ValueAnimator valueAnimator, TextView textView2) {
        if (c(textView2)) {
            this.shift = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            textView2.invalidate();
        }
    }

    public void d() {
        ValueAnimator valueAnimator = this.jumpAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.jumpAnimator.removeAllListeners();
        }
        if (this.textView.get() != null) {
            this.textView.clear();
        }
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        TextView textView2 = this.textView.get();
        if (textView2 != null) {
            e(valueAnimator, textView2);
        } else {
            a();
        }
    }

    public void updateDrawState(TextPaint textPaint) {
        b(textPaint.ascent());
        textPaint.baselineShift = this.shift;
    }

    public void updateMeasureState(TextPaint textPaint) {
        b(textPaint.ascent());
        textPaint.baselineShift = this.shift;
    }
}
