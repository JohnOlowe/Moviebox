/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.layer.local.LocalVideoMiddleLayer;
import kotlin.jvm.functions.Function2;

public final class e1
implements Function2 {
    public final /* synthetic */ LocalVideoMiddleLayer a;

    public /* synthetic */ e1(LocalVideoMiddleLayer localVideoMiddleLayer) {
        this.a = localVideoMiddleLayer;
    }

    public final Object invoke(Object object, Object object2) {
        LocalVideoMiddleLayer localVideoMiddleLayer = this.a;
        object = (DownloadBean)object;
        int n8 = (Integer)object2;
        return LocalVideoMiddleLayer.s3(localVideoMiddleLayer, (DownloadBean)object, n8);
    }
}

