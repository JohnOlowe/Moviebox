package com.transsion.baselib.locale;

import android.content.Context;
import com.transsion.baselib.locale.d;
import java.util.Locale;

/* compiled from: source */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f52544a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Locale f52545b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Locale f52546c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Context f52547d;

    public /* synthetic */ c(d dVar, Locale locale, Locale locale2, Context context) {
        this.f52544a = dVar;
        this.f52545b = locale;
        this.f52546c = locale2;
        this.f52547d = context;
    }

    public final void run() {
        d.a.b(this.f52544a, this.f52545b, this.f52546c, this.f52547d);
    }
}
