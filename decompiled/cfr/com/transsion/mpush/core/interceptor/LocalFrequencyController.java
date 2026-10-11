/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.interceptor;

import android.content.Context;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.config.PushConfig;
import com.transsion.mpush.core.interceptor.LocalFrequencyController$a;
import com.transsion.mpush.core.interceptor.LocalFrequencyController$ensurePushTimeAscOrder$$inlined$sortedBy$1;
import com.transsion.mpush.core.interceptor.LocalFrequencyController$sortByPushTimeAsc$$inlined$compareBy$1;
import com.transsion.mpush.core.interceptor.LocalFrequencyController$sortByPushTimeAsc$$inlined$thenByDescending$1;
import com.transsion.mpush.core.utils.PushPreference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;

public final class LocalFrequencyController {
    public static final LocalFrequencyController a;

    static {
        LocalFrequencyController localFrequencyController;
        a = localFrequencyController = new LocalFrequencyController();
    }

    private LocalFrequencyController() {
    }

    public static final /* synthetic */ Integer a(LocalFrequencyController localFrequencyController, String string2) {
        return localFrequencyController.e(string2);
    }

    private final boolean b(LocalPushMessage localPushMessage, int n8, PushConfig object) {
        int n9;
        int n10;
        a$a a$a = lg.a.a;
        Object object2 = localPushMessage.getMessageId();
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("checkFrequency: msgId=");
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(", source=");
        ((StringBuilder)object3).append(n8);
        Object object4 = ((StringBuilder)object3).toString();
        int n11 = 4;
        object3 = "M_PUSH_SDK";
        int n12 = 0;
        Object object5 = null;
        object2 = a$a;
        a$a.f(a$a, (String)object3, (String)object4, false, n11, null);
        boolean n13 = ((PushConfig)object).getEnable();
        if (!n13) {
            a$a.f(a$a, "M_PUSH_SDK", "checkFrequency: global switch disabled", false, 4, null);
            return false;
        }
        int n14 = 1;
        if (n8 == n14 && (n10 = (int)(Intrinsics.c(object3 = ((PushConfig)object).getBrightScreen(), object4 = Boolean.FALSE) ? 1 : 0)) != 0) {
            a$a.f(a$a, "M_PUSH_SDK", "checkFrequency: screen_on disabled in config", false, 4, null);
            return false;
        }
        n10 = 2;
        if (n8 == n10 && (n9 = (int)(Intrinsics.c(object4 = ((PushConfig)object).getUnlock(), object5 = Boolean.FALSE) ? 1 : 0)) != 0) {
            object2 = a$a;
            a$a.f(a$a, "M_PUSH_SDK", "checkFrequency: unlock disabled in config", false, 4, null);
            return false;
        }
        object4 = Calendar.getInstance();
        n12 = 11;
        n9 = ((Calendar)object4).get(n12);
        object5 = ((PushConfig)object).getStartTime();
        n12 = object5 != null && (object5 = StringsKt.v((String)object5)) != null ? (Integer)object5 : 8;
        object = ((PushConfig)object).getEndTime();
        int n15 = object != null && (object = StringsKt.v((String)object)) != null ? (Integer)object : 22;
        if (n12 <= n9 && n9 <= n15) {
            n15 = localPushMessage.getMsgStatus();
            if (n15 != 0) {
                int n16 = localPushMessage.getMsgStatus();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("checkFrequency: message already shown/clicked status=");
                stringBuilder.append(n16);
                object4 = stringBuilder.toString();
                object2 = a$a;
                a$a.f(a$a, "M_PUSH_SDK", (String)object4, false, 4, null);
                return false;
            }
            if (n8 == n14 && (n15 = (int)(localPushMessage.getHasScreenOn() ? 1 : 0)) != 0) {
                object2 = a$a;
                a$a.f(a$a, "M_PUSH_SDK", "checkFrequency: message already shown for screen_on", false, 4, null);
                return false;
            }
            if (n8 == n10 && (n15 = (int)(localPushMessage.getForceShow() ? 1 : 0)) != 0) {
                object2 = a$a;
                a$a.f(a$a, "M_PUSH_SDK", "checkFrequency: message already force shown for unlock", false, 4, null);
                return false;
            }
            localPushMessage.setTriggerSource(n8);
            return n14;
        }
        object2 = a$a;
        a$a.f(a$a, "M_PUSH_SDK", "checkFrequency: outside active hours", false, 4, null);
        return false;
    }

