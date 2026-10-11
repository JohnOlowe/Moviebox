/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view.filter.popup;

import androidx.compose.runtime.i;
import androidx.compose.runtime.k;
import com.transsion.home.view.filter.popup.PopupFilterView;
import java.util.List;
import kotlin.jvm.functions.Function2;

final class PopupFilterView$b
implements Function2 {
    final /* synthetic */ PopupFilterView a;
    final /* synthetic */ List b;

    PopupFilterView$b(PopupFilterView popupFilterView, List list2) {
        this.a = popupFilterView;
        this.b = list2;
    }

    public final void a(i i8, int n8) {
        int n9 = n8 & 3;
        int n10 = 2;
        if (n9 == n10 && (n9 = (int)(i8.h() ? 1 : 0)) != 0) {
            i8.G();
        } else {
            String string2;
            n9 = k.H() ? 1 : 0;
            if (n9 != 0) {
                n9 = -1;
                string2 = "com.transsion.home.view.filter.popup.PopupFilterView.initSelectData.<anonymous>.<anonymous> (PopupFilterView.kt:93)";
                int n11 = 486758898;
                k.Q(n11, n8, n9, string2);
            }
            PopupFilterView popupFilterView = this.a;
            List list2 = this.b;
            n10 = 0;
            string2 = null;
            popupFilterView.FilterLinear(list2, i8, 0);
            boolean bl = k.H();
            if (bl) {
                k.P();
            }
        }
    }
}

