/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.share;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.web.share.WebShareDialog;
import com.transsion.web.share.WebShareDialog$b;
import java.util.List;
import p6.d;

public final class f
implements d {
    public final /* synthetic */ List a;
    public final /* synthetic */ WebShareDialog b;
    public final /* synthetic */ WebShareDialog$b c;

    public /* synthetic */ f(List list2, WebShareDialog webShareDialog, WebShareDialog$b webShareDialog$b) {
        this.a = list2;
        this.b = webShareDialog;
        this.c = webShareDialog$b;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        List list2 = this.a;
        WebShareDialog webShareDialog = this.b;
        WebShareDialog$b webShareDialog$b = this.c;
        WebShareDialog.n0(list2, webShareDialog, webShareDialog$b, baseQuickAdapter, view, n8);
    }
}

