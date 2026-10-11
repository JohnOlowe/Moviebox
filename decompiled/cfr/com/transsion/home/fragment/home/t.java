/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.transsion.home.fragment.home.t$a;
import com.transsion.home.fragment.home.t$b;
import com.transsion.wrapperad.view.BiddingRectangleIrregularView;
import di.a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

public final class t {
    private BiddingRectangleIrregularView a;
    private BiddingRectangleIrregularView b;

    public final void a() {
        BiddingRectangleIrregularView biddingRectangleIrregularView = this.a;
        if (biddingRectangleIrregularView != null) {
            biddingRectangleIrregularView.onAdViewDestroy();
        }
        if ((biddingRectangleIrregularView = this.b) != null) {
            biddingRectangleIrregularView.onAdViewDestroy();
        }
    }

    public final void b(FrameLayout frameLayout, FrameLayout frameLayout2, View view, n0 object) {
        Intrinsics.h(frameLayout, "flGameCenter");
        Intrinsics.h(frameLayout2, "flPhoneCenter");
        Intrinsics.h(view, "leftLogo");
        object = this.a;
        int n8 = 2;
        String string2 = "getContext(...)";
        if (object == null) {
            Object object2 = frameLayout.getContext();
            Intrinsics.g(object2, string2);
            this.a = object = new BiddingRectangleIrregularView((Context)object2, null, n8, null);
            object2 = "HomeRIGHTTopGameNonstandardScene";
            ((BiddingRectangleIrregularView)object).setSceneId((String)object2);
            object = this.a;
            if (object != null) {
                object2 = new t$a(frameLayout);
                ((BiddingRectangleIrregularView)object).setIrregularAdListener((a)object2);
            }
            if ((object = this.a) != null) {
                ((BiddingRectangleIrregularView)object).loadAd();
            }
            frameLayout.removeAllViews();
            object = this.a;
            frameLayout.addView((View)object);
        }
        if ((frameLayout = this.b) == null) {
            object = frameLayout2.getContext();
            Intrinsics.g(object, string2);
            frameLayout = new BiddingRectangleIrregularView((Context)object, null, n8, null);
            this.b = frameLayout;
            object = "HomeLeftTopBrandNonstandardScene";
            ((BiddingRectangleIrregularView)frameLayout).setSceneId((String)object);
            frameLayout = this.b;
            if (frameLayout != null) {
                object = new t$b(view, frameLayout2);
                ((BiddingRectangleIrregularView)frameLayout).setIrregularAdListener((a)object);
            }
            if ((frameLayout = this.b) != null) {
                ((BiddingRectangleIrregularView)frameLayout).loadAd();
            }
            frameLayout2.removeAllViews();
            frameLayout = this.b;
            frameLayout2.addView(frameLayout);
        }
    }

    public final void c() {
        BiddingRectangleIrregularView biddingRectangleIrregularView = this.a;
        if (biddingRectangleIrregularView != null) {
            biddingRectangleIrregularView.loadAd();
        }
        if ((biddingRectangleIrregularView = this.b) != null) {
            biddingRectangleIrregularView.loadAd();
        }
    }
}

