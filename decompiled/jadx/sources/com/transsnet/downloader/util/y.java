package com.transsnet.downloader.util;

import android.content.Context;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class y implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f71936a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f71937b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f71938c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ List f71939d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f71940e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f71941f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f71942g;

    public /* synthetic */ y(boolean z10, Context context, String str, List list, String str2, boolean z11, int i11) {
        this.f71936a = z10;
        this.f71937b = context;
        this.f71938c = str;
        this.f71939d = list;
        this.f71940e = str2;
        this.f71941f = z11;
        this.f71942g = i11;
    }

    public final Object invoke(Object obj) {
        return LocalVideoNotExistUtil$showErrorDialog$1.g(this.f71936a, this.f71937b, this.f71938c, this.f71939d, this.f71940e, this.f71941f, this.f71942g, ((Integer) obj).intValue());
    }
}
