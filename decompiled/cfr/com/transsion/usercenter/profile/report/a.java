/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.report;

import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.profile.report.c;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class a
extends BaseQuickAdapter {
    public a(List list2) {
        Intrinsics.h(list2, "datas");
        int n8 = R$layout.adapter_report;
        super(n8, list2);
    }

    protected void B1(BaseViewHolder object, c c9) {
        Intrinsics.h(object, "holder");
        String string2 = "item";
        Intrinsics.h(c9, string2);
        int n8 = R$id.tv_report_name;
        String string3 = c9.a();
        ((BaseViewHolder)object).setText(n8, string3);
        n8 = R$id.picker;
        object = (AppCompatCheckBox)((BaseViewHolder)object).getViewOrNull(n8);
        if (object != null) {
            boolean bl = c9.b();
            ((CompoundButton)object).setChecked(bl);
        }
    }
}

