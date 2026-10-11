/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.transsion.shorttv_pugc.ui.adapter.ShortTvDownloadEpListAdapter$EpisodeViewHolder;
import com.transsion.shorttv_pugc.ui.adapter.f;
import com.transsion.shorttv_pugc.ui.widget.ShortTvDownloadEpItemView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ot.c;

public final class ShortTvDownloadEpListAdapter
extends RecyclerView$Adapter {
    private final List a;
    private Function1 b;

    public ShortTvDownloadEpListAdapter() {
        ArrayList arrayList;
        this.a = arrayList = new ArrayList();
    }

    public static /* synthetic */ void g(ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter, c c9, View view) {
        ShortTvDownloadEpListAdapter.j(shortTvDownloadEpListAdapter, c9, view);
    }

    private static final void j(ShortTvDownloadEpListAdapter object, c object2, View view) {
        object = ((ShortTvDownloadEpListAdapter)object).b;
        if (object != null) {
            int n8 = ((c)object2).a();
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
        c c9 = (c)this.a.get(n8);
        Object object2 = ((ShortTvDownloadEpListAdapter$EpisodeViewHolder)object).f();
        int bl = c9.a() + 1;
        ((ShortTvDownloadEpItemView)object2).showIndex(bl);
        object2 = ((ShortTvDownloadEpListAdapter$EpisodeViewHolder)object).f();
        boolean bl2 = c9.c() ^ true;
        ((ShortTvDownloadEpItemView)object2).showDownloadLockImg(bl2);
        boolean bl3 = c9.c();
        if (bl3) {
            object2 = ((ShortTvDownloadEpListAdapter$EpisodeViewHolder)object).f();
            boolean bl4 = c9.d();
            ((ShortTvDownloadEpItemView)object2).setSelect(bl4);
            object2 = ((ShortTvDownloadEpListAdapter$EpisodeViewHolder)object).f();
            boolean bl5 = c9.b();
            ((ShortTvDownloadEpItemView)object2).showDownloadImg(bl5);
        }
        object = ((ShortTvDownloadEpListAdapter$EpisodeViewHolder)object).f();
        object2 = new f(this, c9);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public void i(ShortTvDownloadEpListAdapter$EpisodeViewHolder object, int n8, List object2) {
        Intrinsics.h(object, "holder");
        String string2 = "payloads";
        Intrinsics.h(object2, string2);
        super.onBindViewHolder((RecyclerView$b0)object, n8, (List)object2);
        Object object3 = object2;
        object3 = (Collection)object2;
        n8 = object3.isEmpty() ? 1 : 0;
        if (n8 == 0) {
            n8 = 0;
            object3 = object2.get(0);
            boolean bl = object3 instanceof c;
            if (bl) {
                object2 = ((ShortTvDownloadEpListAdapter$EpisodeViewHolder)object).f();
                object3 = (c)object3;
                boolean bl2 = ((c)object3).c() ^ true;
                ((ShortTvDownloadEpItemView)object2).showDownloadLockImg(bl2);
                bl = ((c)object3).c();
                if (bl) {
                    object2 = ((ShortTvDownloadEpListAdapter$EpisodeViewHolder)object).f();
                    bl2 = ((c)object3).d();
                    ((ShortTvDownloadEpItemView)object2).setSelect(bl2);
                    object = ((ShortTvDownloadEpListAdapter$EpisodeViewHolder)object).f();
                    n8 = ((c)object3).b() ? 1 : 0;
                    ((ShortTvDownloadEpItemView)object).showDownloadImg(n8 != 0);
                }
            }
        }
    }

    public ShortTvDownloadEpListAdapter$EpisodeViewHolder k(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        object = ((View)object).getContext();
        Intrinsics.g(object, "getContext(...)");
        ShortTvDownloadEpItemView shortTvDownloadEpItemView = new ShortTvDownloadEpItemView((Context)object);
        object = new ViewGroup.LayoutParams(-1, -2);
        shortTvDownloadEpItemView.setLayoutParams((ViewGroup.LayoutParams)object);
        object = new ShortTvDownloadEpListAdapter$EpisodeViewHolder(shortTvDownloadEpItemView);
        return object;
    }

    public final void l(Function1 function1) {
        this.b = function1;
    }
}

