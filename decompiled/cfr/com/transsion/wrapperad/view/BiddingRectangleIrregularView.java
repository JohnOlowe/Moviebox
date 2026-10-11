/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.common.bean.TAdNativeInfo$Image;
import com.hisavana.mediation.ad.TIconView;
import com.hisavana.mediation.ad.TMediaView;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.scene.a;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.wrapperad.R$id;
import com.transsion.wrapperad.view.BiddingRectangleIrregularView$a;
import com.transsion.wrapperad.view.BiddingRectangleIrregularView$loadAd$1;
import cy.b;
import jg.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;

public final class BiddingRectangleIrregularView
extends FrameLayout {
    private final NativeWrapperAdView a;
    private r b;
    private BiddingIntermediateMaterialBean c;
    private String d;
    private boolean e;
    private boolean f;
    private di.a g;
    private BiddingNativeManager h;
    private final BiddingRectangleIrregularView$a i;

    public BiddingRectangleIrregularView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public BiddingRectangleIrregularView(Context object, AttributeSet object2) {
        boolean bl;
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        this.a = object2 = new NativeWrapperAdView((Context)object, null, 2, null);
        this.e = bl = true;
        this.f = bl;
        this.i = object = new BiddingRectangleIrregularView$a(this);
        this.addView((View)object2);
    }

    public /* synthetic */ BiddingRectangleIrregularView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static final /* synthetic */ BiddingNativeManager access$getAdNativeManager$p(BiddingRectangleIrregularView biddingRectangleIrregularView) {
        return biddingRectangleIrregularView.h;
    }

    public static final /* synthetic */ di.a access$getMIrregularAdListener$p(BiddingRectangleIrregularView biddingRectangleIrregularView) {
        return biddingRectangleIrregularView.g;
    }

    public static final /* synthetic */ void access$setMMaxEcpmObject$p(BiddingRectangleIrregularView biddingRectangleIrregularView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        biddingRectangleIrregularView.c = biddingIntermediateMaterialBean;
    }

    public final void destroyAd() {
        BiddingNativeManager biddingNativeManager = this.h;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.h = null;
    }

    public final void loadAd() {
        LifecycleCoroutineScope lifecycleCoroutineScope;
        boolean bl;
        Object object;
        boolean bl2 = this.e;
        if ((bl2 || (bl2 = this.f)) && (object = this.c) != null) {
            return;
        }
        object = this.d;
        bl2 = TextUtils.isEmpty((CharSequence)object);
        if (bl2) {
            return;
        }
        this.destroyAd();
        this.h = object = new BiddingNativeManager();
        Object object2 = this.d;
        ((AbsAdBidding)object).O0((String)object2);
        object = this.h;
        if (object != null) {
            object2 = this.i;
            ((AbsAdBidding)object).N0((di.a)object2);
        }
        if (bl = (object = this.getContext()) instanceof AppCompatActivity) {
            object = (AppCompatActivity)object;
        } else {
            bl2 = false;
            object = null;
        }
        if (object != null && (lifecycleCoroutineScope = v.a((u)object)) != null) {
            BiddingRectangleIrregularView$loadAd$1 biddingRectangleIrregularView$loadAd$1 = new BiddingRectangleIrregularView$loadAd$1(this, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, biddingRectangleIrregularView$loadAd$1, n8, null);
        }
    }

    public final void onAdViewDestroy() {
        this.destroyAd();
        this.h = null;
        this.c = null;
        this.removeAllViews();
    }

    public final void setIrregularAdListener(di.a a9) {
        this.g = a9;
    }

    public final void setSceneId(String string2) {
        boolean bl;
        boolean bl2;
        Intrinsics.h(string2, "sceneId");
        this.d = string2;
        this.e = bl2 = com.transsion.ad.scene.c.b(com.transsion.ad.scene.c.a, string2, false, 2, null);
        this.f = bl = TextUtils.isEmpty(com.transsion.ad.scene.a.a.h(string2));
    }

    /*
     * WARNING - void declaration
     */
    public final void showAd() {
        Object object;
        int n8;
        Object object2;
        Object object3;
        void var3_5;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean;
        Object object4;
        block16: {
            block17: {
                object4 = this.h;
                biddingIntermediateMaterialBean = null;
                if (object4 != null) {
                    boolean n9 = ((BiddingNativeManager)object4).U0();
                } else {
                    boolean bl = false;
                    object4 = null;
                }
                if (var3_5 == false) break block16;
                object3 = this.c;
                object2 = null;
                if (object3 != null && (object3 = ((BiddingIntermediateMaterialBean)object3).getNativeInfo()) != null) {
                    object3 = ((TAdNativeInfo)object3).getIcon();
                } else {
                    n8 = 0;
                    object3 = null;
                }
                if (object3 == null) break block17;
                object3 = this.c;
                if (object3 != null && (object3 = ((BiddingIntermediateMaterialBean)object3).getNativeInfo()) != null && (object3 = ((TAdNativeInfo)object3).getIcon()) != null) {
                    object2 = ((TAdNativeInfo$Image)object3).getUrl();
                }
                if (object2 != null) break block16;
            }
            int n9 = 8;
            this.setVisibility(n9);
            object4 = this.g;
            if (object4 != null) {
                object2 = "ignore hisavana adx";
                object3 = new TAdErrorCode(0, (String)object2);
                ((di.a)object4).i((TAdErrorCode)object3);
            }
            return;
        }
        if ((object3 = this.b) == null) {
            object3 = cy.b.a;
            object2 = this.getContext();
            Intrinsics.g(object2, "getContext(...)");
            object = this.d;
            this.b = object3 = ((b)object3).a((Context)object2, (String)object);
        }
        object3 = this.a;
        object2 = this.h;
        object = this.b;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2 = this.c;
        ((NativeWrapperAdView)object3).bindNativeView((BiddingNativeManager)object2, (r)object, biddingIntermediateMaterialBean2);
        if (var3_5 != false) {
            object4 = this.a;
            n8 = R$id.ad_media;
            if ((object4 = (TMediaView)((View)object4).findViewById(n8)) != null) {
                jg.c.g((View)object4);
            }
        } else {
            object4 = this.a;
            n8 = R$id.ad_icon;
            if ((object4 = (TIconView)((View)object4).findViewById(n8)) != null) {
                jg.c.g((View)object4);
            }
        }
        this.setVisibility(0);
        object4 = this.g;
        if (object4 != null) {
            biddingIntermediateMaterialBean = this.c;
            ((di.a)object4).j(biddingIntermediateMaterialBean);
        }
    }
}

