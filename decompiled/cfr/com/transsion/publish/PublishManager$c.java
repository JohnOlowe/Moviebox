/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish;

import com.transsion.publish.PublishManager;
import com.transsion.publish.api.bean.RequestPostEntity;
import com.transsion.publish.net.PostResuleEntity;
import sg.a;

public final class PublishManager$c
extends a {
    final /* synthetic */ PublishManager d;
    final /* synthetic */ boolean e;
    final /* synthetic */ RequestPostEntity f;

    PublishManager$c(PublishManager publishManager, boolean bl, RequestPostEntity requestPostEntity) {
        this.d = publishManager;
        this.e = bl;
        this.f = requestPostEntity;
    }

    public void a(String string2, String string3) {
        PublishManager publishManager = this.d;
        boolean bl = this.e;
        PublishManager.access$failureCallback(publishManager, string2, string3, bl);
    }

    public void e(PostResuleEntity postResuleEntity) {
        if (postResuleEntity != null) {
            String string2 = this.f.getScore();
            postResuleEntity.setScore(string2);
        }
        PublishManager.access$successCallback(this.d, postResuleEntity);
    }
}

