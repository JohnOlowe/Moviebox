package com.transsion.postdetail.shorttv.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.to.aboomy.pager2banner.Banner;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001d¨\u0006 "}, d2 = {"Lcom/transsion/postdetail/shorttv/widget/ShortTVBannerView;", "Lcom/to/aboomy/pager2banner/Banner;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "orientation", "", "delta", "", "v", "(IF)Z", "Landroid/view/MotionEvent;", "e", "", "w", "(Landroid/view/MotionEvent;)V", "ev", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "u", "I", "touchSlop", "F", "initialX", "initialY", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTVBannerView extends Banner {

    /* renamed from: u  reason: collision with root package name */
    private int f58127u = ViewConfiguration.get(getContext()).getScaledTouchSlop();

    /* renamed from: v  reason: collision with root package name */
    private float f58128v;

    /* renamed from: w  reason: collision with root package name */
    private float f58129w;

    public ShortTVBannerView(Context context) {
        super(context);
    }

    private final boolean v(int i11, float f11) {
        int i12 = -((int) Math.signum(f11));
        if (i11 == 0) {
            return canScrollHorizontally(i12);
        }
        if (i11 == 1) {
            return canScrollVertically(i12);
        }
        throw new IllegalArgumentException();
    }

    private final void w(MotionEvent motionEvent) {
        boolean z10;
        float f11;
        boolean z11;
        int orientation = getViewPager2().getOrientation();
        if (motionEvent.getAction() == 0) {
            this.f58128v = motionEvent.getX();
            this.f58129w = motionEvent.getY();
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getAction() == 2) {
            float x10 = motionEvent.getX() - this.f58128v;
            float y10 = motionEvent.getY() - this.f58129w;
            if (orientation == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            float abs = Math.abs(x10);
            float f12 = 1.0f;
            if (z10) {
                f11 = 0.5f;
            } else {
                f11 = 1.0f;
            }
            float f13 = abs * f11;
            float abs2 = Math.abs(y10);
            if (!z10) {
                f12 = 0.5f;
            }
            float f14 = abs2 * f12;
            int i11 = this.f58127u;
            if (f13 > ((float) i11) || f14 > ((float) i11)) {
                if (f14 > f13) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z10 == z11) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    return;
                }
                if (!z10) {
                    x10 = y10;
                }
                if (v(orientation, x10)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getCurrentPager() == 0 && getChildCount() == 0) {
            return false;
        }
        if (motionEvent != null) {
            w(motionEvent);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public ShortTVBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ShortTVBannerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
