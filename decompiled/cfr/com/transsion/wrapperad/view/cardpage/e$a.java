/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.cardpage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.wrapperad.R$id;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper;
import com.transsion.wrapperad.view.cardpage.f;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

public final class e$a
extends RecyclerView$b0 {
    private final CardView a;
    private final FrameLayout b;

    public e$a(View view) {
        Intrinsics.h(view, "itemView");
        super(view);
        int n8 = R$id.cardView;
        Object object = view.findViewById(n8);
        String string2 = "findViewById(...)";
        Intrinsics.g(object, string2);
        object = (CardView)object;
        this.a = object;
        n8 = R$id.ad_container;
        view = view.findViewById(n8);
        Intrinsics.g(view, string2);
        view = (FrameLayout)view;
        this.b = view;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object f(f object) {
        block8: {
            Throwable throwable2;
            Object object2;
            block7: {
                FrameLayout frameLayout;
                int n8;
                block6: {
                    object2 = "pageData";
                    Intrinsics.h(object, (String)object2);
                    try {
                        object2 = Result.Companion;
                        object2 = ((f)object).c();
                        if (object2 == null) break block6;
                        ((NativeCardPageAdHelper)object2).w((f)object);
                    }
                    catch (Throwable throwable2) {
                        break block7;
                    }
                }
                object2 = ((f)object).d();
                {
                    n8 = (object2 = ((View)object2).getParent()) instanceof ViewGroup;
                    if ((object2 = n8 != 0 ? (ViewGroup)object2 : null) != null) {
                        frameLayout = ((f)object).d();
                        ((ViewGroup)object2).removeView(frameLayout);
                    }
                    n8 = -1;
                }
                float f9 = 0.0f / 0.0f;
                {
                    object2 = new FrameLayout.LayoutParams(n8, n8);
                    frameLayout = ((f)object).d();
                    float f10 = 0.0f;
                    NativeWrapperAdView nativeWrapperAdView = null;
                    frameLayout.setAlpha(0.0f);
                    frameLayout = ((f)object).d();
                    f10 = 1.05f;
                    frameLayout.setScaleX(f10);
                    frameLayout = this.b;
                    nativeWrapperAdView = ((f)object).d();
                    frameLayout.addView((View)nativeWrapperAdView, (ViewGroup.LayoutParams)object2);
                    object2 = ((f)object).d();
                    object2 = ((View)object2).animate();
                    n8 = 1065353216;
                    f9 = 1.0f;
                    object2 = ((ViewPropertyAnimator)object2).alpha(f9);
                    object2 = ((ViewPropertyAnimator)object2).scaleX(f9);
                    long l8 = 600L;
                    object2 = ((ViewPropertyAnimator)object2).setDuration(l8);
                    object2 = ((ViewPropertyAnimator)object2).setListener(null);
                    ((ViewPropertyAnimator)object2).start();
                    object2 = ((f)object).c();
                    if (object2 != null) {
                        ((NativeCardPageAdHelper)object2).s((f)object);
                    }
                    object = Boolean.TRUE;
                    object = Result.constructor-impl(object);
                    break block8;
                }
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        Result.exceptionOrNull-impl(object);
        return object;
    }

    public final FrameLayout g() {
        return this.b;
    }

    public final CardView h() {
        return this.a;
    }
}

