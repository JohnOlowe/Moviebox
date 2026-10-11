package com.transsion.usercenter.devicemanagement.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.transsion.baselib.locale.d;
import com.transsion.usercenter.R$drawable;
import com.transsion.usercenter.devicemanagement.model.LinkedDeviceDto;
import com.transsion.usercenter.devicemanagement.model.UpgradeRightDto;
import com.transsion.usercenter.devicemanagement.repository.DeviceManagementRepository;
import ih.b;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import jw.e;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class DeviceManagementViewModel extends t0 {

    /* renamed from: d  reason: collision with root package name */
    public static final a f68818d = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final DeviceManagementRepository f68819a = new DeviceManagementRepository();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final b0 f68820b;

    /* renamed from: c  reason: collision with root package name */
    private final LiveData f68821c;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public DeviceManagementViewModel() {
        b0 b0Var = new b0();
        this.f68820b = b0Var;
        this.f68821c = b0Var;
    }

    private final String h(Long l11) {
        if (l11 != null) {
            if (l11.longValue() <= 0) {
                l11 = null;
            }
            if (l11 != null) {
                return new SimpleDateFormat("dd/MM/yy", Locale.US).format(new Date(TimeUnit.SECONDS.toMillis(l11.longValue())));
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final String i(String str) {
        if (str != null) {
            if (StringsKt.q0(str)) {
                str = null;
            }
            if (str != null) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
                simpleDateFormat.setLenient(false);
                ParsePosition parsePosition = new ParsePosition(0);
                Date parse = simpleDateFormat.parse(str, parsePosition);
                if (parse == null || parsePosition.getIndex() != str.length()) {
                    return str;
                }
                return new SimpleDateFormat("MMM dd, yyyy", j()).format(parse);
            }
        }
        return null;
    }

    private final Locale j() {
        d.b bVar = d.f1643f;
        Locale j11 = bVar.e().j();
        if (j11 == null) {
            Locale locale = Locale.ENGLISH;
            Intrinsics.g(locale, "ENGLISH");
            return locale;
        }
        Iterable S = ArraysKt.S(bVar.f());
        boolean z10 = false;
        if (!(S instanceof Collection) || !((Collection) S).isEmpty()) {
            Iterator it = S.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.c(new Locale((String) it.next()).getLanguage(), j11.getLanguage())) {
                        z10 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (!z10) {
            j11 = null;
        }
        if (j11 != null) {
            return j11;
        }
        Locale locale2 = Locale.ENGLISH;
        Intrinsics.g(locale2, "ENGLISH");
        return locale2;
    }

    /* access modifiers changed from: private */
    public final int m(Integer num) {
        int i11;
        if (num != null) {
            i11 = num.intValue();
        } else {
            i11 = 0;
        }
        return RangesKt.f(i11, 0);
    }

    /* access modifiers changed from: private */
    public final jw.d n(LinkedDeviceDto linkedDeviceDto) {
        boolean z10;
        String str;
        int i11;
        String h11 = b.f2362a.h();
        String deviceId = linkedDeviceDto.getDeviceId();
        if (deviceId == null || !(!StringsKt.q0(deviceId)) || !Intrinsics.c(linkedDeviceDto.getDeviceId(), h11)) {
            z10 = false;
        } else {
            z10 = true;
        }
        String deviceName = linkedDeviceDto.getDeviceName();
        String str2 = "";
        if (deviceName == null) {
            str = str2;
        } else {
            str = deviceName;
        }
        String h12 = h(linkedDeviceDto.getLoginTimestamp());
        String icon = linkedDeviceDto.getIcon();
        String deviceName2 = linkedDeviceDto.getDeviceName();
        if (deviceName2 == null) {
            deviceName2 = str2;
        }
        if (!StringsKt.a0(deviceName2, "tv", true)) {
            String deviceName3 = linkedDeviceDto.getDeviceName();
            if (deviceName3 == null) {
                deviceName3 = str2;
            }
            if (!StringsKt.a0(deviceName3, "television", true)) {
                String deviceName4 = linkedDeviceDto.getDeviceName();
                if (deviceName4 == null) {
                    deviceName4 = str2;
                }
                if (!StringsKt.a0(deviceName4, "web", true)) {
                    String deviceName5 = linkedDeviceDto.getDeviceName();
                    if (deviceName5 != null) {
                        str2 = deviceName5;
                    }
                    if (!StringsKt.a0(str2, "browser", true)) {
                        i11 = R$drawable.ic_device_linked_phone;
                        return new jw.d(str, h12, z10, icon, i11);
                    }
                }
                i11 = R$drawable.ic_device_linked_phone;
                return new jw.d(str, h12, z10, icon, i11);
            }
        }
        i11 = R$drawable.ic_device_linked_tv;
        return new jw.d(str, h12, z10, icon, i11);
    }

    /* access modifiers changed from: private */
    public final e o(UpgradeRightDto upgradeRightDto) {
        String featureIcon = upgradeRightDto.getFeatureIcon();
        String featureName = upgradeRightDto.getFeatureName();
        if (featureName == null) {
            featureName = "";
        }
        return new e(featureIcon, featureName, upgradeRightDto.getFeatureLink(), m(upgradeRightDto.getBasicCount()), m(upgradeRightDto.getProCount()));
    }

    public final LiveData k() {
        return this.f68821c;
    }

    public final void l() {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new DeviceManagementViewModel$loadData$1(this, (Continuation<? super DeviceManagementViewModel$loadData$1>) null), 3, (Object) null);
    }
}
