/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event;

import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import kotlin.jvm.internal.Intrinsics;

public final class PostEventKt {
    public static final /* synthetic */ void postEvent(Object object, long l8) {
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        Intrinsics.n(4, "T");
        String string2 = Object.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Intrinsics.e(object);
        flowEventBus.postEvent(string2, object, l8);
    }
}

