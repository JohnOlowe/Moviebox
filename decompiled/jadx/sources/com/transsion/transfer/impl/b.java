package com.transsion.transfer.impl;

import java.util.List;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class b implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientViewModel f67795a;

    public /* synthetic */ b(ClientViewModel clientViewModel) {
        this.f67795a = clientViewModel;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ClientViewModel.t(this.f67795a, (List) obj, (Exception) obj2);
    }
}
