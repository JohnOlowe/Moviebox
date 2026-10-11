package com.transsion.mpush.core.interceptor;

import android.content.Context;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.config.PushConfig;
import com.transsion.mpush.core.utils.PushPreference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import lg.a;

/* compiled from: source */
public final class LocalFrequencyController {

    /* renamed from: a  reason: collision with root package name */
    public static final LocalFrequencyController f56431a = new LocalFrequencyController();

    /* compiled from: source */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final LocalPushMessage f56432a;

        /* renamed from: b  reason: collision with root package name */
        private final int f56433b;

        public a(LocalPushMessage localPushMessage, int i11) {
            Intrinsics.h(localPushMessage, "message");
            this.f56432a = localPushMessage;
            this.f56433b = i11;
        }

        public final LocalPushMessage a() {
            return this.f56432a;
        }

        public final int b() {
            return this.f56433b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.c(this.f56432a, aVar.f56432a) && this.f56433b == aVar.f56433b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (this.f56432a.hashCode() * 31) + this.f56433b;
        }

        public String toString() {
            LocalPushMessage localPushMessage = this.f56432a;
            int i11 = this.f56433b;
            return "TimedMessage(message=" + localPushMessage + ", pushSeconds=" + i11 + ")";
        }
    }

    private LocalFrequencyController() {
    }

    private final boolean b(LocalPushMessage localPushMessage, int i11, PushConfig pushConfig) {
        int i12;
        int i13;
        Integer v11;
        Integer v12;
        a.C0299a aVar = lg.a.f27369a;
        String messageId = localPushMessage.getMessageId();
        a.C0299a.f(aVar, "M_PUSH_SDK", "checkFrequency: msgId=" + messageId + ", source=" + i11, false, 4, (Object) null);
        if (!pushConfig.getEnable()) {
            a.C0299a.f(aVar, "M_PUSH_SDK", "checkFrequency: global switch disabled", false, 4, (Object) null);
            return false;
        } else if (i11 == 1 && Intrinsics.c(pushConfig.getBrightScreen(), Boolean.FALSE)) {
            a.C0299a.f(aVar, "M_PUSH_SDK", "checkFrequency: screen_on disabled in config", false, 4, (Object) null);
            return false;
        } else if (i11 != 2 || !Intrinsics.c(pushConfig.getUnlock(), Boolean.FALSE)) {
            int i14 = Calendar.getInstance().get(11);
            String startTime = pushConfig.getStartTime();
            if (startTime == null || (v12 = StringsKt.v(startTime)) == null) {
                i12 = 8;
            } else {
                i12 = v12.intValue();
            }
            String endTime = pushConfig.getEndTime();
            if (endTime == null || (v11 = StringsKt.v(endTime)) == null) {
                i13 = 22;
            } else {
                i13 = v11.intValue();
            }
            if (i12 > i14 || i14 > i13) {
                a.C0299a.f(aVar, "M_PUSH_SDK", "checkFrequency: outside active hours", false, 4, (Object) null);
                return false;
            } else if (localPushMessage.getMsgStatus() != 0) {
                int msgStatus = localPushMessage.getMsgStatus();
                a.C0299a.f(aVar, "M_PUSH_SDK", "checkFrequency: message already shown/clicked status=" + msgStatus, false, 4, (Object) null);
                return false;
            } else if (i11 == 1 && localPushMessage.getHasScreenOn()) {
                a.C0299a.f(aVar, "M_PUSH_SDK", "checkFrequency: message already shown for screen_on", false, 4, (Object) null);
                return false;
            } else if (i11 != 2 || !localPushMessage.getForceShow()) {
                localPushMessage.setTriggerSource(i11);
                return true;
            } else {
                a.C0299a.f(aVar, "M_PUSH_SDK", "checkFrequency: message already force shown for unlock", false, 4, (Object) null);
                return false;
            }
        } else {
            a.C0299a.f(aVar, "M_PUSH_SDK", "checkFrequency: unlock disabled in config", false, 4, (Object) null);
            return false;
        }
    }

    private final List c(List list) {
        if (list.size() <= 1) {
            return list;
        }
        Iterable iterable = list;
        Iterable<Pair> a12 = CollectionsKt.a1(iterable);
        if ((a12 instanceof Collection) && ((Collection) a12).isEmpty()) {
            return list;
        }
        for (Pair pair : a12) {
            if (((a) pair.component1()).b() > ((a) pair.component2()).b()) {
                return CollectionsKt.I0(iterable, new LocalFrequencyController$ensurePushTimeAscOrder$$inlined$sortedBy$1());
            }
        }
        return list;
    }

    private final PushConfig d(Context context) {
        PushConfig a11 = PushPreference.f56497a.a(context);
        if (a11 == null) {
            return new PushConfig(false, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, 511, (DefaultConstructorMarker) null);
        }
        return a11;
    }

    /* access modifiers changed from: private */
    public final Integer e(String str) {
        String obj;
        List S0;
        int size;
        if (!(str == null || (obj = StringsKt.n1(str).toString()) == null || (S0 = StringsKt.S0(obj, new String[]{":"}, false, 0, 6, (Object) null)) == null || 2 > (size = S0.size()) || size >= 4)) {
            int i11 = 0;
            Integer v11 = StringsKt.v((String) S0.get(0));
            if (v11 != null) {
                int intValue = v11.intValue();
                Integer v12 = StringsKt.v((String) S0.get(1));
                if (v12 != null) {
                    int intValue2 = v12.intValue();
                    if (S0.size() == 3) {
                        Integer v13 = StringsKt.v((String) S0.get(2));
                        if (v13 == null) {
                            return null;
                        }
                        i11 = v13.intValue();
                    }
                    if (intValue >= 0 && intValue < 24 && intValue2 >= 0 && intValue2 < 60 && i11 >= 0 && i11 < 60) {
                        return Integer.valueOf((intValue * 3600) + (intValue2 * 60) + i11);
                    }
                }
            }
        }
        return null;
    }

    private final LocalPushMessage f(List list, int i11, int i12, PushConfig pushConfig) {
        int i13;
        Integer v11;
        String pushGap = pushConfig.getPushGap();
        if (pushGap == null || (v11 = StringsKt.v(pushGap)) == null) {
            i13 = 2;
        } else {
            i13 = v11.intValue();
        }
        int f11 = ((i11 - i12) / RangesKt.f(i13, 1)) % list.size();
        if (f11 < 0 || f11 >= list.size()) {
            return null;
        }
        return (LocalPushMessage) list.get(f11);
    }

    private final LocalPushMessage g(List list, int i11, int i12) {
        a aVar;
        Iterator it = list.iterator();
        int i13 = 0;
        while (true) {
            Integer num = null;
            if (!it.hasNext()) {
                return null;
            }
            Object next = it.next();
            int i14 = i13 + 1;
            if (i13 < 0) {
                CollectionsKt.u();
            }
            aVar = (a) next;
            a aVar2 = (a) CollectionsKt.l0(list, i14);
            if (aVar2 != null) {
                num = Integer.valueOf(aVar2.b());
            }
            if (num != null) {
                if (aVar.b() < num.intValue() && aVar.b() <= i11 && i11 < num.intValue()) {
                    break;
                }
                i13 = i14;
            } else {
                if (aVar.b() <= i11 && i11 <= i12) {
                    break;
                }
                i13 = i14;
            }
        }
        return aVar.a();
    }

    public final LocalPushMessage h(Context context, List list) {
        int i11;
        int i12;
        LocalPushMessage localPushMessage;
        a aVar;
        Integer v11;
        Integer v12;
        Intrinsics.h(context, "context");
        Intrinsics.h(list, "messages");
        if (list.isEmpty()) {
            return null;
        }
        PushConfig d11 = d(context);
        Calendar instance = Calendar.getInstance();
        int i13 = instance.get(11);
        String startTime = d11.getStartTime();
        if (startTime == null || (v12 = StringsKt.v(startTime)) == null) {
            i11 = 8;
        } else {
            i11 = v12.intValue();
        }
        String endTime = d11.getEndTime();
        if (endTime == null || (v11 = StringsKt.v(endTime)) == null) {
            i12 = 22;
        } else {
            i12 = v11.intValue();
        }
        if (i11 > i13 || i13 > i12) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LocalPushMessage localPushMessage2 = (LocalPushMessage) it.next();
            Integer e11 = f56431a.e(localPushMessage2.getPushTime());
            if (e11 != null) {
                aVar = new a(localPushMessage2, e11.intValue());
            } else {
                aVar = null;
            }
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        if (arrayList.isEmpty() || arrayList.size() != list.size()) {
            a.C0299a.f(lg.a.f27369a, "M_PUSH_SDK", "selectMessage: pushTime 存在无效值，回退到小时间隔选取，valid=" + arrayList.size() + "/" + list.size(), false, 4, (Object) null);
            localPushMessage = f(list, i13, i11, d11);
        } else {
            localPushMessage = g(c(arrayList), (i13 * 3600) + (instance.get(12) * 60) + instance.get(13), (i12 * 3600) + 3599);
        }
        if (localPushMessage == null) {
            return null;
        }
        if (localPushMessage.getMsgStatus() == 0) {
            return localPushMessage;
        }
        a.C0299a.f(lg.a.f27369a, "M_PUSH_SDK", "selectMessage: target message " + localPushMessage.getMessageId() + " already shown today. Skipping.", false, 4, (Object) null);
        return null;
    }

    public final boolean i(Context context, LocalPushMessage localPushMessage, int i11) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        return b(localPushMessage, i11, d(context));
    }

    public final List j(List list) {
        Intrinsics.h(list, "messages");
        if (list.size() <= 1) {
            return list;
        }
        return CollectionsKt.I0(list, new LocalFrequencyController$sortByPushTimeAsc$$inlined$thenByDescending$1(new LocalFrequencyController$sortByPushTimeAsc$$inlined$compareBy$1()));
    }
}
