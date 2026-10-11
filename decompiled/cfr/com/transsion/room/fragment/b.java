/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.view.View;
import com.transsion.room.fragment.AdultRestrictedDialogFragment;

public final class b
implements View.OnClickListener {
    public final /* synthetic */ AdultRestrictedDialogFragment a;

    public /* synthetic */ b(AdultRestrictedDialogFragment adultRestrictedDialogFragment) {
        this.a = adultRestrictedDialogFragment;
    }

    public final void onClick(View view) {
        AdultRestrictedDialogFragment.X(this.a, view);
    }
}

