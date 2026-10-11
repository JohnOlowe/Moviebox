/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.transsnet.downloader.R$layout;
import kotlin.jvm.internal.Intrinsics;
import py.w0;

public final class DownloadPremiumView
extends ConstraintLayout {
    private final w0 a;

    public DownloadPremiumView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public DownloadPremiumView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public DownloadPremiumView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        int n9 = R$layout.layout_download_premium;
        View.inflate((Context)object, n9, this);
        object = w0.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
    }
}

