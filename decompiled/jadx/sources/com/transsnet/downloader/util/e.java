package com.transsnet.downloader.util;

import android.net.Uri;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class e implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f71906a;

    public /* synthetic */ e(Function1 function1) {
        this.f71906a = function1;
    }

    public final Object invoke(Object obj) {
        return DocumentsUtils.l(this.f71906a, (Uri) obj);
    }
}
