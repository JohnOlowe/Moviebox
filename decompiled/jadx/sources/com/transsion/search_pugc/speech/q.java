package com.transsion.search_pugc.speech;

import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.k;
import com.cloud.tmc.integration.event.EventConstants;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.hisavana.common.tracking.TrackingKey;
import com.transsion.baselib.helper.a;
import java.util.LinkedHashMap;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public static final q f64745a = new q();

    /* renamed from: b  reason: collision with root package name */
    private static String f64746b;

    private q() {
    }

    public final void a() {
        a.f52514a.b("sr_dialog_cancel_btn", MapsKt.h());
    }

    public final void b() {
        a.f52514a.b("sr_mic_btn", MapsKt.h());
    }

    public final void c(String str, int i11) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(EventConstants.KEY_ACTION, "fail");
        linkedHashMap.put(NotificationCompat.CATEGORY_MESSAGE, str);
        linkedHashMap.put("code", String.valueOf(i11));
        linkedHashMap.put(TrackingKey.TRIGGER_ID, String.valueOf(f64746b));
        a.f52514a.a("sr_dialog_sr", linkedHashMap);
        f64746b = null;
    }

    public final void d() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(EventConstants.KEY_ACTION, "trigger");
        String a11 = d.f64730a.a(10);
        f64746b = a11;
        linkedHashMap.put(TrackingKey.TRIGGER_ID, String.valueOf(a11));
        a.f52514a.a("sr_dialog_sr", linkedHashMap);
    }

    public final void e() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(EventConstants.KEY_ACTION, NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS);
        linkedHashMap.put(TrackingKey.TRIGGER_ID, String.valueOf(f64746b));
        a.f52514a.a("sr_dialog_sr", linkedHashMap);
        f64746b = null;
    }

    public final void f() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(EventConstants.KEY_ACTION, "strategy");
        linkedHashMap.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, "two");
        linkedHashMap.put("model", k.a());
        a.f52514a.b("sr_dialog_sr", MapsKt.h());
    }
}
