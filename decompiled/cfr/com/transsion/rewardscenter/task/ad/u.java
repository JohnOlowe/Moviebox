/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import com.tencent.mmkv.MMKV;
import com.transsion.rewardscenter.task.ad.AdTaskState;
import com.transsion.rewardscenter.task.ad.t;
import com.transsion.rewardscenter.task.ad.v;
import com.transsion.rewardscenter.task.ad.v$a;
import com.transsion.rewardscenter.task.ad.v$c;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.rewardscenterapi.TaskType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;

public final class u {
    public static final u a;
    private static final Lazy b;
    private static v$c c;
    private static List d;
    private static List e;
    private static MemberTaskItem f;
    private static MemberTaskItem g;
    private static MemberTaskItem h;
    private static MemberTaskItem i;
    private static MemberTaskItem j;
    public static final int k;

    static {
        Object object = new u();
        a = object;
        object = new t();
        b = LazyKt.b((Function0)object);
        d = CollectionsKt.l();
        e = CollectionsKt.l();
        k = 8;
    }

    private u() {
    }

    public static /* synthetic */ MMKV a() {
        return u.o();
    }

    private final MMKV f() {
        return (MMKV)b.getValue();
    }

    private static final MMKV o() {
        return MMKV.I("StageTaskAdCache");
    }

