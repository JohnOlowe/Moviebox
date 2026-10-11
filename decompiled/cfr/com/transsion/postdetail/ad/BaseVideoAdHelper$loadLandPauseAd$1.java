/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ad;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.strategy.d;
import com.transsion.postdetail.ad.BaseVideoAdHelper;
import di.a;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BaseVideoAdHelper$loadLandPauseAd$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function0 $callback;
    final /* synthetic */ Context $ctx;
    final /* synthetic */ Function0 $onFail;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ BaseVideoAdHelper this$0;

    BaseVideoAdHelper$loadLandPauseAd$1(Context context, BaseVideoAdHelper baseVideoAdHelper, String string2, Function0 function0, Function0 function02, Continuation continuation) {
        this.$ctx = context;
        this.this$0 = baseVideoAdHelper;
        this.$sceneId = string2;
        this.$callback = function0;
        this.$onFail = function02;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Context context = this.$ctx;
        BaseVideoAdHelper baseVideoAdHelper = this.this$0;
        String string2 = this.$sceneId;
        Function0 function0 = this.$callback;
        Function0 function02 = this.$onFail;
        object = new BaseVideoAdHelper$loadLandPauseAd$1(context, baseVideoAdHelper, string2, function0, function02, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BaseVideoAdHelper$loadLandPauseAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BaseVideoAdHelper$loadLandPauseAd$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Function0 function0;
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = this.$ctx;
        n8 = object instanceof AppCompatActivity;
        Object object4 = null;
        object = n8 != 0 ? (AppCompatActivity)object : null;
        if (object == null) return Unit.a;
        n8 = ((Activity)object).isDestroyed() ? 1 : 0;
        if (n8 == 0 && (n8 = (int)(((Activity)object).isFinishing() ? 1 : 0)) == 0) {
            object4 = object;
        }
        if (object4 == null) {
            return Unit.a;
        }
        object = this.this$0;
        Object object5 = new BiddingInterstitialManager();
        ((BaseVideoAdHelper)object).s1((BiddingInterstitialManager)object5);
        object = this.this$0.u0();
        if (object != null) {
            object5 = this.$sceneId;
            ((AbsAdBidding)object).O0((String)object5);
        }
        if ((object = this.this$0.u0()) != null) {
            object5 = d.a;
            object2 = this.this$0.i0();
            object5 = ((d)object5).a((String)object2);
            ((AbsAdBidding)object).M0((Map)object5);
        }
        if ((object = this.this$0.u0()) != null) {
            ((AbsAdBidding)object).L0((Context)object4);
        }
        if ((object = this.this$0.u0()) != null) {
            object5 = this.this$0;
            object4 = this.$sceneId;
            object2 = this.$callback;
            function0 = this.$onFail;
            object5 = BaseVideoAdHelper.G((BaseVideoAdHelper)object5, (String)object4, (Function0)object2, function0);
            ((AbsAdBidding)object).N0((a)object5);
        }
        if ((object4 = ((BaseVideoAdHelper)(object = this.this$0)).u0()) == null) return Unit.a;
        this.label = n9;
        object2 = null;
        function0 = null;
        int n10 = 3;
        object = AbsAdBidding.w0((AbsAdBidding)object4, 0, false, this, n10, null);
        if (object != object3) return Unit.a;
        return object3;
    }
}

