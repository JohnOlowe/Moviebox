/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.transsion.home.adapter.suboperate.provider.SubMyCourseProvider;
import com.transsion.home.bean.OperateItem;

public final class h0
implements View.OnClickListener {
    public final /* synthetic */ SubMyCourseProvider a;
    public final /* synthetic */ OperateItem b;

    public /* synthetic */ h0(SubMyCourseProvider subMyCourseProvider, OperateItem operateItem) {
        this.a = subMyCourseProvider;
        this.b = operateItem;
    }

    public final void onClick(View view) {
        SubMyCourseProvider subMyCourseProvider = this.a;
        OperateItem operateItem = this.b;
        SubMyCourseProvider.C(subMyCourseProvider, operateItem, view);
    }
}

