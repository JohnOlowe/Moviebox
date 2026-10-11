/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.dada;

import androidx.lifecycle.b0;
import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.task.dada.DadaActivateView;
import com.transsion.rewardscenter.task.dada.DadaTaskState;
import com.transsion.rewardscenter.task.dada.j;
import com.transsion.rewardscenter.task.dada.k;
import com.transsion.rewardscenter.ui.RewardsCenterFragment;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import com.transsion.rewardscenterapi.DaDaInfo;
import java.lang.ref.Reference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import lg.a$a;
import wp.a;

final class DadaActivateView$checkSetDefault$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $onFailure;
    final /* synthetic */ Function1 $onSuccess;
    final /* synthetic */ long $time;
    int label;
    final /* synthetic */ DadaActivateView this$0;

    DadaActivateView$checkSetDefault$1(DadaActivateView dadaActivateView, long l8, Function1 function1, Function1 function12, Continuation continuation) {
        this.this$0 = dadaActivateView;
        this.$time = l8;
        this.$onFailure = function1;
        this.$onSuccess = function12;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(DadaActivateView dadaActivateView, Function1 function1, String string2, String string3) {
        return DadaActivateView$checkSetDefault$1.g(dadaActivateView, function1, string2, string3);
    }

    public static /* synthetic */ Unit d(DadaActivateView dadaActivateView, Function1 function1, DaDaInfo daDaInfo) {
        return DadaActivateView$checkSetDefault$1.h(dadaActivateView, function1, daDaInfo);
    }

    private static final Unit g(DadaActivateView object, Function1 function1, String object2, String string2) {
        if ((object = DadaActivateView.access$getCtxConfig$p((DadaActivateView)object)) != null && (object = ((a)object).c()) != null && (object = ((RewardsCenterModel)object).o()) != null) {
            object2 = Boolean.FALSE;
            ((b0)object).n(object2);
        }
        if (function1 != null) {
            function1.invoke(string2);
        }
        return Unit.a;
    }

    private static final Unit h(DadaActivateView dadaActivateView, Function1 object, DaDaInfo daDaInfo) {
        boolean bl;
        boolean bl2;
        Object object2;
        Object object3 = DadaActivateView.access$getCtxConfig$p(dadaActivateView);
        if (object3 != null && (object3 = ((a)object3).c()) != null && (object3 = ((RewardsCenterModel)object3).o()) != null) {
            object2 = Boolean.FALSE;
            ((b0)object3).n(object2);
        }
        if (object != null) {
            boolean bl3;
            if (daDaInfo != null) {
                bl3 = daDaInfo.isSetDefault();
            } else {
                bl3 = false;
                object3 = null;
            }
            object3 = bl3;
            object.invoke(object3);
        }
        object2 = lg.a.a;
        object = new StringBuilder();
        object3 = "--> checkDadaSetDefault: ";
        ((StringBuilder)object).append((String)object3);
        ((StringBuilder)object).append(daDaInfo);
        String string2 = ((StringBuilder)object).toString();
        int n8 = 4;
        String string3 = "RewardsCenter";
        a$a.f((a$a)object2, string3, string2, false, n8, null);
        if (daDaInfo != null && (bl2 = daDaInfo.isSetDefault()) == (bl = true)) {
            object = DadaTaskState.SET_DEFAULT;
            DadaActivateView.access$setTaskState(dadaActivateView, (DadaTaskState)((Object)object));
        }
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        DadaActivateView dadaActivateView = this.this$0;
        long l8 = this.$time;
        Function1 function1 = this.$onFailure;
        Function1 function12 = this.$onSuccess;
        object = new DadaActivateView$checkSetDefault$1(dadaActivateView, l8, function1, function12, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DadaActivateView$checkSetDefault$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DadaActivateView$checkSetDefault$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block7: {
            int n8;
            Object object2;
            block8: {
                long l8;
                long l9;
                long l10;
                long l11;
                int n9;
                block4: {
                    block5: {
                        block6: {
                            object2 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n8 = 2;
                            n9 = 1;
                            if (n10 == 0) break block4;
                            if (n10 == n9) break block5;
                            if (n10 != n8) break block6;
                            ResultKt.b(object);
                            break block7;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block8;
                }
                ResultKt.b(object);
                object = DadaActivateView.access$getCtxConfig$p(this.this$0);
                if (object != null && (object = ((a)object).a()) != null && (object = (RewardsCenterFragment)((Reference)object).get()) != null) {
                    ((RewardsCenterFragment)object).showLoading();
                }
                if ((l11 = (l10 = (l9 = this.$time) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) > 0) {
                    this.label = n9;
                    object = u0.a(l9, this);
                    if (object == object2) {
                        return object2;
                    }
                }
            }
            object = RewardsCenterApiHelper.a;
            DadaActivateView dadaActivateView = this.this$0;
            Function1 function1 = this.$onFailure;
            j j8 = new j(dadaActivateView, function1);
            dadaActivateView = this.this$0;
            function1 = this.$onSuccess;
            k k8 = new k(dadaActivateView, function1);
            this.label = n8;
            object = ((RewardsCenterApiHelper)object).j(j8, k8, this);
            if (object == object2) {
                return object2;
            }
        }
        return Unit.a;
    }
}

