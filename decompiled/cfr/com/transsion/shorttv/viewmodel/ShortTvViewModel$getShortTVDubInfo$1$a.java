/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.transsion.shorttv.bean.DubsInfoData;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class ShortTvViewModel$getShortTVDubInfo$1$a
implements c {
    final /* synthetic */ ShortTvViewModel a;

    ShortTvViewModel$getShortTVDubInfo$1$a(ShortTvViewModel shortTvViewModel) {
        this.a = shortTvViewModel;
    }

    public final Object a(DubsInfoData dubsInfoData, Continuation continuation) {
        ShortTvViewModel.w(this.a).n(dubsInfoData);
        return Unit.a;
    }
}

