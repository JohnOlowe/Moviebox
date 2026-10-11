package com.transsion.shorttv.ui.fragment.download;

import androidx.appcompat.widget.LinearLayoutCompat;
import com.transsion.shorttv.bean.Subject;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class p implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTVDownloadReFragment f65592a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LinearLayoutCompat f65593b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Subject f65594c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f65595d;

    public /* synthetic */ p(ShortTVDownloadReFragment shortTVDownloadReFragment, LinearLayoutCompat linearLayoutCompat, Subject subject, int i11) {
        this.f65592a = shortTVDownloadReFragment;
        this.f65593b = linearLayoutCompat;
        this.f65594c = subject;
        this.f65595d = i11;
    }

    public final Object invoke(Object obj) {
        return ShortTVDownloadReFragment.a2(this.f65592a, this.f65593b, this.f65594c, this.f65595d, ((Boolean) obj).booleanValue());
    }
}
