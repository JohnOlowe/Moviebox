/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.share;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.web.share.ImageShareDialog;
import com.transsion.web.share.ImageShareDialog$b;
import java.util.List;
import p6.d;

public final class b
implements d {
    public final /* synthetic */ List a;
    public final /* synthetic */ ImageShareDialog b;
    public final /* synthetic */ ImageShareDialog$b c;

    public /* synthetic */ b(List list2, ImageShareDialog imageShareDialog, ImageShareDialog$b imageShareDialog$b) {
        this.a = list2;
        this.b = imageShareDialog;
        this.c = imageShareDialog$b;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        List list2 = this.a;
        ImageShareDialog imageShareDialog = this.b;
        ImageShareDialog$b imageShareDialog$b = this.c;
        ImageShareDialog.i0(list2, imageShareDialog, imageShareDialog$b, baseQuickAdapter, view, n8);
    }
}

