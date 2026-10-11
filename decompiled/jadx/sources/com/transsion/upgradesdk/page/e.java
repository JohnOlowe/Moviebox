package com.transsion.upgradesdk.page;

import android.os.Bundle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: source */
public final class e extends Lambda implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f68744a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(0);
        this.f68744a = fVar;
    }

    public final Object invoke() {
        boolean z10;
        Bundle arguments = this.f68744a.getArguments();
        if (arguments != null) {
            z10 = arguments.getBoolean("isManualClick");
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
