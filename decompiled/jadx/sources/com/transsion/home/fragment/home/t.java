package com.transsion.home.fragment.home;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.wrapperad.view.BiddingRectangleIrregularView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

/* compiled from: source */
public final class t {

    /* renamed from: a  reason: collision with root package name */
    private BiddingRectangleIrregularView f54300a;

    /* renamed from: b  reason: collision with root package name */
    private BiddingRectangleIrregularView f54301b;

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ FrameLayout f54302d;

        a(FrameLayout frameLayout) {
            this.f54302d = frameLayout;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            this.f54302d.setVisibility(8);
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.j(biddingIntermediateMaterialBean);
            this.f54302d.setVisibility(0);
        }

        public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.p(biddingIntermediateMaterialBean);
            this.f54302d.setVisibility(8);
        }
    }

    /* compiled from: source */
    public static final class b extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ View f54303d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ FrameLayout f54304e;

        b(View view, FrameLayout frameLayout) {
            this.f54303d = view;
            this.f54304e = frameLayout;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            this.f54304e.setVisibility(8);
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.j(biddingIntermediateMaterialBean);
            this.f54303d.setVisibility(8);
            this.f54304e.setVisibility(0);
        }

        public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.p(biddingIntermediateMaterialBean);
            this.f54304e.setVisibility(8);
        }
    }

    public final void a() {
        BiddingRectangleIrregularView biddingRectangleIrregularView = this.f54300a;
        if (biddingRectangleIrregularView != null) {
            biddingRectangleIrregularView.onAdViewDestroy();
        }
        BiddingRectangleIrregularView biddingRectangleIrregularView2 = this.f54301b;
        if (biddingRectangleIrregularView2 != null) {
            biddingRectangleIrregularView2.onAdViewDestroy();
        }
    }

    public final void b(FrameLayout frameLayout, FrameLayout frameLayout2, View view, n0 n0Var) {
        Intrinsics.h(frameLayout, "flGameCenter");
        Intrinsics.h(frameLayout2, "flPhoneCenter");
        Intrinsics.h(view, "leftLogo");
        if (this.f54300a == null) {
            Context context = frameLayout.getContext();
            Intrinsics.g(context, "getContext(...)");
            BiddingRectangleIrregularView biddingRectangleIrregularView = new BiddingRectangleIrregularView(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
            this.f54300a = biddingRectangleIrregularView;
            biddingRectangleIrregularView.setSceneId("HomeRIGHTTopGameNonstandardScene");
            BiddingRectangleIrregularView biddingRectangleIrregularView2 = this.f54300a;
            if (biddingRectangleIrregularView2 != null) {
                biddingRectangleIrregularView2.setIrregularAdListener(new a(frameLayout));
            }
            BiddingRectangleIrregularView biddingRectangleIrregularView3 = this.f54300a;
            if (biddingRectangleIrregularView3 != null) {
                biddingRectangleIrregularView3.loadAd();
            }
            frameLayout.removeAllViews();
            frameLayout.addView(this.f54300a);
        }
        if (this.f54301b == null) {
            Context context2 = frameLayout2.getContext();
            Intrinsics.g(context2, "getContext(...)");
            BiddingRectangleIrregularView biddingRectangleIrregularView4 = new BiddingRectangleIrregularView(context2, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
            this.f54301b = biddingRectangleIrregularView4;
            biddingRectangleIrregularView4.setSceneId("HomeLeftTopBrandNonstandardScene");
            BiddingRectangleIrregularView biddingRectangleIrregularView5 = this.f54301b;
            if (biddingRectangleIrregularView5 != null) {
                biddingRectangleIrregularView5.setIrregularAdListener(new b(view, frameLayout2));
            }
            BiddingRectangleIrregularView biddingRectangleIrregularView6 = this.f54301b;
            if (biddingRectangleIrregularView6 != null) {
                biddingRectangleIrregularView6.loadAd();
            }
            frameLayout2.removeAllViews();
            frameLayout2.addView(this.f54301b);
        }
    }

    public final void c() {
        BiddingRectangleIrregularView biddingRectangleIrregularView = this.f54300a;
        if (biddingRectangleIrregularView != null) {
            biddingRectangleIrregularView.loadAd();
        }
        BiddingRectangleIrregularView biddingRectangleIrregularView2 = this.f54301b;
        if (biddingRectangleIrregularView2 != null) {
            biddingRectangleIrregularView2.loadAd();
        }
    }
}
