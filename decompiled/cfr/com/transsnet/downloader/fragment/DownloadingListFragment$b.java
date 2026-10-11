/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import android.os.Handler;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.adapter.k;
import com.transsnet.downloader.fragment.DownloadingListFragment;
import com.transsnet.downloader.fragment.a6;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import ny.d;

public final class DownloadingListFragment$b
extends d {
    final /* synthetic */ DownloadingListFragment a;

    DownloadingListFragment$b(DownloadingListFragment downloadingListFragment) {
        this.a = downloadingListFragment;
    }

    public static /* synthetic */ void i(DownloadingListFragment downloadingListFragment) {
        DownloadingListFragment$b.j(downloadingListFragment);
    }

    private static final void j(DownloadingListFragment downloadingListFragment) {
        downloadingListFragment.s0().H();
    }

    public void h(DownloadBean object, int n8) {
        Object object2 = "bean";
        Intrinsics.h(object, (String)object2);
        int n9 = 5;
        String string2 = ",resourceId=";
        String string3 = " subjectId=";
        String string4 = ",bean=";
        boolean bl = true;
        if (n8 == n9) {
            object2 = lg.a.a;
            String string5 = this.a.getTAG();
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
            object = DownloadingListFragment.T0(this.a);
            DownloadingListFragment downloadingListFragment = this.a;
            object2 = new a6(downloadingListFragment);
            long l8 = 500L;
            ((Handler)object).postDelayed((Runnable)object2, l8);
        } else {
            String string9;
            String string10;
            String string11;
            object2 = this.a.r0();
            int n10 = -1;
            if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
                boolean bl2;
                object2 = object2.iterator();
                int n11 = 0;
                string11 = null;
                while (bl2 = object2.hasNext()) {
                    string10 = ((DownloadBean)object2.next()).getResourceId();
                    bl2 = Intrinsics.c(string10, string9 = ((DownloadBean)object).getResourceId());
                    if (bl2) {
                        n10 = n11;
                        break;
                    }
                    ++n11;
                }
            }
            if (n10 < 0) {
                object2 = lg.a.a;
                string11 = this.a.getTAG();
                string10 = ((DownloadBean)object).getName();
                string9 = ((DownloadBean)object).getSubjectId();
                object = ((DownloadBean)object).getResourceId();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("onRefresh position=");
                stringBuilder.append(n10);
                stringBuilder.append(",status=");
                stringBuilder.append(n8);
                stringBuilder.append(string4);
                stringBuilder.append(string10);
                stringBuilder.append(string3);
                stringBuilder.append(string9);
                stringBuilder.append(string2);
                stringBuilder.append((String)object);
                object = stringBuilder.toString();
                ((a$a)object2).i(string11, (String)object, bl);
                return;
            }
            k k8 = this.a.r0();
            if (k8 != null) {
                k8.notifyItemChanged(n10, object);
            }
        }
    }
}

