/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import android.graphics.Color;
import android.widget.LinearLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import com.transsion.ad.test.ad_config.TestAdMccActivity$b;
import kotlin.jvm.internal.Intrinsics;

public final class TestAdMccActivity$a
extends BaseQuickAdapter {
    public TestAdMccActivity$a() {
        int n8 = R$layout.test_item_national_information_layout;
        super(n8, null, 2, null);
    }

    protected void B1(BaseViewHolder baseViewHolder, TestAdMccActivity$b object) {
        CharSequence charSequence;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(object, "item");
        int n8 = R$id.llRoot;
        LinearLayout linearLayout = (LinearLayout)baseViewHolder.getView(n8);
        boolean n9 = ((TestAdMccActivity$b)object).b();
        if (n9) {
            charSequence = "#10A84D";
            int n10 = Color.parseColor((String)charSequence);
            linearLayout.setBackgroundColor(n10);
        } else {
            charSequence = "#1A10A84D";
            int n11 = Color.parseColor((String)charSequence);
            linearLayout.setBackgroundColor(n11);
        }
        n8 = R$id.tvCountry;
        charSequence = ((TestAdMccActivity$b)object).a().getCountry();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Country : ");
        stringBuilder.append((String)charSequence);
        charSequence = stringBuilder.toString();
        baseViewHolder.setText(n8, charSequence);
        n8 = R$id.tvMcc;
        charSequence = ((TestAdMccActivity$b)object).a().getMcc();
        stringBuilder = new StringBuilder();
        stringBuilder.append("Mcc : ");
        stringBuilder.append((String)charSequence);
        charSequence = stringBuilder.toString();
        baseViewHolder.setText(n8, charSequence);
        n8 = R$id.tvIso;
        charSequence = ((TestAdMccActivity$b)object).a().getIso();
        stringBuilder = new StringBuilder();
        stringBuilder.append("Iso : ");
        stringBuilder.append((String)charSequence);
        charSequence = stringBuilder.toString();
        baseViewHolder.setText(n8, charSequence);
        n8 = R$id.tvCountryCode;
        object = ((TestAdMccActivity$b)object).a().getCountryCode();
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("CountryCode : ");
        ((StringBuilder)charSequence).append((String)object);
        object = ((StringBuilder)charSequence).toString();
        baseViewHolder.setText(n8, (CharSequence)object);
    }
}

