/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import my.b;

public final class q
extends BaseItemProvider {
    private final String e;

    public q() {
        Object object = Utils.a();
        int n8 = R$string.available;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        this.e = object;
    }

    private final void A(BaseViewHolder baseViewHolder, boolean bl) {
        int n8 = R$id.iv_sdcard_check;
        ((ImageView)baseViewHolder.getView(n8)).setSelected(bl);
    }

    public int l() {
        return 3;
    }

    public int m() {
        return R$layout.item_download_res_path_sdcard;
    }

    public void y(BaseViewHolder baseViewHolder, b b9) {
        String string2;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(b9, "item");
        int n8 = R$id.tv_sd_title;
        Object object = (TextView)baseViewHolder.getView(n8);
        Object object2 = new StringBuilder();
        CharSequence charSequence = b9.d();
        ((StringBuilder)object2).append((String)charSequence);
        charSequence = b9.c();
        ((StringBuilder)object2).append((String)charSequence);
        object2 = ((StringBuilder)object2).toString();
        ((TextView)object).setText((CharSequence)object2);
        object = ((Context)Utils.a()).getResources();
        long l8 = b9.a();
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        l10 = l10 <= 0 ? (long)R$color.error_50 : (long)R$color.text_02;
        n8 = ((Resources)object).getColor((int)l10);
        l10 = R$id.tv_sd_size;
        object2 = (TextView)baseViewHolder.getView((int)l10);
        charSequence = new StringBuilder();
        long l11 = b9.a();
        long l12 = l11 == l9 ? 0 : (l11 < l9 ? -1 : 1);
        if (l12 <= 0) {
            string2 = "0Mb";
        } else {
            l9 = b9.a();
            int n9 = 2;
            string2 = oh.b.a(l9, n9);
        }
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append(" ");
        string2 = this.e;
        ((StringBuilder)charSequence).append(string2);
        charSequence = ((StringBuilder)charSequence).toString();
        ((TextView)object2).setText(charSequence);
        ((TextView)object2).setTextColor(n8);
        n8 = R$id.iv_sdcard_check;
        object = (ImageView)baseViewHolder.getView(n8);
        l10 = (long)b9.f();
        ((ImageView)object).setSelected((boolean)l10);
        boolean bl = b9.f();
        this.A(baseViewHolder, bl);
    }

    public void z(BaseViewHolder baseViewHolder, b object, List list2) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(object, "item");
        String string2 = "payloads";
        Intrinsics.h(list2, string2);
        super.f(baseViewHolder, object, list2);
        boolean bl = list2.isEmpty();
        if (bl) {
            return;
        }
        int n8 = list2.size() + -1;
        object = list2.get(n8);
        boolean bl2 = object instanceof Boolean;
        if (bl2) {
            object = (Boolean)object;
            boolean bl3 = (Boolean)object;
            this.A(baseViewHolder, bl3);
        }
    }
}

