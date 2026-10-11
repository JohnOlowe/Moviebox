package com.transsnet.downloader.popup;

import android.content.Context;
import kotlin.jvm.functions.Function3;

/* compiled from: source */
public final /* synthetic */ class f implements Function3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PopupManager f71533a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f71534b;

    public /* synthetic */ f(PopupManager popupManager, Context context) {
        this.f71533a = popupManager;
        this.f71534b = context;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return PopupManager.G(this.f71533a, this.f71534b, ((Integer) obj).intValue(), (String) obj2, (String) obj3);
    }
}
