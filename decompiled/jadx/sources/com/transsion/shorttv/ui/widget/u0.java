package com.transsion.shorttv.ui.widget;

import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import com.transsion.shorttv.bean.Subject;
import js.e;
import kotlin.jvm.functions.Function3;

/* compiled from: source */
public final /* synthetic */ class u0 implements Function3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTvVideoItemView f65825a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f65826b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Subject f65827c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f65828d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ AppCompatTextView f65829e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ e f65830f;

    public /* synthetic */ u0(ShortTvVideoItemView shortTvVideoItemView, FragmentActivity fragmentActivity, Subject subject, int i11, AppCompatTextView appCompatTextView, e eVar) {
        this.f65825a = shortTvVideoItemView;
        this.f65826b = fragmentActivity;
        this.f65827c = subject;
        this.f65828d = i11;
        this.f65829e = appCompatTextView;
        this.f65830f = eVar;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return ShortTvVideoItemView.c1(this.f65825a, this.f65826b, this.f65827c, this.f65828d, this.f65829e, this.f65830f, ((Boolean) obj).booleanValue(), (String) obj2, (String) obj3);
    }
}
