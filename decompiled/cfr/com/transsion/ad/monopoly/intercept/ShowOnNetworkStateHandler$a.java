/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import android.os.SystemClock;
import com.transsion.ad.monopoly.intercept.ShowOnNetworkStateHandler;
import com.transsion.ad.monopoly.intercept.ShowOnNetworkStateHandler$a$a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nh.m;

public final class ShowOnNetworkStateHandler$a {
    private ShowOnNetworkStateHandler$a() {
    }

    public /* synthetic */ ShowOnNetworkStateHandler$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final /* synthetic */ Object a(ShowOnNetworkStateHandler$a showOnNetworkStateHandler$a, Continuation continuation) {
        return showOnNetworkStateHandler$a.b(continuation);
    }

    private final Object b(Continuation object) {
        boolean bl;
        long l8 = SystemClock.elapsedRealtime();
        object = ShowOnNetworkStateHandler.g();
        if (object != null) {
            long l9 = ((ShowOnNetworkStateHandler$a$a)object).b();
            long l10 = 1000L;
            long l11 = (l9 = l8 - l9) - l10;
            long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            if (l12 >= 0) {
                bl = false;
                object = null;
            }
            if (object != null) {
                return Boxing.a(((ShowOnNetworkStateHandler$a$a)object).a());
            }
        }
        bl = m.a.e();
        ShowOnNetworkStateHandler$a$a showOnNetworkStateHandler$a$a = new ShowOnNetworkStateHandler$a$a(bl, l8);
        ShowOnNetworkStateHandler.h(showOnNetworkStateHandler$a$a);
        return Boxing.a(bl);
    }
}

