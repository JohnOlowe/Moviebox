package com.transsion.shorttv.ui.widget;

import androidx.appcompat.widget.AppCompatTextView;
import com.transsion.shorttv.bean.Subject;
import js.e;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class k0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTvVideoItemView f65794a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Subject f65795b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f65796c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ e f65797d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ AppCompatTextView f65798e;

    public /* synthetic */ k0(ShortTvVideoItemView shortTvVideoItemView, Subject subject, int i11, e eVar, AppCompatTextView appCompatTextView) {
        this.f65794a = shortTvVideoItemView;
        this.f65795b = subject;
        this.f65796c = i11;
        this.f65797d = eVar;
        this.f65798e = appCompatTextView;
    }

    public final Object invoke(Object obj) {
        return ShortTvVideoItemView.e1(this.f65794a, this.f65795b, this.f65796c, this.f65797d, this.f65798e, ((Boolean) obj).booleanValue());
    }
}
