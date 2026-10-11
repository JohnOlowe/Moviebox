/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.group;

import com.transsion.search.bean.SearchGroupEntity;
import com.transsion.search.fragment.group.SearchUploadGroupFragment;
import kotlin.jvm.functions.Function1;

public final class f
implements Function1 {
    public final /* synthetic */ SearchUploadGroupFragment a;

    public /* synthetic */ f(SearchUploadGroupFragment searchUploadGroupFragment) {
        this.a = searchUploadGroupFragment;
    }

    public final Object invoke(Object object) {
        SearchUploadGroupFragment searchUploadGroupFragment = this.a;
        object = (SearchGroupEntity)object;
        return SearchUploadGroupFragment.r0(searchUploadGroupFragment, (SearchGroupEntity)object);
    }
}

