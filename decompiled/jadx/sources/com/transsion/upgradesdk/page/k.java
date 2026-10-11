package com.transsion.upgradesdk.page;

import android.os.Bundle;
import aw.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: source */
public final class k extends Lambda implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f68762a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(i iVar) {
        super(0);
        this.f68762a = iVar;
    }

    public final Object invoke() {
        boolean z10;
        Bundle arguments = this.f68762a.getArguments();
        if (arguments != null) {
            z10 = arguments.getBoolean("isManualClick");
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
