/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.widget;

import com.transsion.moviedetailapi.bean.ShortTVRespData;
import com.transsion.postdetail.shorttv.widget.ShortTVHistoryView;
import kotlin.jvm.functions.Function1;

public final class j
implements Function1 {
    public final /* synthetic */ ShortTVHistoryView a;

    public /* synthetic */ j(ShortTVHistoryView shortTVHistoryView) {
        this.a = shortTVHistoryView;
    }

    public final Object invoke(Object object) {
        ShortTVHistoryView shortTVHistoryView = this.a;
        object = (ShortTVRespData)object;
        return ShortTVHistoryView.b(shortTVHistoryView, (ShortTVRespData)object);
    }
}

