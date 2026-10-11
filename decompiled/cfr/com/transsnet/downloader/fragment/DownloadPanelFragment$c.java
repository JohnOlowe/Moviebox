/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.adapter.DownloadExpandAdapter;
import com.transsnet.downloader.fragment.DownloadPanelFragment;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadListManager$a;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import ny.d;

public final class DownloadPanelFragment$c
extends d {
    final /* synthetic */ DownloadPanelFragment a;

    DownloadPanelFragment$c(DownloadPanelFragment downloadPanelFragment) {
        this.a = downloadPanelFragment;
    }

    public void h(DownloadBean object, int n8) {
        Object object2 = "bean";
        Intrinsics.h(object, (String)object2);
        int n9 = 5;
        String string2 = ",resourceId=";
        String string3 = " subjectId=";
        String string4 = ",bean=";
        String string5 = "download";
        boolean bl = true;
        if (n8 == n9) {
            object2 = lg.a.a;
            String string6 = ((DownloadBean)object).getName();
            String string7 = ((DownloadBean)object).getSubjectId();
            object = ((DownloadBean)object).getResourceId();
            StringBuilder stringBuilder = new StringBuilder();
            String string8 = "onRefresh,getList status=";
            stringBuilder.append(string8);
            stringBuilder.append(n8);
            stringBuilder.append(string4);
            stringBuilder.append(string6);
            stringBuilder.append(string3);
            stringBuilder.append(string7);
            stringBuilder.append(string2);
            stringBuilder.append((String)object);
            object = stringBuilder.toString();
            ((a$a)object2).i(string5, (String)object, bl);
            object = DownloadListManager.m;
            DownloadListManager downloadListManager = ((DownloadListManager$a)object).a();
            boolean bl2 = ((DownloadListManager$a)object).a().V();
            object2 = this.a.S0();
            downloadListManager.H(bl2, bl, (BiddingNativeManager)object2);
            object = DownloadPanelFragment.z0(this.a);
            ((HistoricalPlayRecordViewModel)object).N();
        } else {
            int n10;
            object2 = DownloadListManager.m.a().C();
            Object object3 = ((DownloadBean)object).getResourceId();
            if ((object2 = (Integer)object2.get(object3)) == null || (n10 = ((Integer)object2).intValue()) < 0) {
                object2 = this.a;
                object3 = ((DownloadBean)object).getResourceId();
                n9 = DownloadPanelFragment.B0((DownloadPanelFragment)object2, (String)object3);
                object2 = n9;
            }
            if ((n10 = ((Integer)object2).intValue()) < 0) {
                object3 = lg.a.a;
                String string9 = ((DownloadBean)object).getName();
                String string10 = ((DownloadBean)object).getSubjectId();
                object = ((DownloadBean)object).getResourceId();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onRefresh position=");
                stringBuilder.append(object2);
                stringBuilder.append(",status=");
                stringBuilder.append(n8);
                stringBuilder.append(string4);
                stringBuilder.append(string9);
                stringBuilder.append(string3);
                stringBuilder.append(string10);
                stringBuilder.append(string2);
                stringBuilder.append((String)object);
                object = stringBuilder.toString();
                ((a$a)object3).i(string5, (String)object, bl);
                return;
            }
            DownloadExpandAdapter downloadExpandAdapter = DownloadPanelFragment.x0(this.a);
            if (downloadExpandAdapter != null) {
                n9 = (Integer)object2;
                downloadExpandAdapter.notifyItemChanged(n9, object);
            }
        }
    }
}

