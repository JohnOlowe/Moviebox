/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.shimmer;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsion.shorttv.R$styleable;
import com.transsion.shorttv_pugc.base.widget.shimmer.a;
import com.transsion.shorttv_pugc.base.widget.shimmer.a$a;
import com.transsion.shorttv_pugc.base.widget.shimmer.a$b;
import com.transsion.shorttv_pugc.base.widget.shimmer.a$c;
import com.transsion.shorttv_pugc.base.widget.shimmer.b;

public class ShimmerConstraintLayout
extends ConstraintLayout {
    private final Paint a;
    private final b b;
    private boolean c;

    public ShimmerConstraintLayout(Context context) {
        super(context);
        Object object = new Paint();
        this.a = object;
        this.b = object = new b();
        this.c = true;
        this.init(context, null);
    }

    public ShimmerConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Object object = new Paint();
        this.a = object;
        this.b = object = new b();
        this.c = true;
        this.init(context, attributeSet);
    }

    public ShimmerConstraintLayout(Context context, AttributeSet attributeSet, int n8) {
        super(context, attributeSet, n8);
        Object object = new Paint();
        this.a = object;
        this.b = object = new b();
        this.c = true;
        this.init(context, attributeSet);
    }

    public ShimmerConstraintLayout(Context context, AttributeSet attributeSet, int n8, int n9) {
        super(context, attributeSet, n8, n9);
        Object object = new Paint();
        this.a = object;
        this.b = object = new b();
        this.c = true;
        this.init(context, attributeSet);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void init(Context object, AttributeSet object2) {
        Throwable throwable2;
        block5: {
            block4: {
                block3: {
                    this.setLayerType(1, null);
                    this.setWillNotDraw(false);
                    Object object3 = this.b;
                    ((Drawable)object3).setCallback(this);
                    if (object2 == null) {
                        object = new a$a();
                        object = ((a$b)object).a();
                        this.setShimmer((a)object);
                        return;
                    }
                    object3 = R$styleable.ShortTvShimmerConstraintLayout;
                    object = ((Context)object).obtainStyledAttributes((AttributeSet)object2, (int[])object3, 0, 0);
                    try {
                        int n8 = R$styleable.ShortTvShimmerConstraintLayout_short_tv_shimmer_colored;
                        n8 = ((TypedArray)object).hasValue(n8) ? 1 : 0;
                        if (n8 == 0) break block3;
                        n8 = R$styleable.ShortTvShimmerConstraintLayout_short_tv_shimmer_colored;
                        if ((n8 = (int)(((TypedArray)object).getBoolean(n8, false) ? 1 : 0)) == 0) break block3;
                        object2 = new a$c();
                        break block4;
                    }
                    catch (Throwable throwable2) {
                        break block5;
                    }
                }
                object2 = new a$a();
            }
            object2 = ((a$b)object2).c((TypedArray)object);
            object2 = ((a$b)object2).a();
            this.setShimmer((a)object2);
            ((TypedArray)object).recycle();
            return;
        }
        ((TypedArray)object).recycle();
        throw throwable2;
    }

    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        boolean bl = this.c;
        if (bl) {
            b b9 = this.b;
            b9.draw(canvas);
        }
    }

    public void hideShimmer() {
        this.stopShimmer();
        this.c = false;
        this.invalidate();
    }

    public boolean isShimmerStarted() {
        return this.b.a();
    }

    public boolean isShimmerVisible() {
        return this.c;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int n8 = this.c;
        if (n8 != 0 && (n8 = this.getVisibility()) == 0) {
            b b9 = this.b;
            b9.b();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.stopShimmer();
    }

    /*
     * WARNING - void declaration
     */
    public void onLayout(boolean bl, int n8, int n9, int n10, int n11) {
        void var5_6;
        void var4_5;
        void var3_4;
        int n12;
        super.onLayout(bl, n12, (int)var3_4, (int)var4_5, (int)var5_6);
        int n13 = this.getWidth();
        n12 = this.getHeight();
        this.b.setBounds(0, 0, n13, n12);
    }

    protected void onVisibilityChanged(View object, int n8) {
        super.onVisibilityChanged((View)object, n8);
        if (n8 == 0) {
            boolean bl = this.c;
            if (bl && (bl = this.isAttachedToWindow())) {
                object = this.b;
                ((b)object).b();
            }
        } else {
            this.stopShimmer();
        }
    }

    public ShimmerConstraintLayout setShimmer(a a9) {
        int n8;
        Object object = this.b;
        ((b)object).d(a9);
        if (a9 != null && (n8 = a9.o) != 0) {
            n8 = 2;
            object = this.a;
            this.setLayerType(n8, (Paint)object);
        } else {
            n8 = 0;
            a9 = null;
            object = null;
            this.setLayerType(0, null);
        }
        return this;
    }

    public void setShimmerListener(Animator.AnimatorListener animatorListener) {
        this.b.e(animatorListener);
    }

    public void showShimmer(boolean bl) {
        boolean bl2;
        this.c = bl2 = true;
        if (bl) {
            this.startShimmer();
        }
        this.invalidate();
    }

    public void startShimmer() {
        this.b.f();
    }

    public void startShimmer(int n8, AnimatorListenerAdapter animatorListenerAdapter) {
        this.b.g(n8, animatorListenerAdapter);
    }

    public void stopShimmer() {
        this.b.h();
    }

    protected boolean verifyDrawable(Drawable drawable2) {
        boolean bl;
        b b9;
        boolean bl2 = super.verifyDrawable(drawable2);
        if (!bl2 && drawable2 != (b9 = this.b)) {
            bl = false;
            drawable2 = null;
        } else {
            bl = true;
        }
        return bl;
    }
}

