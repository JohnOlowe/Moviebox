/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.activity;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.v0$c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class DownloadPanelActivity$onCreate$$inlined$viewModels$default$1
extends Lambda
implements Function0 {
    final /* synthetic */ ComponentActivity $this_viewModels;

    public DownloadPanelActivity$onCreate$$inlined$viewModels$default$1(ComponentActivity componentActivity) {
        this.$this_viewModels = componentActivity;
        super(0);
    }

    public final v0$c invoke() {
        return this.$this_viewModels.getDefaultViewModelProviderFactory();
    }
}

