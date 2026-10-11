package com.transsion.shorttv_pugc.base.locale;

import android.content.Context;
import com.transsion.shorttv_pugc.base.locale.d;
import java.util.Locale;

/* compiled from: source */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f65985a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Locale f65986b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Locale f65987c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Context f65988d;

    public /* synthetic */ c(d dVar, Locale locale, Locale locale2, Context context) {
        this.f65985a = dVar;
        this.f65986b = locale;
        this.f65987c = locale2;
        this.f65988d = context;
    }

    public final void run() {
        d.a.b(this.f65985a, this.f65986b, this.f65987c, this.f65988d);
    }
}
