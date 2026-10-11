/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.dada;

import com.transsion.rewardscenter.task.dada.DadaActivateView;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ DadaActivateView a;

    public /* synthetic */ d(DadaActivateView dadaActivateView) {
        this.a = dadaActivateView;
    }

    public final Object invoke(Object object) {
        DadaActivateView dadaActivateView = this.a;
        object = (String)object;
        return DadaActivateView.k(dadaActivateView, (String)object);
    }
}