    private final List c(List object) {
        block6: {
            Object object2;
            int n8;
            Object object3;
            Iterable iterable;
            block5: {
                int n9;
                int n10 = object.size();
                if (n10 <= (n9 = 1)) {
                    return object;
                }
                iterable = object;
                iterable = (Iterable)object;
                object3 = CollectionsKt.a1(iterable);
                n8 = object3 instanceof Collection;
                if (n8 == 0) break block5;
                object2 = object3;
                object2 = (Collection)object3;
                n8 = object2.isEmpty();
                if (n8 != 0) break block6;
            }
            object3 = object3.iterator();
            while ((n8 = object3.hasNext()) != 0) {
                object2 = (Pair)object3.next();
                LocalFrequencyController$a localFrequencyController$a = (LocalFrequencyController$a)((Pair)object2).component1();
                object2 = (LocalFrequencyController$a)((Pair)object2).component2();
                int n11 = localFrequencyController$a.b();
                if (n11 <= (n8 = ((LocalFrequencyController$a)object2).b())) continue;
                object = new LocalFrequencyController$ensurePushTimeAscOrder$$inlined$sortedBy$1();
                object = CollectionsKt.I0(iterable, (Comparator)object);
                break;
            }
        }
        return object;
    }

    private final PushConfig d(Context object) {
        Object object2 = PushPreference.a;
        if ((object = ((PushPreference)object2).a((Context)object)) == null) {
            int n8 = 511;
            object2 = object;
            object = new PushConfig(false, null, null, null, null, null, null, null, null, n8, null);
        }
        return object;
    }

    private final Integer e(String object) {
        String string2;
        if (object != null && (string2 = (object = StringsKt.n1((CharSequence)object)).toString()) != null) {
            int n8;
            int n9;
            String[] stringArray = new String[]{":"};
            int n10 = 6;
            int n11 = 0;
            int n12 = 0;
            Integer n13 = null;
            int n14 = 0;
            Integer n15 = null;
            object = StringsKt.S0(string2, stringArray, false, 0, n10, null);
            if (object != null && (n9 = 2) <= (n8 = object.size()) && n8 < (n12 = 4)) {
                n8 = 0;
                string2 = null;
                n13 = StringsKt.v((String)object.get(0));
                if (n13 != null) {
                    n12 = n13;
                    n14 = 1;
                    n15 = StringsKt.v((String)object.get(n14));
                    if (n15 != null) {
                        int n16;
                        n14 = n15;
                        n10 = object.size();
                        if (n10 == (n11 = 3)) {
                            if ((object = StringsKt.v((String)object.get(n9))) != null) {
                                n8 = (Integer)object;
                            } else {
                                return null;
                            }
                        }
                        if (n12 >= 0 && n12 < (n16 = 24) && n14 >= 0 && n14 < (n16 = 60) && n8 >= 0 && n8 < n16) {
                            return (n12 *= 3600) + (n14 *= n16) + n8;
                        }
                    }
                }
            }
        }
        return null;
    }

    private final LocalPushMessage f(List list2, int n8, int n9, PushConfig object) {
        int n10 = (object = ((PushConfig)object).getPushGap()) != null && (object = StringsKt.v((String)object)) != null ? (Integer)object : 2;
        int n11 = 1;
        n10 = RangesKt.f(n10, n11);
        n8 = (n8 - n9) / n10;
        n9 = list2.size();
        if ((n8 %= n9) >= 0 && n8 < (n9 = list2.size())) {
            return (LocalPushMessage)list2.get(n8);
        }
        return null;
    }

    private final LocalPushMessage g(List list2, int n8, int n9) {
        Object object = list2;
        object = ((Iterable)list2).iterator();
        int n10 = 0;
        LocalFrequencyController$a localFrequencyController$a = null;
        while (true) {
            int n11;
            boolean bl = object.hasNext();
            Integer n12 = null;
            if (!bl) break;
            Object object2 = object.next();
            int n13 = n10 + 1;
            if (n10 < 0) {
                CollectionsKt.u();
            }
            object2 = (LocalFrequencyController$a)object2;
            localFrequencyController$a = (LocalFrequencyController$a)CollectionsKt.l0(list2, n13);
            if (localFrequencyController$a != null) {
                n10 = localFrequencyController$a.b();
                n12 = n10;
            }
            if (n12 != null ? (n10 = ((LocalFrequencyController$a)object2).b()) < (n11 = n12.intValue()) && (n10 = ((LocalFrequencyController$a)object2).b()) <= n8 && n8 < (n10 = n12.intValue()) : (n10 = ((LocalFrequencyController$a)object2).b()) <= n8 && n8 <= n9) {
                return ((LocalFrequencyController$a)object2).a();
            }
            n10 = n13;
        }
        return null;
    }

