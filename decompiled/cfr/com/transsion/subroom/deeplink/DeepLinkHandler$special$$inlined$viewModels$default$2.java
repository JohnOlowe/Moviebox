/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.deeplink;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class DeepLinkHandler$special$$inlined$viewModels$default$2
extends Lambda
implements Function0 {
    final /* synthetic */ ComponentActivity $this_viewModels;

    public DeepLinkHandler$special$$inlined$viewModels$default$2(ComponentActivity componentActivity) {
        this.$this_viewModels = componentActivity;
        super(0);
    }

    public final x0 invoke() {
        return this.$this_viewModels.getViewModelStore();
    }
}

