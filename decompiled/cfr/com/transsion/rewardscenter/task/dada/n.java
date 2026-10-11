/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.dada;

import com.transsion.rewardscenter.task.dada.DadaActivateView;
import com.transsion.rewardscenter.task.dada.DadaActivateView$handleActionClick$2;
import kotlin.jvm.functions.Function2;

public final class n
implements Function2 {
    public final /* synthetic */ DadaActivateView a;

    public /* synthetic */ n(DadaActivateView dadaActivateView) {
        this.a = dadaActivateView;
    }

    public final Object invoke(Object object, Object object2) {
        DadaActivateView dadaActivateView = this.a;
        object = (String)object;
        object2 = (String)object2;
        return DadaActivateView$handleActionClick$2.a(dadaActivateView, (String)object, (String)object2);
    }
}

