package com.transsion.baselib.helper;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
/* synthetic */ class ScreenRotationHelper$orientationListener$2$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    ScreenRotationHelper$orientationListener$2$1(Object obj) {
        super(1, obj, ScreenRotationHelper.class, "autoScreenRotation", "autoScreenRotation(Z)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return Unit.f74408a;
    }

    public final void invoke(boolean z10) {
        ((ScreenRotationHelper) this.receiver).e(z10);
    }
}
