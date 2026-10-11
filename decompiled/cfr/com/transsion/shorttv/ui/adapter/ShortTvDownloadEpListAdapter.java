/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.adapter.ShortTvDownloadEpListAdapter$EpisodeViewHolder;
import com.transsion.shorttv.ui.adapter.i;
import com.transsion.shorttv.ui.widget.ShortTvDownloadEpItemView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import js.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zr.b;

public final class ShortTvDownloadEpListAdapter
extends RecyclerView$Adapter {
    private final List a;
    private Subject b;
    private Function1 c;

    public ShortTvDownloadEpListAdapter() {
        ArrayList arrayList;
        this.a = arrayList = new ArrayList();
    }

    public static /* synthetic */ void g(ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter, d d9, View view) {
        ShortTvDownloadEpListAdapter.j(shortTvDownloadEpListAdapter, d9, view);
    }

    private static final void j(ShortTvDownloadEpListAdapter object, d object2, View view) {
        object = ((ShortTvDownloadEpListAdapter)object).c;
        if (object != null) {
            int n8 = ((d)object2).b();
            object2 = n8;
            object.invoke(object2);
        }
    }

    public final List getData() {
        return this.a;
    }

    public int getItemCount() {
        return this.a.size();
    }

    public void h(ShortTvDownloadEpListAdapter$EpisodeViewHolder object, int n8) {
        Intrinsics.h(object, "holder");
        d d9 = (d)this.a.get(n8);
        Object object2 = ((ShortTvDownloadEpListAdapter$EpisodeViewHolder)object).f();
        int bl = d9.b() + 1;
        ((ShortTvDownloadEpItemView)object2).showIndex(bl);
        object2 = zr.b.a;
        Subject subject = this.b;
        ShortTVItem shortTVItem = d9.a();
        boolean bl2 = ((b)object2).c(subject, shortTVItem);
        ((ShortTvDownloadEpListAdapter$EpisodeViewHolder)object).f().showLockedImg(bl2);
        object2 = ((ShortTvDownloadEpListAdapter$EpisodeViewHolder)object).f();
        boolean bl3 = d9.d();
        ((ShortTvDownloadEpItemView)object2).setSelect(bl3);
        object2 = ((ShortTvDownloadEpListAdapter$EpisodeViewHolder)object).f();
        boolean bl4 = d9.c();
        ((ShortTvDownloadEpItemView)object2).showDownloadedImg(bl4);
        object = ((ShortTvDownloadEpListAdapter$EpisodeViewHolder)object).f();
        object2 = new i(this, d9);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public void i(ShortTvDownloadEpListAdapter$EpisodeViewHolder object, int n8, List object2) {
        Intrinsics.h(object, "holder");
        Object object3 = "payloads";
        Intrinsics.h(object2, (String)object3);
        super.onBindViewHolder((RecyclerView$b0)object, n8, (List)object2);
        Object object4 = object2;
        object4 = (Collection)object2;
        n8 = object4.isEmpty() ? 1 : 0;
        if (n8 == 0) {
            n8 = 0;
            object4 = object2.get(0);
            boolean bl = object4 instanceof d;
            if (bl) {
                object2 = zr.b.a;
                object3 = this.b;
                object4 = (d)object4;
                ShortTVItem shortTVItem = ((d)object4).a();
                bl = ((b)object2).c((Subject)object3, shortTVItem);
                object3 = ((ShortTvDownloadEpListAdapter$EpisodeViewHolder)object).f();
                ((ShortTvDownloadEpItemView)object3).showLockedImg(bl);
                object2 = ((ShortTvDownloadEpListAdapter$EpisodeViewHolder)object).f();
                boolean bl2 = ((d)object4).d();
                ((ShortTvDownloadEpItemView)object2).setSelect(bl2);
                object = ((ShortTvDownloadEpListAdapter$EpisodeViewHolder)object).f();
                n8 = ((d)object4).c() ? 1 : 0;
                ((ShortTvDownloadEpItemView)object).showDownloadedImg(n8 != 0);
            }
        }
    }

    public ShortTvDownloadEpListAdapter$EpisodeViewHolder k(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        object = ((View)object).getContext();
        Intrinsics.g(object, "getContext(...)");
        ShortTvDownloadEpItemView shortTvDownloadEpItemView = new ShortTvDownloadEpItemView((Context)object);
        shortTvDownloadEpItemView.useForDownloadList();
        object = new ViewGroup.LayoutParams(-1, -2);
        shortTvDownloadEpItemView.setLayoutParams((ViewGroup.LayoutParams)object);
        object = new ShortTvDownloadEpListAdapter$EpisodeViewHolder(shortTvDownloadEpItemView);
        return object;
    }

    public final void l(Function1 function1) {
        this.c = function1;
    }

    public final void m(Subject subject) {
        this.b = subject;
        this.notifyDataSetChanged();
    }
}

