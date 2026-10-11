/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.blankj.utilcode.util.a0;
import com.noober.background.drawable.DrawableCreator$Builder;
import com.noober.background.view.BLFrameLayout;
import com.tn.lib.view.CircleProgressBar;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.widget.DownloadTransferLaterTipsView$a;
import com.transsnet.downloader.widget.w;
import com.transsnet.downloader.widget.x;
import com.transsnet.downloader.widget.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import py.a1;

public final class DownloadTransferLaterTipsView
extends BLFrameLayout {
    public static final DownloadTransferLaterTipsView$a Companion;
    private final a1 a;
    private Function0 b;

    static {
        DownloadTransferLaterTipsView$a downloadTransferLaterTipsView$a;
        Companion = downloadTransferLaterTipsView$a = new DownloadTransferLaterTipsView$a(null);
    }

    public DownloadTransferLaterTipsView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public DownloadTransferLaterTipsView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public DownloadTransferLaterTipsView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        int n9 = R$layout.layout_download_transfer_later_tips;
        View.inflate((Context)object, n9, this);
        object = a1.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        this.d();
    }

    public static /* synthetic */ Unit a(DownloadTransferLaterTipsView downloadTransferLaterTipsView) {
        return DownloadTransferLaterTipsView.g(downloadTransferLaterTipsView);
    }

    public static /* synthetic */ void b(DownloadTransferLaterTipsView downloadTransferLaterTipsView, View view) {
        DownloadTransferLaterTipsView.e(downloadTransferLaterTipsView, view);
    }

    public static /* synthetic */ Unit c(DownloadTransferLaterTipsView downloadTransferLaterTipsView, int n8) {
        return DownloadTransferLaterTipsView.f(downloadTransferLaterTipsView, n8);
    }

    private final void d() {
        Object object = new DrawableCreator$Builder();
        float f9 = a0.a(8.0f);
        object = ((DrawableCreator$Builder)object).setCornersRadius(f9);
        Object object2 = this.getContext().getResources();
        int n8 = R$color.module_dark_80;
        int n9 = ((Resources)object2).getColor(n8);
        object = ((DrawableCreator$Builder)object).setSolidColor(n9).build();
        this.setBackground((Drawable)object);
        object = this.a.b;
        object2 = new y(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        this.a.c.setMax(15);
    }

    private static final void e(DownloadTransferLaterTipsView downloadTransferLaterTipsView, View object) {
        object = downloadTransferLaterTipsView.b;
        if (object != null) {
            object.invoke();
        }
        downloadTransferLaterTipsView.setVisibility(8);
    }

    private static final Unit f(DownloadTransferLaterTipsView downloadTransferLaterTipsView, int n8) {
        downloadTransferLaterTipsView.a.c.setProgress(n8);
        return Unit.a;
    }

    private static final Unit g(DownloadTransferLaterTipsView object) {
        CircleProgressBar circleProgressBar = ((DownloadTransferLaterTipsView)object).a.c;
        int n8 = 15;
        circleProgressBar.setProgress(n8);
        int n9 = 8;
        ((View)object).setVisibility(n9);
        object = ((DownloadTransferLaterTipsView)object).b;
        if (object != null) {
            object.invoke();
        }
        return Unit.a;
    }

    public final void setCloseCallback(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.b = function0;
    }

    public final void startCountdown() {
        n0 n02 = o0.a(y0.c());
        w w8 = new w(this);
        x x8 = new x(this);
        TimeUtilKt.b(15, n02, w8, x8);
    }
}

