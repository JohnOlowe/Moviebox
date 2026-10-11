/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event;

import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

public final class ObserveEventKt {
    public static final /* synthetic */ t1 observeEvent(u u8, Function1 function1) {
        t0 t02;
        Intrinsics.h(u8, "<this>");
        Intrinsics.h(function1, "onReceived");
        t0 t03 = t02 = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        t03 = (FlowEventBus)t02;
        Intrinsics.n(4, "T");
        String string2 = Object.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        return ((FlowEventBus)t03).observeEvent(u8, string2, lifecycle$State, a22, false, function1);
    }
}

