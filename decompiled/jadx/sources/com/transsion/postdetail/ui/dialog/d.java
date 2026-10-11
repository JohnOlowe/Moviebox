package com.transsion.postdetail.ui.dialog;

import androidx.appcompat.widget.AppCompatTextView;

/* compiled from: source */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImmVideoCommentDialog f58326a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppCompatTextView f58327b;

    public /* synthetic */ d(ImmVideoCommentDialog immVideoCommentDialog, AppCompatTextView appCompatTextView) {
        this.f58326a = immVideoCommentDialog;
        this.f58327b = appCompatTextView;
    }

    public final void run() {
        ImmVideoCommentDialog.x0(this.f58326a, this.f58327b);
    }
}
