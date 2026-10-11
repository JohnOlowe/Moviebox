/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.viewmodel;

import com.transsion.moviedetailapi.bean.ShortTVRespData;
import com.transsion.postdetail.shorttv.viewmodel.ShortTVContentViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class ShortTVContentViewModel$getShortTVFavoriteList$1$a
implements c {
    final /* synthetic */ boolean a;
    final /* synthetic */ ShortTVContentViewModel b;

    ShortTVContentViewModel$getShortTVFavoriteList$1$a(boolean bl, ShortTVContentViewModel shortTVContentViewModel) {
        this.a = bl;
        this.b = shortTVContentViewModel;
    }

    public final Object a(ShortTVRespData shortTVRespData, Continuation continuation) {
        if (shortTVRespData != null) {
            boolean bl = this.a;
            shortTVRespData.setRefresh(bl);
        }
        this.b.h().q(shortTVRespData);
        return Unit.a;
    }
}

