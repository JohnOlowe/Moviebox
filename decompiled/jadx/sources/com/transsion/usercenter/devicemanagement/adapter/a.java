package com.transsion.usercenter.devicemanagement.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import gw.b;
import gw.c;
import gw.d;
import gw.f;
import gw.g;
import java.util.List;
import jw.a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\t\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/transsion/usercenter/devicemanagement/adapter/a;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Ljw/a;", "<init>", "()V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class a extends BaseProviderMultiAdapter<jw.a> {
    public a() {
        super((List) null, 1, (DefaultConstructorMarker) null);
        F1(new g());
        F1(new b());
        F1(new f());
        F1(new d());
        F1(new c());
    }

    /* access modifiers changed from: protected */
    public int N1(List<? extends jw.a> list, int i11) {
        Intrinsics.h(list, "data");
        jw.a aVar = (jw.a) list.get(i11);
        if (aVar instanceof a.e) {
            return 1;
        }
        if (aVar instanceof a.C0817a) {
            return 2;
        }
        if (Intrinsics.c(aVar, a.d.f74224a)) {
            return 3;
        }
        if (aVar instanceof a.c) {
            return 4;
        }
        if (aVar instanceof a.b) {
            return 5;
        }
        throw new NoWhenBranchMatchedException();
    }
}
