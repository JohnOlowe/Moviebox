/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment;

import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.u;
import com.transsion.search_pugc.fragment.SearchSubjectFragment;
import kotlin.jvm.functions.Function0;

public final class SearchSubjectFragment$b
extends u {
    final /* synthetic */ Function0 a;
    final /* synthetic */ SearchSubjectFragment b;

    SearchSubjectFragment$b(Function0 function0, SearchSubjectFragment searchSubjectFragment) {
        this.a = function0;
        this.b = searchSubjectFragment;
        super(true);
    }

    public void handleOnBackPressed() {
        Object object = (Boolean)this.a.invoke();
        boolean bl = (Boolean)object;
        if (!bl) {
            this.setEnabled(false);
            object = this.b.requireActivity().getOnBackPressedDispatcher();
            ((OnBackPressedDispatcher)object).l();
            bl = true;
            this.setEnabled(bl);
        }
    }
}

