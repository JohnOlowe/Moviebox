/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment;

import com.transsion.search_pugc.fragment.SearchSubjectFragment;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ SearchSubjectFragment a;

    public /* synthetic */ d(SearchSubjectFragment searchSubjectFragment) {
        this.a = searchSubjectFragment;
    }

    public final Object invoke(Object object) {
        SearchSubjectFragment searchSubjectFragment = this.a;
        object = (String)object;
        return SearchSubjectFragment.l0(searchSubjectFragment, (String)object);
    }
}

