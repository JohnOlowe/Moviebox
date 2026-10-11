/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.cardpage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.a0;
import com.transsion.ad.R$color;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.u;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.wrapperad.R$drawable;
import com.transsion.wrapperad.R$id;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper$a;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper$b;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper$c;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper$d;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper$e;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper$loadBiddingAd$1$1;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper$prepareSwipeGuide$1;
import com.transsion.wrapperad.view.cardpage.NativeCardPageView;
import com.transsion.wrapperad.view.cardpage.a;
import com.transsion.wrapperad.view.cardpage.b;
import com.transsion.wrapperad.view.cardpage.c;
import com.transsion.wrapperad.view.cardpage.d;
import com.transsion.wrapperad.view.cardpage.e$a;
import com.transsion.wrapperad.view.cardpage.f;
import cy.o;
import cy.p;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.y0;
import y0.h;

public final class NativeCardPageAdHelper {
    public static final NativeCardPageAdHelper$a o;
    private final LifecycleCoroutineScope a;
    private Runnable b;
    private ObjectAnimator c;
    private ValueAnimator d;
    private ValueAnimator e;
    private ValueAnimator f;
    private AnimatorSet g;
    private Runnable h;
    private boolean i;
    private NativeCardPageView j;
    private BiddingSspNativeManager k;
    private String l;
    private Map m;
    private final NativeCardPageAdHelper$c n;

    static {
        NativeCardPageAdHelper$a nativeCardPageAdHelper$a;
        o = nativeCardPageAdHelper$a = new NativeCardPageAdHelper$a(null);
    }

    public NativeCardPageAdHelper(LifecycleCoroutineScope object) {
        Intrinsics.h(object, "lifecycleScope");
        this.a = object;
        this.i = true;
        this.l = "";
        object = new LinkedHashMap();
        this.m = object;
        this.n = object = new NativeCardPageAdHelper$c(this);
    }

    private final void A() {
        Animator animator2 = this.d;
        if (animator2 != null) {
            animator2.removeAllListeners();
        }
        if ((animator2 = this.e) != null) {
            animator2.removeAllListeners();
        }
        if ((animator2 = this.f) != null) {
            animator2.removeAllListeners();
        }
        if ((animator2 = this.g) != null) {
            animator2.removeAllListeners();
        }
        if ((animator2 = this.d) != null) {
            ((ValueAnimator)animator2).cancel();
        }
        animator2 = null;
        this.d = null;
        Animator animator3 = this.e;
        if (animator3 != null) {
            ((ValueAnimator)animator3).cancel();
        }
        this.e = null;
        animator3 = this.f;
        if (animator3 != null) {
            ((ValueAnimator)animator3).cancel();
        }
        this.f = null;
        animator3 = this.g;
        if (animator3 != null) {
            ((AnimatorSet)animator3).cancel();
        }
        this.g = null;
    }

