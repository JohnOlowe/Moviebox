package com.transsion.wrapperad.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.scene.c;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u0000]\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u00012\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\nJ\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\nJ\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\nR\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0018\u0010-\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/transsion/wrapperad/view/BiddingRectangleIrregularView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "showAd", "()V", "Ldi/a;", "listener", "setIrregularAdListener", "(Ldi/a;)V", "", "sceneId", "setSceneId", "(Ljava/lang/String;)V", "onAdViewDestroy", "destroyAd", "loadAd", "Lcom/transsion/ad/view/native_ad/NativeWrapperAdView;", "a", "Lcom/transsion/ad/view/native_ad/NativeWrapperAdView;", "nativeWrapperAdView", "Lcom/transsion/ad/bidding/base/r;", "b", "Lcom/transsion/ad/bidding/base/r;", "nativeViewBinder", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "c", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "mMaxEcpmObject", "d", "Ljava/lang/String;", "mSceneId", "", "e", "Z", "hiSceneOff", "f", "hiPlacementNon", "g", "Ldi/a;", "mIrregularAdListener", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "h", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "adNativeManager", "com/transsion/wrapperad/view/BiddingRectangleIrregularView$a", "i", "Lcom/transsion/wrapperad/view/BiddingRectangleIrregularView$a;", "adNativeListener", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class BiddingRectangleIrregularView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final NativeWrapperAdView f70348a;

    /* renamed from: b  reason: collision with root package name */
    private r f70349b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public BiddingIntermediateMaterialBean f70350c;

    /* renamed from: d  reason: collision with root package name */
    private String f70351d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f70352e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f70353f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public di.a f70354g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public BiddingNativeManager f70355h;

    /* renamed from: i  reason: collision with root package name */
    private final a f70356i;

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ BiddingRectangleIrregularView f70357d;

        a(BiddingRectangleIrregularView biddingRectangleIrregularView) {
            this.f70357d = biddingRectangleIrregularView;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            this.f70357d.f70350c = null;
            this.f70357d.setVisibility(8);
            di.a access$getMIrregularAdListener$p = this.f70357d.f70354g;
            if (access$getMIrregularAdListener$p != null) {
                access$getMIrregularAdListener$p.i(tAdErrorCode);
            }
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.j(biddingIntermediateMaterialBean);
            this.f70357d.f70350c = biddingIntermediateMaterialBean;
            this.f70357d.showAd();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BiddingRectangleIrregularView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    public final void destroyAd() {
        BiddingNativeManager biddingNativeManager = this.f70355h;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        this.f70355h = null;
    }

    public final void loadAd() {
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        if (((!this.f70352e && !this.f70353f) || this.f70350c == null) && !TextUtils.isEmpty(this.f70351d)) {
            destroyAd();
            BiddingNativeManager biddingNativeManager = new BiddingNativeManager();
            this.f70355h = biddingNativeManager;
            biddingNativeManager.O0(this.f70351d);
            BiddingNativeManager biddingNativeManager2 = this.f70355h;
            if (biddingNativeManager2 != null) {
                biddingNativeManager2.N0(this.f70356i);
            }
            Context context = getContext();
            if (context instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) context;
            } else {
                appCompatActivity = null;
            }
            if (appCompatActivity != null && (a11 = v.a(appCompatActivity)) != null) {
                t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new BiddingRectangleIrregularView$loadAd$1(this, (Continuation<? super BiddingRectangleIrregularView$loadAd$1>) null), 3, (Object) null);
            }
        }
    }

    public final void onAdViewDestroy() {
        destroyAd();
        this.f70355h = null;
        this.f70350c = null;
        removeAllViews();
    }

    public final void setIrregularAdListener(di.a aVar) {
        this.f70354g = aVar;
    }

    public final void setSceneId(String str) {
        Intrinsics.h(str, "sceneId");
        this.f70351d = str;
        this.f70352e = c.b(c.f51561a, str, false, 2, (Object) null);
        this.f70353f = TextUtils.isEmpty(com.transsion.ad.scene.a.f51559a.h(str));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0034, code lost:
        if (r3 == null) goto L_0x0036;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void showAd() {
        /*
            r6 = this;
            com.transsion.ad.bidding.nativead.BiddingNativeManager r0 = r6.f70355h
            r1 = 0
            if (r0 == 0) goto L_0x000a
            boolean r0 = r0.U0()
            goto L_0x000b
        L_0x000a:
            r0 = r1
        L_0x000b:
            if (r0 == 0) goto L_0x004a
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r2 = r6.f70350c
            r3 = 0
            if (r2 == 0) goto L_0x001d
            com.hisavana.common.bean.TAdNativeInfo r2 = r2.getNativeInfo()
            if (r2 == 0) goto L_0x001d
            com.hisavana.common.bean.TAdNativeInfo$Image r2 = r2.getIcon()
            goto L_0x001e
        L_0x001d:
            r2 = r3
        L_0x001e:
            if (r2 == 0) goto L_0x0036
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r2 = r6.f70350c
            if (r2 == 0) goto L_0x0034
            com.hisavana.common.bean.TAdNativeInfo r2 = r2.getNativeInfo()
            if (r2 == 0) goto L_0x0034
            com.hisavana.common.bean.TAdNativeInfo$Image r2 = r2.getIcon()
            if (r2 == 0) goto L_0x0034
            java.lang.String r3 = r2.getUrl()
        L_0x0034:
            if (r3 != 0) goto L_0x004a
        L_0x0036:
            r0 = 8
            r6.setVisibility(r0)
            di.a r0 = r6.f70354g
            if (r0 == 0) goto L_0x0049
            com.hisavana.common.bean.TAdErrorCode r2 = new com.hisavana.common.bean.TAdErrorCode
            java.lang.String r3 = "ignore hisavana adx"
            r2.<init>(r1, r3)
            r0.i(r2)
        L_0x0049:
            return
        L_0x004a:
            com.transsion.ad.bidding.base.r r2 = r6.f70349b
            if (r2 != 0) goto L_0x0061
            cy.b r2 = cy.b.f72870a
            android.content.Context r3 = r6.getContext()
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r4)
            java.lang.String r4 = r6.f70351d
            com.transsion.ad.bidding.base.r r2 = r2.a(r3, r4)
            r6.f70349b = r2
        L_0x0061:
            com.transsion.ad.view.native_ad.NativeWrapperAdView r2 = r6.f70348a
            com.transsion.ad.bidding.nativead.BiddingNativeManager r3 = r6.f70355h
            com.transsion.ad.bidding.base.r r4 = r6.f70349b
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r5 = r6.f70350c
            r2.bindNativeView(r3, r4, r5)
            if (r0 == 0) goto L_0x007e
            com.transsion.ad.view.native_ad.NativeWrapperAdView r0 = r6.f70348a
            int r2 = com.transsion.wrapperad.R$id.ad_media
            android.view.View r0 = r0.findViewById(r2)
            com.hisavana.mediation.ad.TMediaView r0 = (com.hisavana.mediation.ad.TMediaView) r0
            if (r0 == 0) goto L_0x008d
            jg.c.g(r0)
            goto L_0x008d
        L_0x007e:
            com.transsion.ad.view.native_ad.NativeWrapperAdView r0 = r6.f70348a
            int r2 = com.transsion.wrapperad.R$id.ad_icon
            android.view.View r0 = r0.findViewById(r2)
            com.hisavana.mediation.ad.TIconView r0 = (com.hisavana.mediation.ad.TIconView) r0
            if (r0 == 0) goto L_0x008d
            jg.c.g(r0)
        L_0x008d:
            r6.setVisibility(r1)
            di.a r0 = r6.f70354g
            if (r0 == 0) goto L_0x0099
            com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean r1 = r6.f70350c
            r0.j(r1)
        L_0x0099:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.wrapperad.view.BiddingRectangleIrregularView.showAd():void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BiddingRectangleIrregularView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BiddingRectangleIrregularView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        NativeWrapperAdView nativeWrapperAdView = new NativeWrapperAdView(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        this.f70348a = nativeWrapperAdView;
        this.f70352e = true;
        this.f70353f = true;
        this.f70356i = new a(this);
        addView(nativeWrapperAdView);
    }
}
