/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.transsion.shorttv.bean.ShortTVRespData;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class ShortTvViewModel$getShortTVTrending$1$a
implements c {
    final /* synthetic */ ShortTvViewModel a;
    final /* synthetic */ boolean b;

    ShortTvViewModel$getShortTVTrending$1$a(ShortTvViewModel shortTvViewModel, boolean bl) {
        this.a = shortTvViewModel;
        this.b = bl;
    }

    public final Object a(ShortTVRespData shortTVRespData, Continuation object) {
        boolean bl;
        object = lg.a.a;
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("Trending \u63a5\u53e3\u8fd4\u56de ");
        ((StringBuilder)object2).append(shortTVRespData);
        String string2 = ((StringBuilder)object2).toString();
        int n8 = 4;
        CharSequence charSequence = "ShortTvViewModel";
        object2 = object;
        a$a.f((a$a)object, (String)charSequence, string2, false, n8, null);
        if (shortTVRespData != null && (object2 = (Collection)shortTVRespData.getItems()) != null && !(bl = object2.isEmpty())) {
            object2 = ShortTvViewModel.v(this.a);
            boolean bl2 = true;
            ((AtomicBoolean)object2).set(bl2);
        }
        if (shortTVRespData != null) {
            bl = this.b;
            shortTVRespData.setRefresh(bl);
        }
        object2 = this.a.K0();
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("\u8bbe\u7f6e TrendingLiveData, ");
        ((StringBuilder)charSequence).append(object2);
        string2 = ((StringBuilder)charSequence).toString();
        object2 = object;
        a$a.f((a$a)object, "ShortTvViewModel", string2, false, 4, null);
        this.a.K0().q(shortTVRespData);
        return Unit.a;
    }
}

