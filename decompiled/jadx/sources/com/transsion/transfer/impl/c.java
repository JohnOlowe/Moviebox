package com.transsion.transfer.impl;

import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class c implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientViewModel f67797a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function2 f67798b;

    public /* synthetic */ c(ClientViewModel clientViewModel, Function2 function2) {
        this.f67797a = clientViewModel;
        this.f67798b = function2;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ClientViewModel.l(this.f67797a, this.f67798b, ((Boolean) obj).booleanValue(), (String) obj2);
    }
}