    public final void b(v v8, MemberTaskItem serializable) {
        int n8;
        int n9 = 0;
        if (serializable == null) {
            return;
        }
        Object object = f;
        Object object2 = null;
        if (object != null) {
            object = ((MemberTaskItem)object).getTaskId();
        } else {
            n8 = 0;
            object = null;
        }
        Object object3 = f;
        object = TuplesKt.a(object, object3);
        object3 = g;
        object3 = object3 != null ? ((MemberTaskItem)object3).getTaskId() : null;
        Object object4 = g;
        object3 = TuplesKt.a(object3, object4);
        object4 = h;
        object4 = object4 != null ? ((MemberTaskItem)object4).getTaskId() : null;
        Object object5 = h;
        object4 = TuplesKt.a(object4, object5);
        object5 = j;
        object5 = object5 != null ? ((MemberTaskItem)object5).getTaskId() : null;
        Pair[] pairArray = j;
        object5 = TuplesKt.a(object5, pairArray);
        pairArray = i;
        if (pairArray != null) {
            object2 = pairArray.getTaskId();
        }
        pairArray = i;
        object2 = TuplesKt.a(object2, pairArray);
        int n10 = 5;
        pairArray = new Pair[n10];
        pairArray[0] = object;
        pairArray[1] = object3;
        pairArray[2] = object4;
        pairArray[3] = object5;
        n8 = 4;
        pairArray[n8] = object2;
        object = MapsKt.l(pairArray);
        object2 = ((MemberTaskItem)serializable).getTaskId();
        if ((object = (MemberTaskItem)object.get(object2)) != null) {
            object2 = ((MemberTaskItem)serializable).getProgress();
            ((MemberTaskItem)object).setProgress((Integer)object2);
            object2 = ((MemberTaskItem)serializable).getTotalProgress();
            ((MemberTaskItem)object).setTotalProgress((Integer)object2);
            object2 = ((MemberTaskItem)serializable).getStatus();
            ((MemberTaskItem)object).setStatus((Integer)object2);
        }
        if ((object = ((MemberTaskItem)serializable).getTotalProgress()) != null) {
            n8 = (Integer)object;
            if ((serializable = ((MemberTaskItem)serializable).getProgress()) != null) {
                n9 = (Integer)serializable;
            }
            n9 = n8 - n9;
        }
        if (n9 <= 0) {
            this.p(v8);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final boolean c(String object, String string2) {
        boolean bl;
        boolean bl2;
        int n8;
        int n9;
        Object object2;
        block39: {
            block38: {
                block30: {
                    boolean bl3;
                    Object object3;
                    boolean bl4;
                    block37: {
                        block36: {
                            block35: {
                                block34: {
                                    block31: {
                                        boolean bl5;
                                        block33: {
                                            block32: {
                                                Intrinsics.h(object, "sceneId");
                                                object2 = "packageName";
                                                Intrinsics.h(string2, (String)object2);
                                                n9 = ((String)object).hashCode();
                                                n8 = 1154212438;
                                                bl2 = true;
                                                if (n9 == n8) break block30;
                                                n8 = 1383510840;
                                                bl4 = false;
                                                object3 = null;
                                                if (n9 == n8) break block31;
                                                n8 = 2139474598;
                                                if (n9 != n8 || !(bl5 = ((String)object).equals(object2 = "MemberCenterStageNativeScene"))) return false;
                                                object = c;
                                                if (object != null) {
                                                    object3 = ((v$c)object).i();
                                                }
                                                if ((n9 = (object = (Iterable)CollectionsKt.e(object3)) instanceof Collection) == 0) break block32;
                                                object2 = object;
                                                object2 = (Collection)object;
                                                n9 = object2.isEmpty() ? 1 : 0;
                                                if (n9 != 0) break block33;
                                            }
                                            object = ((Iterable)object).iterator();
                                            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                                                object2 = (String)object.next();
                                                n9 = Intrinsics.c(object2, string2) ? 1 : 0;
                                                if (n9 == 0) continue;
                                                return bl2;
                                            }
                                        }
                                        object = e;
                                        object2 = new ArrayList();
                                        object = object.iterator();
                                        while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                                            Object e9 = object.next();
                                            object3 = e9;
                                            object3 = (v$a)e9;
                                            bl4 = ((v$a)object3).k();
                                            if (!bl4) continue;
                                            object2.add(e9);
                                        }
                                        bl5 = object2.isEmpty();
                                        if (bl5) return false;
                                        object = object2.iterator();
                                        do {
                                            if ((n9 = (int)(object.hasNext() ? 1 : 0)) == 0) return false;
                                        } while ((n9 = (int)(Intrinsics.c(object2 = ((v$a)object.next()).i(), string2) ? 1 : 0)) == 0);
                                        return bl2;
                                    }
                                    object2 = "MemberTaskRegularNativeScene";
                                    bl3 = ((String)object).equals(object2);
                                    if (!bl3) return false;
                                    object = c;
                                    if (object != null) {
                                        object3 = ((v$c)object).i();
                                    }
                                    if ((n9 = (object = (Iterable)CollectionsKt.e(object3)) instanceof Collection) == 0) break block34;
                                    object2 = object;
                                    object2 = (Collection)object;
                                    n9 = object2.isEmpty() ? 1 : 0;
                                    if (n9 != 0) break block35;
                                }
                                object = ((Iterable)object).iterator();
                                while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                                    object2 = (String)object.next();
                                    n9 = Intrinsics.c(object2, string2) ? 1 : 0;
                                    if (n9 == 0) continue;
                                    return bl2;
                                }
                            }
                            object = d;
                            n9 = object instanceof Collection;
                            if (n9 == 0) break block36;
                            object2 = object;
                            object2 = (Collection)object;
                            n9 = object2.isEmpty() ? 1 : 0;
                            if (n9 != 0) break block37;
                        }
                        object = ((Iterable)object).iterator();
                        while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                            object2 = ((v$c)object.next()).i();
                            n9 = Intrinsics.c(object2, string2) ? 1 : 0;
                            if (n9 == 0) continue;
                            return bl2;
                        }
                    }
                    object = e;
                    object2 = new ArrayList();
                    object = object.iterator();
                    while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                        Object t8 = object.next();
                        object3 = t8;
                        object3 = (v$a)t8;
                        bl4 = ((v$a)object3).k();
                        if (!bl4) continue;
                        object2.add(t8);
                    }
                    bl3 = object2.isEmpty();
                    if (bl3) return false;
                    object = object2.iterator();
                    do {
                        if ((n9 = (int)(object.hasNext() ? 1 : 0)) == 0) return false;
                    } while ((n9 = (int)(Intrinsics.c(object2 = ((v$a)object.next()).i(), string2) ? 1 : 0)) == 0);
                    return bl2;
                }
                object2 = "MemberTaskStageNativeScene";
                bl = ((String)object).equals(object2);
                if (!bl) return false;
                object = d;
                n9 = object instanceof Collection;
                if (n9 == 0) break block38;
                object2 = object;
                object2 = (Collection)object;
                n9 = object2.isEmpty() ? 1 : 0;
                if (n9 != 0) break block39;
            }
            object = ((Iterable)object).iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                object2 = ((v$c)object.next()).i();
                n9 = Intrinsics.c(object2, string2) ? 1 : 0;
                if (n9 == 0) continue;
                return bl2;
            }
        }
        object = e;
        object2 = new ArrayList();
        object = object.iterator();
        while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            Object t9 = object.next();
            Object object4 = t9;
            object4 = (v$a)t9;
            boolean bl6 = ((v$a)object4).k();
            if (!bl6) continue;
            object2.add(t9);
        }
        bl = object2.isEmpty();
        if (bl) return false;
        object = object2.iterator();
        do {
            if ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) continue;
            return false;
        } while ((n9 = (int)(Intrinsics.c(object2 = ((v$a)object.next()).i(), string2) ? 1 : 0)) == 0);
        return bl2;
    }

    public final List d() {
        return e;
    }

    public final List e() {
        return d;
    }

    public final MemberTaskItem g() {
        return i;
    }

    public final MemberTaskItem h() {
        return h;
    }

    public final MemberTaskItem i() {
        return j;
    }

    public final MemberTaskItem j() {
        return f;
    }

    public final MemberTaskItem k() {
        return g;
    }

    public final AdTaskState l(String string2) {
        Object object = null;
        if (string2 == null) {
            return null;
        }
        MMKV mMKV = this.f();
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "task_state_";
        stringBuilder.append(string3);
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        int n8 = -1;
        int n9 = mMKV.getInt(string2, n8);
        if (n9 != n8) {
            object = string2 = AdTaskState.getEntries().get(n9);
            object = (AdTaskState)((Object)string2);
        }
        return object;
    }

    public final boolean m(String charSequence, String string2) {
        boolean bl;
        String string3 = "sceneId";
        Intrinsics.h(charSequence, string3);
        boolean bl2 = true;
        boolean bl3 = false;
        if (string2 != null) {
            u u8 = a;
            boolean bl4 = u8.c((String)charSequence, string2);
            bl = u8.n(string2);
            boolean bl5 = StringsKt.q0(string2);
            if (!(bl5 || bl4 || bl)) {
                bl2 = false;
                string3 = null;
            }
            bl3 = bl4;
        } else {
            bl = false;
            Object var6_7 = null;
        }
        a$a a$a = lg.a.a;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("isFiltered = ");
        ((StringBuilder)charSequence).append(bl2);
        ((StringBuilder)charSequence).append(", packageName: ");
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append(", isDuplicate: ");
        ((StringBuilder)charSequence).append(bl3);
        ((StringBuilder)charSequence).append(", isInCooldown: ");
        ((StringBuilder)charSequence).append(bl);
        String string4 = ((StringBuilder)charSequence).toString();
        a$a.f(a$a, "StageTaskAd", string4, false, 4, null);
        return bl2;
    }

    public final boolean n(String string2) {
        Intrinsics.h(string2, "packageName");
        MMKV mMKV = this.f();
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "package_cooldown_";
        stringBuilder.append(string3);
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        long l8 = 0L;
        long l9 = mMKV.getLong(string2, l8);
        long l10 = System.currentTimeMillis();
        long l11 = l10 == l9 ? 0 : (l10 < l9 ? -1 : 1);
        if (l11 < 0) {
            l11 = 1;
        } else {
            l11 = 0;
            string2 = null;
        }
        return (boolean)l11;
    }

    public final void p(v object) {
        int n8 = object instanceof v$c;
        if (n8 != 0) {
            boolean bl;
            Object object2;
            int n9;
            object = c;
            if (object != null && (object = ((v$c)object).e()) != null && (n9 = ((Enum)object).ordinal()) < (n8 = ((Enum)(object2 = AdTaskState.CLAIMED_STAGE1)).ordinal())) {
                n9 = 0;
                object = null;
                c = null;
            }
            object = d;
            object2 = new ArrayList();
            object = object.iterator();
            while (bl = object.hasNext()) {
                AdTaskState adTaskState;
                int n10;
                Object e9 = object.next();
                Object object3 = e9;
                object3 = ((v$c)e9).e();
                int n11 = ((Enum)object3).ordinal();
                if (n11 < (n10 = (adTaskState = AdTaskState.CLAIMED_STAGE1).ordinal())) continue;
                object2.add(e9);
            }
            d = object2;
        } else {
            n8 = object instanceof v$a;
            if (n8 != 0) {
                ArrayList arrayList;
                boolean bl = ((v$a)(object = (v$a)object)).k();
                if (bl) {
                    boolean bl2;
                    object = e;
                    arrayList = new ArrayList();
                    object = object.iterator();
                    while (bl2 = object.hasNext()) {
                        Object e10 = object.next();
                        Object object4 = e10;
                        object4 = (v$a)e10;
                        boolean bl3 = ((v$a)object4).k();
                        if (bl3) continue;
                        arrayList.add(e10);
                    }
                } else {
                    boolean bl4;
                    object = e;
                    arrayList = new ArrayList();
                    object = object.iterator();
                    while (bl4 = object.hasNext()) {
                        Object e11 = object.next();
                        Object object5 = e11;
                        object5 = (v$a)e11;
                        boolean bl5 = ((v$a)object5).k();
                        if (!bl5) continue;
                        arrayList.add(e11);
                    }
                }
                e = arrayList;
            }
        }
    }

    public final void q(v$a v$a) {
        boolean bl;
        Intrinsics.h(v$a, "item");
        Object object = e;
        ArrayList arrayList = new ArrayList();
        object = object.iterator();
        while (bl = object.hasNext()) {
            Object e9;
            Object object2 = e9 = object.next();
            object2 = (v$a)e9;
            boolean bl2 = Intrinsics.c(object2, v$a);
            if (bl2) continue;
            arrayList.add(e9);
        }
        e = arrayList;
    }

    public final void r(List object) {
        boolean bl;
        Object object2;
        Iterator iterator;
        int n8;
        int n9;
        Object object3;
        Iterator iterator2;
        block8: {
            TaskType taskType;
            int n10;
            block7: {
                block6: {
                    block9: {
                        block5: {
                            Intrinsics.h(object, "taskInfos");
                            object = (Iterable)object;
                            iterator2 = object.iterator();
                            do {
                                n8 = iterator2.hasNext();
                                iterator = null;
                                if (n8 == 0) break block5;
                                object3 = object2 = iterator2.next();
                                object3 = ((MemberTaskItem)object2).getTaskSubType();
                                taskType = TaskType.AD_STAGE_1ST;
                                n10 = taskType.getValue();
                            } while (object3 == null || (n9 = ((Integer)object3).intValue()) != n10);
                            break block9;
                        }
                        n8 = 0;
                        object2 = null;
                    }
                    object2 = (MemberTaskItem)object2;
                    f = object2;
                    iterator2 = object.iterator();
                    while ((n8 = iterator2.hasNext()) != 0) {
                        object3 = object2 = iterator2.next();
                        object3 = ((MemberTaskItem)object2).getTaskSubType();
                        taskType = TaskType.AD_STAGE_2ND;
                        n10 = taskType.getValue();
                        if (object3 == null || (n9 = ((Integer)object3).intValue()) != n10) continue;
                        break block6;
                    }
                    n8 = 0;
                    object2 = null;
                }
                object2 = (MemberTaskItem)object2;
                g = object2;
                iterator2 = object.iterator();
                while ((n8 = iterator2.hasNext()) != 0) {
                    object3 = object2 = iterator2.next();
                    object3 = ((MemberTaskItem)object2).getTaskSubType();
                    taskType = TaskType.AD_REGULAR_PULL_NEW;
                    n10 = taskType.getValue();
                    if (object3 == null || (n9 = ((Integer)object3).intValue()) != n10) continue;
                    break block7;
                }
                n8 = 0;
                object2 = null;
            }
            object2 = (MemberTaskItem)object2;
            h = object2;
            iterator2 = object.iterator();
            while ((n8 = iterator2.hasNext()) != 0) {
                object3 = object2 = iterator2.next();
                object3 = ((MemberTaskItem)object2).getTaskSubType();
                taskType = TaskType.AD_REGULAR_PULL_LIVE;
                n10 = taskType.getValue();
                if (object3 == null || (n9 = ((Integer)object3).intValue()) != n10) continue;
                break block8;
            }
            n8 = 0;
            object2 = null;
        }
        object2 = (MemberTaskItem)object2;
        i = object2;
        object = object.iterator();
        while (bl = object.hasNext()) {
            iterator2 = object.next();
            object2 = iterator2;
            object2 = ((MemberTaskItem)((Object)iterator2)).getTaskSubType();
            object3 = TaskType.AD_REWARD;
            n9 = ((TaskType)((Object)object3)).getValue();
            if (object2 == null || (n8 = ((Integer)object2).intValue()) != n9) continue;
            iterator = iterator2;
            break;
        }
        j = (MemberTaskItem)((Object)iterator);
    }

    public final void s(List list2) {
        Intrinsics.h(list2, "<set-?>");
        e = list2;
    }

    public final void t(List list2) {
        Intrinsics.h(list2, "<set-?>");
        d = list2;
    }

    public final void u(String string2, Integer object) {
        long l8;
        String string3 = "packageName";
        Intrinsics.h(string2, string3);
        long l9 = System.currentTimeMillis();
        if (object != null) {
            int n8 = (Integer)object;
            l8 = n8;
        } else {
            l8 = 3;
        }
        long l10 = 24;
        l8 *= l10;
        l10 = 60;
        l8 = l8 * l10 * l10 * 1000L;
        l9 += l8;
        object = this.f();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("package_cooldown_");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        ((MMKV)object).putLong(string2, l9);
    }

    public final void v(String string2, AdTaskState adTaskState) {
        Object object = "adTaskState";
        Intrinsics.h((Object)adTaskState, (String)object);
        if (string2 == null) {
            return;
        }
        object = this.f();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("task_state_");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        int n8 = adTaskState.ordinal();
        ((MMKV)object).putInt(string2, n8);
    }
}

