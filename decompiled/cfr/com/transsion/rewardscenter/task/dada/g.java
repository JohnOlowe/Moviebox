/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.dada;

import com.transsion.rewardscenter.task.dada.DadaActivateView;
import kotlin.jvm.functions.Function1;

public final class g
implements Function1 {
    public final /* synthetic */ DadaActivateView a;
    public final /* synthetic */ String b;

    public /* synthetic */ g(DadaActivateView dadaActivateView, String string2) {
        this.a = dadaActivateView;
        this.b = string2;
    }

    public final Object invoke(Object object) {
        DadaActivateView dadaActivateView = this.a;
        String string2 = this.b;
        boolean bl = (Boolean)object;
        return DadaActivateView.o(dadaActivateView, string2, bl);
    }
}

