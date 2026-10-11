/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.hashtag;

import com.transsion.home.bean.RefreshBaseDto;
import com.transsion.home.fragment.hashtag.HashTagPageFragment;
import kotlin.jvm.functions.Function1;

public final class e
implements Function1 {
    public final /* synthetic */ HashTagPageFragment a;

    public /* synthetic */ e(HashTagPageFragment hashTagPageFragment) {
        this.a = hashTagPageFragment;
    }

    public final Object invoke(Object object) {
        HashTagPageFragment hashTagPageFragment = this.a;
        object = (RefreshBaseDto)object;
        return HashTagPageFragment.j0(hashTagPageFragment, (RefreshBaseDto)object);
    }
}

