package com.transsion.wrapperad.view.cardpage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.a0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.card.MaterialCardView;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.R$color;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.wrapperad.R$drawable;
import com.transsion.wrapperad.R$id;
import com.transsion.wrapperad.view.cardpage.e;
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
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import y0.h;

/* compiled from: source */
public final class NativeCardPageAdHelper {

    /* renamed from: o  reason: collision with root package name */
    public static final a f70393o = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final LifecycleCoroutineScope f70394a;

    /* renamed from: b  reason: collision with root package name */
    private Runnable f70395b;

    /* renamed from: c  reason: collision with root package name */
    private ObjectAnimator f70396c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public ValueAnimator f70397d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public ValueAnimator f70398e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public ValueAnimator f70399f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public AnimatorSet f70400g;

    /* renamed from: h  reason: collision with root package name */
    private Runnable f70401h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f70402i = true;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public NativeCardPageView f70403j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public BiddingSspNativeManager f70404k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public String f70405l = "";
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public Map f70406m = new LinkedHashMap();
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public final c f70407n = new c(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ObjectAnimator f70408a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ NativeCardPageAdHelper f70409b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ f f70410c;

        b(ObjectAnimator objectAnimator, NativeCardPageAdHelper nativeCardPageAdHelper, f fVar) {
            this.f70408a = objectAnimator;
            this.f70409b = nativeCardPageAdHelper;
            this.f70410c = fVar;
        }

        public void onAnimationEnd(Animator animator) {
            Intrinsics.h(animator, "animation");
            super.onAnimationEnd(animator);
            this.f70408a.removeAllListeners();
            this.f70409b.D(this.f70410c);
        }
    }

    /* compiled from: source */
    public static final class c extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ NativeCardPageAdHelper f70411d;

        c(NativeCardPageAdHelper nativeCardPageAdHelper) {
            this.f70411d = nativeCardPageAdHelper;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            String str;
            super.i(tAdErrorCode);
            NativeCardPageView i11 = this.f70411d.f70403j;
            if (i11 != null) {
                jg.c.g(i11);
            }
            a.C0299a aVar = lg.a.f27369a;
            if (tAdErrorCode != null) {
                str = tAdErrorCode.getErrorMessage();
            } else {
                str = null;
            }
            a.C0299a.f(aVar, "NativeCardPage", "onBiddingError() --> p0 = " + str, false, 4, (Object) null);
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            List list;
            super.j(biddingIntermediateMaterialBean);
            NativeCardPageAdHelper nativeCardPageAdHelper = this.f70411d;
            if (biddingIntermediateMaterialBean != null) {
                list = CollectionsKt.e(biddingIntermediateMaterialBean);
            } else {
                list = null;
            }
            nativeCardPageAdHelper.v(list);
        }

        public void k(List list) {
            super.k(list);
            this.f70411d.v(list);
        }

