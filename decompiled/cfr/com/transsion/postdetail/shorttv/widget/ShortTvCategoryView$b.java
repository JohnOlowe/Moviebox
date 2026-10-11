/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.widget;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.AppCompatTextView;
import com.blankj.utilcode.util.a0;
import com.transsion.core.utils.e;
import com.transsion.postdetail.shorttv.widget.ShortTvCategoryView;
import lg.a;
import lg.a$a;

public final class ShortTvCategoryView$b
implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ ShortTvCategoryView a;

    ShortTvCategoryView$b(ShortTvCategoryView shortTvCategoryView) {
        this.a = shortTvCategoryView;
    }

    public void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        AppCompatTextView appCompatTextView = ShortTvCategoryView.access$getViewBinding$p((ShortTvCategoryView)this.a).b;
        int n8 = appCompatTextView.getWidth();
        float f9 = 48.0f;
        int n9 = a0.a(f9);
        n8 = Math.max(n8, n9);
        a$a a$a = lg.a.a;
        n9 = ShortTvCategoryView.access$getViewBinding$p((ShortTvCategoryView)this.a).b.getWidth();
        Object object = new StringBuilder();
        ((StringBuilder)object).append("\u6e32\u67d3\u7ed3\u675f\u83b7\u53d6\u7684\u5bbd\u5ea6\u4e3a ");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", \u539f\u59cb\u5bbd\u5ea6\u4e3a ");
        ((StringBuilder)object).append(n9);
        String string2 = ((StringBuilder)object).toString();
        int n10 = 4;
        Object object2 = a$a;
        a$a.f(a$a, "ShortTVDiscoverCategoryView", string2, false, n10, null);
        n9 = e.f();
        int n11 = a0.a(32.0f);
        n9 = n9 - n11 - n8;
        float f10 = 16.0f;
        n11 = a0.a(f10);
        int n12 = (n9 -= n11) / 2;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("\u8ba1\u7b97\u5f97\u51fa, ivAll.width = ");
        ((StringBuilder)object2).append(n8);
        ((StringBuilder)object2).append(", viewWidth = ");
        ((StringBuilder)object2).append(n12);
        string2 = ((StringBuilder)object2).toString();
        object2 = a$a;
        a$a.f(a$a, "ShortTVDiscoverCategoryView", string2, false, n10, null);
        object2 = ShortTvCategoryView.access$getViewBinding$p((ShortTvCategoryView)this.a).d;
        object = ((View)object2).getLayoutParams();
        if (object != null) {
            ((ViewGroup.LayoutParams)object).width = n12;
        }
        ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
        object2 = ShortTvCategoryView.access$getViewBinding$p((ShortTvCategoryView)this.a).c;
        object = ((View)object2).getLayoutParams();
        if (object != null) {
            ((ViewGroup.LayoutParams)object).width = n12;
        }
        ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
        object2 = ShortTvCategoryView.access$getViewBinding$p((ShortTvCategoryView)this.a).b;
        object = ((View)object2).getLayoutParams();
        if (object != null) {
            ((ViewGroup.LayoutParams)object).width = n8;
        }
        ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
    }
}

