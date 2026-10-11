package com.transsion.upgradesdk.page;

import android.os.Bundle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: source */
public final class a extends Lambda implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f68740a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(f fVar) {
        super(0);
        this.f68740a = fVar;
    }

    public final Object invoke() {
        Bundle arguments = this.f68740a.getArguments();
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
