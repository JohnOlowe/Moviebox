/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.layer.local.LocalVideoMiddleLayer;
import kotlin.jvm.functions.Function1;

public final class y0
implements Function1 {
    public final /* synthetic */ LocalVideoMiddleLayer a;

    public /* synthetic */ y0(LocalVideoMiddleLayer localVideoMiddleLayer) {
        this.a = localVideoMiddleLayer;
    }

    public final Object invoke(Object object) {
        LocalVideoMiddleLayer localVideoMiddleLayer = this.a;
        object = (DownloadBean)object;
        return LocalVideoMiddleLayer.r3(localVideoMiddleLayer, (DownloadBean)object);
    }
}

