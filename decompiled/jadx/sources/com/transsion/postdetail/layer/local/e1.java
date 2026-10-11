package com.transsion.postdetail.layer.local;

import com.transsion.baselib.db.download.DownloadBean;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class e1 implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LocalVideoMiddleLayer f57921a;

    public /* synthetic */ e1(LocalVideoMiddleLayer localVideoMiddleLayer) {
        this.f57921a = localVideoMiddleLayer;
    }

    public final Object invoke(Object obj, Object obj2) {
        return LocalVideoMiddleLayer.T3(this.f57921a, (DownloadBean) obj, ((Integer) obj2).intValue());
    }
}
