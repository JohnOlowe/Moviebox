package com.transsion.member;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import hj.i;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class z0 {

    /* renamed from: a  reason: collision with root package name */
    public static final z0 f55816a = new z0();

    private z0() {
    }

    public final boolean a(LinearLayoutManager linearLayoutManager, int i11, String str) {
        int findLastVisibleItemPosition;
        Intrinsics.h(str, "pageName");
        if (linearLayoutManager == null || i11 <= 0 || (findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition()) < 0 || findLastVisibleItemPosition < i11 / 2) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "list");
        linkedHashMap.put("moduleName", "svip_features");
        i.f61672a.s(str, "feature_browser", linkedHashMap);
        return true;
    }
}
