/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.group;

import com.transsion.search.bean.SearchWorkEntity;
import com.transsion.search.fragment.group.SearchUploadWorkFragment;
import kotlin.jvm.functions.Function1;

public final class f0
implements Function1 {
    public final /* synthetic */ SearchUploadWorkFragment a;

    public /* synthetic */ f0(SearchUploadWorkFragment searchUploadWorkFragment) {
        this.a = searchUploadWorkFragment;
    }

    public final Object invoke(Object object) {
        SearchUploadWorkFragment searchUploadWorkFragment = this.a;
        object = (SearchWorkEntity)object;
        return SearchUploadWorkFragment.i0(searchUploadWorkFragment, (SearchWorkEntity)object);
    }
}

