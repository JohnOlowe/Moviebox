/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.group;

import com.transsion.search.fragment.group.SearchUploadGroupFragment;
import com.transsion.search.fragment.group.SearchUploadGroupFragment$f;
import java.util.List;

public final class s
implements Runnable {
    public final /* synthetic */ List a;
    public final /* synthetic */ SearchUploadGroupFragment b;

    public /* synthetic */ s(List list2, SearchUploadGroupFragment searchUploadGroupFragment) {
        this.a = list2;
        this.b = searchUploadGroupFragment;
    }

    public final void run() {
        List list2 = this.a;
        SearchUploadGroupFragment searchUploadGroupFragment = this.b;
        SearchUploadGroupFragment$f.b(list2, searchUploadGroupFragment);
    }
}

