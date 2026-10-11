package com.transsion.wrapperad.install.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hisavana.common.bean.TAdErrorCode;
import com.hisavana.common.bean.TAdNativeInfo;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.bidding.icon.BiddingWrapperIconBean;
import com.transsion.ad.bidding.icon.BiddingWrapperIconView;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.ad.scene.d;
import fy.c;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 R2\u00020\u0001:\u0001+B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\u001dJ\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#H\u0014¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b'\u0010\u001aJ\r\u0010(\u001a\u00020\u000f¢\u0006\u0004\b(\u0010\u0017J\r\u0010)\u001a\u00020\u000f¢\u0006\u0004\b)\u0010\u0017R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00103\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010,R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010:\u001a\u0002088\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u00109R\u0014\u0010=\u001a\u00020;8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010<R\u0016\u0010@\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010BR\u0014\u0010E\u001a\u00020\n8\u0002XD¢\u0006\u0006\n\u0004\b\"\u0010DR\u001b\u0010I\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010F\u001a\u0004\bG\u0010HR\u001b\u0010M\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\bJ\u0010F\u001a\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0004¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006S"}, d2 = {"Lcom/transsion/wrapperad/install/ui/StreamerIconAdView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getClassTag", "()Ljava/lang/String;", "", "wasShown", "", "h", "(Z)V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "n", "(Landroidx/appcompat/app/AppCompatActivity;)V", "e", "()V", "Landroid/app/Activity;", "j", "(Landroid/app/Activity;)V", "isAutoClose", "f", "(Landroid/app/Activity;Z)V", "widthPX", "o", "(I)V", "autoClose", "i", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onActivityResume", "onActivityPause", "onDestroy", "Landroid/view/View;", "a", "Landroid/view/View;", "adView", "Lcom/transsion/ad/bidding/icon/BiddingWrapperIconView;", "b", "Lcom/transsion/ad/bidding/icon/BiddingWrapperIconView;", "iconView", "c", "closeView", "Lcom/transsion/ad/bidding/icon/BiddingWrapperIconBean;", "d", "Lcom/transsion/ad/bidding/icon/BiddingWrapperIconBean;", "wrapperIconBean", "Lcom/transsion/ad/bidding/icon/BiddingIconAdManager;", "Lcom/transsion/ad/bidding/icon/BiddingIconAdManager;", "adManager", "Lfy/c;", "Lfy/c;", "viewBinderProvider", "g", "Z", "isShowingNotified", "Lkotlinx/coroutines/t1;", "Lkotlinx/coroutines/t1;", "countDownJob", "Ljava/lang/String;", "sceneId", "Lkotlin/Lazy;", "getShowClose", "()Z", "showClose", "k", "getCountDownSeconds", "()I", "countDownSeconds", "Ldi/a;", "l", "Ldi/a;", "adListener", "Companion", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class StreamerIconAdView extends FrameLayout {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public static long f70289m;

    /* renamed from: a  reason: collision with root package name */
    private View f70290a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public BiddingWrapperIconView f70291b;

    /* renamed from: c  reason: collision with root package name */
    private View f70292c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public BiddingWrapperIconBean f70293d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final BiddingIconAdManager f70294e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final c f70295f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f70296g;

    /* renamed from: h  reason: collision with root package name */
    private t1 f70297h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final String f70298i;

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f70299j;

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f70300k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public final di.a f70301l;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ StreamerIconAdView f70302d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Context f70303e;

        b(StreamerIconAdView streamerIconAdView, Context context) {
            this.f70302d = streamerIconAdView;
            this.f70303e = context;
        }

        /* access modifiers changed from: private */
        public static final Unit y(StreamerIconAdView streamerIconAdView) {
            a.C0299a aVar = lg.a.f27369a;
            String access$getClassTag = streamerIconAdView.getClassTag();
            a.C0299a.f(aVar, "StreamerIcon", access$getClassTag + " --> 高优抢占，关闭广告", false, 4, (Object) null);
            streamerIconAdView.e();
            streamerIconAdView.setVisibility(8);
            streamerIconAdView.f70296g = false;
            ii.b.f61994a.e(streamerIconAdView.f70298i, true);
            return Unit.f74408a;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
            a.C0299a aVar = lg.a.f27369a;
            String access$getClassTag = this.f70302d.getClassTag();
            a.C0299a.f(aVar, "StreamerIcon", access$getClassTag + " --> onWrapperIconReady() --> 数据为空，加载失败", false, 4, (Object) null);
            this.f70302d.h(false);
        }

        public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.m(biddingIntermediateMaterialBean);
            this.f70302d.f70293d = null;
            this.f70302d.h(true);
            a.C0299a aVar = lg.a.f27369a;
            String access$getClassTag = this.f70302d.getClassTag();
            a.C0299a.f(aVar, "StreamerIcon", access$getClassTag + " --> onBiddingWrapperAdClose() --> 广告关闭", false, 4, (Object) null);
        }

        public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.p(biddingIntermediateMaterialBean);
            this.f70302d.f70293d = null;
            this.f70302d.h(false);
            a.C0299a aVar = lg.a.f27369a;
            String access$getClassTag = this.f70302d.getClassTag();
            a.C0299a.f(aVar, "StreamerIcon", access$getClassTag + " --> onBiddingWrapperAdShowError() --> 广告展示失败", false, 4, (Object) null);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0038, code lost:
            r0 = r11.f70302d;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void w(java.util.List r12) {
            /*
                r11 = this;
                super.w(r12)
                r0 = 0
                if (r12 == 0) goto L_0x009a
                r1 = r12
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                r2 = 1
                r1 = r1 ^ r2
                if (r1 != r2) goto L_0x009a
                ii.b r1 = ii.b.f61994a
                com.transsion.wrapperad.install.ui.StreamerIconAdView r3 = r11.f70302d
                java.lang.String r3 = r3.f70298i
                boolean r3 = r1.a(r3)
                if (r3 != 0) goto L_0x0020
                return
            L_0x0020:
                com.transsion.wrapperad.install.ui.StreamerIconAdView r3 = r11.f70302d
                r3.setVisibility(r0)
                com.transsion.wrapperad.install.ui.StreamerIconAdView r3 = r11.f70302d
                java.lang.Object r12 = r12.get(r0)
                com.transsion.ad.bidding.icon.BiddingWrapperIconBean r12 = (com.transsion.ad.bidding.icon.BiddingWrapperIconBean) r12
                r3.f70293d = r12
                com.transsion.wrapperad.install.ui.StreamerIconAdView r12 = r11.f70302d
                com.transsion.ad.bidding.icon.BiddingWrapperIconBean r12 = r12.f70293d
                if (r12 == 0) goto L_0x004b
                com.transsion.wrapperad.install.ui.StreamerIconAdView r0 = r11.f70302d
                com.transsion.ad.bidding.icon.BiddingWrapperIconView r3 = r0.f70291b
                if (r3 == 0) goto L_0x004b
                com.transsion.ad.bidding.icon.BiddingIconAdManager r4 = r0.f70294e
                fy.c r0 = r0.f70295f
                r3.showData(r4, r12, r0)
            L_0x004b:
                lg.a$a r5 = lg.a.f27369a
                com.transsion.wrapperad.install.ui.StreamerIconAdView r12 = r11.f70302d
                java.lang.String r12 = r12.getClassTag()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r12)
                java.lang.String r12 = " --> onWrapperIconReady() --> 广告加载成功"
                r0.append(r12)
                java.lang.String r7 = r0.toString()
                r9 = 4
                r10 = 0
                java.lang.String r6 = "StreamerIcon"
                r8 = 0
                lg.a.C0299a.f(r5, r6, r7, r8, r9, r10)
                long r3 = java.lang.System.currentTimeMillis()
                com.transsion.wrapperad.install.ui.StreamerIconAdView.f70289m = r3
                com.transsion.wrapperad.install.ui.StreamerIconAdView r12 = r11.f70302d
                r12.f70296g = r2
                com.transsion.wrapperad.install.ui.StreamerIconAdView r12 = r11.f70302d
                java.lang.String r12 = r12.f70298i
                com.transsion.wrapperad.install.ui.StreamerIconAdView r0 = r11.f70302d
                com.transsion.wrapperad.install.ui.k r2 = new com.transsion.wrapperad.install.ui.k
                r2.<init>(r0)
                r1.f(r12, r2)
                android.content.Context r12 = r11.f70303e
                boolean r0 = r12 instanceof androidx.appcompat.app.AppCompatActivity
                if (r0 == 0) goto L_0x0091
                androidx.appcompat.app.AppCompatActivity r12 = (androidx.appcompat.app.AppCompatActivity) r12
                goto L_0x0092
            L_0x0091:
                r12 = 0
            L_0x0092:
                if (r12 == 0) goto L_0x00c0
                com.transsion.wrapperad.install.ui.StreamerIconAdView r0 = r11.f70302d
                r0.n(r12)
                goto L_0x00c0
            L_0x009a:
                lg.a$a r1 = lg.a.f27369a
                com.transsion.wrapperad.install.ui.StreamerIconAdView r12 = r11.f70302d
                java.lang.String r12 = r12.getClassTag()
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r12)
                java.lang.String r12 = " --> onWrapperIconReady() --> 数据为空，加载失败"
                r2.append(r12)
                java.lang.String r3 = r2.toString()
                r5 = 4
                r6 = 0
                java.lang.String r2 = "StreamerIcon"
                r4 = 0
                lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
                com.transsion.wrapperad.install.ui.StreamerIconAdView r12 = r11.f70302d
                r12.h(r0)
            L_0x00c0:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.wrapperad.install.ui.StreamerIconAdView.b.w(java.util.List):void");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StreamerIconAdView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public final void e() {
        t1 t1Var = this.f70297h;
        if (t1Var != null) {
            t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
        }
        this.f70297h = null;
    }

    /* access modifiers changed from: private */
    public final void f(Activity activity, boolean z10) {
        e();
        setVisibility(8);
        this.f70294e.I();
        h(true);
        i(activity, z10);
        this.f70293d = null;
    }

    /* access modifiers changed from: private */
    public static final int g(StreamerIconAdView streamerIconAdView) {
        JsonElement jsonElement;
        JsonObject b11 = d.f51562a.b(streamerIconAdView.f70298i);
        if (b11 == null || (jsonElement = b11.get("delayClose")) == null) {
            return 15;
        }
        return jsonElement.getAsInt();
    }

    /* access modifiers changed from: private */
    public final String getClassTag() {
        String simpleName = StreamerIconAdView.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public final int getCountDownSeconds() {
        return ((Number) this.f70300k.getValue()).intValue();
    }

    private final boolean getShowClose() {
        return ((Boolean) this.f70299j.getValue()).booleanValue();
    }

    /* access modifiers changed from: private */
    public final void h(boolean z10) {
        if (this.f70296g) {
            this.f70296g = false;
            ii.b.f61994a.e(this.f70298i, z10);
        }
        setVisibility(8);
    }

    private final void i(Activity activity, boolean z10) {
        Pair pair;
        Pair pair2;
        String packageName;
        String packageName2;
        BiddingWrapperIconBean biddingWrapperIconBean = this.f70293d;
        if (biddingWrapperIconBean != null) {
            int type = biddingWrapperIconBean.getType();
            String str = "";
            if (type == 1) {
                RecommendInfo recommendInfo = biddingWrapperIconBean.getRecommendInfo();
                if (!(recommendInfo == null || (packageName = recommendInfo.getPackageName()) == null)) {
                    str = packageName;
                }
                pair2 = new Pair("ps", str);
            } else if (type != 2) {
                pair = new Pair(str, str);
                String simpleName = activity.getClass().getSimpleName();
                HashMap hashMap = new HashMap();
                hashMap.put("dialog_name", this.f70298i);
                hashMap.put("page_name", simpleName);
                hashMap.put("ad_source", pair.getFirst());
                hashMap.put("package_name", pair.getSecond());
                hashMap.put("is_auto_close", String.valueOf(z10));
                ri.c.f63032a.c(this.f70298i, hashMap, 106, 6);
            } else {
                TAdNativeInfo nativeInfo = biddingWrapperIconBean.getNativeInfo();
                if (!(nativeInfo == null || (packageName2 = nativeInfo.getPackageName()) == null)) {
                    str = packageName2;
                }
                pair2 = new Pair("hisavana", str);
            }
            pair = pair2;
            String simpleName2 = activity.getClass().getSimpleName();
            HashMap hashMap2 = new HashMap();
            hashMap2.put("dialog_name", this.f70298i);
            hashMap2.put("page_name", simpleName2);
            hashMap2.put("ad_source", pair.getFirst());
            hashMap2.put("package_name", pair.getSecond());
            hashMap2.put("is_auto_close", String.valueOf(z10));
            ri.c.f63032a.c(this.f70298i, hashMap2, 106, 6);
        }
    }

    /* JADX WARNING: type inference failed for: r9v11, types: [android.content.Context] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void j(android.app.Activity r9) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            if (r9 == 0) goto L_0x00f5
            boolean r2 = r9.isFinishing()
            if (r2 != 0) goto L_0x00f5
            boolean r2 = r9.isDestroyed()
            if (r2 == 0) goto L_0x0012
            goto L_0x00f5
        L_0x0012:
            android.view.View r2 = r8.f70290a
            if (r2 != 0) goto L_0x0061
            android.content.Context r2 = r8.getContext()
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r2)
            int r3 = com.transsion.wrapperad.R$layout.streamer_icon_ad_container_layout
            android.view.View r2 = r2.inflate(r3, r1)
            r8.f70290a = r2
            r8.addView(r2)
            android.view.View r2 = r8.f70290a
            if (r2 == 0) goto L_0x0036
            int r3 = com.transsion.wrapperad.R$id.iconView
            android.view.View r2 = r2.findViewById(r3)
            com.transsion.ad.bidding.icon.BiddingWrapperIconView r2 = (com.transsion.ad.bidding.icon.BiddingWrapperIconView) r2
            goto L_0x0037
        L_0x0036:
            r2 = r1
        L_0x0037:
            r8.f70291b = r2
            android.view.View r2 = r8.f70290a
            if (r2 == 0) goto L_0x0044
            int r3 = com.transsion.wrapperad.R$id.ivClose
            android.view.View r2 = r2.findViewById(r3)
            goto L_0x0045
        L_0x0044:
            r2 = r1
        L_0x0045:
            r8.f70292c = r2
            if (r2 == 0) goto L_0x0055
            boolean r3 = r8.getShowClose()
            if (r3 == 0) goto L_0x0050
            goto L_0x0052
        L_0x0050:
            r0 = 8
        L_0x0052:
            r2.setVisibility(r0)
        L_0x0055:
            android.view.View r0 = r8.f70292c
            if (r0 == 0) goto L_0x0061
            com.transsion.wrapperad.install.ui.i r2 = new com.transsion.wrapperad.install.ui.i
            r2.<init>(r8, r9)
            r0.setOnClickListener(r2)
        L_0x0061:
            com.transsion.ad.bidding.icon.BiddingWrapperIconBean r9 = r8.f70293d
            if (r9 == 0) goto L_0x00b5
            lg.a$a r2 = lg.a.f27369a
            java.lang.String r0 = r8.getClassTag()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            java.lang.String r0 = " --> showAdView() --> 复用缓存广告，跳过请求"
            r3.append(r0)
            java.lang.String r4 = r3.toString()
            r6 = 4
            r7 = 0
            java.lang.String r3 = "StreamerIcon"
            r5 = 0
            lg.a.C0299a.f(r2, r3, r4, r5, r6, r7)
            com.transsion.ad.bidding.icon.BiddingWrapperIconView r0 = r8.f70291b
            if (r0 == 0) goto L_0x008f
            com.transsion.ad.bidding.icon.BiddingIconAdManager r2 = r8.f70294e
            fy.c r3 = r8.f70295f
            r0.showData(r2, r9, r3)
        L_0x008f:
            long r2 = java.lang.System.currentTimeMillis()
            f70289m = r2
            r9 = 1
            r8.f70296g = r9
            ii.b r9 = ii.b.f61994a
            java.lang.String r0 = r8.f70298i
            com.transsion.wrapperad.install.ui.j r2 = new com.transsion.wrapperad.install.ui.j
            r2.<init>(r8)
            r9.f(r0, r2)
            android.content.Context r9 = r8.getContext()
            boolean r0 = r9 instanceof androidx.appcompat.app.AppCompatActivity
            if (r0 == 0) goto L_0x00af
            r1 = r9
            androidx.appcompat.app.AppCompatActivity r1 = (androidx.appcompat.app.AppCompatActivity) r1
        L_0x00af:
            if (r1 == 0) goto L_0x00b4
            r8.n(r1)
        L_0x00b4:
            return
        L_0x00b5:
            lg.a$a r2 = lg.a.f27369a
            java.lang.String r9 = r8.getClassTag()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r9)
            java.lang.String r9 = " --> showAdView() --> 开始加载广告"
            r0.append(r9)
            java.lang.String r4 = r0.toString()
            r6 = 4
            r7 = 0
            java.lang.String r3 = "StreamerIcon"
            r5 = 0
            lg.a.C0299a.f(r2, r3, r4, r5, r6, r7)
            android.content.Context r9 = r8.getContext()
            boolean r0 = r9 instanceof androidx.appcompat.app.AppCompatActivity
            if (r0 == 0) goto L_0x00df
            androidx.appcompat.app.AppCompatActivity r9 = (androidx.appcompat.app.AppCompatActivity) r9
            goto L_0x00e0
        L_0x00df:
            r9 = r1
        L_0x00e0:
            if (r9 == 0) goto L_0x00f4
            androidx.lifecycle.LifecycleCoroutineScope r2 = androidx.lifecycle.v.a(r9)
            if (r2 == 0) goto L_0x00f4
            com.transsion.wrapperad.install.ui.StreamerIconAdView$showAdView$4 r5 = new com.transsion.wrapperad.install.ui.StreamerIconAdView$showAdView$4
            r5.<init>(r8, r1)
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            kotlinx.coroutines.t1 unused = kotlinx.coroutines.k.d(r2, r3, r4, r5, r6, r7)
        L_0x00f4:
            return
        L_0x00f5:
            ii.b r9 = ii.b.f61994a
            java.lang.String r2 = r8.f70298i
            r3 = 2
            ii.b.d(r9, r2, r0, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.wrapperad.install.ui.StreamerIconAdView.j(android.app.Activity):void");
    }

    /* access modifiers changed from: private */
    public static final void k(StreamerIconAdView streamerIconAdView, Activity activity, View view) {
        a.C0299a aVar = lg.a.f27369a;
        String classTag = streamerIconAdView.getClassTag();
        a.C0299a.f(aVar, "StreamerIcon", classTag + " --> closeView clicked --> 用户手动关闭广告", false, 4, (Object) null);
        streamerIconAdView.e();
        streamerIconAdView.f(activity, false);
    }

    /* access modifiers changed from: private */
    public static final Unit l(StreamerIconAdView streamerIconAdView) {
        a.C0299a aVar = lg.a.f27369a;
        String classTag = streamerIconAdView.getClassTag();
        a.C0299a.f(aVar, "StreamerIcon", classTag + " --> 高优抢占，关闭广告", false, 4, (Object) null);
        streamerIconAdView.e();
        streamerIconAdView.setVisibility(8);
        streamerIconAdView.f70296g = false;
        ii.b.f61994a.e(streamerIconAdView.f70298i, true);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final boolean m(StreamerIconAdView streamerIconAdView) {
        JsonElement jsonElement;
        JsonObject b11 = d.f51562a.b(streamerIconAdView.f70298i);
        if (b11 == null || (jsonElement = b11.get("showClose")) == null) {
            return true;
        }
        return jsonElement.getAsBoolean();
    }

    /* access modifiers changed from: private */
    public final void n(AppCompatActivity appCompatActivity) {
        if (getCountDownSeconds() > 0) {
            t1 t1Var = this.f70297h;
            if (t1Var != null) {
                t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
            }
            this.f70297h = k.d(v.a(appCompatActivity), (CoroutineContext) null, (CoroutineStart) null, new StreamerIconAdView$startCountDownIfNeeded$1(this, appCompatActivity, (Continuation<? super StreamerIconAdView$startCountDownIfNeeded$1>) null), 3, (Object) null);
        }
    }

    private final void o(int i11) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i11;
            setLayoutParams(layoutParams);
        }
    }

    public final void onActivityPause() {
        a.C0299a aVar = lg.a.f27369a;
        String classTag = getClassTag();
        a.C0299a.f(aVar, "StreamerIcon", classTag + " --> onActivityPause", false, 4, (Object) null);
        if (getVisibility() == 0) {
            e();
            setVisibility(8);
            h(true);
        }
    }

    public final void onActivityResume(Activity activity) {
        a.C0299a aVar = lg.a.f27369a;
        String classTag = getClassTag();
        a.C0299a.f(aVar, "StreamerIcon", classTag + " --> onActivityResume", false, 4, (Object) null);
        setVisibility(8);
        if (ii.b.f61994a.a(this.f70298i)) {
            j(activity);
        }
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        int i11 = configuration.orientation;
        if (i11 == 1) {
            a.C0299a aVar = lg.a.f27369a;
            String classTag = getClassTag();
            a.C0299a.f(aVar, "StreamerIcon", classTag + " --> onConfigurationChanged() --> 竖屏 模式", false, 4, (Object) null);
            o(y.e() - (a0.a(12.0f) * 2));
        } else if (i11 == 2) {
            a.C0299a aVar2 = lg.a.f27369a;
            String classTag2 = getClassTag();
            a.C0299a.f(aVar2, "StreamerIcon", classTag2 + " --> onConfigurationChanged() --> 横屏 模式", false, 4, (Object) null);
            o(a0.a(336.0f));
        }
    }

    public final void onDestroy() {
        this.f70294e.I();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StreamerIconAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ StreamerIconAdView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StreamerIconAdView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f70294e = new BiddingIconAdManager();
        this.f70295f = new c(context);
        this.f70298i = "StreamerIconAdScene";
        this.f70299j = LazyKt.b(new g(this));
        this.f70300k = LazyKt.b(new h(this));
        this.f70301l = new b(this, context);
    }
}
