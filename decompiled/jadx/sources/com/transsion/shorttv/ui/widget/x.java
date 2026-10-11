package com.transsion.shorttv.ui.widget;

import com.transsion.shorttv.ad.playeroverlayad.ShortTvPlayerOverlayAdContainer;
import com.transsion.shorttv.ad.playeroverlayad.a;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class x implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f65840a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ShortTvVideoItemView f65841b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ShortTvPlayerOverlayAdContainer f65842c;

    public /* synthetic */ x(a aVar, ShortTvVideoItemView shortTvVideoItemView, ShortTvPlayerOverlayAdContainer shortTvPlayerOverlayAdContainer) {
        this.f65840a = aVar;
        this.f65841b = shortTvVideoItemView;
        this.f65842c = shortTvPlayerOverlayAdContainer;
    }

    public final Object invoke(Object obj) {
        return ShortTvVideoItemView.l0(this.f65840a, this.f65841b, this.f65842c, ((Boolean) obj).booleanValue());
    }
}
