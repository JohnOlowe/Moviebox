/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.group;

import com.transsion.search.bean.SearchWorkEntity;
import com.transsion.search.fragment.group.SearchUploadGroupFragment;
import kotlin.jvm.functions.Function1;

public final class g
implements Function1 {
    public final /* synthetic */ SearchUploadGroupFragment a;

    public /* synthetic */ g(SearchUploadGroupFragment searchUploadGroupFragment) {
        this.a = searchUploadGroupFragment;
    }

    public final Object invoke(Object object) {
        SearchUploadGroupFragment searchUploadGroupFragment = this.a;
        object = (SearchWorkEntity)object;
        return SearchUploadGroupFragment.i0(searchUploadGroupFragment, (SearchWorkEntity)object);
    }
}

