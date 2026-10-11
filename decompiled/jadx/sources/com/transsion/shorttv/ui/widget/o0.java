package com.transsion.shorttv.ui.widget;

import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.utils.ShortTvVideoCtrBean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class o0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTvVideoItemView f65808a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f65809b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ShortTVItem f65810c;

    public /* synthetic */ o0(ShortTvVideoItemView shortTvVideoItemView, Ref.IntRef intRef, ShortTVItem shortTVItem) {
        this.f65808a = shortTvVideoItemView;
        this.f65809b = intRef;
        this.f65810c = shortTVItem;
    }

    public final Object invoke(Object obj) {
        return ShortTvVideoItemView.A0(this.f65808a, this.f65809b, this.f65810c, (ShortTvVideoCtrBean) obj);
    }
}
