package com.transsion.ad.bidding.icon;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.mediation.ad.TAdNativeView;
import com.hisavana.mediation.ad.TIconView;
import com.hisavana.mediation.ad.TNativeAd;
import com.hisavana.mediation.ad.ViewBinder;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.view.native_ad.BiddingIconView;
import di.a;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ti.q;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0014\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/transsion/ad/bidding/icon/BiddingWrapperIconView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "destroy", "()V", "Lcom/transsion/ad/bidding/icon/BiddingWrapperIconBean;", "data", "Lcom/transsion/ad/bidding/base/r;", "viewBinder", "onClick", "(Lcom/transsion/ad/bidding/icon/BiddingWrapperIconBean;Lcom/transsion/ad/bidding/base/r;)V", "Lcom/transsion/ad/bidding/icon/BiddingIconAdManager;", "adManager", "absAdLayoutProvider", "showData", "(Lcom/transsion/ad/bidding/icon/BiddingIconAdManager;Lcom/transsion/ad/bidding/icon/BiddingWrapperIconBean;Lcom/transsion/ad/bidding/base/r;)V", "Lcom/transsion/ad/view/native_ad/BiddingIconView;", "a", "Lcom/transsion/ad/view/native_ad/BiddingIconView;", "biddingIconView", "Lcom/hisavana/mediation/ad/TAdNativeView;", "b", "Lcom/hisavana/mediation/ad/TAdNativeView;", "tAdNativeView", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class BiddingWrapperIconView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private BiddingIconView f51311a;

    /* renamed from: b  reason: collision with root package name */
    private TAdNativeView f51312b;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BiddingWrapperIconView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    public final void destroy() {
        BiddingIconView biddingIconView = this.f51311a;
        if (biddingIconView != null) {
            biddingIconView.destroy();
        }
        TAdNativeView tAdNativeView = this.f51312b;
        if (tAdNativeView != null) {
            tAdNativeView.release();
        }
    }

    public final void onClick(BiddingWrapperIconBean biddingWrapperIconBean, r rVar) {
        Integer num;
        TAdNativeView tAdNativeView;
        int i11;
        Integer s11;
        if (biddingWrapperIconBean != null) {
            num = Integer.valueOf(biddingWrapperIconBean.getType());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 1) {
            BiddingIconView biddingIconView = this.f51311a;
            if (biddingIconView != null) {
                biddingIconView.iconPerformClick();
            }
        } else if (num != null && num.intValue() == 2 && (tAdNativeView = this.f51312b) != null) {
            if (rVar == null || (s11 = rVar.s()) == null) {
                i11 = 0;
            } else {
                i11 = s11.intValue();
            }
            TIconView tIconView = (TIconView) tAdNativeView.findViewById(i11);
            if (tIconView != null) {
                tIconView.performClick();
            }
        }
    }

    public final void showData(BiddingIconAdManager biddingIconAdManager, BiddingWrapperIconBean biddingWrapperIconBean, r rVar) {
        ViewBinder q11;
        TNativeAd M;
        String str;
        BiddingIconView biddingIconView;
        Intrinsics.h(biddingWrapperIconBean, "data");
        if (biddingIconAdManager != null) {
            biddingIconAdManager.E(this);
        }
        if (biddingWrapperIconBean.getType() == 1) {
            BiddingIconView biddingIconView2 = this.f51311a;
            if (biddingIconView2 != null) {
                biddingIconView2.destroy();
            }
            q.f63668a.a(this.f51311a);
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            a aVar = null;
            this.f51311a = new BiddingIconView(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
            if (biddingWrapperIconBean.isDisplay() && (biddingIconView = this.f51311a) != null) {
                biddingIconView.isReportAdDisplay(true);
            }
            BiddingIconView biddingIconView3 = this.f51311a;
            if (biddingIconView3 != null) {
                if (biddingIconAdManager != null) {
                    str = biddingIconAdManager.getSceneId();
                } else {
                    str = null;
                }
                biddingIconView3.setSceneId(str);
            }
            BiddingIconView biddingIconView4 = this.f51311a;
            if (biddingIconView4 != null) {
                if (biddingIconAdManager != null) {
                    aVar = biddingIconAdManager.K();
                }
                biddingIconView4.setListener(aVar);
            }
            BiddingIconView biddingIconView5 = this.f51311a;
            if (biddingIconView5 != null) {
                biddingIconView5.setRecommendInfo(biddingWrapperIconBean.getRecommendInfo());
            }
            BiddingIconView biddingIconView6 = this.f51311a;
            if (biddingIconView6 != null) {
                biddingIconView6.bindIconView(rVar);
            }
            TAdNativeView tAdNativeView = this.f51312b;
            if (tAdNativeView != null) {
                tAdNativeView.setVisibility(8);
            }
            BiddingIconView biddingIconView7 = this.f51311a;
            if (biddingIconView7 != null) {
                biddingIconView7.setVisibility(0);
            }
            addView(this.f51311a);
        } else if (biddingWrapperIconBean.getType() == 2) {
            TAdNativeView tAdNativeView2 = this.f51312b;
            if (tAdNativeView2 != null) {
                tAdNativeView2.release();
            }
            q.f63668a.a(this.f51312b);
            TAdNativeView tAdNativeView3 = new TAdNativeView(getContext());
            this.f51312b = tAdNativeView3;
            TAdNativeInfo nativeInfo = biddingWrapperIconBean.getNativeInfo();
            if (!(nativeInfo == null || rVar == null || (q11 = rVar.q(rVar.g(), nativeInfo)) == null || biddingIconAdManager == null || (M = biddingIconAdManager.M()) == null)) {
                M.bindNativeView(tAdNativeView3, nativeInfo, q11);
            }
            BiddingIconView biddingIconView8 = this.f51311a;
            if (biddingIconView8 != null) {
                biddingIconView8.setVisibility(8);
            }
            TAdNativeView tAdNativeView4 = this.f51312b;
            if (tAdNativeView4 != null) {
                tAdNativeView4.setVisibility(0);
            }
            addView(this.f51312b);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BiddingWrapperIconView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BiddingWrapperIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
    }
}
