/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import com.transsion.shorttv.bean.ShortTVRespData;
import com.transsion.shorttv.ui.widget.ShortTVFavoriteView;
import kotlin.jvm.functions.Function1;

public final class g
implements Function1 {
    public final /* synthetic */ ShortTVFavoriteView a;

    public /* synthetic */ g(ShortTVFavoriteView shortTVFavoriteView) {
        this.a = shortTVFavoriteView;
    }

    public final Object invoke(Object object) {
        ShortTVFavoriteView shortTVFavoriteView = this.a;
        object = (ShortTVRespData)object;
        return ShortTVFavoriteView.c(shortTVFavoriteView, (ShortTVRespData)object);
    }
}

