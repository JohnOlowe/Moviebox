package com.transsion.room.helper;

import androidx.fragment.app.FragmentActivity;
import java.util.List;
import kotlin.jvm.functions.Function1;
import ze.c;

/* compiled from: source */
public final /* synthetic */ class i implements c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f60483a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f60484b;

    public /* synthetic */ i(FragmentActivity fragmentActivity, Function1 function1) {
        this.f60483a = fragmentActivity;
        this.f60484b = function1;
    }

    public final void a(boolean z10, List list, List list2) {
        LocationPlaceHelper.w(this.f60483a, this.f60484b, z10, list, list2);
    }
}
