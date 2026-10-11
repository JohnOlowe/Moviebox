package com.transsnet.downloader.popup;

import android.net.Uri;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class i implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f71540a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f71541b;

    public /* synthetic */ i(String str, Function1 function1) {
        this.f71540a = str;
        this.f71541b = function1;
    }

    public final Object invoke(Object obj) {
        return PopupManager.I(this.f71540a, this.f71541b, (Uri) obj);
    }
}
