package com.transsion.push.helper;

import androidx.core.app.t;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.integration.event.EventConstants;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import hj.i;
import java.util.Calendar;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public static final g f59739a = new g();

    private g() {
    }

    public final void a(String str) {
        Intrinsics.h(str, "eventSource");
        boolean b11 = b();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(EventConstants.KEY_TIME, String.valueOf(Calendar.getInstance().get(11)));
        linkedHashMap.put("notify_enable", String.valueOf(b11));
        linkedHashMap.put("event_source", str);
        linkedHashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS);
        i.f61672a.s("notification", "fsnpost", linkedHashMap);
    }

    public final boolean b() {
        try {
            return t.d(Utils.a()).a();
        } catch (Exception unused) {
            return true;
        }
    }
}
