/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.widget;

import com.transsion.moviedetailapi.bean.ShortTVRespData;
import com.transsion.postdetail.shorttv.widget.ShortTVCollectionView;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ ShortTVCollectionView a;

    public /* synthetic */ b(ShortTVCollectionView shortTVCollectionView) {
        this.a = shortTVCollectionView;
    }

    public final Object invoke(Object object) {
        ShortTVCollectionView shortTVCollectionView = this.a;
        object = (ShortTVRespData)object;
        return ShortTVCollectionView.c(shortTVCollectionView, (ShortTVRespData)object);
    }
}

