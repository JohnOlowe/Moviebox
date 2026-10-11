/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.dada;

import com.transsion.rewardscenter.task.dada.DadaActivateView;
import com.transsion.rewardscenter.task.dada.DadaActivateView$checkSetDefault$1;
import com.transsion.rewardscenterapi.DaDaInfo;
import kotlin.jvm.functions.Function1;

public final class k
implements Function1 {
    public final /* synthetic */ DadaActivateView a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ k(DadaActivateView dadaActivateView, Function1 function1) {
        this.a = dadaActivateView;
        this.b = function1;
    }

    public final Object invoke(Object object) {
        DadaActivateView dadaActivateView = this.a;
        Function1 function1 = this.b;
        object = (DaDaInfo)object;
        return DadaActivateView$checkSetDefault$1.d(dadaActivateView, function1, (DaDaInfo)object);
    }
}

