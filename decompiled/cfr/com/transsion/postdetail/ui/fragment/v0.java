/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$setSubtitle$1$1$1;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class v0
implements Function1 {
    public final /* synthetic */ List a;
    public final /* synthetic */ LocalVideoDetailFragment b;

    public /* synthetic */ v0(List list2, LocalVideoDetailFragment localVideoDetailFragment) {
        this.a = list2;
        this.b = localVideoDetailFragment;
    }

    public final Object invoke(Object object) {
        List list2 = this.a;
        LocalVideoDetailFragment localVideoDetailFragment = this.b;
        boolean bl = (Boolean)object;
        return LocalVideoDetailFragment$setSubtitle$1$1$1.d(list2, localVideoDetailFragment, bl);
    }
}

