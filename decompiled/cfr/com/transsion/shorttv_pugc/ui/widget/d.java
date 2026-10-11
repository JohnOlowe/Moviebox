/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import com.transsion.shorttv_pugc.bean.ShortTVRespData;
import com.transsion.shorttv_pugc.ui.widget.ShortTVFavoriteView;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ ShortTVFavoriteView a;

    public /* synthetic */ d(ShortTVFavoriteView shortTVFavoriteView) {
        this.a = shortTVFavoriteView;
    }

    public final Object invoke(Object object) {
        ShortTVFavoriteView shortTVFavoriteView = this.a;
        object = (ShortTVRespData)object;
        return ShortTVFavoriteView.a(shortTVFavoriteView, (ShortTVRespData)object);
    }
}

