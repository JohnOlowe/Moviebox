/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import com.transsion.baseui.widget.ResourcesRequestView;

public final class h
implements Runnable {
    public final /* synthetic */ ResourcesRequestView a;

    public /* synthetic */ h(ResourcesRequestView resourcesRequestView) {
        this.a = resourcesRequestView;
    }

    public final void run() {
        ResourcesRequestView.a(this.a);
    }
}

