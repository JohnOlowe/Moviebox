package com.transsion.upgradesdk.page;

import android.os.Bundle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: source */
public final class c extends Lambda implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f68742a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(f fVar) {
        super(0);
        this.f68742a = fVar;
    }

    public final Object invoke() {
        Bundle arguments = this.f68742a.getArguments();
        int i11 = 0;
        if (arguments != null) {
            i11 = arguments.getInt("dialogStyle", 0);
        }
        return Integer.valueOf(i11);
    }
}
