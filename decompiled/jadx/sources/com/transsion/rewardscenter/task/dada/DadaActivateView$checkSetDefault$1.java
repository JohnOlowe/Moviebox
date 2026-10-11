package com.transsion.rewardscenter.task.dada;

import androidx.lifecycle.b0;
import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.ui.RewardsCenterFragment;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import com.transsion.rewardscenterapi.DaDaInfo;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import lg.a;
import wp.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.rewardscenter.task.dada.DadaActivateView$checkSetDefault$1", f = "DaDaActivateView.kt", l = {401, 403}, m = "invokeSuspend")
/* compiled from: source */
final class DadaActivateView$checkSetDefault$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<String, Unit> $onFailure;
    final /* synthetic */ Function1<Boolean, Unit> $onSuccess;
    final /* synthetic */ long $time;
    int label;
    final /* synthetic */ DadaActivateView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DadaActivateView$checkSetDefault$1(DadaActivateView dadaActivateView, long j11, Function1<? super String, Unit> function1, Function1<? super Boolean, Unit> function12, Continuation<? super DadaActivateView$checkSetDefault$1> continuation) {
        super(2, continuation);
        this.this$0 = dadaActivateView;
        this.$time = j11;
        this.$onFailure = function1;
        this.$onSuccess = function12;
    }

    /* access modifiers changed from: private */
    public static final Unit g(DadaActivateView dadaActivateView, Function1 function1, String str, String str2) {
        RewardsCenterModel c11;
        b0 o11;
        a access$getCtxConfig$p = dadaActivateView.f60012b;
        if (!(access$getCtxConfig$p == null || (c11 = access$getCtxConfig$p.c()) == null || (o11 = c11.o()) == null)) {
            o11.n(Boolean.FALSE);
        }
        if (function1 != null) {
            function1.invoke(str2);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit h(DadaActivateView dadaActivateView, Function1 function1, DaDaInfo daDaInfo) {
        boolean z10;
        RewardsCenterModel c11;
        b0 o11;
        a access$getCtxConfig$p = dadaActivateView.f60012b;
        if (!(access$getCtxConfig$p == null || (c11 = access$getCtxConfig$p.c()) == null || (o11 = c11.o()) == null)) {
            o11.n(Boolean.FALSE);
        }
        if (function1 != null) {
            if (daDaInfo != null) {
                z10 = daDaInfo.isSetDefault();
            } else {
                z10 = false;
            }
            function1.invoke(Boolean.valueOf(z10));
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "RewardsCenter", "--> checkDadaSetDefault: " + daDaInfo, false, 4, (Object) null);
        if (daDaInfo != null && daDaInfo.isSetDefault()) {
            dadaActivateView.setTaskState(DadaTaskState.SET_DEFAULT);
        }
        return Unit.f74408a;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DadaActivateView$checkSetDefault$1(this.this$0, this.$time, this.$onFailure, this.$onSuccess, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        WeakReference a11;
        RewardsCenterFragment rewardsCenterFragment;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            wp.a access$getCtxConfig$p = this.this$0.f60012b;
            if (!(access$getCtxConfig$p == null || (a11 = access$getCtxConfig$p.a()) == null || (rewardsCenterFragment = (RewardsCenterFragment) a11.get()) == null)) {
                rewardsCenterFragment.showLoading();
            }
            long j11 = this.$time;
            if (j11 > 0) {
                this.label = 1;
                if (u0.a(j11, this) == f11) {
                    return f11;
                }
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else if (i11 == 2) {
            ResultKt.b(obj);
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        RewardsCenterApiHelper rewardsCenterApiHelper = RewardsCenterApiHelper.f60147a;
        j jVar = new j(this.this$0, this.$onFailure);
        k kVar = new k(this.this$0, this.$onSuccess);
        this.label = 2;
        if (rewardsCenterApiHelper.j(jVar, kVar, this) == f11) {
            return f11;
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DadaActivateView$checkSetDefault$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
