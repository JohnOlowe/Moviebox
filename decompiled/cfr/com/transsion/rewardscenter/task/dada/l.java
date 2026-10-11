/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.dada;

import com.transsion.rewardscenter.task.dada.DadaActivateView;
import com.transsion.rewardscenter.task.dada.DadaActivateView$handleActionClick$1;
import kotlin.jvm.functions.Function2;

public final class l
implements Function2 {
    public final /* synthetic */ DadaActivateView a;

    public /* synthetic */ l(DadaActivateView dadaActivateView) {
        this.a = dadaActivateView;
    }

    public final Object invoke(Object object, Object object2) {
        DadaActivateView dadaActivateView = this.a;
        object = (String)object;
        object2 = (String)object2;
        return DadaActivateView$handleActionClick$1.d(dadaActivateView, (String)object, (String)object2);
    }
}