    public final LocalPushMessage h(Context object, List object2) {
        Intrinsics.h(object, "context");
        Object object3 = "messages";
        Intrinsics.h(object2, (String)object3);
        int n8 = object2.isEmpty();
        if (n8 != 0) {
            return null;
        }
        object = this.d((Context)object);
        object3 = Calendar.getInstance();
        int n9 = ((Calendar)object3).get(11);
        Object object4 = ((PushConfig)object).getStartTime();
        int n10 = object4 != null && (object4 = StringsKt.v((String)object4)) != null ? (Integer)object4 : 8;
        Object object5 = ((PushConfig)object).getEndTime();
        int n11 = object5 != null && (object5 = StringsKt.v((String)object5)) != null ? (Integer)object5 : 22;
        if (n10 <= n9 && n9 <= n11) {
            int n12;
            int n13;
            Object object6;
            LocalPushMessage localPushMessage;
            int n14;
            Object object7 = object2;
            object7 = (Iterable)object2;
            Object object8 = new ArrayList();
            object7 = object7.iterator();
            while ((n14 = object7.hasNext()) != 0) {
                localPushMessage = (LocalPushMessage)object7.next();
                Object object9 = a;
                object6 = localPushMessage.getPushTime();
                if ((object9 = ((LocalFrequencyController)object9).e((String)object6)) != null) {
                    n13 = ((Number)object9).intValue();
                    object6 = new LocalFrequencyController$a(localPushMessage, n13);
                } else {
                    object6 = null;
                }
                if (object6 == null) continue;
                object8.add(object6);
            }
            int n15 = object8.isEmpty();
            if (n15 == 0 && (n15 = object8.size()) == (n14 = object2.size())) {
                object = this.c((List)object8);
                n9 *= 3600;
                n12 = ((Calendar)object3).get(12) * 60;
                n9 += n12;
                n12 = ((Calendar)object3).get(13);
                n11 = n11 * 3600 + 3599;
                object = this.g((List)object, n9 += n12, n11);
            } else {
                object5 = lg.a.a;
                n8 = object8.size();
                n15 = object2.size();
                object8 = new StringBuilder();
                ((StringBuilder)object8).append("selectMessage: pushTime \u5b58\u5728\u65e0\u6548\u503c\uff0c\u56de\u9000\u5230\u5c0f\u65f6\u95f4\u9694\u9009\u53d6\uff0cvalid=");
                ((StringBuilder)object8).append(n8);
                object3 = "/";
                ((StringBuilder)object8).append((String)object3);
                ((StringBuilder)object8).append(n15);
                object8 = ((StringBuilder)object8).toString();
                n13 = 4;
                object6 = null;
                object7 = "M_PUSH_SDK";
                n14 = 0;
                localPushMessage = null;
                a$a.f((a$a)object5, (String)object7, (String)object8, false, n13, null);
                object = this.f((List)object2, n9, n10, (PushConfig)object);
            }
            if (object == null) {
                return null;
            }
            n12 = ((LocalPushMessage)object).getMsgStatus();
            if (n12 != 0) {
                a$a a$a = lg.a.a;
                object = ((LocalPushMessage)object).getMessageId();
                object2 = new StringBuilder();
                ((StringBuilder)object2).append("selectMessage: target message ");
                ((StringBuilder)object2).append((String)object);
                ((StringBuilder)object2).append(" already shown today. Skipping.");
                object5 = ((StringBuilder)object2).toString();
                a$a.f(a$a, "M_PUSH_SDK", (String)object5, false, 4, null);
                return null;
            }
            return object;
        }
        return null;
    }

    public final boolean i(Context object, LocalPushMessage localPushMessage, int n8) {
        Intrinsics.h(object, "context");
        Intrinsics.h(localPushMessage, "message");
        object = this.d((Context)object);
        return this.b(localPushMessage, n8, (PushConfig)object);
    }

    public final List j(List iterable) {
        Object object = "messages";
        Intrinsics.h(iterable, (String)object);
        int n8 = iterable.size();
        int n9 = 1;
        if (n8 <= n9) {
            return iterable;
        }
        iterable = iterable;
        object = new LocalFrequencyController$sortByPushTimeAsc$$inlined$compareBy$1();
        LocalFrequencyController$sortByPushTimeAsc$$inlined$thenByDescending$1 localFrequencyController$sortByPushTimeAsc$$inlined$thenByDescending$1 = new LocalFrequencyController$sortByPushTimeAsc$$inlined$thenByDescending$1((Comparator)object);
        return CollectionsKt.I0(iterable, localFrequencyController$sortByPushTimeAsc$$inlined$thenByDescending$1);
    }
}

