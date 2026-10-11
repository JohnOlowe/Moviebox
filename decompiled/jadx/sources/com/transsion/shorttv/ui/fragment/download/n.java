package com.transsion.shorttv.ui.fragment.download;

import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.FragmentActivity;
import com.transsion.shorttv.bean.Subject;
import kotlin.jvm.functions.Function3;

/* compiled from: source */
public final /* synthetic */ class n implements Function3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTVDownloadReFragment f65586a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f65587b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Subject f65588c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f65589d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ LinearLayoutCompat f65590e;

    public /* synthetic */ n(ShortTVDownloadReFragment shortTVDownloadReFragment, FragmentActivity fragmentActivity, Subject subject, int i11, LinearLayoutCompat linearLayoutCompat) {
        this.f65586a = shortTVDownloadReFragment;
        this.f65587b = fragmentActivity;
        this.f65588c = subject;
        this.f65589d = i11;
        this.f65590e = linearLayoutCompat;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return ShortTVDownloadReFragment.Y1(this.f65586a, this.f65587b, this.f65588c, this.f65589d, this.f65590e, ((Boolean) obj).booleanValue(), (String) obj2, (String) obj3);
    }
}
