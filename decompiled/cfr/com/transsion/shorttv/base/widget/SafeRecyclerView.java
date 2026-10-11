/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import com.transsion.shorttv.base.widget.l;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class SafeRecyclerView
extends RecyclerView {
    public SafeRecyclerView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public SafeRecyclerView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public SafeRecyclerView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
    }

    public /* synthetic */ SafeRecyclerView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void a(SafeRecyclerView safeRecyclerView) {
        SafeRecyclerView.b(safeRecyclerView);
    }

    private static final void b(SafeRecyclerView safeRecyclerView) {
        safeRecyclerView.requestLayout();
    }

    protected void onLayout(boolean bl, int n8, int n9, int n10, int n11) {
        IllegalArgumentException illegalArgumentException2;
        block2: {
            try {
                super.onLayout(bl, n8, n9, n10, n11);
            }
            catch (IllegalArgumentException illegalArgumentException2) {
                String string2;
                String string3 = illegalArgumentException2.getMessage();
                n9 = 1;
                n10 = 0;
                n11 = 2;
                if ((string3 == null || (n8 = (int)(StringsKt.c0(string3, string2 = "recycled", false, n11, null) ? 1 : 0)) != n9) && ((string3 = illegalArgumentException2.getMessage()) == null || (n8 = (int)(StringsKt.c0(string3, string2 = "Scrapped", false, n11, null) ? 1 : 0)) != n9)) break block2;
                l l8 = new l(this);
                this.post(l8);
            }
            return;
        }
        throw illegalArgumentException2;
    }
}

