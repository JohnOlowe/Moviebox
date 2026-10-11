/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.tn.lib.widget.TnTextView;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.commercializationapi.IInterceptReportApi;
import com.transsion.memberapi.IMemberApi;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.c;
import com.transsnet.downloader.adapter.d;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.downloader.adapter.u0$a;
import com.transsnet.downloader.adapter.u0$b;
import com.transsnet.downloader.dialog.DownloadTaskControlManagerDialog;
import com.transsnet.downloader.fragment.DownloadPanelFragment;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

public final class DownTitleHolder
extends BaseViewHolder
implements u0 {
    private DownloadPanelFragment a;

    public DownTitleHolder(View view, DownloadPanelFragment downloadPanelFragment) {
        Intrinsics.h(view, "view");
        Intrinsics.h(downloadPanelFragment, "fragment");
        super(view);
        this.a = downloadPanelFragment;
    }

    public static /* synthetic */ CharSequence f(DownTitleHolder downTitleHolder, int n8, a a9) {
        return DownTitleHolder.h(downTitleHolder, n8, a9);
    }

    public static /* synthetic */ void g(boolean bl, boolean bl2, View view) {
        DownTitleHolder.i(bl, bl2, view);
    }

    private static final CharSequence h(DownTitleHolder object, int n8, a object2) {
        String string2 = ((RecyclerView$b0)object).itemView.getResources().getString(n8);
        object = ((RecyclerView$b0)object).itemView.getContext();
        int n9 = R$string.str_count;
        object = ((Context)object).getString(n9);
        Intrinsics.g(object, "getString(...)");
        object2 = ((DownloadBean)object2).getCount();
        n9 = 1;
        Object[] objectArray = new Object[n9];
        objectArray[0] = object2;
        object2 = Arrays.copyOf(objectArray, n9);
        object = String.format((String)object, (Object[])object2);
        Intrinsics.g(object, "format(...)");
        object2 = new StringBuilder();
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(" ");
        ((StringBuilder)object2).append((String)object);
        return ((StringBuilder)object2).toString();
    }

    private static final void i(boolean bl, boolean bl2, View object) {
        object = new DownloadTaskControlManagerDialog(bl, bl2);
        Object object2 = com.blankj.utilcode.util.a.b();
        ((BaseDialog)object).k0((Context)object2, "DownloadTaskControlManagerDialog");
        bl = false;
        object2 = new Object[]{};
        Class<IInterceptReportApi> clazz = IInterceptReportApi.class;
        object2 = (IInterceptReportApi)TheRouter.d(clazz, (Object[])object2);
        if (object2 != null) {
            object2.b();
        }
    }

    public void a(u0$b u0$b) {
        u0$a.b(this, u0$b);
    }

    public void b(int n8, a a9) {
        u0$a.a(this, n8, a9);
    }

    /*
     * WARNING - void declaration
     */
    public void c(int n8, a object) {
        boolean bl = object instanceof DownloadBean;
        if (bl) {
            void var5_11;
            int n9 = R$id.tvTitle;
            Object object2 = (TnTextView)this.getView(n9);
            int n10 = R$id.vTopSpace;
            Object object3 = this.getView(n10);
            Object[] objectArray = object;
            objectArray = (DownloadBean)object;
            int n11 = objectArray.isMore();
            int n12 = 0x41400000;
            float f9 = 12.0f;
            if (n11 != 0) {
                n11 = a0.a(f9);
                n12 = R$string.str_downloading_title;
            } else {
                List list2 = (List)DownloadListManager.m.a().G().f();
                if (list2 != null) {
                    n11 = list2.size();
                } else {
                    n11 = 0;
                    list2 = null;
                }
                if (n11 > 0) {
                    n12 = 0x41000000;
                    f9 = 8.0f;
                }
                n11 = a0.a(f9);
                n12 = R$string.str_downloaded_title;
            }
            ViewGroup.LayoutParams layoutParams = ((View)object3).getLayoutParams();
            layoutParams.height = n11;
            ((View)object3).setLayoutParams(layoutParams);
            int n13 = objectArray.getCount();
            if (n13 > 0) {
                object3 = new c(this, n12, (a)object);
                ((TnTextView)object2).setTextAction((Function0)object3);
            }
            int n14 = R$id.tvManager;
            object = (TextView)this.getView(n14);
            object2 = com.transsnet.downloader.util.d.a;
            object3 = object.getContext();
            Intrinsics.g(object3, "getContext(...)");
            boolean bl2 = ((com.transsnet.downloader.util.d)object2).j((Context)object3);
            objectArray = new Object[]{};
            object3 = (IMemberApi)TheRouter.d(IMemberApi.class, objectArray);
            if (object3 != null) {
                boolean bl3 = object3.B();
            } else {
                boolean bl4 = false;
                object3 = null;
            }
            int n15 = 8;
            if (var5_11 == false && bl2) {
                object.setVisibility(n15);
            } else if (n8 == 0) {
                object.setVisibility(0);
                d d9 = new d(bl2, (boolean)var5_11);
                object.setOnClickListener(d9);
            } else {
                object.setVisibility(n15);
            }
        }
    }
}

