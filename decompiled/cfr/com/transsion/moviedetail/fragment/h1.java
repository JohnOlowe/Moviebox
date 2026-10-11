/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.content.DialogInterface;
import android.view.KeyEvent;
import com.transsion.moviedetail.fragment.RestrictTipsDialog;

public final class h1
implements DialogInterface.OnKeyListener {
    public final /* synthetic */ RestrictTipsDialog a;

    public /* synthetic */ h1(RestrictTipsDialog restrictTipsDialog) {
        this.a = restrictTipsDialog;
    }

    public final boolean onKey(DialogInterface dialogInterface, int n8, KeyEvent keyEvent) {
        return RestrictTipsDialog.p0(this.a, dialogInterface, n8, keyEvent);
    }
}

