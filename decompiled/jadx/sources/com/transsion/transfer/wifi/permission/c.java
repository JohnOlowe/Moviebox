package com.transsion.transfer.wifi.permission;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\t\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/transsion/transfer/wifi/permission/c;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/transfer/wifi/permission/PermissionsBean;", "<init>", "()V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "Transfer_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class c extends BaseProviderMultiAdapter<PermissionsBean> {
    public c() {
        super((List) null, 1, (DefaultConstructorMarker) null);
        F1(new b());
    }

    /* access modifiers changed from: protected */
    public int N1(List<PermissionsBean> list, int i11) {
        Intrinsics.h(list, "data");
        return list.get(i11).getItemType();
    }
}
