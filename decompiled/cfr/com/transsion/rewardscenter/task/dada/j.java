/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.dada;

import com.transsion.rewardscenter.task.dada.DadaActivateView;
import com.transsion.rewardscenter.task.dada.DadaActivateView$checkSetDefault$1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

public final class j
implements Function2 {
    public final /* synthetic */ DadaActivateView a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ j(DadaActivateView dadaActivateView, Function1 function1) {
        this.a = dadaActivateView;
        this.b = function1;
    }

    public final Object invoke(Object object, Object object2) {
        DadaActivateView dadaActivateView = this.a;
        Function1 function1 = this.b;
        object = (String)object;
        object2 = (String)object2;
        return DadaActivateView$checkSetDefault$1.a(dadaActivateView, function1, (String)object, (String)object2);
    }
}

