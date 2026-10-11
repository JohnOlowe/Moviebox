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

public final class o
extends BaseItemProvider {
    private final boolean e;
    private final String f;

    public o(boolean bl) {
        this.e = bl;
        Object object = Utils.a();
        int n8 = R$string.available;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        this.f = object;
    }

    private final void A(BaseViewHolder baseViewHolder, boolean bl) {
        int n8 = R$id.iv_album_check;
        ((ImageView)baseViewHolder.getView(n8)).setSelected(bl);
    }

    public int l() {
        return 2;
    }

    public int m() {
        int n8 = this.e;
        n8 = n8 != 0 ? R$layout.item_download_res_path_phone_storage_album_save : R$layout.item_download_res_path_phone_storage_album;
        return n8;
    }

    public void y(BaseViewHolder baseViewHolder, b b9) {
        Intrinsics.h(baseViewHolder, "helper");
        Object object = "item";
        Intrinsics.h(b9, (String)object);
        int n8 = this.e;
        if (n8 != 0) {
            String string2;
            long l8;
            object = ((Context)Utils.a()).getResources();
            long l9 = b9.a();
            long l10 = l9 - (l8 = 0L);
            long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            l11 = l11 <= 0 ? (long)R$color.error_50 : (long)R$color.text_02;
            n8 = ((Resources)object).getColor((int)l11);
            l11 = R$id.tv_phone_storage_available_size;
            TextView textView = (TextView)baseViewHolder.getView((int)l11);
            CharSequence charSequence = new StringBuilder();
            long l12 = b9.a();
            long l13 = l12 - l8;
            long l14 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
            if (l14 <= 0) {
                string2 = "0Mb";
            } else {
                l8 = b9.a();
                int n9 = 2;
                string2 = oh.b.a(l8, n9);
            }
            charSequence.append(string2);
            charSequence.append(" ");
            string2 = this.f;
            charSequence.append(string2);
            charSequence = charSequence.toString();
            textView.setText(charSequence);
            textView.setTextColor(n8);
        }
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

