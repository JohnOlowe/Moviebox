/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.View;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.view.ImmVideoItemView;
import com.transsion.postdetail.ui.view.r;
import kotlin.jvm.internal.Intrinsics;
import lj.m0;

public final class ImmVideoItemView$b
implements m0 {
    final /* synthetic */ ImmVideoItemView a;

    ImmVideoItemView$b(ImmVideoItemView immVideoItemView) {
        this.a = immVideoItemView;
    }

    public static /* synthetic */ void h(ImmVideoItemView immVideoItemView) {
        ImmVideoItemView$b.j(immVideoItemView);
    }

    private final void i(DownloadBean object) {
        block5: {
            Object object2;
            block4: {
                boolean bl;
                object2 = ((DownloadBean)object).getPostId();
                Object object3 = ImmVideoItemView.access$getData$p(this.a);
                String string2 = null;
                boolean bl2 = Intrinsics.c(object2, object3 = object3 != null ? ((PostSubjectItem)object3).getPostId() : null);
                if (bl2) break block4;
                object = ((DownloadBean)object).getResourceId();
                object2 = ImmVideoItemView.access$getData$p(this.a);
                if (object2 != null) {
                    string2 = ((PostSubjectItem)object2).getPostId();
                }
                if (!(bl = Intrinsics.c(object, string2))) break block5;
            }
            object = this.a;
            object2 = new r((ImmVideoItemView)object);
            ((View)object).post((Runnable)object2);
        }
    }

    private static final void j(ImmVideoItemView immVideoItemView) {
        ImmVideoItemView.access$updateSaveIconStatus(immVideoItemView);
    }

    public void a(DownloadBean downloadBean, DownloadException downloadException) {
        Intrinsics.h(downloadBean, "bean");
        this.i(downloadBean);
    }

    public void b(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "bean");
        this.i(downloadBean);
    }

    public void c(DownloadBean downloadBean, long l8, long l9) {
        Intrinsics.h(downloadBean, "bean");
        this.i(downloadBean);
    }

    public void d(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "bean");
        this.i(downloadBean);
    }

    public void e(DownloadBean downloadBean, String string2) {
        Intrinsics.h(downloadBean, "bean");
        this.i(downloadBean);
    }

    public void f(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "bean");
        this.i(downloadBean);
    }

    public void g(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "bean");
        this.i(downloadBean);
    }
}

