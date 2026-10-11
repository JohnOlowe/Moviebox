/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.hot;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2$PageTransformer;
import dk.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SearchHotFragment$b
implements ViewPager2$PageTransformer {
    private final int a;

    public SearchHotFragment$b() {
        this(0, 1, null);
    }

    public SearchHotFragment$b(int n8) {
        this.a = n8;
    }

    public /* synthetic */ SearchHotFragment$b(int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = dk.a.b(38);
        }
        this(n8);
    }

    public void transformPage(View view, float f9) {
        String string2 = "page";
        Intrinsics.h(view, string2);
        float f10 = -1.0f;
        float f11 = f9 == f10 ? 0 : (f9 < f10 ? -1 : 1);
        boolean bl = false;
        float f12 = 0.0f;
        if (f11 < 0) {
            view.setTranslationX(0.0f);
        } else {
            float f13 = f9 - 0.0f;
            f11 = f13 == 0.0f ? 0 : (f13 < 0.0f ? -1 : 1);
            if (f11 <= 0) {
                view.setTranslationX(0.0f);
            } else {
                f10 = 1.0f;
                float f14 = f9 - f10;
                f11 = f14 == 0.0f ? 0 : (f14 < 0.0f ? -1 : 1);
                if (f11 <= 0) {
                    f11 = this.a;
                    f10 = (float)f11 * f9;
                    f9 = -f10;
                    view.setTranslationX(f9);
                } else {
                    f11 = this.a;
                    f10 = f11;
                    bl = true;
                    f12 = (float)bl;
                    f9 = -(f10 *= (f9 -= f12));
                    view.setTranslationX(f9);
                }
            }
        }
    }
}

