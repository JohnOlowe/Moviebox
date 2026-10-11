/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.activity;

import androidx.activity.ComponentActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import p1.a;

public final class PostDetailVideoActivity$special$$inlined$viewModels$default$3
extends Lambda
implements Function0 {
    final /* synthetic */ Function0 $extrasProducer;
    final /* synthetic */ ComponentActivity $this_viewModels;

    public PostDetailVideoActivity$special$$inlined$viewModels$default$3(Function0 function0, ComponentActivity componentActivity) {
        this.$extrasProducer = function0;
        this.$this_viewModels = componentActivity;
        super(0);
    }

    public final a invoke() {
        Object object = this.$extrasProducer;
        if (object == null || (object = (a)object.invoke()) == null) {
            object = this.$this_viewModels.getDefaultViewModelCreationExtras();
        }
        return object;
    }
}

