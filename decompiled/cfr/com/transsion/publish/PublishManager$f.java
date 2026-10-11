/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish;

import android.text.TextUtils;
import com.transsion.publish.PublishManager;
import com.transsion.publish.bean.PublishValue;
import com.transsion.upload.bean.UploadTstTokenStorageType;
import cw.a;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

public final class PublishManager$f
implements a {
    final /* synthetic */ PublishManager a;

    PublishManager$f(PublishManager publishManager) {
        this.a = publishManager;
    }

    public void a(String object, long l8, long l9) {
        Intrinsics.h(object, "localFilePath");
        PublishManager publishManager = this.a;
        boolean bl = PublishManager.access$getCancelIng$p(publishManager);
        if (bl) {
            return;
        }
        PublishManager publishManager2 = this.a;
        PublishManager.access$uploadProgress(publishManager2, (String)object, l8, l9);
        ConcurrentHashMap concurrentHashMap = PublishManager.access$getPublishQueue$p(this.a);
        object = (PublishValue)concurrentHashMap.get(object);
        if (object != null) {
            int n8 = 3;
            ((PublishValue)object).setState(n8);
        }
    }

    public void b(String object, String object2, String string2) {
        boolean bl;
        Intrinsics.h(object, "localFilePath");
        Intrinsics.h(object2, "url");
        Intrinsics.h(string2, "bucket");
        Object object3 = this.a;
        boolean bl2 = PublishManager.access$getCancelIng$p((PublishManager)object3);
        if (bl2) {
            return;
        }
        object3 = (PublishValue)PublishManager.access$getPublishQueue$p(this.a).get(object);
        if (object3 != null) {
            ((PublishValue)object3).setUploadUrl((String)object2);
        }
        if ((object = (PublishValue)((ConcurrentHashMap)(object2 = PublishManager.access$getPublishQueue$p(this.a))).get(object)) != null) {
            int n8 = 1;
            ((PublishValue)object).setState(n8);
        }
        if (!(bl = TextUtils.isEmpty(string2))) {
            object = this.a;
            PublishManager.access$setTempBucket$p((PublishManager)object, string2);
        }
        object = ew.a.a;
        object2 = PublishManager.access$getClassTag(this.a);
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" --> bucket = ");
        ((StringBuilder)object3).append(string2);
        object2 = ((StringBuilder)object3).toString();
        ((ew.a)object).a((String)object2);
        PublishManager.access$uploadSuccess(this.a);
    }

    public void c(String object, String object2, String string2, UploadTstTokenStorageType uploadTstTokenStorageType) {
        object2 = this.a;
        int n8 = PublishManager.access$getCancelIng$p((PublishManager)object2);
        if (n8 != 0) {
            return;
        }
        object2 = PublishManager.access$getPublishQueue$p(this.a);
        object = (PublishValue)object2.get(object);
        if (object != null) {
            n8 = 2;
            ((PublishValue)object).setState(n8);
        }
        PublishManager.access$uploadFail(this.a);
    }
}

