/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result.provider;

import android.view.MotionEvent;
import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.fragment.result.adapter.a;
import com.transsion.search_pugc.fragment.result.provider.FooterStretchRecyclerView;
import com.transsion.search_pugc.fragment.result.provider.s;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;

public final class q
implements View.OnTouchListener {
    public final /* synthetic */ FooterStretchRecyclerView a;
    public final /* synthetic */ a b;
    public final /* synthetic */ Ref$FloatRef c;
    public final /* synthetic */ Ref$BooleanRef d;
    public final /* synthetic */ s e;
    public final /* synthetic */ SearchResultItem f;
    public final /* synthetic */ BaseViewHolder g;

    public /* synthetic */ q(FooterStretchRecyclerView footerStretchRecyclerView, a a9, Ref$FloatRef ref$FloatRef, Ref$BooleanRef ref$BooleanRef, s s8, SearchResultItem searchResultItem, BaseViewHolder baseViewHolder) {
        this.a = footerStretchRecyclerView;
        this.b = a9;
        this.c = ref$FloatRef;
        this.d = ref$BooleanRef;
        this.e = s8;
        this.f = searchResultItem;
        this.g = baseViewHolder;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        FooterStretchRecyclerView footerStretchRecyclerView = this.a;
        a a9 = this.b;
        Ref$FloatRef ref$FloatRef = this.c;
        Ref$BooleanRef ref$BooleanRef = this.d;
        s s8 = this.e;
        SearchResultItem searchResultItem = this.f;
        BaseViewHolder baseViewHolder = this.g;
        return s.B(footerStretchRecyclerView, a9, ref$FloatRef, ref$BooleanRef, s8, searchResultItem, baseViewHolder, view, motionEvent);
    }
}

