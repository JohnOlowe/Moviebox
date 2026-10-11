package com.transsion.rewardscenter.task.ad;

import com.tencent.mmkv.MMKV;
import com.transsion.rewardscenter.task.ad.v;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.web.api.WebConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;

/* compiled from: source */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    public static final u f59977a = new u();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f59978b = LazyKt.b(new t());

    /* renamed from: c  reason: collision with root package name */
    private static v.c f59979c;

    /* renamed from: d  reason: collision with root package name */
    private static List f59980d = CollectionsKt.l();

    /* renamed from: e  reason: collision with root package name */
    private static List f59981e = CollectionsKt.l();

    /* renamed from: f  reason: collision with root package name */
    private static MemberTaskItem f59982f;

    /* renamed from: g  reason: collision with root package name */
    private static MemberTaskItem f59983g;

    /* renamed from: h  reason: collision with root package name */
    private static MemberTaskItem f59984h;

    /* renamed from: i  reason: collision with root package name */
    private static MemberTaskItem f59985i;

    /* renamed from: j  reason: collision with root package name */
    private static MemberTaskItem f59986j;

    /* renamed from: k  reason: collision with root package name */
    public static final int f59987k = 8;

    private u() {
    }

    private final MMKV f() {
        return (MMKV) f59978b.getValue();
    }

    /* access modifiers changed from: private */
    public static final MMKV o() {
        return MMKV.I("StageTaskAdCache");
    }

    public final void b(v vVar, MemberTaskItem memberTaskItem) {
        String str;
        String str2;
        String str3;
        String str4;
        int i11 = 0;
        if (memberTaskItem != null) {
            MemberTaskItem memberTaskItem2 = f59982f;
            String str5 = null;
            if (memberTaskItem2 != null) {
                str = memberTaskItem2.getTaskId();
            } else {
                str = null;
            }
            Pair a11 = TuplesKt.a(str, f59982f);
            MemberTaskItem memberTaskItem3 = f59983g;
            if (memberTaskItem3 != null) {
                str2 = memberTaskItem3.getTaskId();
            } else {
                str2 = null;
            }
            Pair a12 = TuplesKt.a(str2, f59983g);
            MemberTaskItem memberTaskItem4 = f59984h;
            if (memberTaskItem4 != null) {
                str3 = memberTaskItem4.getTaskId();
            } else {
                str3 = null;
            }
            Pair a13 = TuplesKt.a(str3, f59984h);
            MemberTaskItem memberTaskItem5 = f59986j;
            if (memberTaskItem5 != null) {
                str4 = memberTaskItem5.getTaskId();
            } else {
                str4 = null;
            }
            Pair a14 = TuplesKt.a(str4, f59986j);
            MemberTaskItem memberTaskItem6 = f59985i;
            if (memberTaskItem6 != null) {
                str5 = memberTaskItem6.getTaskId();
            }
            MemberTaskItem memberTaskItem7 = (MemberTaskItem) MapsKt.l(a11, a12, a13, a14, TuplesKt.a(str5, f59985i)).get(memberTaskItem.getTaskId());
            if (memberTaskItem7 != null) {
                memberTaskItem7.setProgress(memberTaskItem.getProgress());
                memberTaskItem7.setTotalProgress(memberTaskItem.getTotalProgress());
                memberTaskItem7.setStatus(memberTaskItem.getStatus());
            }
            Integer totalProgress = memberTaskItem.getTotalProgress();
            if (totalProgress != null) {
                int intValue = totalProgress.intValue();
                Integer progress = memberTaskItem.getProgress();
                if (progress != null) {
                    i11 = progress.intValue();
                }
                i11 = intValue - i11;
            }
            if (i11 <= 0) {
                p(vVar);
            }
        }
    }

    public final boolean c(String str, String str2) {
        Intrinsics.h(str, "sceneId");
        Intrinsics.h(str2, "packageName");
        int hashCode = str.hashCode();
        if (hashCode != 1154212438) {
            String str3 = null;
            if (hashCode != 1383510840) {
                if (hashCode == 2139474598 && str.equals("MemberCenterStageNativeScene")) {
                    v.c cVar = f59979c;
                    if (cVar != null) {
                        str3 = cVar.i();
                    }
                    Iterable<String> e11 = CollectionsKt.e(str3);
                    if (!(e11 instanceof Collection) || !((Collection) e11).isEmpty()) {
                        for (String c11 : e11) {
                            if (Intrinsics.c(c11, str2)) {
                                return true;
                            }
                        }
                    }
                    ArrayList<v.a> arrayList = new ArrayList<>();
                    for (Object next : f59981e) {
                        if (((v.a) next).k()) {
                            arrayList.add(next);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        for (v.a i11 : arrayList) {
                            if (Intrinsics.c(i11.i(), str2)) {
                                return true;
                            }
                        }
                    }
                }
            } else if (str.equals("MemberTaskRegularNativeScene")) {
                v.c cVar2 = f59979c;
                if (cVar2 != null) {
                    str3 = cVar2.i();
                }
                Iterable<String> e12 = CollectionsKt.e(str3);
                if (!(e12 instanceof Collection) || !((Collection) e12).isEmpty()) {
                    for (String c12 : e12) {
                        if (Intrinsics.c(c12, str2)) {
                            return true;
                        }
                    }
                }
                Iterable<v.c> iterable = f59980d;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    for (v.c i12 : iterable) {
                        if (Intrinsics.c(i12.i(), str2)) {
                            return true;
                        }
                    }
                }
                ArrayList<v.a> arrayList2 = new ArrayList<>();
                for (Object next2 : f59981e) {
                    if (((v.a) next2).k()) {
                        arrayList2.add(next2);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    for (v.a i13 : arrayList2) {
                        if (Intrinsics.c(i13.i(), str2)) {
                            return true;
                        }
                    }
                }
            }
        } else if (str.equals("MemberTaskStageNativeScene")) {
            Iterable<v.c> iterable2 = f59980d;
            if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                for (v.c i14 : iterable2) {
                    if (Intrinsics.c(i14.i(), str2)) {
                        return true;
                    }
                }
            }
            ArrayList<v.a> arrayList3 = new ArrayList<>();
            for (Object next3 : f59981e) {
                if (((v.a) next3).k()) {
                    arrayList3.add(next3);
                }
            }
            if (!arrayList3.isEmpty()) {
                for (v.a i15 : arrayList3) {
                    if (Intrinsics.c(i15.i(), str2)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final List d() {
        return f59981e;
    }

    public final List e() {
        return f59980d;
    }

    public final MemberTaskItem g() {
        return f59985i;
    }

    public final MemberTaskItem h() {
        return f59984h;
    }

    public final MemberTaskItem i() {
        return f59986j;
    }

    public final MemberTaskItem j() {
        return f59982f;
    }

    public final MemberTaskItem k() {
        return f59983g;
    }

    public final AdTaskState l(String str) {
        if (str == null) {
            return null;
        }
        MMKV f11 = f();
        int i11 = f11.getInt("task_state_" + str, -1);
        if (i11 != -1) {
            return AdTaskState.getEntries().get(i11);
        }
        return null;
    }

    public final boolean m(String str, String str2) {
        boolean z10;
        Intrinsics.h(str, "sceneId");
        boolean z11 = true;
        boolean z12 = false;
        if (str2 != null) {
            u uVar = f59977a;
            boolean c11 = uVar.c(str, str2);
            z10 = uVar.n(str2);
            if (!StringsKt.q0(str2) && !c11 && !z10) {
                z11 = false;
            }
            z12 = c11;
        } else {
            z10 = false;
        }
        a.C0299a.f(a.f27369a, "StageTaskAd", "isFiltered = " + z11 + ", packageName: " + str2 + ", isDuplicate: " + z12 + ", isInCooldown: " + z10, false, 4, (Object) null);
        return z11;
    }

    public final boolean n(String str) {
        Intrinsics.h(str, "packageName");
        MMKV f11 = f();
        if (System.currentTimeMillis() < f11.getLong("package_cooldown_" + str, 0)) {
            return true;
        }
        return false;
    }

    public final void p(v vVar) {
        ArrayList arrayList;
        AdTaskState e11;
        if (vVar instanceof v.c) {
            v.c cVar = f59979c;
            if (!(cVar == null || (e11 = cVar.e()) == null || e11.ordinal() >= AdTaskState.CLAIMED_STAGE1.ordinal())) {
                f59979c = null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object next : f59980d) {
                if (((v.c) next).e().ordinal() >= AdTaskState.CLAIMED_STAGE1.ordinal()) {
                    arrayList2.add(next);
                }
            }
            f59980d = arrayList2;
        } else if (vVar instanceof v.a) {
            if (((v.a) vVar).k()) {
                arrayList = new ArrayList();
                for (Object next2 : f59981e) {
                    if (!((v.a) next2).k()) {
                        arrayList.add(next2);
                    }
                }
            } else {
                arrayList = new ArrayList();
                for (Object next3 : f59981e) {
                    if (((v.a) next3).k()) {
                        arrayList.add(next3);
                    }
                }
            }
            f59981e = arrayList;
        }
    }

    public final void q(v.a aVar) {
        Intrinsics.h(aVar, WebConstants.FIELD_ITEM);
        ArrayList arrayList = new ArrayList();
        for (Object next : f59981e) {
            if (!Intrinsics.c((v.a) next, aVar)) {
                arrayList.add(next);
            }
        }
        f59981e = arrayList;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: com.transsion.rewardscenterapi.MemberTaskItem} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: com.transsion.rewardscenterapi.MemberTaskItem} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v16, resolved type: com.transsion.rewardscenterapi.MemberTaskItem} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: com.transsion.rewardscenterapi.MemberTaskItem} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void r(java.util.List r6) {
        /*
            r5 = this;
            java.lang.String r0 = "taskInfos"
            kotlin.jvm.internal.Intrinsics.h(r6, r0)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r0 = r6.iterator()
        L_0x000b:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto L_0x002d
            java.lang.Object r1 = r0.next()
            r3 = r1
            com.transsion.rewardscenterapi.MemberTaskItem r3 = (com.transsion.rewardscenterapi.MemberTaskItem) r3
            java.lang.Integer r3 = r3.getTaskSubType()
            com.transsion.rewardscenterapi.TaskType r4 = com.transsion.rewardscenterapi.TaskType.AD_STAGE_1ST
            int r4 = r4.getValue()
            if (r3 != 0) goto L_0x0026
            goto L_0x000b
        L_0x0026:
            int r3 = r3.intValue()
            if (r3 != r4) goto L_0x000b
            goto L_0x002e
        L_0x002d:
            r1 = r2
        L_0x002e:
            com.transsion.rewardscenterapi.MemberTaskItem r1 = (com.transsion.rewardscenterapi.MemberTaskItem) r1
            f59982f = r1
            java.util.Iterator r0 = r6.iterator()
        L_0x0036:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0057
            java.lang.Object r1 = r0.next()
            r3 = r1
            com.transsion.rewardscenterapi.MemberTaskItem r3 = (com.transsion.rewardscenterapi.MemberTaskItem) r3
            java.lang.Integer r3 = r3.getTaskSubType()
            com.transsion.rewardscenterapi.TaskType r4 = com.transsion.rewardscenterapi.TaskType.AD_STAGE_2ND
            int r4 = r4.getValue()
            if (r3 != 0) goto L_0x0050
            goto L_0x0036
        L_0x0050:
            int r3 = r3.intValue()
            if (r3 != r4) goto L_0x0036
            goto L_0x0058
        L_0x0057:
            r1 = r2
        L_0x0058:
            com.transsion.rewardscenterapi.MemberTaskItem r1 = (com.transsion.rewardscenterapi.MemberTaskItem) r1
            f59983g = r1
            java.util.Iterator r0 = r6.iterator()
        L_0x0060:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0081
            java.lang.Object r1 = r0.next()
            r3 = r1
            com.transsion.rewardscenterapi.MemberTaskItem r3 = (com.transsion.rewardscenterapi.MemberTaskItem) r3
            java.lang.Integer r3 = r3.getTaskSubType()
            com.transsion.rewardscenterapi.TaskType r4 = com.transsion.rewardscenterapi.TaskType.AD_REGULAR_PULL_NEW
            int r4 = r4.getValue()
            if (r3 != 0) goto L_0x007a
            goto L_0x0060
        L_0x007a:
            int r3 = r3.intValue()
            if (r3 != r4) goto L_0x0060
            goto L_0x0082
        L_0x0081:
            r1 = r2
        L_0x0082:
            com.transsion.rewardscenterapi.MemberTaskItem r1 = (com.transsion.rewardscenterapi.MemberTaskItem) r1
            f59984h = r1
            java.util.Iterator r0 = r6.iterator()
        L_0x008a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00ab
            java.lang.Object r1 = r0.next()
            r3 = r1
            com.transsion.rewardscenterapi.MemberTaskItem r3 = (com.transsion.rewardscenterapi.MemberTaskItem) r3
            java.lang.Integer r3 = r3.getTaskSubType()
            com.transsion.rewardscenterapi.TaskType r4 = com.transsion.rewardscenterapi.TaskType.AD_REGULAR_PULL_LIVE
            int r4 = r4.getValue()
            if (r3 != 0) goto L_0x00a4
            goto L_0x008a
        L_0x00a4:
            int r3 = r3.intValue()
            if (r3 != r4) goto L_0x008a
            goto L_0x00ac
        L_0x00ab:
            r1 = r2
        L_0x00ac:
            com.transsion.rewardscenterapi.MemberTaskItem r1 = (com.transsion.rewardscenterapi.MemberTaskItem) r1
            f59985i = r1
            java.util.Iterator r6 = r6.iterator()
        L_0x00b4:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x00d5
            java.lang.Object r0 = r6.next()
            r1 = r0
            com.transsion.rewardscenterapi.MemberTaskItem r1 = (com.transsion.rewardscenterapi.MemberTaskItem) r1
            java.lang.Integer r1 = r1.getTaskSubType()
            com.transsion.rewardscenterapi.TaskType r3 = com.transsion.rewardscenterapi.TaskType.AD_REWARD
            int r3 = r3.getValue()
            if (r1 != 0) goto L_0x00ce
            goto L_0x00b4
        L_0x00ce:
            int r1 = r1.intValue()
            if (r1 != r3) goto L_0x00b4
            r2 = r0
        L_0x00d5:
            com.transsion.rewardscenterapi.MemberTaskItem r2 = (com.transsion.rewardscenterapi.MemberTaskItem) r2
            f59986j = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenter.task.ad.u.r(java.util.List):void");
    }

    public final void s(List list) {
        Intrinsics.h(list, "<set-?>");
        f59981e = list;
    }

    public final void t(List list) {
        Intrinsics.h(list, "<set-?>");
        f59980d = list;
    }

    public final void u(String str, Integer num) {
        long j11;
        Intrinsics.h(str, "packageName");
        long currentTimeMillis = System.currentTimeMillis();
        if (num != null) {
            j11 = (long) num.intValue();
        } else {
            j11 = 3;
        }
        long j12 = (long) 60;
        long j13 = currentTimeMillis + (j11 * ((long) 24) * j12 * j12 * 1000);
        MMKV f11 = f();
        f11.putLong("package_cooldown_" + str, j13);
    }

    public final void v(String str, AdTaskState adTaskState) {
        Intrinsics.h(adTaskState, "adTaskState");
        if (str != null) {
            MMKV f11 = f();
            f11.putInt("task_state_" + str, adTaskState.ordinal());
        }
    }
}
