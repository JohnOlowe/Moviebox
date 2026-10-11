/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.view.View;
import com.transsion.publish.ui.FilmReviewFragment;

public final class i
implements View.OnFocusChangeListener {
    public final /* synthetic */ FilmReviewFragment a;

    public /* synthetic */ i(FilmReviewFragment filmReviewFragment) {
        this.a = filmReviewFragment;
    }

    public final void onFocusChange(View view, boolean bl) {
        FilmReviewFragment.h0(this.a, view, bl);
    }
}

