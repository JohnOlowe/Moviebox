/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.content.DialogInterface;
import com.transsion.postdetail.ui.fragment.CommentFragment;

public final class j
implements DialogInterface.OnDismissListener {
    public final /* synthetic */ CommentFragment a;

    public /* synthetic */ j(CommentFragment commentFragment) {
        this.a = commentFragment;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        CommentFragment.k0(this.a, dialogInterface);
    }
}

