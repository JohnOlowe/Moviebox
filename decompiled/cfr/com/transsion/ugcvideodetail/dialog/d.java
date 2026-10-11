/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.dialog;

import android.view.View;
import android.view.Window;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import com.transsion.ugcvideodetail.dialog.UGCImmVideoCommentDialog;

public final class d
implements OnApplyWindowInsetsListener {
    public final /* synthetic */ UGCImmVideoCommentDialog a;
    public final /* synthetic */ Window b;

    public /* synthetic */ d(UGCImmVideoCommentDialog uGCImmVideoCommentDialog, Window window) {
        this.a = uGCImmVideoCommentDialog;
        this.b = window;
    }

    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        UGCImmVideoCommentDialog uGCImmVideoCommentDialog = this.a;
        Window window = this.b;
        return UGCImmVideoCommentDialog.s0(uGCImmVideoCommentDialog, window, view, windowInsetsCompat);
    }
}

