/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.dada;

import android.view.View;
import com.transsion.rewardscenter.task.dada.DadaActivateView;
import kotlin.jvm.functions.Function1;

public final class f
implements Function1 {
    public final /* synthetic */ DadaActivateView a;

    public /* synthetic */ f(DadaActivateView dadaActivateView) {
        this.a = dadaActivateView;
    }

    public final Object invoke(Object object) {
        DadaActivateView dadaActivateView = this.a;
        object = (View)object;
        return DadaActivateView.l(dadaActivateView, (View)object);
    }
}

