package com.transsion.ad.monopoly.intercept;

import java.util.function.Function;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class i implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f51506a;

    public /* synthetic */ i(Function1 function1) {
        this.f51506a = function1;
    }

    public final Object apply(Object obj) {
        return BaseAdSceneCtxExprHandler.p(this.f51506a, obj);
    }
}
