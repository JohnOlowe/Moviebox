package com.transsion.baseui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001c8BX\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/transsion/baseui/widget/NestedHorizontalScrollableHost;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "delta", "", "a", "(F)Z", "Landroid/view/MotionEvent;", "e", "", "b", "(Landroid/view/MotionEvent;)V", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "", "I", "touchSlop", "F", "initialX", "c", "initialY", "Landroid/view/View;", "getChild", "()Landroid/view/View;", "child", "BaseUI_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class NestedHorizontalScrollableHost extends FrameLayout {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private int f52763a = ViewConfiguration.get(getContext()).getScaledTouchSlop();

    /* renamed from: b  reason: collision with root package name */
    private float f52764b;

    /* renamed from: c  reason: collision with root package name */
    private float f52765c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NestedHorizontalScrollableHost(Context context) {
        super(context);
        Intrinsics.h(context, "context");
    }

    private final boolean a(float f11) {
        int i11 = -((int) Math.signum(f11));
        View child = getChild();
        if (child != null) {
            return child.canScrollHorizontally(i11);
        }
        return false;
    }

    private final void b(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f52764b = motionEvent.getX();
            this.f52765c = motionEvent.getY();
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (motionEvent.getAction() == 2) {
            float x10 = motionEvent.getX() - this.f52764b;
            float y10 = motionEvent.getY() - this.f52765c;
            float abs = Math.abs(x10) * 0.5f;
            float abs2 = Math.abs(y10) * 1.0f;
            int i11 = this.f52763a;
            if (abs <= ((float) i11) && abs2 <= ((float) i11)) {
                return;
            }
            if (abs2 > abs) {
                getParent().requestDisallowInterceptTouchEvent(true);
            } else if (a(x10)) {
                getParent().requestDisallowInterceptTouchEvent(true);
            } else {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
    }

    private final View getChild() {
        if (getChildCount() > 0) {
            return getChildAt(0);
        }
        return null;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        b(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NestedHorizontalScrollableHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
    }
}
