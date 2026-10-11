package com.transsion.postdetail.ui.fragment;

import android.content.DialogInterface;

/* compiled from: source */
public final /* synthetic */ class j implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CommentFragment f58624a;

    public /* synthetic */ j(CommentFragment commentFragment) {
        this.f58624a = commentFragment;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        CommentFragment.e1(this.f58624a, dialogInterface);
    }
}
