/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.spwaitkiller;

import android.content.Context;
import com.transsion.spwaitkiller.SpWaitKiller$Builder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SpWaitKiller$Companion {
    private SpWaitKiller$Companion() {
    }

    public /* synthetic */ SpWaitKiller$Companion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SpWaitKiller$Builder builder(Context context) {
        Intrinsics.h(context, "context");
        SpWaitKiller$Builder spWaitKiller$Builder = new SpWaitKiller$Builder(context);
        return spWaitKiller$Builder;
    }
}

