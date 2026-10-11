package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.monopoly.intercept.AdResourceDownloadedHandler;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class e implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f51505a;

    public /* synthetic */ e(Function1 function1) {
        this.f51505a = function1;
    }

    public final Object apply(Object obj) {
        return AdResourceDownloadedHandler.a.f(this.f51505a, obj);
    }
}
