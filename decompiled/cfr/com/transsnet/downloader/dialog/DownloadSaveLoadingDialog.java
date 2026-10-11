/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.blankj.utilcode.util.a0;
import com.google.android.material.bottomsheet.c;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.a;
import com.transsnet.downloader.R$layout;
import kotlin.jvm.internal.Intrinsics;
import py.k;

public final class DownloadSaveLoadingDialog
extends BaseDialog {
    private k c;

    public DownloadSaveLoadingDialog() {
        int n8 = R$layout.dialog_download_save_loading;
        super(n8);
    }

    private final void n0(View object) {
        this.c = object = k.a((View)object);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.setCancelable(false);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
    }

    public Dialog onCreateDialog(Bundle object) {
        int n8;
        object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        int n9 = this.getTheme();
        c c9 = new c((Context)object, n9);
        Window window = c9.getWindow();
        if (window != null) {
            n8 = R$style.BaseBottomDialogAnimation;
            window.setWindowAnimations(n8);
        }
        if ((window = c9.getWindow()) != null) {
            int n10;
            window.setGravity(80);
            n8 = 0x3F000000;
            float f9 = 0.5f;
            window.setDimAmount(f9);
            WindowManager.LayoutParams layoutParams = window.getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            a a9 = a.a;
            layoutParams.width = n10 = a9.b((Context)object);
            layoutParams.height = n10 = a0.a(120.0f);
            n10 = 0;
            object = null;
            window.setBackgroundDrawable(null);
            window.setAttributes(layoutParams);
        }
        return c9;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.n0(view);
    }
}

