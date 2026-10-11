package com.transsnet.downloader.util;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class p implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f71924a;

    public /* synthetic */ p(Ref.ObjectRef objectRef) {
        this.f71924a = objectRef;
    }

    public final Object invoke(Object obj) {
        return DownloadUtil.M(this.f71924a, (String) obj);
    }
}
