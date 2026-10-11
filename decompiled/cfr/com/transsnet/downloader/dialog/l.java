/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.b;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$drawable;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import dk.a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class l
extends BaseQuickAdapter {
    private String F;
    private String G;
    private int H;
    private int I;

    public l(List object) {
        int n8;
        Intrinsics.h(object, "dataList");
        int n9 = R$layout.adapter_download_more_dialog_item;
        super(n9, (List)object);
        object = Utils.a();
        n9 = R$string.delete;
        object = ((Context)object).getString(n9);
        String string2 = "getString(...)";
        Intrinsics.g(object, string2);
        this.F = object;
        object = Utils.a();
        int n10 = R$string.download_save_to_my_phone;
        object = ((Context)object).getString(n10);
        Intrinsics.g(object, string2);
        this.G = object;
        object = Utils.a();
        n9 = R$color.error_50;
        this.H = n8 = b.getColor((Context)object, n9);
        object = Utils.a();
        n9 = R$color.color_FFDFB0;
        this.I = n8 = b.getColor((Context)object, n9);
    }

    protected void B1(BaseViewHolder object, String object2) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        int n8 = R$id.tv_title;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        ((TextView)object).setText((CharSequence)object2);
        String string2 = this.F;
        n8 = Intrinsics.c(object2, string2) ? 1 : 0;
        if (n8 != 0) {
            int n9 = this.H;
            ((TextView)object).setTextColor(n9);
        } else {
            string2 = this.G;
            int n10 = Intrinsics.c(object2, string2);
            if (n10 != 0) {
                n10 = this.I;
                ((TextView)object).setTextColor(n10);
                object2 = Utils.a();
                n8 = R$drawable.icon_download_dialog_premium;
                object2 = b.getDrawable((Context)object2, n8);
                if (object2 != null) {
                    n8 = 16;
                    int n11 = a.b(n8);
                    n8 = a.b(n8);
                    ((Drawable)object2).setBounds(0, 0, n11, n8);
                }
                n8 = 0;
                ((TextView)object).setCompoundDrawablesRelative((Drawable)object2, null, null, null);
                n10 = a.b(6);
                ((TextView)object).setCompoundDrawablePadding(n10);
                object2 = ((View)object).getContext();
                string2 = "getContext(...)";
                Intrinsics.g(object2, string2);
                object2 = jg.a.c((Context)object2);
                ((TextView)object).setTypeface((Typeface)object2);
            }
        }
    }
}

