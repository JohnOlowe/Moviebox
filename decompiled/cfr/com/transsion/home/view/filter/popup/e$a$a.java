/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view.filter.popup;

import androidx.compose.foundation.lazy.b;
import androidx.compose.runtime.i;
import androidx.compose.runtime.k;
import androidx.compose.runtime.snapshots.t;
import com.transsion.home.bean.Item;
import com.transsion.home.view.filter.popup.e;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

final class e$a$a
implements Function3 {
    final /* synthetic */ Item a;
    final /* synthetic */ t b;

    e$a$a(Item item, t t8) {
        this.a = item;
        this.b = t8;
    }

    public final void a(b object, i i8, int n8) {
        String string2 = "$this$item";
        Intrinsics.h(object, string2);
        int n9 = n8 & 0x11;
        int n10 = 16;
        if (n9 == n10 && (n9 = (int)(i8.h() ? 1 : 0)) != 0) {
            i8.G();
        } else {
            n9 = k.H() ? 1 : 0;
            if (n9 != 0) {
                n9 = -1;
                string2 = "com.transsion.home.view.filter.popup.MultiFilterPopup.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MultiFilterPopupWindow.kt:175)";
                int n11 = 807301957;
                k.Q(n11, n8, n9, string2);
            }
            object = this.a;
            t t8 = this.b;
            n10 = 0;
            string2 = null;
            e.A((Item)object, t8, i8, 0);
            n9 = k.H() ? 1 : 0;
            if (n9 != 0) {
                k.P();
            }
        }
    }
}

