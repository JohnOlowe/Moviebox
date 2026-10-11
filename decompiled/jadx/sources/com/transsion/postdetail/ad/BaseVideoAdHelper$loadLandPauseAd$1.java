package com.transsion.postdetail.ad;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.strategy.d;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.ad.BaseVideoAdHelper$loadLandPauseAd$1", f = "BaseVideoAdHelper.kt", l = {292}, m = "invokeSuspend")
/* compiled from: source */
final class BaseVideoAdHelper$loadLandPauseAd$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ Function0<Unit> $onFail;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ BaseVideoAdHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BaseVideoAdHelper$loadLandPauseAd$1(Context context, BaseVideoAdHelper baseVideoAdHelper, String str, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super BaseVideoAdHelper$loadLandPauseAd$1> continuation) {
        super(2, continuation);
        this.$ctx = context;
        this.this$0 = baseVideoAdHelper;
        this.$sceneId = str;
        this.$callback = function0;
        this.$onFail = function02;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseVideoAdHelper$loadLandPauseAd$1(this.$ctx, this.this$0, this.$sceneId, this.$callback, this.$onFail, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        AppCompatActivity appCompatActivity;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            Context context = this.$ctx;
            AppCompatActivity appCompatActivity2 = null;
            if (context instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) context;
            } else {
                appCompatActivity = null;
            }
            if (appCompatActivity != null) {
                if (!appCompatActivity.isDestroyed() && !appCompatActivity.isFinishing()) {
                    appCompatActivity2 = appCompatActivity;
                }
                if (appCompatActivity2 != null) {
                    this.this$0.s1(new BiddingInterstitialManager());
                    BiddingInterstitialManager u02 = this.this$0.u0();
                    if (u02 != null) {
                        u02.O0(this.$sceneId);
                    }
                    BiddingInterstitialManager u03 = this.this$0.u0();
                    if (u03 != null) {
                        u03.M0(d.f51589a.a(this.this$0.i0()));
                    }
                    BiddingInterstitialManager u04 = this.this$0.u0();
                    if (u04 != null) {
                        u04.L0(appCompatActivity2);
                    }
                    BiddingInterstitialManager u05 = this.this$0.u0();
                    if (u05 != null) {
                        u05.N0(this.this$0.g2(this.$sceneId, this.$callback, this.$onFail));
                    }
                    BiddingInterstitialManager u06 = this.this$0.u0();
                    if (u06 != null) {
                        this.label = 1;
                        if (AbsAdBidding.w0(u06, 0, false, this, 3, (Object) null) == f11) {
                            return f11;
                        }
                    }
                }
            }
            return Unit.f74408a;
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((BaseVideoAdHelper$loadLandPauseAd$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
