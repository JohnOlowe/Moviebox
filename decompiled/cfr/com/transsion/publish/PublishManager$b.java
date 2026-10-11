/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish;

import com.transsion.publish.PublishManager;
import com.transsion.publish.net.PostResuleEntity;
import sg.a;

public final class PublishManager$b
extends a {
    final /* synthetic */ PublishManager d;
    final /* synthetic */ boolean e;

    PublishManager$b(PublishManager publishManager, boolean bl) {
        this.d = publishManager;
        this.e = bl;
    }

    public void a(String string2, String string3) {
        PublishManager publishManager = this.d;
        boolean bl = this.e;
        PublishManager.access$failureCallback(publishManager, string2, string3, bl);
    }

    public void e(PostResuleEntity postResuleEntity) {
        PublishManager.access$successCallback(this.d, postResuleEntity);
    }
}

