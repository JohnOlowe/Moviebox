/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.dada;

import com.transsion.rewardscenter.task.dada.DadaActivateView;
import com.transsion.rewardscenter.task.dada.DadaActivateView$handleActionClick$2;
import com.transsion.rewardscenterapi.TaskRewards;
import kotlin.jvm.functions.Function1;

public final class o
implements Function1 {
    public final /* synthetic */ DadaActivateView a;

    public /* synthetic */ o(DadaActivateView dadaActivateView) {
        this.a = dadaActivateView;
    }

    public final Object invoke(Object object) {
        DadaActivateView dadaActivateView = this.a;
        object = (TaskRewards)object;
        return DadaActivateView$handleActionClick$2.d(dadaActivateView, (TaskRewards)object);
    }
}

