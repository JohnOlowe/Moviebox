/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tn.lib.view.CircleProgressBar;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.widget.DownloadDialogTransferGuideView$a;
import com.transsnet.downloader.widget.a;
import com.transsnet.downloader.widget.b;
import com.transsnet.downloader.widget.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import py.t0;

public final class DownloadDialogTransferGuideView
extends FrameLayout {
    public static final DownloadDialogTransferGuideView$a Companion;
    private final t0 a;
    private Function0 b;

    static {
        DownloadDialogTransferGuideView$a downloadDialogTransferGuideView$a;
        Companion = downloadDialogTransferGuideView$a = new DownloadDialogTransferGuideView$a(null);
    }

    public DownloadDialogTransferGuideView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public DownloadDialogTransferGuideView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public DownloadDialogTransferGuideView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        int n9 = R$layout.layout_download_dialog_transfer_guide;
        View.inflate((Context)object, n9, this);
        object = t0.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        this.d();
    }

    public static /* synthetic */ Unit a(DownloadDialogTransferGuideView downloadDialogTransferGuideView, int n8) {
        return DownloadDialogTransferGuideView.f(downloadDialogTransferGuideView, n8);
    }

    public static /* synthetic */ void b(DownloadDialogTransferGuideView downloadDialogTransferGuideView, View view) {
        DownloadDialogTransferGuideView.e(downloadDialogTransferGuideView, view);
    }

    public static /* synthetic */ Unit c(DownloadDialogTransferGuideView downloadDialogTransferGuideView) {
        return DownloadDialogTransferGuideView.g(downloadDialogTransferGuideView);
    }

    private final void d() {
        ImageView imageView = this.a.c;
        c c9 = new c(this);
        imageView.setOnClickListener(c9);
        this.a.d.setMax(15);
    }

    private static final void e(DownloadDialogTransferGuideView downloadDialogTransferGuideView, View object) {
        object = downloadDialogTransferGuideView.b;
        if (object != null) {
            object.invoke();
        }
        jg.c.g(downloadDialogTransferGuideView);
    }

    private static final Unit f(DownloadDialogTransferGuideView downloadDialogTransferGuideView, int n8) {
        downloadDialogTransferGuideView.a.d.setProgress(n8);
        return Unit.a;
    }

    private static final Unit g(DownloadDialogTransferGuideView downloadDialogTransferGuideView) {
        Object object = downloadDialogTransferGuideView.a.d;
        int n8 = 15;
        ((CircleProgressBar)object).setProgress(n8);
        object = downloadDialogTransferGuideView.b;
        if (object != null) {
            object.invoke();
        }
        jg.c.g(downloadDialogTransferGuideView);
        return Unit.a;
    }

    public final void setCloseCallback(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.b = function0;
    }

    public final void startCountdown() {
        n0 n02 = o0.a(y0.c());
        a a9 = new a(this);
        b b9 = new b(this);
        TimeUtilKt.b(15, n02, a9, b9);
    }
}

