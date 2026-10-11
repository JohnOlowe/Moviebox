/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import com.transsion.postdetail.util.ShortTVFloatManager;
import com.transsion.shorttv.bean.ShortTvInfoEpisodeList;
import kotlin.jvm.functions.Function1;
import px.a;

public final class k
implements Function1 {
    public final /* synthetic */ a a;

    public /* synthetic */ k(a a9) {
        this.a = a9;
    }

    public final Object invoke(Object object) {
        a a9 = this.a;
        object = (ShortTvInfoEpisodeList)object;
        return ShortTVFloatManager.d(a9, (ShortTvInfoEpisodeList)object);
    }
}

