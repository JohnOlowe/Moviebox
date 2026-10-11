/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.util.i;
import com.transsion.postdetail.layer.a;
import com.transsion.postdetail.layer.listener.LayerFlag;
import com.transsion.postdetail.layer.local.c0;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import kotlin.jvm.internal.Intrinsics;
import ny.d;

public final class LocalVideoDetailFragment$b
extends d {
    final /* synthetic */ LocalVideoDetailFragment a;

    LocalVideoDetailFragment$b(LocalVideoDetailFragment localVideoDetailFragment) {
        this.a = localVideoDetailFragment;
    }

    public void h(DownloadBean downloadBean, int n8) {
        long l8;
        long l9;
        long l10;
        int n9;
        Intrinsics.h(downloadBean, "bean");
        Object object = LocalVideoDetailFragment.U0(this.a);
        Object object2 = LayerFlag.DOWNLOAD_CALLBACK;
        int n10 = 1;
        Object object3 = new Object[n10];
        object3[0] = downloadBean;
        ((a)object).h((LayerFlag)((Object)object2), (Object[])object3);
        object = LocalVideoDetailFragment.b1(this.a);
        object2 = downloadBean.getResourceId();
        n8 = Intrinsics.c(object, object2) ? 1 : 0;
        if (n8 == 0) {
            return;
        }
        n8 = downloadBean.getStatus();
        if (n8 == (n9 = 6) && (object = LocalVideoDetailFragment.W0(this.a)) != null) {
            object2 = downloadBean.getException();
            if (object2 != null) {
                object2 = ((Throwable)object2).getMessage();
            } else {
                n9 = 0;
                object2 = null;
            }
            ((c0)object).H(n10, (String)object2);
        }
        if ((object = downloadBean.getSize()) != null && (n8 = (int)((l10 = (l9 = (object = downloadBean.getSize()) != null ? (Long)object : l8) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1))) > 0) {
            object = this.a;
            LocalVideoDetailFragment.x1((LocalVideoDetailFragment)object, downloadBean);
            n8 = downloadBean.getStatus();
            n9 = 2;
            int n11 = 5;
            if (n8 == n9 || (n8 = downloadBean.getStatus()) == n11) {
                LocalVideoDetailFragment.p1(this.a, downloadBean);
                object = LocalVideoDetailFragment.U0(this.a);
                object2 = LayerFlag.DOWNLOAD_SPEED;
                int n12 = downloadBean.getStatus();
                if (n12 == n11) {
                    object3 = "";
                } else {
                    object3 = i.a;
                    l8 = downloadBean.getProgress();
                    object3 = ((i)object3).a(l8);
                }
                Object[] objectArray = new Object[n10];
                objectArray[0] = object3;
                ((a)object).h((LayerFlag)((Object)object2), objectArray);
                object = this.a;
                LocalVideoDetailFragment.y1((LocalVideoDetailFragment)object, downloadBean, false);
            }
        }
    }
}

