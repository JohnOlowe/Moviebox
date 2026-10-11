package com.transsion.ad.view.native_ad;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.cloud.hisavana.sdk.api.view.TNativeView;
import com.cloud.hisavana.sdk.common.bean.TaNativeInfo;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.mediation.ad.TAdNativeView;
import com.hisavana.mediation.ad.TNativeAd;
import com.hisavana.mediation.ad.ViewBinder;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.base.u;
import com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider;
import com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oi.a;
import z6.d;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\r2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ-\u0010\u0016\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0018\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J-\u0010\u001c\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010\u001e\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00152\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J-\u0010$\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b$\u0010\u0017J/\u0010&\u001a\u00020\u00152\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b&\u0010'J9\u0010(\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u001a2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010.R\u0018\u00102\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u00101R\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u00103¨\u00064"}, d2 = {"Lcom/transsion/ad/view/native_ad/NativeWrapperAdView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getClassTag", "()Ljava/lang/String;", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "maxEcpmObject", "", "e", "(Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;)Z", "f", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "adManager", "Lcom/transsion/ad/bidding/base/r;", "adLayoutProvider", "", "a", "(Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;Lcom/transsion/ad/bidding/base/r;Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;)V", "c", "Lcom/transsion/ad/bidding/nativead/BiddingSspNativeManager;", "Lcom/transsion/ad/bidding/base/u;", "layoutProvider", "d", "(Lcom/transsion/ad/bidding/nativead/BiddingSspNativeManager;Lcom/transsion/ad/bidding/base/u;Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;)V", "b", "(Lcom/transsion/ad/bidding/nativead/BiddingSspNativeManager;Lcom/transsion/ad/bidding/base/r;Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;)V", "Landroid/widget/ImageView$ScaleType;", "scaleType", "setScaleType", "(Landroid/widget/ImageView$ScaleType;)V", "bindNativeView", "sspLayoutProvider", "simulatingClick", "(Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;Lcom/transsion/ad/bidding/base/r;Lcom/transsion/ad/bidding/base/u;)V", "bindSspNativeView", "(Lcom/transsion/ad/bidding/nativead/BiddingSspNativeManager;Lcom/transsion/ad/bidding/base/r;Lcom/transsion/ad/bidding/base/u;Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;)V", "Lcom/transsion/ad/view/native_ad/BiddingBuyOutNativeView;", "Lcom/transsion/ad/view/native_ad/BiddingBuyOutNativeView;", "buyoutNativeView", "Lcom/hisavana/mediation/ad/TAdNativeView;", "Lcom/hisavana/mediation/ad/TAdNativeView;", "hiNativeView", "Lcom/cloud/hisavana/sdk/api/view/TNativeView;", "Lcom/cloud/hisavana/sdk/api/view/TNativeView;", "hiSspNativeView", "Landroid/widget/ImageView$ScaleType;", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class NativeWrapperAdView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private BiddingBuyOutNativeView f51791a;

    /* renamed from: b  reason: collision with root package name */
    private TAdNativeView f51792b;

    /* renamed from: c  reason: collision with root package name */
    private TNativeView f51793c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView.ScaleType f51794d;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NativeWrapperAdView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final void a(BiddingNativeManager biddingNativeManager, r rVar, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        boolean z10;
        Boolean isExpend;
        String str = null;
        if (this.f51791a == null) {
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            BiddingBuyOutNativeView biddingBuyOutNativeView = new BiddingBuyOutNativeView(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
            this.f51791a = biddingBuyOutNativeView;
            addView(biddingBuyOutNativeView);
        }
        BiddingBuyOutNativeView biddingBuyOutNativeView2 = this.f51791a;
        if (biddingBuyOutNativeView2 != null) {
            if (biddingIntermediateMaterialBean == null || (isExpend = biddingIntermediateMaterialBean.isExpend()) == null) {
                z10 = false;
            } else {
                z10 = isExpend.booleanValue();
            }
            biddingBuyOutNativeView2.isReportAdDisplay(z10);
        }
        BiddingBuyOutNativeView biddingBuyOutNativeView3 = this.f51791a;
        if (biddingBuyOutNativeView3 != null) {
            biddingBuyOutNativeView3.setEcpmObject(biddingIntermediateMaterialBean);
        }
        BiddingBuyOutNativeView biddingBuyOutNativeView4 = this.f51791a;
        if (biddingBuyOutNativeView4 != null) {
            if (biddingNativeManager != null) {
                str = biddingNativeManager.getSceneId();
            }
            biddingBuyOutNativeView4.setSceneId(str);
        }
        BiddingBuyOutNativeView biddingBuyOutNativeView5 = this.f51791a;
        if (biddingBuyOutNativeView5 != null) {
            biddingBuyOutNativeView5.setScaleType(this.f51794d);
        }
        BiddingBuyOutNativeView biddingBuyOutNativeView6 = this.f51791a;
        if (biddingBuyOutNativeView6 != null) {
            biddingBuyOutNativeView6.bindNativeView(rVar);
        }
        BiddingBuyOutNativeView biddingBuyOutNativeView7 = this.f51791a;
        if (biddingBuyOutNativeView7 != null) {
            biddingBuyOutNativeView7.setListener(biddingNativeManager);
        }
        if (biddingNativeManager != null) {
            biddingNativeManager.S0(this.f51791a);
        }
    }

    private final void b(BiddingSspNativeManager biddingSspNativeManager, r rVar, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        boolean z10;
        Boolean isExpend;
        String str = null;
        if (this.f51791a == null) {
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            BiddingBuyOutNativeView biddingBuyOutNativeView = new BiddingBuyOutNativeView(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
            this.f51791a = biddingBuyOutNativeView;
            addView(biddingBuyOutNativeView);
        }
        BiddingBuyOutNativeView biddingBuyOutNativeView2 = this.f51791a;
        if (biddingBuyOutNativeView2 != null) {
            if (biddingIntermediateMaterialBean == null || (isExpend = biddingIntermediateMaterialBean.isExpend()) == null) {
                z10 = false;
            } else {
                z10 = isExpend.booleanValue();
            }
            biddingBuyOutNativeView2.isReportAdDisplay(z10);
        }
        BiddingBuyOutNativeView biddingBuyOutNativeView3 = this.f51791a;
        if (biddingBuyOutNativeView3 != null) {
            biddingBuyOutNativeView3.setEcpmObject(biddingIntermediateMaterialBean);
        }
        BiddingBuyOutNativeView biddingBuyOutNativeView4 = this.f51791a;
        if (biddingBuyOutNativeView4 != null) {
            if (biddingSspNativeManager != null) {
                str = biddingSspNativeManager.getSceneId();
            }
            biddingBuyOutNativeView4.setSceneId(str);
        }
        BiddingBuyOutNativeView biddingBuyOutNativeView5 = this.f51791a;
        if (biddingBuyOutNativeView5 != null) {
            biddingBuyOutNativeView5.setScaleType(this.f51794d);
        }
        BiddingBuyOutNativeView biddingBuyOutNativeView6 = this.f51791a;
        if (biddingBuyOutNativeView6 != null) {
            biddingBuyOutNativeView6.bindNativeView(rVar);
        }
        BiddingBuyOutNativeView biddingBuyOutNativeView7 = this.f51791a;
        if (biddingBuyOutNativeView7 != null) {
            biddingBuyOutNativeView7.setListener(biddingSspNativeManager);
        }
        if (biddingSspNativeManager != null) {
            biddingSspNativeManager.V0(this.f51791a);
        }
    }

    public static /* synthetic */ void bindNativeView$default(NativeWrapperAdView nativeWrapperAdView, BiddingNativeManager biddingNativeManager, r rVar, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            rVar = null;
        }
        nativeWrapperAdView.bindNativeView(biddingNativeManager, rVar, biddingIntermediateMaterialBean);
    }

    public static /* synthetic */ void bindSspNativeView$default(NativeWrapperAdView nativeWrapperAdView, BiddingSspNativeManager biddingSspNativeManager, r rVar, u uVar, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            rVar = null;
        }
        if ((i11 & 4) != 0) {
            uVar = null;
        }
        nativeWrapperAdView.bindSspNativeView(biddingSspNativeManager, rVar, uVar, biddingIntermediateMaterialBean);
    }

    private final void c(BiddingNativeManager biddingNativeManager, r rVar, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        TAdNativeInfo tAdNativeInfo;
        String str;
        if (this.f51792b == null) {
            TAdNativeView tAdNativeView = new TAdNativeView(getContext());
            this.f51792b = tAdNativeView;
            addView(tAdNativeView);
        }
        if (biddingNativeManager != null) {
            biddingNativeManager.T0(this.f51792b);
        }
        try {
            Result.Companion companion = Result.Companion;
            TNativeAd tNativeAd = null;
            if (biddingIntermediateMaterialBean != null) {
                tAdNativeInfo = biddingIntermediateMaterialBean.getNativeInfo();
            } else {
                tAdNativeInfo = null;
            }
            if (!(this.f51792b == null || rVar == null || tAdNativeInfo == null)) {
                ViewBinder q11 = rVar.q(rVar.g(), biddingIntermediateMaterialBean.getNativeInfo());
                BiddingHiSavanaNativeProvider.a aVar = BiddingHiSavanaNativeProvider.f51341j;
                if (biddingNativeManager != null) {
                    str = biddingNativeManager.getSceneId();
                } else {
                    str = null;
                }
                BiddingHiSavanaNativeProvider b11 = aVar.b(str);
                if (b11 != null) {
                    tNativeAd = b11.l();
                }
                if (tNativeAd != null) {
                    TAdNativeView tAdNativeView2 = this.f51792b;
                    Intrinsics.e(tAdNativeView2);
                    tNativeAd.bindNativeView(tAdNativeView2, tAdNativeInfo, q11);
                }
            }
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    private final void d(BiddingSspNativeManager biddingSspNativeManager, u uVar, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        TaNativeInfo taNativeInfo;
        Object obj;
        String str;
        d dVar;
        Unit unit = null;
        if (biddingIntermediateMaterialBean != null) {
            taNativeInfo = biddingIntermediateMaterialBean.getSspNativeInfo();
        } else {
            taNativeInfo = null;
        }
        if (this.f51793c == null) {
            TNativeView tNativeView = new TNativeView(getContext());
            this.f51793c = tNativeView;
            addView(tNativeView);
        }
        if (biddingSspNativeManager != null) {
            biddingSspNativeManager.W0(this.f51793c);
        }
        TNativeView tNativeView2 = this.f51793c;
        if (tNativeView2 != null && uVar != null) {
            try {
                Result.Companion companion = Result.Companion;
                BiddingHiSspNativeProvider.a aVar = BiddingHiSspNativeProvider.f51349h;
                if (biddingSspNativeManager != null) {
                    str = biddingSspNativeManager.getSceneId();
                } else {
                    str = null;
                }
                BiddingHiSspNativeProvider b11 = aVar.b(str);
                if (b11 != null) {
                    dVar = b11.k();
                } else {
                    dVar = null;
                }
                Intrinsics.e(taNativeInfo);
                List d11 = uVar.d(tNativeView2, taNativeInfo);
                if (dVar != null) {
                    dVar.y(tNativeView2, d11, taNativeInfo);
                    unit = Unit.f74408a;
                }
                obj = Result.m1constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Throwable r92 = Result.m4exceptionOrNullimpl(obj);
            if (r92 != null) {
                a.o(a.f62864a, getClassTag(), "-----> bindNativeView --> error: " + r92.getMessage(), 0, false, 12, (Object) null);
            }
            Result.m0boximpl(obj);
        }
    }

    private final boolean e(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        TAdNativeInfo tAdNativeInfo;
        if (biddingIntermediateMaterialBean != null) {
            tAdNativeInfo = biddingIntermediateMaterialBean.getNativeInfo();
        } else {
            tAdNativeInfo = null;
        }
        if (tAdNativeInfo != null) {
            return true;
        }
        return false;
    }

    private final boolean f(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        TaNativeInfo taNativeInfo;
        if (biddingIntermediateMaterialBean != null) {
            taNativeInfo = biddingIntermediateMaterialBean.getSspNativeInfo();
        } else {
            taNativeInfo = null;
        }
        if (taNativeInfo != null) {
            return true;
        }
        return false;
    }

    private final String getClassTag() {
        String simpleName = NativeWrapperAdView.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public static /* synthetic */ void simulatingClick$default(NativeWrapperAdView nativeWrapperAdView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, r rVar, u uVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            rVar = null;
        }
        if ((i11 & 4) != 0) {
            uVar = null;
        }
        nativeWrapperAdView.simulatingClick(biddingIntermediateMaterialBean, rVar, uVar);
    }

    public final void bindNativeView(BiddingNativeManager biddingNativeManager, r rVar, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        if (biddingNativeManager == null || biddingIntermediateMaterialBean == null || rVar == null) {
            a aVar = a.f62864a;
            String classTag = getClassTag();
            a.o(aVar, "ad_n", classTag + " --> bindNativeView() --> 参数为空 --> maxEcpmObject = " + biddingIntermediateMaterialBean + " --> adLayoutProvider = " + rVar, 6, false, 8, (Object) null);
        } else if (e(biddingIntermediateMaterialBean)) {
            c(biddingNativeManager, rVar, biddingIntermediateMaterialBean);
            BiddingBuyOutNativeView biddingBuyOutNativeView = this.f51791a;
            if (biddingBuyOutNativeView != null) {
                biddingBuyOutNativeView.setVisibility(8);
            }
            TNativeView tNativeView = this.f51793c;
            if (tNativeView != null) {
                tNativeView.setVisibility(8);
            }
            TAdNativeView tAdNativeView = this.f51792b;
            if (tAdNativeView != null) {
                tAdNativeView.setVisibility(0);
            }
        } else {
            a(biddingNativeManager, rVar, biddingIntermediateMaterialBean);
            BiddingBuyOutNativeView biddingBuyOutNativeView2 = this.f51791a;
            if (biddingBuyOutNativeView2 != null) {
                biddingBuyOutNativeView2.setVisibility(0);
            }
            TAdNativeView tAdNativeView2 = this.f51792b;
            if (tAdNativeView2 != null) {
                tAdNativeView2.setVisibility(8);
            }
            TNativeView tNativeView2 = this.f51793c;
            if (tNativeView2 != null) {
                tNativeView2.setVisibility(8);
            }
        }
    }

    public final void bindSspNativeView(BiddingSspNativeManager biddingSspNativeManager, r rVar, u uVar, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        if (biddingSspNativeManager == null || biddingIntermediateMaterialBean == null) {
            a aVar = a.f62864a;
            String classTag = getClassTag();
            a.o(aVar, "ad_n", classTag + " --> bindSspNativeView() --> 参数为空 --> maxEcpmObject = " + biddingIntermediateMaterialBean, 6, false, 8, (Object) null);
        } else if (f(biddingIntermediateMaterialBean)) {
            d(biddingSspNativeManager, uVar, biddingIntermediateMaterialBean);
            BiddingBuyOutNativeView biddingBuyOutNativeView = this.f51791a;
            if (biddingBuyOutNativeView != null) {
                biddingBuyOutNativeView.setVisibility(8);
            }
            TAdNativeView tAdNativeView = this.f51792b;
            if (tAdNativeView != null) {
                tAdNativeView.setVisibility(8);
            }
            TNativeView tNativeView = this.f51793c;
            if (tNativeView != null) {
                tNativeView.setVisibility(0);
            }
        } else {
            b(biddingSspNativeManager, rVar, biddingIntermediateMaterialBean);
            BiddingBuyOutNativeView biddingBuyOutNativeView2 = this.f51791a;
            if (biddingBuyOutNativeView2 != null) {
                biddingBuyOutNativeView2.setVisibility(0);
            }
            TAdNativeView tAdNativeView2 = this.f51792b;
            if (tAdNativeView2 != null) {
                tAdNativeView2.setVisibility(8);
            }
            TNativeView tNativeView2 = this.f51793c;
            if (tNativeView2 != null) {
                tNativeView2.setVisibility(8);
            }
        }
    }

    public final void setScaleType(ImageView.ScaleType scaleType) {
        Intrinsics.h(scaleType, "scaleType");
        this.f51794d = scaleType;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0020, code lost:
        if (r3 != null) goto L_0x003b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void simulatingClick(com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r3, com.transsion.ad.bidding.base.r r4, com.transsion.ad.bidding.base.u r5) {
        /*
            r2 = this;
            boolean r0 = r2.e(r3)
            r1 = 0
            if (r0 == 0) goto L_0x0041
            com.hisavana.mediation.ad.TAdNativeView r3 = r2.f51792b
            r5 = 0
            if (r3 == 0) goto L_0x0023
            if (r4 == 0) goto L_0x0019
            java.lang.Integer r0 = r4.v()
            if (r0 == 0) goto L_0x0019
            int r0 = r0.intValue()
            goto L_0x001a
        L_0x0019:
            r0 = r5
        L_0x001a:
            android.view.View r3 = r3.findViewById(r0)
            com.hisavana.mediation.ad.TMediaView r3 = (com.hisavana.mediation.ad.TMediaView) r3
            if (r3 == 0) goto L_0x0023
            goto L_0x003b
        L_0x0023:
            com.hisavana.mediation.ad.TAdNativeView r3 = r2.f51792b
            if (r3 == 0) goto L_0x003a
            if (r4 == 0) goto L_0x0033
            java.lang.Integer r4 = r4.s()
            if (r4 == 0) goto L_0x0033
            int r5 = r4.intValue()
        L_0x0033:
            android.view.View r3 = r3.findViewById(r5)
            r1 = r3
            com.hisavana.mediation.ad.TIconView r1 = (com.hisavana.mediation.ad.TIconView) r1
        L_0x003a:
            r3 = r1
        L_0x003b:
            if (r3 == 0) goto L_0x0064
            r3.performClick()
            goto L_0x0064
        L_0x0041:
            boolean r3 = r2.f(r3)
            if (r3 == 0) goto L_0x005d
            if (r5 == 0) goto L_0x0050
            com.cloud.hisavana.sdk.api.view.MediaView r3 = r5.g()
            if (r3 == 0) goto L_0x0050
            goto L_0x0057
        L_0x0050:
            if (r5 == 0) goto L_0x0056
            android.widget.ImageView r1 = r5.f()
        L_0x0056:
            r3 = r1
        L_0x0057:
            if (r3 == 0) goto L_0x0064
            r3.performClick()
            goto L_0x0064
        L_0x005d:
            com.transsion.ad.view.native_ad.BiddingBuyOutNativeView r3 = r2.f51791a
            if (r3 == 0) goto L_0x0064
            r3.onAdClick()
        L_0x0064:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.view.native_ad.NativeWrapperAdView.simulatingClick(com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean, com.transsion.ad.bidding.base.r, com.transsion.ad.bidding.base.u):void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NativeWrapperAdView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NativeWrapperAdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        this.f51794d = ImageView.ScaleType.FIT_CENTER;
    }
}
