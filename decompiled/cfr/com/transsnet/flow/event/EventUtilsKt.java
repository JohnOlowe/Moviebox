/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event;

import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.transsnet.flow.event.EventUtilsKt$launchWhenStateAtLeast$1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.t1;

public final class EventUtilsKt {
    public static final t1 launchWhenStateAtLeast(u u8, Lifecycle$State lifecycle$State, Function2 function2) {
        Intrinsics.h(u8, "<this>");
        Intrinsics.h((Object)lifecycle$State, "minState");
        Intrinsics.h(function2, "block");
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(u8);
        EventUtilsKt$launchWhenStateAtLeast$1 eventUtilsKt$launchWhenStateAtLeast$1 = new EventUtilsKt$launchWhenStateAtLeast$1(u8, lifecycle$State, function2, null);
        return i.d(lifecycleCoroutineScope, null, null, eventUtilsKt$launchWhenStateAtLeast$1, 3, null);
    }
}

