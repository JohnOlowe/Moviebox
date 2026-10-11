/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.icon;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.mediation.ad.TAdNativeView;
import com.hisavana.mediation.ad.TIconView;
import com.hisavana.mediation.ad.TNativeAd;
import com.hisavana.mediation.ad.ViewBinder;
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.base.w;
import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.bidding.icon.BiddingWrapperIconBean;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.ad.view.native_ad.BiddingIconView;
import di.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ti.q;

public final class BiddingWrapperIconView
extends FrameLayout {
    private BiddingIconView a;
    private TAdNativeView b;

    public BiddingWrapperIconView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public BiddingWrapperIconView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        super(context, attributeSet);
    }

    public /* synthetic */ BiddingWrapperIconView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final void destroy() {
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            ((AbsBiddingBuyOutView)viewGroup).destroy();
        }
        if ((viewGroup = this.b) != null) {
            ((TAdNativeView)viewGroup).release();
        }
    }

    public final void onClick(BiddingWrapperIconBean object, r object2) {
        int n8;
        int n9;
        int n10;
        if (object != null) {
            n10 = ((BiddingWrapperIconBean)object).getType();
            object = n10;
        } else {
            n10 = 0;
            object = null;
        }
        if (object != null && (n9 = ((Integer)object).intValue()) == (n8 = 1)) {
            object = this.a;
            if (object != null) {
                ((BiddingIconView)object).iconPerformClick();
            }
        } else if (object != null && (n10 = ((Integer)object).intValue()) == (n9 = 2) && (object = this.b) != null) {
            int n11;
            if (object2 != null && (object2 = ((r)object2).s()) != null) {
                n11 = (Integer)object2;
            } else {
                n11 = 0;
                object2 = null;
            }
            object = (TIconView)((View)object).findViewById(n11);
            if (object != null) {
                ((View)object).performClick();
            }
        }
    }

    public final void showData(BiddingIconAdManager object, BiddingWrapperIconBean object2, r object3) {
        Object object4 = "data";
        Intrinsics.h(object2, (String)object4);
        if (object != null) {
            ((BiddingIconAdManager)object).E(this);
        }
        boolean bl = ((BiddingWrapperIconBean)object2).getType();
        int n8 = 8;
        int n9 = 2;
        boolean bl2 = true;
        if (bl == bl2) {
            object4 = this.a;
            if (object4 != null) {
                ((AbsBiddingBuyOutView)object4).destroy();
            }
            object4 = q.a;
            Object object5 = this.a;
            ((q)object4).a((View)object5);
            object5 = this.getContext();
            Intrinsics.g(object5, "getContext(...)");
            a a9 = null;
            this.a = object4 = new BiddingIconView((Context)object5, null, n9, null);
            boolean bl3 = ((BiddingWrapperIconBean)object2).isDisplay();
            if (bl3 && (object4 = this.a) != null) {
                ((AbsBiddingBuyOutView)object4).isReportAdDisplay(bl2);
            }
            if ((object4 = this.a) != null) {
                String string2;
                if (object != null) {
                    string2 = ((BiddingIconAdManager)object).getSceneId();
                } else {
                    boolean bl4 = false;
                    string2 = null;
                }
                ((AbsBiddingBuyOutView)object4).setSceneId(string2);
            }
            if ((object4 = this.a) != null) {
                if (object != null) {
                    a9 = ((BiddingIconAdManager)object).K();
                }
                ((AbsBiddingBuyOutView)object4).setListener(a9);
            }
            if ((object = this.a) != null) {
                object2 = ((BiddingWrapperIconBean)object2).getRecommendInfo();
                ((AbsBiddingBuyOutView)object).setRecommendInfo((RecommendInfo)object2);
            }
            if ((object = this.a) != null) {
                ((BiddingIconView)object).bindIconView((r)object3);
            }
            if ((object = this.b) != null) {
                ((View)object).setVisibility(n8);
            }
            if ((object = this.a) != null) {
                ((View)object).setVisibility(0);
            }
            object = this.a;
            this.addView((View)object);
        } else {
            int n10 = ((BiddingWrapperIconBean)object2).getType();
            if (n10 == n9) {
                object4 = this.b;
                if (object4 != null) {
                    ((TAdNativeView)object4).release();
                }
                object4 = q.a;
                Object object6 = this.b;
                ((q)object4).a((View)object6);
                object6 = this.getContext();
                this.b = object4 = new TAdNativeView((Context)object6);
                object2 = ((BiddingWrapperIconBean)object2).getNativeInfo();
                if (object2 != null && object3 != null && (object3 = ((r)object3).q((w)(object6 = ((r)object3).g()), (TAdNativeInfo)object2)) != null && object != null && (object = ((BiddingIconAdManager)object).M()) != null) {
                    ((TNativeAd)object).bindNativeView((TAdNativeView)object4, (TAdNativeInfo)object2, (ViewBinder)object3);
                }
                if ((object = this.a) != null) {
                    ((View)object).setVisibility(n8);
                }
                if ((object = this.b) != null) {
                    ((View)object).setVisibility(0);
                }
                object = this.b;
                this.addView((View)object);
            }
        }
    }
}

