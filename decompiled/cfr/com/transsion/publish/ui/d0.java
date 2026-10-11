/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.view.View;
import com.transsion.publish.ui.FilmReviewFragment;

public final class d0
implements View.OnFocusChangeListener {
    public final /* synthetic */ FilmReviewFragment a;

    public /* synthetic */ d0(FilmReviewFragment filmReviewFragment) {
        this.a = filmReviewFragment;
    }

    public final void onFocusChange(View view, boolean bl) {
        FilmReviewFragment.u0(this.a, view, bl);
    }
}

