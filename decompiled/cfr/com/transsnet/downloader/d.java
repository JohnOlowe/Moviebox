/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader;

import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.DownloadManagerApi;
import kotlin.jvm.functions.Function4;

public final class d
implements Function4 {
    public final /* synthetic */ Function4 a;
    public final /* synthetic */ DownloadManagerApi b;
    public final /* synthetic */ FragmentActivity c;
    public final /* synthetic */ String d;

    public /* synthetic */ d(Function4 function4, DownloadManagerApi downloadManagerApi, FragmentActivity fragmentActivity, String string2) {
        this.a = function4;
        this.b = downloadManagerApi;
        this.c = fragmentActivity;
        this.d = string2;
    }

    public final Object invoke(Object object, Object object2, Object object3, Object object4) {
        Function4 function4 = this.a;
        DownloadManagerApi downloadManagerApi = this.b;
        FragmentActivity fragmentActivity = this.c;
        String string2 = this.d;
        int n8 = (Integer)object;
        Object object5 = object2;
        object5 = (String)object2;
        Object object6 = object3;
        object6 = (DownloadBean)object3;
        boolean bl = (Boolean)object4;
        return DownloadManagerApi.k(function4, downloadManagerApi, fragmentActivity, string2, n8, (String)object5, (DownloadBean)object6, bl);
    }
}

