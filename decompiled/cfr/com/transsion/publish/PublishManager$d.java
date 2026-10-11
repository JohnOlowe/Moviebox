/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish;

import com.transsion.compressor.image.e;
import com.transsion.publish.PublishManager;
import com.transsion.publish.api.bean.MediaImageEntity;
import java.io.File;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class PublishManager$d
implements e {
    final /* synthetic */ MediaImageEntity a;
    final /* synthetic */ PublishManager b;
    final /* synthetic */ List c;

    PublishManager$d(MediaImageEntity mediaImageEntity, PublishManager publishManager, List list2) {
        this.a = mediaImageEntity;
        this.b = publishManager;
        this.c = list2;
    }

    public void a(String string2) {
        Intrinsics.h(string2, "path");
    }

    public void b(File object, int[] object2, long l8) {
        Intrinsics.h(object, "file");
        Intrinsics.h(object2, "ints");
        a$a a$a = lg.a.a;
        Serializable serializable = new StringBuilder();
        ((StringBuilder)serializable).append("TranCompressor success...file ");
        ((StringBuilder)serializable).append(object);
        String string2 = ((StringBuilder)serializable).toString();
        a$a.f(a$a, "TNPublish", string2, false, 4, null);
        serializable = this.a;
        object = ((File)object).getAbsolutePath();
        Intrinsics.g(object, "getAbsolutePath(...)");
        ((MediaImageEntity)serializable).setUrl((String)object);
        object = this.a;
        serializable = Integer.valueOf(object2[0]);
        ((MediaImageEntity)object).setWidth((Integer)serializable);
        object = this.a;
        object2 = object2[1];
        ((MediaImageEntity)object).setHeight((Integer)object2);
        object = this.a;
        object2 = l8;
        ((MediaImageEntity)object).setSize((Long)object2);
        object = this.b;
        object2 = this.a;
        int n8 = this.c.size();
        PublishManager.access$check((PublishManager)object, (MediaImageEntity)object2, n8);
    }

    public void onError(Throwable object) {
        object = this.b;
        MediaImageEntity mediaImageEntity = this.a;
        int n8 = this.c.size();
        PublishManager.access$check((PublishManager)object, mediaImageEntity, n8);
    }
}

