package com.transsnet.downloader.popup;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class d implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PopupManager f71529a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f71530b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f71531c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Function2 f71532d;

    public /* synthetic */ d(PopupManager popupManager, Context context, boolean z10, Function2 function2) {
        this.f71529a = popupManager;
        this.f71530b = context;
        this.f71531c = z10;
        this.f71532d = function2;
    }

    public final Object invoke(Object obj) {
        return PopupManager.r(this.f71529a, this.f71530b, this.f71531c, this.f71532d, ((Boolean) obj).booleanValue());
    }
}
