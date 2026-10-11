/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$mipmap;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.adapter.b;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.downloader.adapter.u0$a;
import com.transsnet.downloader.adapter.u0$b;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadListManager$a;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

public final class DownHideMoreHolder
extends BaseViewHolder
implements u0 {
    private final View a;
    private final BiddingNativeManager b;

    public DownHideMoreHolder(View view, BiddingNativeManager biddingNativeManager) {
        Intrinsics.h(view, "view");
        super(view);
        this.a = view;
        this.b = biddingNativeManager;
    }

    public static /* synthetic */ void f(DownHideMoreHolder downHideMoreHolder, View view) {
        DownHideMoreHolder.g(downHideMoreHolder, view);
    }

    private static final void g(DownHideMoreHolder downHideMoreHolder, View object) {
        object = DownloadListManager.m;
        DownloadListManager downloadListManager = ((DownloadListManager$a)object).a();
        boolean bl = ((DownloadListManager$a)object).a().V() ^ true;
        BiddingNativeManager biddingNativeManager = downHideMoreHolder.b;
        DownloadListManager.I(downloadListManager, bl, false, biddingNativeManager, 2, null);
    }

    public void a(u0$b u0$b) {
        u0$a.b(this, u0$b);
    }

    public void b(int n8, a a9) {
        u0$a.a(this, n8, a9);
    }

    public void c(int n8, a object) {
        n8 = object instanceof DownloadBean;
        if (n8 != 0) {
            n8 = R$id.tv_title;
            Object object2 = (TextView)this.getView(n8);
            int n9 = R$id.iv_hide_more;
            ImageView imageView = (ImageView)this.getView(n9);
            object = (DownloadBean)object;
            String string2 = ((DownloadBean)object).getName();
            ((TextView)object2).setText(string2);
            n8 = ((DownloadBean)object).isMore() ? 1 : 0;
            if (n8 != 0) {
                object2 = imageView.getContext();
                int n10 = R$mipmap.libui_ic_down_more;
                object2 = androidx.core.content.b.getDrawable((Context)object2, n10);
            } else {
                object2 = imageView.getContext();
                int n11 = R$mipmap.libui_ic_up_hide;
                object2 = androidx.core.content.b.getDrawable((Context)object2, n11);
            }
            imageView.setImageDrawable((Drawable)object2);
            object2 = this.a;
            object = new b(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
    }
}

