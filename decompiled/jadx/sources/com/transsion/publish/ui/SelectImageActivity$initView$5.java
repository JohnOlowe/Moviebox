package com.transsion.publish.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
/* synthetic */ class SelectImageActivity$initView$5 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    SelectImageActivity$initView$5(Object obj) {
        super(1, obj, SelectImageActivity.class, "checkSelectNum", "checkSelectNum(I)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).intValue());
        return Unit.f74408a;
    }

    public final void invoke(int i11) {
        ((SelectImageActivity) this.receiver).z0(i11);
    }
}
