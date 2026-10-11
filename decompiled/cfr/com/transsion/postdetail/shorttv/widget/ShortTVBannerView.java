/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.viewpager2.widget.ViewPager2;
import com.to.aboomy.pager2banner.Banner;

public final class ShortTVBannerView
extends Banner {
    private int u;
    private float v;
    private float w;

    public ShortTVBannerView(Context context) {
        super(context);
        int n8;
        this.u = n8 = ViewConfiguration.get(this.getContext()).getScaledTouchSlop();
    }

    public ShortTVBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int n8;
        this.u = n8 = ViewConfiguration.get(this.getContext()).getScaledTouchSlop();
    }

    public ShortTVBannerView(Context context, AttributeSet attributeSet, int n8) {
        super(context, attributeSet, n8);
        int n9;
        this.u = n9 = ViewConfiguration.get(this.getContext()).getScaledTouchSlop();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean v(int n8, float f9) {
        f9 = Math.signum(f9);
        int n9 = -((int)f9);
        if (n8 == 0) return (int)(this.canScrollHorizontally(n9) ? 1 : 0) != 0;
        int n10 = 1;
        if (n8 == n10) {
            return (int)(this.canScrollVertically(n9) ? 1 : 0) != 0;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
        throw illegalArgumentException;
    }

    private final void w(MotionEvent object) {
        ViewPager2 viewPager2 = this.getViewPager2();
        int n8 = viewPager2.getOrientation();
        int n9 = ((MotionEvent)object).getAction();
        boolean bl = true;
        float f9 = Float.MIN_VALUE;
        if (n9 == 0) {
            float f10;
            float f11;
            this.v = f11 = ((MotionEvent)object).getX();
            this.w = f10 = ((MotionEvent)object).getY();
            object = this.getParent();
            object.requestDisallowInterceptTouchEvent(bl);
        } else {
            n9 = ((MotionEvent)object).getAction();
            int n10 = 2;
            float f12 = 2.8E-45f;
            if (n9 == n10) {
                float f13;
                float f14 = ((MotionEvent)object).getX();
                f12 = this.v;
                f14 -= f12;
                float f15 = ((MotionEvent)object).getY();
                f12 = this.w;
                f15 -= f12;
                n10 = 0;
                f12 = 0.0f;
                boolean bl2 = n8 == 0 ? bl : false;
                float f16 = Math.abs(f14);
                int n11 = 1065353216;
                float f17 = 1.0f;
                int n12 = 0x3F000000;
                float f18 = 0.5f;
                float f19 = bl2 ? f18 : f17;
                f16 *= f19;
                f19 = Math.abs(f15);
                if (!bl2) {
                    n11 = n12;
                    f17 = f18;
                }
                f19 *= f17;
                n11 = this.u;
                f18 = n11;
                n12 = f16 == f18 ? 0 : (f16 > f18 ? 1 : -1);
                if (n12 > 0 || (n11 = (int)((f13 = f19 - (f17 = (float)n11)) == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1))) > 0) {
                    float f20 = f19 == f16 ? 0 : (f19 > f16 ? 1 : -1);
                    if (f20 > 0) {
                        f20 = (float)bl;
                        f16 = f9;
                    } else {
                        f20 = 0.0f;
                        f16 = 0.0f;
                    }
                    if (bl2 == f20) {
                        object = this.getParent();
                        object.requestDisallowInterceptTouchEvent(false);
                    } else {
                        if (!bl2) {
                            f14 = f15;
                        }
                        boolean bl3 = this.v(n8, f14);
                        if (bl3) {
                            object = this.getParent();
                            object.requestDisallowInterceptTouchEvent(bl);
                        } else {
                            object = this.getParent();
                            object.requestDisallowInterceptTouchEvent(false);
                        }
                    }
                }
            }
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean bl;
        int n8 = this.getCurrentPager();
        if (n8 == 0 && (n8 = this.getChildCount()) == 0) {
            bl = false;
            motionEvent = null;
        } else {
            if (motionEvent != null) {
                this.w(motionEvent);
            }
            bl = super.onInterceptTouchEvent(motionEvent);
        }
        return bl;
    }
}

