package com.transsion.upgradesdk.page;

import android.os.Bundle;
import aw.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: source */
public final class g extends Lambda implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f68758a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(i iVar) {
        super(0);
        this.f68758a = iVar;
    }

    public final Object invoke() {
        Bundle arguments = this.f68758a.getArguments();
        if (arguments != null) {
            int i11 = arguments.getInt("cancelButtonTextColor", 0);
            Integer valueOf = Integer.valueOf(i11);
            if (i11 != 0) {
                return valueOf;
            }
        }
        return null;
    }
}
