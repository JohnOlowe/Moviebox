/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.DownloadManagerApi;
import kotlin.jvm.functions.Function4;

public final class r
implements Function4 {
    public final /* synthetic */ DownloadManagerApi a;
    public final /* synthetic */ FragmentActivity b;
    public final /* synthetic */ String c;

    public /* synthetic */ r(DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String string2) {
        this.a = downloadManagerApi;
        this.b = fragmentActivity;
        this.c = string2;
    }

    public final Object invoke(Object object, Object object2, Object object3, Object object4) {
        DownloadManagerApi downloadManagerApi = this.a;
        FragmentActivity fragmentActivity = this.b;
        String string2 = this.c;
        int n8 = (Integer)object;
        Object object5 = object2;
        object5 = (String)object2;
        Object object6 = object3;
        object6 = (DownloadBean)object3;
        boolean bl = (Boolean)object4;
        return DownloadManagerApi.d(downloadManagerApi, fragmentActivity, string2, n8, (String)object5, (DownloadBean)object6, bl);
    }
}

