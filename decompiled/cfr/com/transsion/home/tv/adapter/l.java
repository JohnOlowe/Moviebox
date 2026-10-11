/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.imageview.ShapeableImageView;
import com.noober.background.view.BLTextView;
import com.transsion.home.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.tv.bean.CountryItem;
import com.transsion.home.tv.bean.ImageInfo;
import ej.f;
import ej.f$a;
import ej.f$b;
import kotlin.jvm.internal.Intrinsics;

public final class l
extends BaseQuickAdapter {
    public static final int G = 8;
    private String F;

    public l() {
        int n8 = R$layout.item_tv_country;
        super(n8, null, 2, null);
    }

    protected void B1(BaseViewHolder object, CountryItem object2) {
        int n8;
        Object object3;
        int n9;
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        Object object4 = ((CountryItem)object2).getCountryCode();
        int n10 = 0;
        if (object4 != null && (n9 = object4.length()) != 0 && (n9 = (int)(Intrinsics.c(object4 = ((CountryItem)object2).getCountryCode(), object3 = this.F) ? 1 : 0)) != 0) {
            n9 = 1;
        } else {
            n9 = 0;
            object4 = null;
        }
        int n11 = R$id.tvCountryName;
        object3 = (BLTextView)((BaseViewHolder)object).getView(n11);
        String string2 = ((CountryItem)object2).getCountryName();
        Object object5 = "";
        if (string2 == null) {
            string2 = object5;
        }
        ((TextView)object3).setText(string2);
        ((View)object3).setSelected(n9 != 0);
        n11 = R$id.ivSelected;
        object3 = ((BaseViewHolder)object).getView(n11);
        if (n9 == 0) {
            n10 = 8;
        }
        ((View)object3).setVisibility(n10);
        n9 = R$id.ivFlag;
        object = (ShapeableImageView)((BaseViewHolder)object).getView(n9);
        object2 = ((CountryItem)object2).getCountryFlagImage();
        if (object2 != null) {
            object2 = ((ImageInfo)object2).getUrl();
        } else {
            n8 = 0;
            object2 = null;
        }
        if (object2 != null) {
            object5 = object2;
        }
        n8 = TextUtils.isEmpty((CharSequence)object5);
        if (n8 != 0) {
            n8 = R$drawable.ic_tv_country_flag_default;
            ((AppCompatImageView)object).setImageResource(n8);
        } else {
            object2 = f.a;
            object4 = this.getContext();
            object2 = ((f$a)object2).m((Context)object4).g((String)object5).l((String)object5);
            n9 = R$drawable.ic_tv_country_flag_default;
            object2 = ((f$b)object2).i(n9);
            ((f$b)object2).d((ImageView)object);
        }
    }

    public final String C1() {
        return this.F;
    }

    public final void D1(String string2) {
        this.F = string2;
    }
}