    private final void B() {
        NativeCardPageView nativeCardPageView = this.j;
        if (nativeCardPageView != null) {
            this.z();
            LifecycleCoroutineScope lifecycleCoroutineScope = this.a;
            i0 i02 = y0.b();
            NativeCardPageAdHelper$loadBiddingAd$1$1 nativeCardPageAdHelper$loadBiddingAd$1$1 = new NativeCardPageAdHelper$loadBiddingAd$1$1(this, nativeCardPageView, null);
            int n8 = 2;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, i02, null, nativeCardPageAdHelper$loadBiddingAd$1$1, n8, null);
        }
    }

    private final void D(f f9) {
        boolean bl;
        Object object = this.j;
        if (object != null && (object = ((NativeCardPageView)object).getViewPager()) != null && !(bl = ((ViewPager2)object).isUserInputEnabled()) || !(bl = f9.e())) {
            return;
        }
        bl = this.i;
        if (bl) {
            bl = false;
            this.i = false;
            this.h = object = new NativeCardPageAdHelper$prepareSwipeGuide$1(this, f9);
            object.run();
        } else {
            object = this.j;
            if (object != null) {
                Runnable runnable2 = this.h;
                ((View)object).removeCallbacks(runnable2);
            }
            this.I(f9);
        }
    }

    private final void E(f object) {
        object = ((f)object).d();
        int n8 = R$id.native_ad_action;
        if ((object = (AppCompatTextView)((View)object).findViewById(n8)) != null) {
            Context context = ((View)object).getContext();
            int n9 = R$color.ad_white_80;
            n8 = androidx.core.content.b.getColor(context, n9);
            Object object2 = ((View)object).getContext().getResources();
            int n10 = R$drawable.ad_shape_tag;
            Resources.Theme theme = ((View)object).getContext().getTheme();
            object2 = y0.h.e((Resources)object2, n10, theme);
            ((TextView)object).setTextColor(n8);
            ((View)object).setBackground((Drawable)object2);
        }
    }

    private final void H(f object) {
        object = ((f)object).d();
        String string2 = "adVolumeImage";
        if ((object = (ImageView)((View)object).findViewWithTag(string2)) != null) {
            object = ((View)object).getLayoutParams();
            string2 = "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams";
            Intrinsics.f(object, string2);
            object = (FrameLayout.LayoutParams)object;
            ((FrameLayout.LayoutParams)object).gravity = 8388691;
            int n8 = a0.a(8.0f);
            ((ViewGroup.MarginLayoutParams)object).setMarginStart(n8);
            ((FrameLayout.LayoutParams)object).bottomMargin = n8;
            float f9 = 26.0f;
            ((FrameLayout.LayoutParams)object).width = n8 = a0.a(f9);
            ((FrameLayout.LayoutParams)object).height = n8;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void I(f var1_1) {
        block11: {
            block10: {
                block9: {
                    block8: {
                        this.A();
                        var2_3 = this.j;
                        var3_4 = null;
                        var4_5 = null;
                        var2_3 = var2_3 != null && (var2_3 = var2_3.getViewPager()) != null ? var2_3.getChildAt(0) : null;
                        var5_6 = var2_3 instanceof RecyclerView;
                        if (var5_6 == 0) return;
                        var2_3 = (RecyclerView)var2_3;
                        if (var2_3 == null) return;
                        try {
                            var6_7 = Result.Companion;
                            var6_7 = this.j;
                            if (var6_7 == null || (var6_7 = var6_7.getViewPager()) == null) break block8;
                            var5_6 = var6_7.getCurrentItem();
                            break block9;
                        }
                        catch (Throwable var1_2) {
                            break block10;
                        }
                    }
                    var5_6 = 0;
                    var6_7 = null;
                }
                var2_3 = var2_3.findViewHolderForAdapterPosition(var5_6);
                var5_6 = var2_3 instanceof e$a;
                var2_3 = var5_6 != 0 ? (e$a)var2_3 : null;
                {
                    if (var2_3 == null) ** GOTO lbl65
                    var3_4 = ((RecyclerView$b0)var2_3).itemView;
                    var5_6 = R$id.ad_cover;
                    var3_4 = var3_4.findViewById(var5_6);
                    var3_4 = (FrameLayout)var3_4;
                    var2_3 = ((RecyclerView$b0)var2_3).itemView;
                    var5_6 = R$id.swipe_guide;
                    var2_3 = var2_3.findViewById(var5_6);
                    var2_3 = (AppCompatImageView)var2_3;
                    if (var3_4 == null || var2_3 == null) ** GOTO lbl64
                    var1_1.h(false);
                    var3_4.setVisibility(0);
                    var7_8 = 0;
                    var8_9 = 0.0f;
                    var1_1 = null;
                    var3_4.setAlpha(0.0f);
                    var7_8 = 2;
                    var8_9 = 2.8E-45f;
                    v0 = var1_1 = (Object)new float[var7_8];
                    v0[0] = 0.0f;
                    v0[1] = 1.0f;
                    this.d = var1_1 = ValueAnimator.ofFloat((float[])var1_1);
                    if (var1_1 != null) {
                        var9_10 = 500L;
                        var1_1.setDuration(var9_10);
                    }
                    if ((var1_1 = this.d) != null) {
                        var4_5 = new a((FrameLayout)var3_4);
                        var1_1.addUpdateListener((ValueAnimator.AnimatorUpdateListener)var4_5);
                    }
                    var7_8 = 1120403456;
                    var8_9 = 100.0f;
                    var7_8 = a0.a(var8_9);
                }
                var8_9 = var7_8;
                {
                    var4_5 = this.d;
                    if (var4_5 != null) {
                        var6_7 = new NativeCardPageAdHelper$d((AppCompatImageView)var2_3, var8_9, this, (FrameLayout)var3_4);
                        var4_5.addListener((Animator.AnimatorListener)var6_7);
                    }
                    if ((var1_1 = this.d) != null) {
                        var1_1.start();
                    }
lbl64:
                    // 4 sources

                    var3_4 = Unit.a;
lbl65:
                    // 2 sources

                    var1_1 = Result.constructor-impl(var3_4);
                    break block11;
                }
            }
            var2_3 = Result.Companion;
            var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        }
        Result.box-impl(var1_1);
    }

    private static final void J(FrameLayout frameLayout, ValueAnimator object) {
        Intrinsics.h(object, "valueAnimator");
        object = ((ValueAnimator)object).getAnimatedValue();
        Intrinsics.f(object, "null cannot be cast to non-null type kotlin.Float");
        float f9 = ((Float)object).floatValue();
        frameLayout.setAlpha(f9);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void K(AppCompatImageView object, FrameLayout object2, float f9) {
        Throwable throwable2;
        block12: {
            long l8;
            Object object3;
            Object object4;
            int n8;
            int n9;
            int n10;
            block11: {
                n10 = 3;
                n9 = 2;
                n8 = 1;
                try {
                    object4 = Result.Companion;
                    this.A();
                    object4 = null;
                    PropertyValuesHolder[] propertyValuesHolderArray = Keyframe.ofFloat(0.0f, f9);
                    float f10 = 0.4f;
                    Keyframe keyframe = Keyframe.ofFloat(f10, 0.0f);
                    float f11 = 0.6f;
                    object4 = Keyframe.ofFloat(f11, 0.0f);
                    f11 = 1.0f;
                    object3 = Keyframe.ofFloat(f11, f9);
                    String string2 = "translationX";
                    int n11 = 4;
                    Keyframe[] keyframeArray = new Keyframe[n11];
                    keyframeArray[0] = propertyValuesHolderArray;
                    keyframeArray[n8] = keyframe;
                    keyframeArray[n9] = object4;
                    keyframeArray[n10] = object3;
                    object4 = PropertyValuesHolder.ofKeyframe(string2, keyframeArray);
                    propertyValuesHolderArray = new PropertyValuesHolder[n8];
                    propertyValuesHolderArray[0] = object4;
                    this.e = object4 = ValueAnimator.ofPropertyValuesHolder(propertyValuesHolderArray);
                    l8 = 1500L;
                    if (object4 == null) break block11;
                    ((ValueAnimator)object4).setDuration(l8);
                }
                catch (Throwable throwable2) {
                    break block12;
                }
            }
            if ((object4 = this.e) != null) {
                ((ValueAnimator)object4).setRepeatCount(n8);
            }
            if ((object4 = this.e) != null) {
                object3 = new c((AppCompatImageView)object);
                ((ValueAnimator)object4).addUpdateListener((ValueAnimator.AnimatorUpdateListener)object3);
            }
            Object object5 = new float[n10];
            float[] fArray = object5;
            object5[0] = 0.1f;
            fArray[1] = 1.0f;
            fArray[2] = 0.1f;
            object5 = ValueAnimator.ofFloat((float[])object5);
            this.f = object5;
            if (object5 != null) {
                ((ValueAnimator)object5).setDuration(l8);
            }
            if ((object5 = this.f) != null) {
                ((ValueAnimator)object5).setRepeatCount(n8);
            }
            if ((object5 = this.f) != null) {
                object4 = new d((AppCompatImageView)object);
                ((ValueAnimator)object5).addUpdateListener((ValueAnimator.AnimatorUpdateListener)object4);
            }
            this.g = object5 = new AnimatorSet();
            object4 = this.e;
            object3 = this.f;
            Object object6 = new Animator[n9];
            object6[0] = object4;
            object6[n8] = object3;
            ((AnimatorSet)object5).playTogether((Animator)object6);
            object5 = this.g;
            if (object5 != null) {
                ((AnimatorSet)object5).setDuration(l8);
            }
            if ((object5 = this.g) != null) {
                object6 = new NativeCardPageAdHelper$e((AppCompatImageView)object, f9, (FrameLayout)object2, this);
                ((Animator)object5).addListener((Animator.AnimatorListener)object6);
            }
            if ((object = this.g) != null) {
                ((AnimatorSet)object).start();
                object = Unit.a;
            } else {
                object = null;
            }
            Result.constructor-impl(object);
            return;
        }
        object2 = Result.Companion;
        Object object7 = ResultKt.a(throwable2);
        Result.constructor-impl(object7);
    }

    private static final void L(AppCompatImageView appCompatImageView, ValueAnimator object) {
        Intrinsics.h(object, "value");
        object = ((ValueAnimator)object).getAnimatedValue();
        Intrinsics.f(object, "null cannot be cast to non-null type kotlin.Float");
        float f9 = ((Float)object).floatValue();
        appCompatImageView.setTranslationX(f9);
    }

    private static final void M(AppCompatImageView appCompatImageView, ValueAnimator object) {
        Intrinsics.h(object, "it");
        object = ((ValueAnimator)object).getAnimatedValue();
        Intrinsics.f(object, "null cannot be cast to non-null type kotlin.Float");
        float f9 = ((Float)object).floatValue();
        appCompatImageView.setAlpha(f9);
    }

    public static /* synthetic */ void a(AppCompatImageView appCompatImageView, ValueAnimator valueAnimator) {
        NativeCardPageAdHelper.L(appCompatImageView, valueAnimator);
    }

    public static /* synthetic */ void b(AppCompatImageView appCompatImageView, ValueAnimator valueAnimator) {
        NativeCardPageAdHelper.M(appCompatImageView, valueAnimator);
    }

    public static /* synthetic */ void c(AppCompatTextView appCompatTextView, NativeCardPageAdHelper nativeCardPageAdHelper, f f9) {
        NativeCardPageAdHelper.t(appCompatTextView, nativeCardPageAdHelper, f9);
    }

    public static /* synthetic */ void d(FrameLayout frameLayout, ValueAnimator valueAnimator) {
        NativeCardPageAdHelper.J(frameLayout, valueAnimator);
    }

    public static final /* synthetic */ void e(NativeCardPageAdHelper nativeCardPageAdHelper) {
        nativeCardPageAdHelper.A();
    }

    public static final /* synthetic */ ValueAnimator f(NativeCardPageAdHelper nativeCardPageAdHelper) {
        return nativeCardPageAdHelper.d;
    }

    public static final /* synthetic */ ValueAnimator g(NativeCardPageAdHelper nativeCardPageAdHelper) {
        return nativeCardPageAdHelper.f;
    }

    public static final /* synthetic */ AnimatorSet h(NativeCardPageAdHelper nativeCardPageAdHelper) {
        return nativeCardPageAdHelper.g;
    }

    public static final /* synthetic */ NativeCardPageView i(NativeCardPageAdHelper nativeCardPageAdHelper) {
        return nativeCardPageAdHelper.j;
    }

    public static final /* synthetic */ Map j(NativeCardPageAdHelper nativeCardPageAdHelper) {
        return nativeCardPageAdHelper.m;
    }

    public static final /* synthetic */ NativeCardPageAdHelper$c k(NativeCardPageAdHelper nativeCardPageAdHelper) {
        return nativeCardPageAdHelper.n;
    }

    public static final /* synthetic */ BiddingSspNativeManager l(NativeCardPageAdHelper nativeCardPageAdHelper) {
        return nativeCardPageAdHelper.k;
    }

    public static final /* synthetic */ String m(NativeCardPageAdHelper nativeCardPageAdHelper) {
        return nativeCardPageAdHelper.l;
    }

    public static final /* synthetic */ ValueAnimator n(NativeCardPageAdHelper nativeCardPageAdHelper) {
        return nativeCardPageAdHelper.e;
    }

    public static final /* synthetic */ void o(NativeCardPageAdHelper nativeCardPageAdHelper, f f9) {
        nativeCardPageAdHelper.D(f9);
    }

    public static final /* synthetic */ void p(NativeCardPageAdHelper nativeCardPageAdHelper, BiddingSspNativeManager biddingSspNativeManager) {
        nativeCardPageAdHelper.k = biddingSspNativeManager;
    }

    public static final /* synthetic */ void q(NativeCardPageAdHelper nativeCardPageAdHelper, f f9) {
        nativeCardPageAdHelper.I(f9);
    }

    public static final /* synthetic */ void r(NativeCardPageAdHelper nativeCardPageAdHelper, AppCompatImageView appCompatImageView, FrameLayout frameLayout, float f9) {
        nativeCardPageAdHelper.K(appCompatImageView, frameLayout, f9);
    }

    private static final void t(AppCompatTextView object, NativeCardPageAdHelper nativeCardPageAdHelper, f f9) {
        Object object2 = ((View)object).getContext();
        int n8 = R$color.ad_white_80;
        int n9 = androidx.core.content.b.getColor((Context)object2, n8);
        Object object3 = ((View)object).getContext();
        int n10 = R$color.gray_dark_00;
        n8 = androidx.core.content.b.getColor((Context)object3, n10);
        object2 = new int[]{n9, n8};
        object2 = ObjectAnimator.ofArgb(object, "textColor", (int[])object2).setDuration(300L);
        Intrinsics.g(object2, "setDuration(...)");
        object3 = ((View)object).getContext().getResources();
        n10 = R$drawable.ad_shape_tag;
        Object object4 = ((View)object).getContext().getTheme();
        object3 = y0.h.e((Resources)object3, n10, (Resources.Theme)object4);
        Object object5 = ((View)object).getContext().getResources();
        int n11 = R$drawable.bg_gradient_brand_4;
        Drawable[] drawableArray = ((View)object).getContext().getTheme();
        object5 = y0.h.e((Resources)object5, n11, (Resources.Theme)drawableArray);
        drawableArray = new Drawable[]{object3, object5};
        object4 = new TransitionDrawable(drawableArray);
        ((View)object).setBackground((Drawable)object4);
        ((TransitionDrawable)object4).startTransition(300);
        object = new NativeCardPageAdHelper$b((ObjectAnimator)object2, nativeCardPageAdHelper, f9);
        ((Animator)object2).addListener((Animator.AnimatorListener)object);
        ((ObjectAnimator)object2).start();
    }

    private final void y() {
        NativeCardPageView nativeCardPageView;
        ObjectAnimator objectAnimator = this.c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        if ((objectAnimator = this.c) != null) {
            ((Animator)objectAnimator).cancel();
        }
        objectAnimator = null;
        this.c = null;
        Runnable runnable2 = this.b;
        if (runnable2 != null && (nativeCardPageView = this.j) != null) {
            nativeCardPageView.removeCallbacks(runnable2);
        }
        this.b = null;
        runnable2 = this.h;
        if (runnable2 != null && (nativeCardPageView = this.j) != null) {
            nativeCardPageView.removeCallbacks(runnable2);
        }
        this.h = null;
    }

    private final void z() {
        BiddingSspNativeManager biddingSspNativeManager = this.k;
        if (biddingSspNativeManager != null) {
            biddingSspNativeManager.V();
        }
        this.k = null;
    }

    public final void C() {
        NativeCardPageView nativeCardPageView = this.j;
        if (nativeCardPageView != null) {
            nativeCardPageView.pauseAutoScroll();
        }
    }

    public final NativeCardPageAdHelper F(Map map2) {
        Intrinsics.h(map2, "ctxMap");
        this.m = map2;
        return this;
    }

    public final NativeCardPageAdHelper G(String string2) {
        Intrinsics.h(string2, "sceneId");
        this.l = string2;
        return this;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void s(f object) {
        block5: {
            block6: {
                Throwable throwable2;
                Object object2;
                block4: {
                    block3: {
                        block2: {
                            Intrinsics.h(object, "pageData");
                            object2 = ((f)object).d();
                            int n8 = R$id.native_ad_action;
                            object2 = (AppCompatTextView)((View)object2).findViewById(n8);
                            if (object2 == null) break block5;
                            try {
                                Object object3 = Result.Companion;
                                this.y();
                                this.b = object3 = new b((AppCompatTextView)object2, this, (f)object);
                                object = this.j;
                                if (object == null) break block2;
                                long l8 = 3000L;
                                boolean bl = ((View)object).postDelayed((Runnable)object3, l8);
                                object = bl;
                                break block3;
                            }
                            catch (Throwable throwable2) {
                                break block4;
                            }
                        }
                        boolean bl = false;
                        object = null;
                    }
                    object = Result.constructor-impl(object);
                    break block6;
                }
                object2 = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable2));
            }
            Result.box-impl(object);
        }
    }

    public final void u(NativeCardPageView nativeCardPageView) {
        Intrinsics.h(nativeCardPageView, "pageView");
        this.j = nativeCardPageView;
        this.B();
    }

    public final void v(List object) {
        NativeCardPageView nativeCardPageView = this.j;
        if (nativeCardPageView != null) {
            Object object2;
            Object object3;
            ArrayList<Object> arrayList;
            int n8;
            if (object != null) {
                object = (Iterable)object;
                n8 = CollectionsKt.v((Iterable)object, 10);
                arrayList = new ArrayList<Object>(n8);
                object = object.iterator();
                while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                    Object object4 = object3 = object.next();
                    object4 = (BiddingIntermediateMaterialBean)object3;
                    object2 = nativeCardPageView.getContext();
                    Intrinsics.g(object2, "getContext(...)");
                    int n9 = 2;
                    NativeWrapperAdView nativeWrapperAdView = new NativeWrapperAdView((Context)object2, null, n9, null);
                    int n10 = 16;
                    object2 = object3;
                    object3 = new f(nativeWrapperAdView, (BiddingIntermediateMaterialBean)object4, this, false, false, n10, null);
                    arrayList.add(object3);
                }
            } else {
                arrayList = CollectionsKt.l();
            }
            object = arrayList;
            object = arrayList;
            boolean bl = object.isEmpty();
            if (!bl) {
                object = this.j;
                if (object != null) {
                    object3 = com.transsion.ad.scene.a.a;
                    object2 = this.l;
                    n8 = ((com.transsion.ad.scene.a)object3).n((String)object2);
                    long l8 = n8;
                    long l9 = 1000L;
                    if ((object = ((NativeCardPageView)object).setScrollInterval(l8 *= l9)) != null) {
                        ((NativeCardPageView)object).setPageData(arrayList);
                    }
                }
                jg.c.k(nativeCardPageView);
            }
        }
    }

    public final void w(f f9) {
        Object object = "pageData";
        Intrinsics.h(f9, (String)object);
        boolean bl = f9.b();
        if (bl) {
            return;
        }
        object = this.j;
        if (object != null) {
            boolean bl2 = true;
            f9.f(bl2);
            NativeWrapperAdView nativeWrapperAdView = f9.d();
            BiddingSspNativeManager biddingSspNativeManager = this.k;
            Object object2 = ((View)object).getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object2, string2);
            o o8 = new o((Context)object2);
            object = ((View)object).getContext();
            Intrinsics.g(object, string2);
            object2 = new p((Context)object);
            object = f9.a();
            nativeWrapperAdView.bindSspNativeView(biddingSspNativeManager, o8, (u)object2, (BiddingIntermediateMaterialBean)object);
            this.H(f9);
        }
        this.E(f9);
    }

    public final void x() {
        this.z();
        ViewParent viewParent = this.j;
        if (viewParent != null) {
            viewParent.destroy();
        }
        viewParent = this.j;
        ViewParent viewParent2 = null;
        boolean bl = (viewParent = viewParent != null ? viewParent.getParent() : null) instanceof ViewGroup;
        if (bl) {
            viewParent2 = viewParent;
            viewParent2 = viewParent;
        }
        if (viewParent2 != null) {
            viewParent = this.j;
            ((ViewGroup)viewParent2).removeView((View)((Object)viewParent));
        }
        if ((viewParent = this.j) != null) {
            jg.c.g(viewParent);
        }
        this.y();
        this.A();
    }
}

