/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.dada;

import com.transsion.rewardscenter.task.dada.DadaActivateView;
import com.transsion.rewardscenter.task.dada.DadaActivateView$handleActionClick$1;
import com.transsion.rewardscenterapi.TaskRewards;
import kotlin.jvm.functions.Function1;

public final class m
implements Function1 {
    public final /* synthetic */ DadaActivateView a;

    public /* synthetic */ m(DadaActivateView dadaActivateView) {
        this.a = dadaActivateView;
    }

    public final Object invoke(Object object) {
        DadaActivateView dadaActivateView = this.a;
        object = (TaskRewards)object;
        return DadaActivateView$handleActionClick$1.a(dadaActivateView, (TaskRewards)object);
    }
}

