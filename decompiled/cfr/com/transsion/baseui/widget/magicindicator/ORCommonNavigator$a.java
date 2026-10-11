/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget.magicindicator;

import android.database.DataSetObserver;
import com.transsion.baseui.widget.magicindicator.ORCommonNavigator;
import g00.b;
import ik.a;

public final class ORCommonNavigator$a
extends DataSetObserver {
    final /* synthetic */ ORCommonNavigator a;

    ORCommonNavigator$a(ORCommonNavigator oRCommonNavigator) {
        this.a = oRCommonNavigator;
    }

    public void onChanged() {
        int n8;
        b b9 = ORCommonNavigator.access$getMNavigatorHelper$p(this.a);
        a a9 = ORCommonNavigator.access$getMAdapter$p(this.a);
        if (a9 != null) {
            n8 = a9.a();
        } else {
            n8 = 0;
            a9 = null;
        }
        b9.m(n8);
        ORCommonNavigator.access$init(this.a);
    }

    public void onInvalidated() {
    }
}

