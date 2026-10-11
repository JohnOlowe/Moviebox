/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.transsnet.downloader.adapter.DownloadShortTvEpListAdapter$EpisodeViewHolder;
import com.transsnet.downloader.adapter.u;
import com.transsnet.downloader.widget.DownloadShortTvEpItemView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import my.c;

public final class DownloadShortTvEpListAdapter
extends RecyclerView$Adapter {
    private final List a;
    private Function1 b;

    public DownloadShortTvEpListAdapter() {
        ArrayList arrayList;
        this.a = arrayList = new ArrayList();
    }

    public static /* synthetic */ void g(DownloadShortTvEpListAdapter downloadShortTvEpListAdapter, c c9, View view) {
        DownloadShortTvEpListAdapter.j(downloadShortTvEpListAdapter, c9, view);
    }

    private static final void j(DownloadShortTvEpListAdapter object, c object2, View view) {
        object = ((DownloadShortTvEpListAdapter)object).b;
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

    public void h(DownloadShortTvEpListAdapter$EpisodeViewHolder object, int n8) {
        Intrinsics.h(object, "holder");
        c c9 = (c)this.a.get(n8);
        Object object2 = ((DownloadShortTvEpListAdapter$EpisodeViewHolder)object).f();
        int bl = c9.a() + 1;
        ((DownloadShortTvEpItemView)object2).showIndex(bl);
        object2 = ((DownloadShortTvEpListAdapter$EpisodeViewHolder)object).f();
        boolean bl2 = c9.c() ^ true;
        ((DownloadShortTvEpItemView)object2).showLockImg(bl2);
        boolean bl3 = c9.c();
        if (bl3) {
            object2 = ((DownloadShortTvEpListAdapter$EpisodeViewHolder)object).f();
            boolean bl4 = c9.d();
            ((DownloadShortTvEpItemView)object2).setSelect(bl4);
            object2 = ((DownloadShortTvEpListAdapter$EpisodeViewHolder)object).f();
            boolean bl5 = c9.b();
            ((DownloadShortTvEpItemView)object2).showDownloadImg(bl5);
        }
        object = ((DownloadShortTvEpListAdapter$EpisodeViewHolder)object).f();
        object2 = new u(this, c9);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public void i(DownloadShortTvEpListAdapter$EpisodeViewHolder object, int n8, List object2) {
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
                object2 = ((DownloadShortTvEpListAdapter$EpisodeViewHolder)object).f();
                object3 = (c)object3;
                boolean bl2 = ((c)object3).c() ^ true;
                ((DownloadShortTvEpItemView)object2).showLockImg(bl2);
                bl = ((c)object3).c();
                if (bl) {
                    object2 = ((DownloadShortTvEpListAdapter$EpisodeViewHolder)object).f();
                    bl2 = ((c)object3).d();
                    ((DownloadShortTvEpItemView)object2).setSelect(bl2);
                    object = ((DownloadShortTvEpListAdapter$EpisodeViewHolder)object).f();
                    n8 = ((c)object3).b() ? 1 : 0;
                    ((DownloadShortTvEpItemView)object).showDownloadImg(n8 != 0);
                }
            }
        }
    }

    public DownloadShortTvEpListAdapter$EpisodeViewHolder k(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        object = ((View)object).getContext();
        Intrinsics.g(object, "getContext(...)");
        DownloadShortTvEpItemView downloadShortTvEpItemView = new DownloadShortTvEpItemView((Context)object);
        object = new ViewGroup.LayoutParams(-1, -2);
        downloadShortTvEpItemView.setLayoutParams((ViewGroup.LayoutParams)object);
        object = new DownloadShortTvEpListAdapter$EpisodeViewHolder(downloadShortTvEpItemView);
        return object;
    }

    public final void l(Function1 function1) {
        this.b = function1;
    }
}

