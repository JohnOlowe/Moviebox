package com.transsion.moviedetail.fragment;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* compiled from: source */
public final /* synthetic */ class h1 implements DialogInterface.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RestrictTipsDialog f56087a;

    public /* synthetic */ h1(RestrictTipsDialog restrictTipsDialog) {
        this.f56087a = restrictTipsDialog;
    }

    public final boolean onKey(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        return RestrictTipsDialog.v0(this.f56087a, dialogInterface, i11, keyEvent);
    }
}
