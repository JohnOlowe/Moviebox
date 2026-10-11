/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class DownloadResourcesDetectorViewModel$getDownloadList$1$a
implements c {
    final /* synthetic */ String a;
    final /* synthetic */ DownloadResourcesDetectorViewModel b;

    DownloadResourcesDetectorViewModel$getDownloadList$1$a(String string2, DownloadResourcesDetectorViewModel downloadResourcesDetectorViewModel) {
        this.a = string2;
        this.b = downloadResourcesDetectorViewModel;
    }

    public final Object a(DownloadListBean downloadListBean, Continuation object) {
        int n8;
        Object object2;
        int n9 = 0;
        object = null;
        if (downloadListBean != null) {
            object2 = downloadListBean.getTitle();
        } else {
            n8 = 0;
            object2 = null;
        }
        if ((object2 == null || (n8 = object2.length()) == 0) && downloadListBean != null) {
            object2 = this.a;
            downloadListBean.setTitle((String)object2);
        }
        a$a a$a = lg.a.a;
        if (downloadListBean != null && (object2 = downloadListBean.getItems()) != null) {
            n9 = object2.size();
            object = Boxing.d(n9);
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("getBottomList, on get data , size= ");
        ((StringBuilder)object2).append(object);
        String string2 = ((StringBuilder)object2).toString();
        a$a.f(a$a, "DownloadReDetector", string2, false, 4, null);
        this.b.s().n(downloadListBean);
        return Unit.a;
    }
}

