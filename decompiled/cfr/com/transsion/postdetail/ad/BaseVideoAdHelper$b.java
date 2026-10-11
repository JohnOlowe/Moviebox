/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ad;

import android.os.CountDownTimer;
import com.transsion.postdetail.ad.BaseVideoAdHelper;
import com.transsion.postdetail.ui.view.AdCountDownView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

public final class BaseVideoAdHelper$b
extends CountDownTimer {
    final /* synthetic */ BaseVideoAdHelper a;
    final /* synthetic */ Ref$IntRef b;
    final /* synthetic */ String c;

    BaseVideoAdHelper$b(BaseVideoAdHelper baseVideoAdHelper, Ref$IntRef ref$IntRef, String string2, long l8) {
        this.a = baseVideoAdHelper;
        this.b = ref$IntRef;
        this.c = string2;
        super(l8, 1000L);
    }

    public void onFinish() {
        Object object = this.c;
        String string2 = "VideoStartBidScene";
        boolean bl = Intrinsics.c(object, string2);
        if (bl) {
            object = this.a;
            ((BaseVideoAdHelper)object).f2();
        }
        this.a.y1(0);
        this.a.P();
        this.a.Q();
        object = this.a;
        string2 = this.c;
        BaseVideoAdHelper.E((BaseVideoAdHelper)object, string2);
    }

    public void onTick(long l8) {
        int n8;
        Object object = this.a;
        Object object2 = this.b;
        int n9 = ((Ref$IntRef)object2).element;
        ((Ref$IntRef)object2).element = n8 = n9 + -1;
        ((BaseVideoAdHelper)object).y1(n9);
        object = this.a.W();
        if (object != null) {
            object2 = this.a;
            int n10 = ((BaseVideoAdHelper)object2).x0();
            ((AdCountDownView)object).refreshCountDown(n10);
        }
    }
}

