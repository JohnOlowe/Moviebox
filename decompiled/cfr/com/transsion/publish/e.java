/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish;

import com.transsion.publish.PublishManager;

public final class e
implements Runnable {
    public final /* synthetic */ PublishManager a;

    public /* synthetic */ e(PublishManager publishManager) {
        this.a = publishManager;
    }

    public final void run() {
        PublishManager.a(this.a);
    }
}

