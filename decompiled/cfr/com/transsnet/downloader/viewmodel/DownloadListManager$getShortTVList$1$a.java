/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import androidx.lifecycle.b0;
import com.transsnet.downloader.bean.DownloadListBean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class DownloadListManager$getShortTVList$1$a
implements c {
    final /* synthetic */ String a;
    final /* synthetic */ int b;
    final /* synthetic */ int c;
    final /* synthetic */ b0 d;

    DownloadListManager$getShortTVList$1$a(String string2, int n8, int n9, b0 b02) {
        this.a = string2;
        this.b = n8;
        this.c = n9;
        this.d = b02;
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
        if (downloadListBean != null) {
            n8 = this.b;
            downloadListBean.setEndPosition(n8);
        }
        if (downloadListBean != null) {
            n8 = this.c;
            downloadListBean.setStartPosition(n8);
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
        int n10 = 4;
        String string3 = "DownloadReDetector";
        a$a.f(a$a, string3, string2, false, n10, null);
        object = this.d;
        if (object != null) {
            ((b0)object).n(downloadListBean);
        }
        return Unit.a;
    }
}

