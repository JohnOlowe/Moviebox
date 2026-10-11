/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import android.content.Context;
import androidx.appcompat.widget.AppCompatImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.bean.Cover;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.ui.adapter.ShortTVTrendingAdapter$loadBuiltInCover$1;
import et.b;
import et.b$a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import r6.f;

public final class ShortTVTrendingAdapter
extends BaseQuickAdapter
implements r6.i {
    private final String F;
    private final boolean G;

    public ShortTVTrendingAdapter(String string2, boolean bl) {
        Intrinsics.h(string2, "pageName");
        int n8 = R$layout.pugc_short_tv_item_trending;
        super(n8, null, 2, null);
        this.F = string2;
        this.G = bl;
    }

    private final void C1(AppCompatImageView appCompatImageView, Subject subject) {
        n0 n02 = o0.a(y0.c());
        ShortTVTrendingAdapter$loadBuiltInCover$1 shortTVTrendingAdapter$loadBuiltInCover$1 = new ShortTVTrendingAdapter$loadBuiltInCover$1(subject, appCompatImageView, null);
        i.d(n02, null, null, shortTVTrendingAdapter$loadBuiltInCover$1, 3, null);
    }

    private final void D1(AppCompatImageView appCompatImageView, Subject subject) {
        b$a b$a = b.a;
        Context context = appCompatImageView.getContext();
        Intrinsics.g(context, "getContext(...)");
        Object object = subject.getCover();
        Object object2 = "";
        Object object3 = object != null && (object = ((Cover)object).getUrl()) != null ? object : object2;
        int n8 = R$color.short_tv_module_04;
        object = subject.getCover();
        Object object4 = object != null && (object = ((Cover)object).getThumbnail()) != null ? object : object2;
        object = appCompatImageView;
        object2 = object3;
        b$a.m(b$a, context, appCompatImageView, (String)object3, n8, 0, false, (String)object4, false, false, false, false, false, 0, 8112, null);
    }

    protected void B1(BaseViewHolder baseViewHolder, Subject subject) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(subject, "item");
    }

    public f b(BaseQuickAdapter baseQuickAdapter) {
        Intrinsics.h(baseQuickAdapter, "baseQuickAdapter");
        f f9 = new f(baseQuickAdapter);
        return f9;
    }
}

