/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.adapter;

import android.widget.TextView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import kotlin.jvm.internal.Intrinsics;
import vw.a;

public final class c
extends BaseItemProvider {
    private final int e;
    private final int f;

    public c() {
        int n8;
        this.e = 2;
        this.f = n8 = R$layout.dialog_locale_language_item;
    }

    public int l() {
        return this.e;
    }

    public int m() {
        return this.f;
    }

    public void y(BaseViewHolder object, a object2) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        int n8 = R$id.tv_language;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        object2 = ((a)object2).a();
        ((TextView)object).setText((CharSequence)object2);
    }
}

