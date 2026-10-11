/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import android.text.TextUtils;
import androidx.lifecycle.t0;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.moviedetailapi.SubjectType;
import com.transsnet.downloader.bean.HistoricalPlayRecordBean;
import com.transsnet.downloader.viewmodel.a0;
import com.transsnet.downloader.viewmodel.j0;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

public class a
extends t0 {
    private final CopyOnWriteArrayList a;

    public a() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        this.a = copyOnWriteArrayList = new CopyOnWriteArrayList();
    }

    public final DownloadBean b(j0 j02) {
        Object object;
        Object object2 = j02;
        Intrinsics.h(j02, "video");
        a0 a02 = a0.a;
        String string2 = a02.j(j02);
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            object = this.a;
            ((CopyOnWriteArrayList)object).add(j02);
        }
        object = j02.e();
        Object object3 = "";
        Object object4 = object == null ? object3 : object;
        String string3 = j02.e();
        String string4 = j02.d();
        object = j02.e();
        if (object == null) {
            object = object3;
        }
        long l8 = a02.f((String)object);
        String string5 = j02.e();
        Long l9 = j02.a();
        object = j02.e();
        if (object != null) {
            object3 = object;
        }
        long l10 = a02.e((String)object3);
        int n8 = j02.f();
        int n9 = j02.b();
        int n10 = SubjectType.OUTSIDE_FILE.getValue();
        object = object2;
        Long l11 = l8;
        Long l12 = l10;
        object3 = object4;
        object4 = string3;
        string3 = string4;
        string4 = string5;
        object2 = new DownloadBean((String)object3, (String)object4, string3, string2, l11, null, null, string5, l9, l12, 0L, 0, 0, 2, 0L, 0L, 1, 0, 0, 0, 0, 0, 0, n8, n9, 0, 0, null, null, null, null, 0L, 2, 0, null, null, 0L, null, null, 0L, 0, 0L, null, 0, null, null, false, false, n10, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 108789760, -65538, (char)-1, null);
        return object2;
    }

    public final HistoricalPlayRecordBean c(DownloadBean downloadBean) {
        HistoricalPlayRecordBean historicalPlayRecordBean;
        Intrinsics.h(downloadBean, "createDownload");
        Long l8 = downloadBean.getUpdateTimeStamp();
        Object object = downloadBean.getUpdateTimeStamp();
        long l9 = 0L;
        long l10 = object != null ? (Long)object : l9;
        String string2 = TimeUtilKt.m(l10);
        object = a0.a;
        Long l11 = downloadBean.getUpdateTimeStamp();
        if (l11 != null) {
            l9 = l11;
        }
        String string3 = ((a0)object).z(l9);
        object = historicalPlayRecordBean;
        historicalPlayRecordBean = new HistoricalPlayRecordBean(2, l8, string2, string3, null, downloadBean, null, null, null, 448, null);
        return historicalPlayRecordBean;
    }

    public final CopyOnWriteArrayList d() {
        return this.a;
    }
}

