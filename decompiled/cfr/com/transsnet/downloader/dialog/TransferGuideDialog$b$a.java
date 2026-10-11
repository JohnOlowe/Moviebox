/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.transsnet.downloader.R$id;
import kotlin.jvm.internal.Intrinsics;

public final class TransferGuideDialog$b$a
extends RecyclerView$b0 {
    private final ImageView a;

    public TransferGuideDialog$b$a(View view) {
        Intrinsics.h(view, "itemView");
        super(view);
        int n8 = R$id.iv;
        view = view.findViewById(n8);
        Intrinsics.g(view, "findViewById(...)");
        view = (ImageView)view;
        this.a = view;
    }

    public final ImageView f() {
        return this.a;
    }
}

