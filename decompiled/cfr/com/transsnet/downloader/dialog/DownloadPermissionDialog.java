/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.os.Bundle;
import android.view.View;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.dialog.m;
import com.transsnet.downloader.dialog.n;
import com.transsnet.downloader.viewmodel.a0;
import kotlin.jvm.internal.Intrinsics;
import py.i;

public final class DownloadPermissionDialog
extends BaseDialog {
    public DownloadPermissionDialog() {
        int n8 = R$layout.dialog_download_permission_tips;
        super(n8);
    }

    public static /* synthetic */ void n0(DownloadPermissionDialog downloadPermissionDialog, View view) {
        DownloadPermissionDialog.r0(downloadPermissionDialog, view);
    }

    public static /* synthetic */ void o0(DownloadPermissionDialog downloadPermissionDialog, View view) {
        DownloadPermissionDialog.q0(downloadPermissionDialog, view);
    }

    private final void p0(View object) {
        object = i.a((View)object);
        Intrinsics.g(object, "bind(...)");
        Object object2 = ((i)object).b;
        m m8 = new m(this);
        ((View)object2).setOnClickListener(m8);
        object = ((i)object).d;
        object2 = new n(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    private static final void q0(DownloadPermissionDialog downloadPermissionDialog, View view) {
        downloadPermissionDialog.dismiss();
    }

    private static final void r0(DownloadPermissionDialog downloadPermissionDialog, View view) {
        a0.a.x();
        downloadPermissionDialog.dismiss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.NormalDialogTheme;
        this.setStyle(0, n8);
        this.setCancelable(false);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.p0(view);
    }
}

