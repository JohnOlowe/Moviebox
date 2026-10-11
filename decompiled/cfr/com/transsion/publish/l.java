/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish;

import android.content.Intent;
import com.transsion.publish.PublishService;

public final class l
implements Runnable {
    public final /* synthetic */ PublishService a;
    public final /* synthetic */ Intent b;

    public /* synthetic */ l(PublishService publishService, Intent intent) {
        this.a = publishService;
        this.b = intent;
    }

    public final void run() {
        PublishService publishService = this.a;
        Intent intent = this.b;
        PublishService.a(publishService, intent);
    }
}

