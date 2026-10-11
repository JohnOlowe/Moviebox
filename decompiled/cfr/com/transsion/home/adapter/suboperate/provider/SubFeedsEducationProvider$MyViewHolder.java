/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.adapter.suboperate.provider.SubFeedsEducationProvider$MyViewHolder$registerCourse$1;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.enum.HomeTabId$a;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.widget.DownloadView;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import kotlinx.coroutines.y0;

final class SubFeedsEducationProvider$MyViewHolder
extends BaseViewHolder {
    private final int a;
    private t1 b;
    private OperateItem c;

    public SubFeedsEducationProvider$MyViewHolder(int n8, View view) {
        Intrinsics.h(view, "view");
        super(view);
        this.a = n8;
    }

    public static final /* synthetic */ OperateItem f(SubFeedsEducationProvider$MyViewHolder subFeedsEducationProvider$MyViewHolder) {
        return subFeedsEducationProvider$MyViewHolder.c;
    }

    public static final /* synthetic */ void g(SubFeedsEducationProvider$MyViewHolder subFeedsEducationProvider$MyViewHolder) {
        subFeedsEducationProvider$MyViewHolder.k();
    }

    private final void k() {
        int n8;
        int n9;
        Object object = this.c;
        if (object != null && (object = ((OperateItem)object).getFeedsSubject()) != null && (object = ((Subject)object).getSeenStatus()) != null && (n9 = ((Integer)object).intValue()) == (n8 = 1)) {
            n9 = R$id.ll_download;
            object = (DownloadView)this.getViewOrNull(n9);
            if (object != null) {
                ((DownloadView)object).setCourseAdded();
            }
        } else {
            n9 = R$id.ll_download;
            object = (DownloadView)this.getViewOrNull(n9);
            if (object != null) {
                ((DownloadView)object).setAddCourse();
            }
        }
    }

    public final void h() {
        boolean bl;
        Object object = HomeTabId.Companion;
        int n8 = this.a;
        Object object2 = n8;
        boolean bl2 = ((HomeTabId$a)object).h((Integer)object2, bl = true);
        if (!bl2) {
            return;
        }
        object2 = o0.a(y0.b());
        SubFeedsEducationProvider$MyViewHolder$registerCourse$1 subFeedsEducationProvider$MyViewHolder$registerCourse$1 = new SubFeedsEducationProvider$MyViewHolder$registerCourse$1(this, null);
        this.b = object = i.d((n0)object2, null, null, subFeedsEducationProvider$MyViewHolder$registerCourse$1, 3, null);
    }

    public final void i(OperateItem operateItem) {
        Intrinsics.h(operateItem, "item");
        this.c = operateItem;
    }

    public final void j() {
        t1 t12 = this.b;
        if (t12 != null) {
            int n8 = 1;
            t1$a.b(t12, null, n8, null);
        }
        this.b = null;
    }
}

