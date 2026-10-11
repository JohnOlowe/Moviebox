/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.dialog;

import android.view.View;
import com.transsion.edcation.bean.InterestBean;
import com.transsion.edcation.dialog.InterestSelectDialog;

public final class e
implements View.OnClickListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ InterestSelectDialog b;
    public final /* synthetic */ InterestBean c;

    public /* synthetic */ e(View view, InterestSelectDialog interestSelectDialog, InterestBean interestBean) {
        this.a = view;
        this.b = interestSelectDialog;
        this.c = interestBean;
    }

    public final void onClick(View view) {
        View view2 = this.a;
        InterestSelectDialog interestSelectDialog = this.b;
        InterestBean interestBean = this.c;
        InterestSelectDialog.m0(view2, interestSelectDialog, interestBean, view);
    }
}

