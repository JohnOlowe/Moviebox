/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import com.blankj.utilcode.util.a0;
import com.tn.lib.view.RoundedArrowImageView;
import com.transsion.home.view.SearchGuideDialog;
import gl.h;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class SearchGuideDialog$b
implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ SearchGuideDialog a;

    SearchGuideDialog$b(SearchGuideDialog searchGuideDialog) {
        this.a = searchGuideDialog;
    }

    public void onGlobalLayout() {
        float f9;
        int n8;
        float f10;
        int n9;
        Object object = SearchGuideDialog.o0(this.a);
        if (object != null && (object = ((h)object).c) != null && (object = ((View)object).getViewTreeObserver()) != null) {
            ((ViewTreeObserver)object).removeOnGlobalLayoutListener(this);
        }
        object = SearchGuideDialog.o0(this.a);
        float f11 = 0.0f;
        if (object != null && (object = ((h)object).c) != null) {
            object = ((View)object).getLayoutParams();
        } else {
            n9 = 0;
            object = null;
            f10 = 0.0f;
        }
        String string2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
        Intrinsics.f(object, string2);
        object = (ConstraintLayout$b)object;
        Object object2 = SearchGuideDialog.o0(this.a);
        if (object2 != null && (object2 = ((h)object2).e) != null) {
            object2 = ((View)object2).getLayoutParams();
        } else {
            n8 = 0;
            object2 = null;
            f9 = 0.0f;
        }
        Intrinsics.f(object2, string2);
        object2 = (ConstraintLayout$b)object2;
        int n10 = ((ViewGroup.MarginLayoutParams)object2).width;
        n9 = ((ViewGroup.MarginLayoutParams)object).getMarginEnd();
        n10 -= n9;
        f10 = 40.0f;
        n9 = a0.a(f10);
        n10 -= n9;
        object = SearchGuideDialog.o0(this.a);
        if (object != null && (object = ((h)object).d) != null) {
            f9 = 20.0f;
            n8 = a0.a(f9) + n10;
            a$a a$a = lg.a.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("the bubbleArrowPosition is ");
            stringBuilder.append(n8);
            String string3 = ", the marginStart is ";
            stringBuilder.append(string3);
            stringBuilder.append(n10);
            string2 = stringBuilder.toString();
            stringBuilder = null;
            int n11 = 2;
            a$a.g(a$a, string2, false, n11, null);
            f11 = n8;
            ((RoundedArrowImageView)object).setArrowPosition(f11);
        }
    }
}

