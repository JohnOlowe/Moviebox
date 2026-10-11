package com.transsnet.login.country;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.gslb.Utils;
import com.transsnet.loginapi.bean.Country;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import xy.a;

/* compiled from: source */
public final class SelectCountryViewModel extends b {

    /* renamed from: b  reason: collision with root package name */
    private final b0 f72235b = new b0();

    /* renamed from: c  reason: collision with root package name */
    private final b0 f72236c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private final b0 f72237d = new b0();

    /* renamed from: e  reason: collision with root package name */
    private final b0 f72238e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private HashMap f72239f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SelectCountryViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
        l();
    }

    private final Integer g(String str) {
        HashMap hashMap = this.f72239f;
        if (hashMap == null) {
            return null;
        }
        Intrinsics.e(hashMap);
        return (Integer) hashMap.get(str);
    }

    private final String h(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String substring = str.substring(0, 1);
        Intrinsics.g(substring, "substring(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.g(locale, "getDefault(...)");
        String upperCase = substring.toUpperCase(locale);
        Intrinsics.g(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    private final void l() {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new SelectCountryViewModel$initData$1(this, (Continuation<? super SelectCountryViewModel$initData$1>) null), 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void m() {
        ArrayList a11 = yy.b.b().a(b());
        Intrinsics.g(a11, "getCountryList_toArrayList(...)");
        CollectionsKt.A(a11, new g(new f()));
        p(a11);
    }

    /* access modifiers changed from: private */
    public static final int n(Country country, Country country2) {
        Intrinsics.h(country, "obj");
        return country.compareTo(country2);
    }

    /* access modifiers changed from: private */
    public static final int o(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    private final void p(List list) {
        if (list == null || list.isEmpty()) {
            this.f72236c.n((Object) null);
            return;
        }
        if (this.f72239f == null) {
            this.f72239f = new HashMap();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Country country = (Country) it.next();
            String country2 = country.getCountry();
            Intrinsics.g(country2, "getCountry(...)");
            String h11 = h(country2);
            if (!TextUtils.isEmpty(h11) && !CollectionsKt.b0(arrayList, h11)) {
                country.setIndex(h11);
                Intrinsics.e(h11);
                arrayList.add(h11);
                Integer valueOf = Integer.valueOf(i11);
                HashMap hashMap = this.f72239f;
                Intrinsics.e(hashMap);
                hashMap.put(h11, valueOf);
            }
            i11++;
        }
        arrayList.add(Utils.SEPARATOR);
        HashMap hashMap2 = this.f72239f;
        Intrinsics.e(hashMap2);
        hashMap2.put(Utils.SEPARATOR, Integer.valueOf(i11 - 1));
        this.f72235b.n(list);
        this.f72236c.n(arrayList);
    }

    public final LiveData f() {
        return this.f72235b;
    }

    public final LiveData i() {
        return this.f72237d;
    }

    public final LiveData j() {
        return this.f72238e;
    }

    public final LiveData k() {
        return this.f72236c;
    }

    public final void q(String str) {
        Intrinsics.h(str, "index");
        this.f72237d.q(g(str));
    }

    public final void r(Country country) {
        if (country != null) {
            this.f72238e.q(new a(country));
        }
    }
}
