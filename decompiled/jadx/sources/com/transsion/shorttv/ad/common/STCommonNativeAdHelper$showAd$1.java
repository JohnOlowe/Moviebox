package com.transsion.shorttv.ad.common;

import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import ur.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv.ad.common.STCommonNativeAdHelper$showAd$1", f = "STCommonNativeAdHelper.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class STCommonNativeAdHelper$showAd$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ r $layoutProvider;
    final /* synthetic */ NativeWrapperAdView $nativeAdView;
    final /* synthetic */ Function1<Boolean, Unit> $showCallback;
    int label;
    final /* synthetic */ STCommonNativeAdHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    STCommonNativeAdHelper$showAd$1(STCommonNativeAdHelper sTCommonNativeAdHelper, Function1<? super Boolean, Unit> function1, NativeWrapperAdView nativeWrapperAdView, r rVar, Continuation<? super STCommonNativeAdHelper$showAd$1> continuation) {
        super(2, continuation);
        this.this$0 = sTCommonNativeAdHelper;
        this.$showCallback = function1;
        this.$nativeAdView = nativeWrapperAdView;
        this.$layoutProvider = rVar;
    }

    /* JADX WARNING: type inference failed for: r4v7, types: [android.view.ViewGroup$LayoutParams] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void d(com.transsion.ad.view.native_ad.NativeWrapperAdView r4) {
        /*
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x0016 }
            int r0 = com.transsion.shorttv.R$id.ad_blur_view     // Catch:{ all -> 0x0016 }
            android.view.View r0 = r4.findViewById(r0)     // Catch:{ all -> 0x0016 }
            android.widget.ImageView r0 = (android.widget.ImageView) r0     // Catch:{ all -> 0x0016 }
            if (r0 == 0) goto L_0x0019
            java.lang.String r1 = "#E6000000"
            int r1 = android.graphics.Color.parseColor(r1)     // Catch:{ all -> 0x0016 }
            r0.setBackgroundColor(r1)     // Catch:{ all -> 0x0016 }
            goto L_0x0019
        L_0x0016:
            r4 = move-exception
            goto L_0x008d
        L_0x0019:
            kotlin.sequences.Sequence r4 = androidx.core.view.ViewGroupKt.getChildren(r4)     // Catch:{ all -> 0x0016 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ all -> 0x0016 }
        L_0x0021:
            boolean r0 = r4.hasNext()     // Catch:{ all -> 0x0016 }
            r1 = 0
            if (r0 == 0) goto L_0x0034
            java.lang.Object r0 = r4.next()     // Catch:{ all -> 0x0016 }
            r2 = r0
            android.view.View r2 = (android.view.View) r2     // Catch:{ all -> 0x0016 }
            boolean r2 = r2 instanceof com.hisavana.mediation.ad.TAdNativeView     // Catch:{ all -> 0x0016 }
            if (r2 == 0) goto L_0x0021
            goto L_0x0035
        L_0x0034:
            r0 = r1
        L_0x0035:
            boolean r4 = r0 instanceof android.widget.RelativeLayout     // Catch:{ all -> 0x0016 }
            if (r4 == 0) goto L_0x003c
            android.widget.RelativeLayout r0 = (android.widget.RelativeLayout) r0     // Catch:{ all -> 0x0016 }
            goto L_0x003d
        L_0x003c:
            r0 = r1
        L_0x003d:
            if (r0 == 0) goto L_0x005f
            kotlin.sequences.Sequence r4 = androidx.core.view.ViewGroupKt.getChildren(r0)     // Catch:{ all -> 0x0016 }
            if (r4 == 0) goto L_0x005f
            java.util.Iterator r4 = r4.iterator()     // Catch:{ all -> 0x0016 }
        L_0x0049:
            boolean r2 = r4.hasNext()     // Catch:{ all -> 0x0016 }
            if (r2 == 0) goto L_0x005b
            java.lang.Object r2 = r4.next()     // Catch:{ all -> 0x0016 }
            r3 = r2
            android.view.View r3 = (android.view.View) r3     // Catch:{ all -> 0x0016 }
            boolean r3 = r3 instanceof com.cloud.hisavana.sdk.api.view.TNativeView     // Catch:{ all -> 0x0016 }
            if (r3 == 0) goto L_0x0049
            goto L_0x005c
        L_0x005b:
            r2 = r1
        L_0x005c:
            android.view.View r2 = (android.view.View) r2     // Catch:{ all -> 0x0016 }
            goto L_0x0060
        L_0x005f:
            r2 = r1
        L_0x0060:
            boolean r4 = r2 instanceof android.widget.FrameLayout     // Catch:{ all -> 0x0016 }
            if (r4 == 0) goto L_0x0067
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2     // Catch:{ all -> 0x0016 }
            goto L_0x0068
        L_0x0067:
            r2 = r1
        L_0x0068:
            if (r0 == 0) goto L_0x008c
            if (r2 != 0) goto L_0x006d
            goto L_0x008c
        L_0x006d:
            android.view.ViewGroup$LayoutParams r4 = r2.getLayoutParams()     // Catch:{ all -> 0x0016 }
            boolean r0 = r4 instanceof android.widget.RelativeLayout.LayoutParams     // Catch:{ all -> 0x0016 }
            if (r0 == 0) goto L_0x0078
            r1 = r4
            android.widget.RelativeLayout$LayoutParams r1 = (android.widget.RelativeLayout.LayoutParams) r1     // Catch:{ all -> 0x0016 }
        L_0x0078:
            if (r1 != 0) goto L_0x007b
            return
        L_0x007b:
            r4 = -1
            r1.width = r4     // Catch:{ all -> 0x0016 }
            r1.height = r4     // Catch:{ all -> 0x0016 }
            r2.setLayoutParams(r1)     // Catch:{ all -> 0x0016 }
            r2.requestLayout()     // Catch:{ all -> 0x0016 }
            kotlin.Unit r4 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0016 }
            kotlin.Result.m1constructorimpl(r4)     // Catch:{ all -> 0x0016 }
            goto L_0x0096
        L_0x008c:
            return
        L_0x008d:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            kotlin.Result.m1constructorimpl(r4)
        L_0x0096:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ad.common.STCommonNativeAdHelper$showAd$1.d(com.transsion.ad.view.native_ad.NativeWrapperAdView):void");
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new STCommonNativeAdHelper$showAd$1(this.this$0, this.$showCallback, this.$nativeAdView, this.$layoutProvider, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        String str;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            STCommonNativeAdHelper sTCommonNativeAdHelper = this.this$0;
            Function1<Boolean, Unit> function1 = this.$showCallback;
            NativeWrapperAdView nativeWrapperAdView = this.$nativeAdView;
            r rVar = this.$layoutProvider;
            try {
                Result.Companion companion = Result.Companion;
                a aVar = a.f77324a;
                String o11 = sTCommonNativeAdHelper.o();
                BiddingNativeManager d11 = sTCommonNativeAdHelper.f64897c;
                if (d11 != null) {
                    str = d11.getSceneId();
                } else {
                    str = null;
                }
                aVar.b(o11, "trigger show ad", str);
                sTCommonNativeAdHelper.f64900f = function1;
                sTCommonNativeAdHelper.f64901g = new WeakReference(nativeWrapperAdView);
                nativeWrapperAdView.bindNativeView(sTCommonNativeAdHelper.f64897c, rVar, sTCommonNativeAdHelper.f64898d);
                obj2 = Result.m1constructorimpl(Boxing.a(nativeWrapperAdView.post(new a(nativeWrapperAdView))));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Function1<Boolean, Unit> function12 = this.$showCallback;
            if (!(Result.m4exceptionOrNullimpl(obj2) == null || function12 == null)) {
                function12.invoke(Boxing.a(false));
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((STCommonNativeAdHelper$showAd$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
