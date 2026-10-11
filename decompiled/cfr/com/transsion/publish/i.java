/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish;

import android.content.Context;
import com.transsion.publish.PublishManager;

public final class i
implements Runnable {
    public final /* synthetic */ PublishManager a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ i(PublishManager publishManager, Context context, boolean bl) {
        this.a = publishManager;
        this.b = context;
        this.c = bl;
    }

    public final void run() {
        PublishManager publishManager = this.a;
        Context context = this.b;
        boolean bl = this.c;
        PublishManager.b(publishManager, context, bl);
    }
}

