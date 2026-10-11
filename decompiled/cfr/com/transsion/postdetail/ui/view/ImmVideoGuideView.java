/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.b;
import com.airbnb.lottie.LottieAnimationView;
import com.tn.lib.view.CustomLottieAnimationView;
import com.transsion.baseui.R$color;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.ui.view.ImmVideoGuideView$a;
import kotlin.jvm.internal.Intrinsics;

public final class ImmVideoGuideView
extends LinearLayout {
    public static final ImmVideoGuideView$a Companion;
    private LottieAnimationView a;

    static {
        ImmVideoGuideView$a immVideoGuideView$a;
        Companion = immVideoGuideView$a = new ImmVideoGuideView$a(null);
    }

    public ImmVideoGuideView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public ImmVideoGuideView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public ImmVideoGuideView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        this.a();
    }

    private final void a() {
        Object object = this.getContext();
        int n8 = R$color.base_black_30_p;
        int n9 = b.getColor((Context)object, n8);
        this.setBackgroundColor(n9);
        this.setGravity(17);
        this.setOrientation(1);
        object = this.getContext();
        n8 = R$layout.layout_post_imm_video_guide;
        View.inflate((Context)object, n8, this);
        n9 = R$id.lav_guide;
        Object object2 = object = this.findViewById(n9);
        object2 = (CustomLottieAnimationView)object;
        ((LottieAnimationView)object2).setRepeatCount(-1);
        ((LottieAnimationView)object2).playAnimation();
        this.a = object = (LottieAnimationView)object;
    }

    protected void onAttachedToWindow() {
        boolean bl;
        super.onAttachedToWindow();
        Object object = this.a;
        if (object != null) {
            bl = ((LottieAnimationView)object).isAnimating();
            object = bl;
        } else {
            bl = false;
            object = null;
        }
        Intrinsics.e(object);
        bl = (Boolean)object;
        if (!bl && (object = this.a) != null) {
            ((LottieAnimationView)object).playAnimation();
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LottieAnimationView lottieAnimationView = this.a;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        String string2 = "event";
        Intrinsics.h(motionEvent, string2);
        int n8 = motionEvent.getAction();
        if (n8 == 0) {
            this.removeGuide();
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void removeGuide() {
        Object object = this.getParent();
        if (object != null) {
            object = this.getParent();
            String string2 = "null cannot be cast to non-null type android.view.ViewGroup";
            Intrinsics.f(object, string2);
            object = (ViewGroup)object;
            ((ViewGroup)object).removeView(this);
        }
        if ((object = this.a) != null) {
            ((LottieAnimationView)object).cancelAnimation();
        }
    }
}

