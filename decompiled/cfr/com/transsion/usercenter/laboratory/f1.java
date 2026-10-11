/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.widget.LinearLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.laboratory.g1;
import kotlin.jvm.internal.Intrinsics;

public final class f1
extends BaseQuickAdapter {
    public f1() {
        int n8 = R$layout.item_national_information_layout;
        super(n8, null, 2, null);
    }

    protected void B1(BaseViewHolder baseViewHolder, g1 object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "item");
        int n8 = R$id.llRoot;
        LinearLayout linearLayout = (LinearLayout)baseViewHolder.getView(n8);
        boolean n9 = ((g1)object).b();
        if (n9) {
            int n10 = R$color.brand_trans_20;
            linearLayout.setBackgroundResource(n10);
        } else {
            int n11 = R$color.black_10;
            linearLayout.setBackgroundResource(n11);
        }
        n8 = R$id.tvCountry;
        CharSequence charSequence = ((g1)object).a().getCountry();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Country : ");
        stringBuilder.append((String)charSequence);
        charSequence = stringBuilder.toString();
        baseViewHolder.setText(n8, charSequence);
        n8 = R$id.tvMcc;
        charSequence = ((g1)object).a().getMcc();
        stringBuilder = new StringBuilder();
        stringBuilder.append("Mcc : ");
        stringBuilder.append((String)charSequence);
        charSequence = stringBuilder.toString();
        baseViewHolder.setText(n8, charSequence);
        n8 = R$id.tvIso;
        charSequence = ((g1)object).a().getIso();
        stringBuilder = new StringBuilder();
        stringBuilder.append("Iso : ");
        stringBuilder.append((String)charSequence);
        charSequence = stringBuilder.toString();
        baseViewHolder.setText(n8, charSequence);
        n8 = R$id.tvCountryCode;
        object = ((g1)object).a().getCountryCode();
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("CountryCode : ");
        ((StringBuilder)charSequence).append((String)object);
        object = ((StringBuilder)charSequence).toString();
        baseViewHolder.setText(n8, (CharSequence)object);
    }
}

