package com.transsion.shorttv.base.locale;

import android.content.Context;
import com.transsion.shorttv.base.locale.d;
import java.util.Locale;

/* compiled from: source */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f65002a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Locale f65003b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Locale f65004c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Context f65005d;

    public /* synthetic */ c(d dVar, Locale locale, Locale locale2, Context context) {
        this.f65002a = dVar;
        this.f65003b = locale;
        this.f65004c = locale2;
        this.f65005d = context;
    }

    public final void run() {
        d.a.b(this.f65002a, this.f65003b, this.f65004c, this.f65005d);
    }
}
