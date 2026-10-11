package com.transsion.ugcvideodetail.dialog;

import android.view.View;
import android.view.Window;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;

/* compiled from: source */
public final /* synthetic */ class d implements OnApplyWindowInsetsListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UGCImmVideoCommentDialog f68176a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Window f68177b;

    public /* synthetic */ d(UGCImmVideoCommentDialog uGCImmVideoCommentDialog, Window window) {
        this.f68176a = uGCImmVideoCommentDialog;
        this.f68177b = window;
    }

    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return UGCImmVideoCommentDialog.u0(this.f68176a, this.f68177b, view, windowInsetsCompat);
    }
}
