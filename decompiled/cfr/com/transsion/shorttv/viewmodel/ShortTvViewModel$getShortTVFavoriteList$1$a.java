/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.transsion.shorttv.bean.OperatingResp;
import com.transsion.shorttv.bean.ShortTVRespData;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class ShortTvViewModel$getShortTVFavoriteList$1$a
implements c {
    final /* synthetic */ boolean a;
    final /* synthetic */ ShortTvViewModel b;
    final /* synthetic */ String c;

    ShortTvViewModel$getShortTVFavoriteList$1$a(boolean bl, ShortTvViewModel shortTvViewModel, String string2) {
        this.a = bl;
        this.b = shortTvViewModel;
        this.c = string2;
    }

    public final Object a(ShortTVRespData shortTVRespData, Continuation object) {
        int n8;
        if (shortTVRespData != null) {
            n8 = this.a;
            shortTVRespData.setRefresh(n8 != 0);
        }
        if ((object = this.b.i0().f()) != null) {
            if (shortTVRespData != null && (object = shortTVRespData.getItems()) != null) {
                boolean bl;
                object = (Iterable)object;
                ShortTvViewModel shortTvViewModel = this.b;
                object = object.iterator();
                while (bl = object.hasNext()) {
                    Subject subject = (Subject)object.next();
                    Object object2 = (OperatingResp)shortTvViewModel.i0().f();
                    object2 = object2 != null ? ((OperatingResp)object2).getOps() : null;
                    subject.setOps((String)object2);
                }
            }
        } else {
            object = this.c;
            if (object != null && (n8 = object.length()) != 0 && shortTVRespData != null && (object = shortTVRespData.getItems()) != null) {
                boolean bl;
                object = (Iterable)object;
                String string2 = this.c;
                object = object.iterator();
                while (bl = object.hasNext()) {
                    Subject subject = (Subject)object.next();
                    subject.setOps(string2);
                }
            }
        }
        this.b.c0().q(shortTVRespData);
        return Unit.a;
    }
}