        public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.p(biddingIntermediateMaterialBean);
            NativeCardPageView i11 = this.f70411d.f70403j;
            if (i11 != null) {
                jg.c.g(i11);
            }
            a.C0299a.f(lg.a.f27369a, "NativeCardPage", "onBiddingWrapperAdShowError()", false, 4, (Object) null);
        }
    }

    /* compiled from: source */
    public static final class d implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AppCompatImageView f70412a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f70413b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ NativeCardPageAdHelper f70414c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ FrameLayout f70415d;

        d(AppCompatImageView appCompatImageView, float f11, NativeCardPageAdHelper nativeCardPageAdHelper, FrameLayout frameLayout) {
            this.f70412a = appCompatImageView;
            this.f70413b = f11;
            this.f70414c = nativeCardPageAdHelper;
            this.f70415d = frameLayout;
        }

        public void onAnimationCancel(Animator animator) {
            Intrinsics.h(animator, "animation");
            ValueAnimator f11 = this.f70414c.f70397d;
            if (f11 != null) {
                f11.removeAllListeners();
            }
        }

        public void onAnimationEnd(Animator animator) {
            Intrinsics.h(animator, "animation");
            ValueAnimator f11 = this.f70414c.f70397d;
            if (f11 != null) {
                f11.removeAllListeners();
            }
            this.f70414c.K(this.f70412a, this.f70415d, this.f70413b);
        }

        public void onAnimationRepeat(Animator animator) {
            Intrinsics.h(animator, "animation");
        }

        public void onAnimationStart(Animator animator) {
            Intrinsics.h(animator, "animation");
            this.f70412a.setTranslationX(this.f70413b);
            this.f70412a.setAlpha(0.1f);
        }
    }

    /* compiled from: source */
    public static final class e implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AppCompatImageView f70416a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f70417b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ FrameLayout f70418c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ NativeCardPageAdHelper f70419d;

        e(AppCompatImageView appCompatImageView, float f11, FrameLayout frameLayout, NativeCardPageAdHelper nativeCardPageAdHelper) {
            this.f70416a = appCompatImageView;
            this.f70417b = f11;
            this.f70418c = frameLayout;
            this.f70419d = nativeCardPageAdHelper;
        }

        public void onAnimationCancel(Animator animator) {
            Intrinsics.h(animator, "animation");
            AnimatorSet h11 = this.f70419d.f70400g;
            if (h11 != null) {
                h11.removeAllListeners();
            }
            ValueAnimator n11 = this.f70419d.f70398e;
            if (n11 != null) {
                n11.removeAllListeners();
            }
            ValueAnimator g11 = this.f70419d.f70399f;
            if (g11 != null) {
                g11.removeAllListeners();
            }
        }

        public void onAnimationEnd(Animator animator) {
            Intrinsics.h(animator, "animation");
            this.f70418c.setVisibility(8);
            AnimatorSet h11 = this.f70419d.f70400g;
            if (h11 != null) {
                h11.removeAllListeners();
            }
            this.f70419d.A();
        }

        public void onAnimationRepeat(Animator animator) {
            Intrinsics.h(animator, "animation");
        }

        public void onAnimationStart(Animator animator) {
            Intrinsics.h(animator, "animation");
            this.f70416a.setTranslationX(this.f70417b);
            this.f70416a.setAlpha(0.1f);
        }
    }

    public NativeCardPageAdHelper(LifecycleCoroutineScope lifecycleCoroutineScope) {
        Intrinsics.h(lifecycleCoroutineScope, "lifecycleScope");
        this.f70394a = lifecycleCoroutineScope;
    }

    /* access modifiers changed from: private */
    public final void A() {
        ValueAnimator valueAnimator = this.f70397d;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.f70398e;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.f70399f;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllListeners();
        }
        AnimatorSet animatorSet = this.f70400g;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        ValueAnimator valueAnimator4 = this.f70397d;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        this.f70397d = null;
        ValueAnimator valueAnimator5 = this.f70398e;
        if (valueAnimator5 != null) {
            valueAnimator5.cancel();
        }
        this.f70398e = null;
        ValueAnimator valueAnimator6 = this.f70399f;
        if (valueAnimator6 != null) {
            valueAnimator6.cancel();
        }
        this.f70399f = null;
        AnimatorSet animatorSet2 = this.f70400g;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.f70400g = null;
    }

    private final void B() {
        NativeCardPageView nativeCardPageView = this.f70403j;
        if (nativeCardPageView != null) {
            z();
            t1 unused = k.d(this.f70394a, y0.b(), (CoroutineStart) null, new NativeCardPageAdHelper$loadBiddingAd$1$1(this, nativeCardPageView, (Continuation<? super NativeCardPageAdHelper$loadBiddingAd$1$1>) null), 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void D(f fVar) {
        ViewPager2 viewPager;
        NativeCardPageView nativeCardPageView = this.f70403j;
        if ((nativeCardPageView != null && (viewPager = nativeCardPageView.getViewPager()) != null && !viewPager.isUserInputEnabled()) || !fVar.e()) {
            return;
        }
        if (this.f70402i) {
            this.f70402i = false;
            NativeCardPageAdHelper$prepareSwipeGuide$1 nativeCardPageAdHelper$prepareSwipeGuide$1 = new NativeCardPageAdHelper$prepareSwipeGuide$1(this, fVar);
            this.f70401h = nativeCardPageAdHelper$prepareSwipeGuide$1;
            nativeCardPageAdHelper$prepareSwipeGuide$1.run();
            return;
        }
        NativeCardPageView nativeCardPageView2 = this.f70403j;
        if (nativeCardPageView2 != null) {
            nativeCardPageView2.removeCallbacks(this.f70401h);
        }
        I(fVar);
    }

    private final void E(f fVar) {
        AppCompatTextView appCompatTextView = (AppCompatTextView) fVar.d().findViewById(R$id.native_ad_action);
        if (appCompatTextView != null) {
            int color = androidx.core.content.b.getColor(appCompatTextView.getContext(), R$color.ad_white_80);
            Drawable e11 = h.e(appCompatTextView.getContext().getResources(), R$drawable.ad_shape_tag, appCompatTextView.getContext().getTheme());
            appCompatTextView.setTextColor(color);
            appCompatTextView.setBackground(e11);
        }
    }

    private final void H(f fVar) {
        ImageView imageView = (ImageView) fVar.d().findViewWithTag("adVolumeImage");
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = MaterialCardView.CHECKED_ICON_GRAVITY_BOTTOM_START;
            int a11 = a0.a(8.0f);
            layoutParams2.setMarginStart(a11);
            layoutParams2.bottomMargin = a11;
            int a12 = a0.a(26.0f);
            layoutParams2.width = a12;
            layoutParams2.height = a12;
        }
    }

    /* access modifiers changed from: private */
    public final void I(f fVar) {
        View view;
        RecyclerView recyclerView;
        Object obj;
        int i11;
        e.a aVar;
        ViewPager2 viewPager;
        ViewPager2 viewPager2;
        A();
        NativeCardPageView nativeCardPageView = this.f70403j;
        Unit unit = null;
        if (nativeCardPageView == null || (viewPager2 = nativeCardPageView.getViewPager()) == null) {
            view = null;
        } else {
            view = viewPager2.getChildAt(0);
        }
        if (view instanceof RecyclerView) {
            recyclerView = (RecyclerView) view;
        } else {
            recyclerView = null;
        }
        if (recyclerView != null) {
            try {
                Result.Companion companion = Result.Companion;
                NativeCardPageView nativeCardPageView2 = this.f70403j;
                if (nativeCardPageView2 == null || (viewPager = nativeCardPageView2.getViewPager()) == null) {
                    i11 = 0;
                } else {
                    i11 = viewPager.getCurrentItem();
                }
                RecyclerView.b0 findViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i11);
                if (findViewHolderForAdapterPosition instanceof e.a) {
                    aVar = (e.a) findViewHolderForAdapterPosition;
                } else {
                    aVar = null;
                }
                if (aVar != null) {
                    FrameLayout frameLayout = (FrameLayout) aVar.itemView.findViewById(R$id.ad_cover);
                    AppCompatImageView appCompatImageView = (AppCompatImageView) aVar.itemView.findViewById(R$id.swipe_guide);
                    if (!(frameLayout == null || appCompatImageView == null)) {
                        fVar.h(false);
                        frameLayout.setVisibility(0);
                        frameLayout.setAlpha(0.0f);
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                        this.f70397d = ofFloat;
                        if (ofFloat != null) {
                            ofFloat.setDuration(500);
                        }
                        ValueAnimator valueAnimator = this.f70397d;
                        if (valueAnimator != null) {
                            valueAnimator.addUpdateListener(new a(frameLayout));
                        }
                        float a11 = (float) a0.a(100.0f);
                        ValueAnimator valueAnimator2 = this.f70397d;
                        if (valueAnimator2 != null) {
                            valueAnimator2.addListener(new d(appCompatImageView, a11, this, frameLayout));
                        }
                        ValueAnimator valueAnimator3 = this.f70397d;
                        if (valueAnimator3 != null) {
                            valueAnimator3.start();
                        }
                    }
                    unit = Unit.f74408a;
                }
                obj = Result.m1constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Result.m0boximpl(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void J(FrameLayout frameLayout, ValueAnimator valueAnimator) {
        Intrinsics.h(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        frameLayout.setAlpha(((Float) animatedValue).floatValue());
    }

    /* access modifiers changed from: private */
    public final void K(AppCompatImageView appCompatImageView, FrameLayout frameLayout, float f11) {
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            A();
            ValueAnimator ofPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(new PropertyValuesHolder[]{PropertyValuesHolder.ofKeyframe("translationX", new Keyframe[]{Keyframe.ofFloat(0.0f, f11), Keyframe.ofFloat(0.4f, 0.0f), Keyframe.ofFloat(0.6f, 0.0f), Keyframe.ofFloat(1.0f, f11)})});
            this.f70398e = ofPropertyValuesHolder;
            if (ofPropertyValuesHolder != null) {
                ofPropertyValuesHolder.setDuration(1500);
            }
            ValueAnimator valueAnimator = this.f70398e;
            if (valueAnimator != null) {
                valueAnimator.setRepeatCount(1);
            }
            ValueAnimator valueAnimator2 = this.f70398e;
            if (valueAnimator2 != null) {
                valueAnimator2.addUpdateListener(new c(appCompatImageView));
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.1f, 1.0f, 0.1f});
            this.f70399f = ofFloat;
            if (ofFloat != null) {
                ofFloat.setDuration(1500);
            }
            ValueAnimator valueAnimator3 = this.f70399f;
            if (valueAnimator3 != null) {
                valueAnimator3.setRepeatCount(1);
            }
            ValueAnimator valueAnimator4 = this.f70399f;
            if (valueAnimator4 != null) {
                valueAnimator4.addUpdateListener(new d(appCompatImageView));
            }
            AnimatorSet animatorSet = new AnimatorSet();
            this.f70400g = animatorSet;
            animatorSet.playTogether(new Animator[]{this.f70398e, this.f70399f});
            AnimatorSet animatorSet2 = this.f70400g;
            if (animatorSet2 != null) {
                animatorSet2.setDuration(1500);
            }
            AnimatorSet animatorSet3 = this.f70400g;
            if (animatorSet3 != null) {
                animatorSet3.addListener(new e(appCompatImageView, f11, frameLayout, this));
            }
            AnimatorSet animatorSet4 = this.f70400g;
            if (animatorSet4 != null) {
                animatorSet4.start();
                unit = Unit.f74408a;
            } else {
                unit = null;
            }
            Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: private */
    public static final void L(AppCompatImageView appCompatImageView, ValueAnimator valueAnimator) {
        Intrinsics.h(valueAnimator, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        appCompatImageView.setTranslationX(((Float) animatedValue).floatValue());
    }

    /* access modifiers changed from: private */
    public static final void M(AppCompatImageView appCompatImageView, ValueAnimator valueAnimator) {
        Intrinsics.h(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        appCompatImageView.setAlpha(((Float) animatedValue).floatValue());
    }

    /* access modifiers changed from: private */
    public static final void t(AppCompatTextView appCompatTextView, NativeCardPageAdHelper nativeCardPageAdHelper, f fVar) {
        ObjectAnimator duration = ObjectAnimator.ofArgb(appCompatTextView, "textColor", new int[]{androidx.core.content.b.getColor(appCompatTextView.getContext(), R$color.ad_white_80), androidx.core.content.b.getColor(appCompatTextView.getContext(), R$color.gray_dark_00)}).setDuration(300);
        Intrinsics.g(duration, "setDuration(...)");
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{h.e(appCompatTextView.getContext().getResources(), R$drawable.ad_shape_tag, appCompatTextView.getContext().getTheme()), h.e(appCompatTextView.getContext().getResources(), R$drawable.bg_gradient_brand_4, appCompatTextView.getContext().getTheme())});
        appCompatTextView.setBackground(transitionDrawable);
        transitionDrawable.startTransition(300);
        duration.addListener(new b(duration, nativeCardPageAdHelper, fVar));
        duration.start();
    }

    private final void y() {
        NativeCardPageView nativeCardPageView;
        NativeCardPageView nativeCardPageView2;
        ObjectAnimator objectAnimator = this.f70396c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.f70396c;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        this.f70396c = null;
        Runnable runnable = this.f70395b;
        if (!(runnable == null || (nativeCardPageView2 = this.f70403j) == null)) {
            nativeCardPageView2.removeCallbacks(runnable);
        }
        this.f70395b = null;
        Runnable runnable2 = this.f70401h;
        if (!(runnable2 == null || (nativeCardPageView = this.f70403j) == null)) {
            nativeCardPageView.removeCallbacks(runnable2);
        }
        this.f70401h = null;
    }

    private final void z() {
        BiddingSspNativeManager biddingSspNativeManager = this.f70404k;
        if (biddingSspNativeManager != null) {
            biddingSspNativeManager.V();
        }
        this.f70404k = null;
    }

    public final void C() {
        NativeCardPageView nativeCardPageView = this.f70403j;
        if (nativeCardPageView != null) {
            nativeCardPageView.pauseAutoScroll();
        }
    }

    public final NativeCardPageAdHelper F(Map map) {
        Intrinsics.h(map, "ctxMap");
        this.f70406m = map;
        return this;
    }

    public final NativeCardPageAdHelper G(String str) {
        Intrinsics.h(str, "sceneId");
        this.f70405l = str;
        return this;
    }

    public final void s(f fVar) {
        Object obj;
        Boolean bool;
        Intrinsics.h(fVar, "pageData");
        AppCompatTextView appCompatTextView = (AppCompatTextView) fVar.d().findViewById(R$id.native_ad_action);
        if (appCompatTextView != null) {
            try {
                Result.Companion companion = Result.Companion;
                y();
                b bVar = new b(appCompatTextView, this, fVar);
                this.f70395b = bVar;
                NativeCardPageView nativeCardPageView = this.f70403j;
                if (nativeCardPageView != null) {
                    bool = Boolean.valueOf(nativeCardPageView.postDelayed(bVar, 3000));
                } else {
                    bool = null;
                }
                obj = Result.m1constructorimpl(bool);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Result.m0boximpl(obj);
        }
    }

    public final void u(NativeCardPageView nativeCardPageView) {
        Intrinsics.h(nativeCardPageView, "pageView");
        this.f70403j = nativeCardPageView;
        B();
    }

    public final void v(List list) {
        List list2;
        NativeCardPageView scrollInterval;
        NativeCardPageView nativeCardPageView = this.f70403j;
        if (nativeCardPageView != null) {
            if (list != null) {
                Iterable<BiddingIntermediateMaterialBean> iterable = list;
                list2 = new ArrayList(CollectionsKt.v(iterable, 10));
                for (BiddingIntermediateMaterialBean fVar : iterable) {
                    Context context = nativeCardPageView.getContext();
                    Intrinsics.g(context, "getContext(...)");
                    list2.add(new f(new NativeWrapperAdView(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null), fVar, this, false, false, 16, (DefaultConstructorMarker) null));
                }
            } else {
                list2 = CollectionsKt.l();
            }
            if (!list2.isEmpty()) {
                NativeCardPageView nativeCardPageView2 = this.f70403j;
                if (!(nativeCardPageView2 == null || (scrollInterval = nativeCardPageView2.setScrollInterval(((long) com.transsion.ad.scene.a.f51559a.n(this.f70405l)) * 1000)) == null)) {
                    scrollInterval.setPageData(list2);
                }
                jg.c.k(nativeCardPageView);
            }
        }
    }

    public final void w(f fVar) {
        Intrinsics.h(fVar, "pageData");
        if (!fVar.b()) {
            NativeCardPageView nativeCardPageView = this.f70403j;
            if (nativeCardPageView != null) {
                fVar.f(true);
                NativeWrapperAdView d11 = fVar.d();
                BiddingSspNativeManager biddingSspNativeManager = this.f70404k;
                Context context = nativeCardPageView.getContext();
                Intrinsics.g(context, "getContext(...)");
                o oVar = new o(context);
                Context context2 = nativeCardPageView.getContext();
                Intrinsics.g(context2, "getContext(...)");
                d11.bindSspNativeView(biddingSspNativeManager, oVar, new p(context2), fVar.a());
                H(fVar);
            }
            E(fVar);
        }
    }

    public final void x() {
        ViewParent viewParent;
        z();
        NativeCardPageView nativeCardPageView = this.f70403j;
        if (nativeCardPageView != null) {
            nativeCardPageView.destroy();
        }
        NativeCardPageView nativeCardPageView2 = this.f70403j;
        ViewGroup viewGroup = null;
        if (nativeCardPageView2 != null) {
            viewParent = nativeCardPageView2.getParent();
        } else {
            viewParent = null;
        }
        if (viewParent instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewParent;
        }
        if (viewGroup != null) {
            viewGroup.removeView(this.f70403j);
        }
        NativeCardPageView nativeCardPageView3 = this.f70403j;
        if (nativeCardPageView3 != null) {
            jg.c.g(nativeCardPageView3);
        }
        y();
        A();
    }
}
