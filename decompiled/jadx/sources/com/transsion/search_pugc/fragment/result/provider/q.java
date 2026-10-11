package com.transsion.search_pugc.fragment.result.provider;

import android.view.MotionEvent;
import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.fragment.result.adapter.a;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class q implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FooterStretchRecyclerView f64677a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f64678b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Ref.FloatRef f64679c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Ref.BooleanRef f64680d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ s f64681e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ SearchResultItem f64682f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f64683g;

    public /* synthetic */ q(FooterStretchRecyclerView footerStretchRecyclerView, a aVar, Ref.FloatRef floatRef, Ref.BooleanRef booleanRef, s sVar, SearchResultItem searchResultItem, BaseViewHolder baseViewHolder) {
        this.f64677a = footerStretchRecyclerView;
        this.f64678b = aVar;
        this.f64679c = floatRef;
        this.f64680d = booleanRef;
        this.f64681e = sVar;
        this.f64682f = searchResultItem;
        this.f64683g = baseViewHolder;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return s.J(this.f64677a, this.f64678b, this.f64679c, this.f64680d, this.f64681e, this.f64682f, this.f64683g, view, motionEvent);
    }
}
