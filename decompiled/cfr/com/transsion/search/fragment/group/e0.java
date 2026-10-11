/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.group;

import com.transsion.search.bean.SearchGroupEntity;
import com.transsion.search.fragment.group.SearchUploadWorkFragment;
import kotlin.jvm.functions.Function1;

public final class e0
implements Function1 {
    public final /* synthetic */ SearchUploadWorkFragment a;

    public /* synthetic */ e0(SearchUploadWorkFragment searchUploadWorkFragment) {
        this.a = searchUploadWorkFragment;
    }

    public final Object invoke(Object object) {
        SearchUploadWorkFragment searchUploadWorkFragment = this.a;
        object = (SearchGroupEntity)object;
        return SearchUploadWorkFragment.k0(searchUploadWorkFragment, (SearchGroupEntity)object);
    }
}

