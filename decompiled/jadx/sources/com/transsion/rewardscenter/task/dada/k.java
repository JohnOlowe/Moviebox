package com.transsion.rewardscenter.task.dada;

import com.transsion.rewardscenterapi.DaDaInfo;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class k implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DadaActivateView f60034a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f60035b;

    public /* synthetic */ k(DadaActivateView dadaActivateView, Function1 function1) {
        this.f60034a = dadaActivateView;
        this.f60035b = function1;
    }

    public final Object invoke(Object obj) {
        return DadaActivateView$checkSetDefault$1.h(this.f60034a, this.f60035b, (DaDaInfo) obj);
    }
}
