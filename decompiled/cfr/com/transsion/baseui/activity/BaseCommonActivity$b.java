/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.activity;

import androidx.compose.runtime.i;
import androidx.compose.runtime.k;
import com.transsion.baseui.activity.BaseCommonActivity;
import kotlin.jvm.functions.Function2;

final class BaseCommonActivity$b
implements Function2 {
    final /* synthetic */ BaseCommonActivity a;

    BaseCommonActivity$b(BaseCommonActivity baseCommonActivity) {
        this.a = baseCommonActivity;
    }

    public final void a(i i8, int n8) {
        int n9 = n8 & 3;
        int n10 = 2;
        if (n9 == n10 && (n9 = (int)(i8.h() ? 1 : 0)) != 0) {
            i8.G();
        } else {
            n9 = k.H() ? 1 : 0;
            if (n9 != 0) {
                n9 = -1;
                String string2 = "com.transsion.baseui.activity.BaseCommonActivity.getEnterHomeView.<anonymous>.<anonymous> (BaseCommonActivity.kt:205)";
                int n11 = -541145127;
                k.Q(n11, n8, n9, string2);
            }
            BaseCommonActivity baseCommonActivity = this.a;
            n9 = 0;
            baseCommonActivity.EnterHomeView(i8, 0);
            boolean bl = k.H();
            if (bl) {
                k.P();
            }
        }
    }
}

