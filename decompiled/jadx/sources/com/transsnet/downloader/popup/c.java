package com.transsnet.downloader.popup;

import android.content.Context;
import kotlin.jvm.functions.Function3;

/* compiled from: source */
public final /* synthetic */ class c implements Function3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PopupManager f71526a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f71527b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f71528c;

    public /* synthetic */ c(PopupManager popupManager, Context context, String str) {
        this.f71526a = popupManager;
        this.f71527b = context;
        this.f71528c = str;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return PopupManager.E(this.f71526a, this.f71527b, this.f71528c, ((Integer) obj).intValue(), (String) obj2, (String) obj3);
    }
}
