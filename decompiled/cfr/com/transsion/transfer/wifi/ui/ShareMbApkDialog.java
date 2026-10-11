/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.ui;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.v;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.transfer.R$layout;
import com.transsion.transfer.wifi.ui.ShareMbApkDialog$onViewCreated$1;
import com.transsion.transfer.wifi.ui.a;
import com.transsion.transfer.wifi.util.g;
import gv.e;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kv.c;

public final class ShareMbApkDialog
extends BaseDialog {
    private e c;
    private lv.a d;

    public ShareMbApkDialog() {
        int n8 = R$layout.dialog_share_mb_apk_layout;
        super(n8);
    }

    public static /* synthetic */ void n0(ShareMbApkDialog shareMbApkDialog, View view) {
        ShareMbApkDialog.q0(shareMbApkDialog, view);
    }

    public static final /* synthetic */ e o0(ShareMbApkDialog shareMbApkDialog) {
        return shareMbApkDialog.c;
    }

    public static final /* synthetic */ lv.a p0(ShareMbApkDialog shareMbApkDialog) {
        return shareMbApkDialog.d;
    }

    private static final void q0(ShareMbApkDialog shareMbApkDialog, View view) {
        shareMbApkDialog.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        int n8 = R$style.center_DialogStyle;
        this.setStyle(0, n8);
        object = g.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onCreate() --> \u5206\u4eab\u5f39\u7a97");
        string2 = stringBuilder.toString();
        g.b((g)object, string2, false, 2, null);
    }

    public void onViewCreated(View object, Bundle object2) {
        int n8;
        int n9;
        Object object3 = "view";
        Intrinsics.h(object, (String)object3);
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getDialog();
        if (object2 != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            n9 = -1;
            n8 = -2;
            ((Window)object2).setLayout(n9, n8);
        }
        if ((object2 = this.getDialog()) != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            n9 = 17;
            ((Window)object2).setGravity(n9);
        }
        if ((object2 = this.getDialog()) != null) {
            n9 = 0;
            object3 = null;
            ((Dialog)object2).setCancelable(false);
        }
        this.c = object = e.a((View)object);
        object3 = v.a(this);
        ShareMbApkDialog$onViewCreated$1 shareMbApkDialog$onViewCreated$1 = new ShareMbApkDialog$onViewCreated$1(this, null);
        int n10 = 3;
        n8 = 0;
        i.d((n0)object3, null, null, shareMbApkDialog$onViewCreated$1, n10, null);
        kv.c.a.n();
        object = this.c;
        if (object != null && (object = ((e)object).b) != null) {
            object2 = new a(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public final void r0(lv.a a9) {
        this.d = a9;
    }
}

