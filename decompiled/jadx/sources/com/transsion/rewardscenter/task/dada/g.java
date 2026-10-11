package com.transsion.rewardscenter.task.dada;

import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class g implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DadaActivateView f60029a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f60030b;

    public /* synthetic */ g(DadaActivateView dadaActivateView, String str) {
        this.f60029a = dadaActivateView;
        this.f60030b = str;
    }

    public final Object invoke(Object obj) {
        return DadaActivateView.A(this.f60029a, this.f60030b, ((Boolean) obj).booleanValue());
    }
}
