package com.transsion.search_pugc.fragment.result.provider;

import android.view.MotionEvent;
import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.fragment.result.adapter.a;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class g implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FooterStretchRecyclerView f64660a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f64661b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f64662c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Ref.BooleanRef f64663d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ k f64664e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ SearchResultItem f64665f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f64666g;

    public /* synthetic */ g(FooterStretchRecyclerView footerStretchRecyclerView, a aVar, Ref.FloatRef floatRef, Ref.BooleanRef booleanRef, k kVar, SearchResultItem searchResultItem, BaseViewHolder baseViewHolder) {
        this.f64660a = footerStretchRecyclerView;
        this.f64661b = aVar;
        this.f64662c = floatRef;
        this.f64663d = booleanRef;
        this.f64664e = kVar;
        this.f64665f = searchResultItem;
        this.f64666g = baseViewHolder;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return k.I(this.f64660a, this.f64661b, this.f64662c, this.f64663d, this.f64664e, this.f64665f, this.f64666g, view, motionEvent);
    }
}
