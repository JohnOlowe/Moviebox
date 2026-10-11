package com.transsion.rewardscenter.task.ad;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cloud.config.utils.XLogUtil;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.base.u;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper;
import com.transsion.rewardscenter.task.ad.d;
import com.transsion.rewardscenter.task.ad.v;
import com.transsion.rewardscenter.utils.o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\fJ\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\n¢\u0006\u0004\b#\u0010\fJ\r\u0010$\u001a\u00020\n¢\u0006\u0004\b$\u0010\fJ\u0015\u0010%\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b%\u0010\u0014J\r\u0010&\u001a\u00020\n¢\u0006\u0004\b&\u0010\fJ\u0017\u0010)\u001a\u00020\n2\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u000208078BX\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/transsion/rewardscenter/task/ad/MemberTaskAdView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "r", "()V", "s", "p", "n", "u", "", "packageName", "m", "(Ljava/lang/String;)V", "k", "l", "Lcom/transsion/rewardscenter/task/ad/v$c;", "item", "index", "w", "(Lcom/transsion/rewardscenter/task/ad/v$c;I)V", "Lcom/transsion/rewardscenter/task/ad/v$a;", "v", "(Lcom/transsion/rewardscenter/task/ad/v$a;I)V", "Lwp/a;", "config", "setCtxConfig", "(Lwp/a;)V", "onPause", "onResume", "onPackageInstall", "destroy", "Lcom/transsion/rewardscenter/task/ad/BaseStageTaskAdHelper$a;", "listener", "setClaimListener", "(Lcom/transsion/rewardscenter/task/ad/BaseStageTaskAdHelper$a;)V", "Lcom/transsion/rewardscenter/task/ad/MemberTaskAdHelper;", "a", "Lcom/transsion/rewardscenter/task/ad/MemberTaskAdHelper;", "adHelper", "Lcom/transsion/rewardscenter/task/ad/d;", "b", "Lcom/transsion/rewardscenter/task/ad/d;", "taskAdAdapter", "Landroidx/recyclerview/widget/RecyclerView;", "c", "Landroidx/recyclerview/widget/RecyclerView;", "taskAdRecycler", "", "Lcom/transsion/rewardscenter/task/ad/v;", "getFullList", "()Ljava/util/List;", "fullList", "RewardsCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class MemberTaskAdView extends ConstraintLayout {
    public static final int $stable = 8;

    /* renamed from: a  reason: collision with root package name */
    private MemberTaskAdHelper f59910a;

    /* renamed from: b  reason: collision with root package name */
    private d f59911b;

    /* renamed from: c  reason: collision with root package name */
    private RecyclerView f59912c;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MemberTaskAdView(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    private final List<v> getFullList() {
        ArrayList arrayList = new ArrayList();
        Iterable<v.c> e11 = u.f59977a.e();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.v(e11, 10));
        for (v.c i11 : e11) {
            arrayList2.add(i11.i());
        }
        Set W0 = CollectionsKt.W0(arrayList2);
        u uVar = u.f59977a;
        if (!uVar.e().isEmpty()) {
            arrayList.addAll(uVar.e());
        }
        if (!uVar.d().isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            for (Object next : uVar.d()) {
                if (!W0.contains(((v.a) next).i())) {
                    arrayList3.add(next);
                }
            }
            arrayList.addAll(arrayList3);
        }
        arrayList.add(new v.b((AdTaskState) null, 1, (DefaultConstructorMarker) null));
        return arrayList;
    }

    private final void k() {
        List<Object> list;
        MemberTaskAdHelper memberTaskAdHelper;
        d dVar = this.f59911b;
        if (dVar == null || (list = dVar.getData()) == null) {
            list = CollectionsKt.l();
        }
        Iterator it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            int i12 = i11 + 1;
            v vVar = (v) it.next();
            if (vVar instanceof v.c) {
                MemberTaskAdHelper memberTaskAdHelper2 = this.f59910a;
                if (memberTaskAdHelper2 != null) {
                    v.c cVar = (v.c) vVar;
                    if (memberTaskAdHelper2.n(cVar)) {
                        a.C0299a aVar = a.f27369a;
                        AdTaskState e11 = cVar.e();
                        a.C0299a.f(aVar, "StageTaskAd", "MemberTaskAdView----> update stage index: " + i11 + " state: " + e11, false, 4, (Object) null);
                        d dVar2 = this.f59911b;
                        if (dVar2 != null) {
                            dVar2.notifyItemChanged(i11);
                        }
                    }
                }
            } else if ((vVar instanceof v.a) && (memberTaskAdHelper = this.f59910a) != null) {
                v.a aVar2 = (v.a) vVar;
                if (memberTaskAdHelper.m(aVar2)) {
                    a.C0299a aVar3 = a.f27369a;
                    AdTaskState e12 = aVar2.e();
                    a.C0299a.f(aVar3, "StageTaskAd", "MemberTaskAdView----> update regular index: " + i11 + " state: " + e12, false, 4, (Object) null);
                    d dVar3 = this.f59911b;
                    if (dVar3 != null) {
                        dVar3.notifyItemChanged(i11);
                    }
                }
            }
            i11 = i12;
        }
    }

    private final void l() {
        List<Object> list;
        d dVar;
        MemberTaskAdHelper memberTaskAdHelper = this.f59910a;
        if (memberTaskAdHelper == null || memberTaskAdHelper.h() != 0) {
            d dVar2 = this.f59911b;
            if (dVar2 == null || (list = dVar2.getData()) == null) {
                list = CollectionsKt.l();
            }
            Iterator it = list.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                int i12 = i11 + 1;
                v vVar = (v) it.next();
                if (vVar instanceof v.c) {
                    MemberTaskAdHelper memberTaskAdHelper2 = this.f59910a;
                    if (!(memberTaskAdHelper2 == null || !memberTaskAdHelper2.l((v.c) vVar) || (dVar = this.f59911b) == null)) {
                        dVar.notifyItemChanged(i11);
                    }
                } else if (vVar instanceof v.a) {
                    v.a aVar = (v.a) vVar;
                    if (aVar.e() == AdTaskState.PLAYING) {
                        aVar.m(AdTaskState.PLAYED);
                        d dVar3 = this.f59911b;
                        if (dVar3 != null) {
                            dVar3.notifyItemChanged(i11);
                        }
                    }
                }
                i11 = i12;
            }
        }
    }

    private final void m(String str) {
        List<Object> list;
        a.C0299a aVar = a.f27369a;
        a.C0299a.f(aVar, "StageTaskAd", "MemberTaskAdView --> checkAdsInstallStatus packageName = " + str, false, 4, (Object) null);
        d dVar = this.f59911b;
        if (dVar == null || (list = dVar.getData()) == null) {
            list = CollectionsKt.l();
        }
        Iterator it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            int i12 = i11 + 1;
            v vVar = (v) it.next();
            if (vVar instanceof v.c) {
                v.c cVar = (v.c) vVar;
                if (Intrinsics.c(cVar.i(), str)) {
                    w(cVar, i11);
                }
            } else if (vVar instanceof v.a) {
                v.a aVar2 = (v.a) vVar;
                if (Intrinsics.c(aVar2.i(), str)) {
                    v(aVar2, i11);
                }
            }
            i11 = i12;
        }
    }

    private final void n() {
        MemberTaskAdHelper memberTaskAdHelper = this.f59910a;
        if (memberTaskAdHelper != null) {
            memberTaskAdHelper.X(new i(this));
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00bf, code lost:
        if (r5 != false) goto L_0x00c1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlin.Unit o(com.transsion.rewardscenter.task.ad.MemberTaskAdView r16, java.util.List r17) {
        /*
            r0 = r17
            java.lang.String r1 = "newRegularItems"
            kotlin.jvm.internal.Intrinsics.h(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.v(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L_0x0018:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0045
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.transsion.rewardscenter.task.ad.v$a r3 = (com.transsion.rewardscenter.task.ad.v.a) r3
            com.transsion.rewardscenter.task.ad.u r2 = com.transsion.rewardscenter.task.ad.u.f59977a
            java.lang.String r4 = r3.i()
            com.transsion.rewardscenter.task.ad.AdTaskState r8 = r2.l(r4)
            if (r8 == 0) goto L_0x0041
            r14 = 495(0x1ef, float:6.94E-43)
            r15 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            com.transsion.rewardscenter.task.ad.v$a r3 = com.transsion.rewardscenter.task.ad.v.a.b(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r15)
        L_0x0041:
            r1.add(r3)
            goto L_0x0018
        L_0x0045:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r1.iterator()
        L_0x004e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00c8
            java.lang.Object r2 = r1.next()
            r3 = r2
            com.transsion.rewardscenter.task.ad.v$a r3 = (com.transsion.rewardscenter.task.ad.v.a) r3
            com.transsion.rewardscenter.task.ad.AdTaskState r4 = r3.e()
            int r4 = r4.ordinal()
            com.transsion.rewardscenter.task.ad.AdTaskState r5 = com.transsion.rewardscenter.task.ad.AdTaskState.NORMAL
            int r5 = r5.ordinal()
            r6 = 0
            r7 = 1
            if (r4 <= r5) goto L_0x006f
            r4 = r7
            goto L_0x0070
        L_0x006f:
            r4 = r6
        L_0x0070:
            com.transsion.rewardscenter.utils.o r5 = com.transsion.rewardscenter.utils.o.f60166a
            android.content.Context r8 = r16.getContext()
            java.lang.String r9 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r8, r9)
            java.lang.String r9 = r3.i()
            boolean r5 = r5.a(r8, r9)
            lg.a$a r8 = lg.a.f27369a
            boolean r9 = r3.k()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "Regular ----> restoreItem: "
            r10.append(r11)
            r10.append(r4)
            java.lang.String r11 = ", isPullNewAd: "
            r10.append(r11)
            r10.append(r9)
            java.lang.String r9 = ", isAppInstalled: "
            r10.append(r9)
            r10.append(r5)
            java.lang.String r10 = r10.toString()
            r12 = 4
            r13 = 0
            java.lang.String r9 = "StageTaskAd"
            r11 = 0
            lg.a.C0299a.f(r8, r9, r10, r11, r12, r13)
            if (r4 != 0) goto L_0x00c1
            boolean r3 = r3.k()
            if (r3 == 0) goto L_0x00bf
            if (r5 != 0) goto L_0x00be
            r5 = r7
            goto L_0x00bf
        L_0x00be:
            r5 = r6
        L_0x00bf:
            if (r5 == 0) goto L_0x00c2
        L_0x00c1:
            r6 = r7
        L_0x00c2:
            if (r6 == 0) goto L_0x004e
            r0.add(r2)
            goto L_0x004e
        L_0x00c8:
            com.transsion.rewardscenter.task.ad.u r1 = com.transsion.rewardscenter.task.ad.u.f59977a
            java.util.List r1 = r1.d()
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.List r0 = kotlin.collections.CollectionsKt.B0(r1, r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x00e4:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x00ff
            java.lang.Object r3 = r0.next()
            r4 = r3
            com.transsion.rewardscenter.task.ad.v$a r4 = (com.transsion.rewardscenter.task.ad.v.a) r4
            java.lang.String r4 = r4.i()
            boolean r4 = r1.add(r4)
            if (r4 == 0) goto L_0x00e4
            r2.add(r3)
            goto L_0x00e4
        L_0x00ff:
            com.transsion.rewardscenter.task.ad.u r0 = com.transsion.rewardscenter.task.ad.u.f59977a
            com.transsion.rewardscenter.task.ad.MemberTaskAdHelper$a r1 = com.transsion.rewardscenter.task.ad.MemberTaskAdHelper.f59892r
            int r1 = r1.a()
            java.util.List r1 = kotlin.collections.CollectionsKt.K0(r2, r1)
            r0.s(r1)
            r16.u()
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.rewardscenter.task.ad.MemberTaskAdView.o(com.transsion.rewardscenter.task.ad.MemberTaskAdView, java.util.List):kotlin.Unit");
    }

    private final void p() {
        MemberTaskAdHelper memberTaskAdHelper = this.f59910a;
        if (memberTaskAdHelper != null) {
            memberTaskAdHelper.Z(new h(this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit q(MemberTaskAdView memberTaskAdView, List list) {
        boolean z10;
        List list2 = list;
        Intrinsics.h(list2, "newStageItems");
        Iterable<v.c> iterable = list2;
        ArrayList arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
        for (v.c cVar : iterable) {
            AdTaskState l11 = u.f59977a.l(cVar.i());
            if (l11 != null) {
                cVar = v.c.b(cVar, (BiddingIntermediateMaterialBean) null, (NativeWrapperAdView) null, (r) null, (u) null, l11, (String) null, false, 0, 0, 495, (Object) null);
            }
            arrayList.add(cVar);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object next : arrayList) {
            v.c cVar2 = (v.c) next;
            if (cVar2.e().ordinal() > AdTaskState.NORMAL.ordinal()) {
                z10 = true;
            } else {
                z10 = false;
            }
            o oVar = o.f60166a;
            Context context = memberTaskAdView.getContext();
            Intrinsics.g(context, "getContext(...)");
            boolean a11 = oVar.a(context, cVar2.i());
            a.C0299a aVar = a.f27369a;
            a.C0299a.f(aVar, "StageTaskAd", "Stage ----> restoreItem: " + z10 + ", isAppInstalled: " + a11, false, 4, (Object) null);
            if (z10 || !a11) {
                arrayList2.add(next);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object next2 : CollectionsKt.B0(u.f59977a.e(), arrayList2)) {
            if (hashSet.add(((v.c) next2).i())) {
                arrayList3.add(next2);
            }
        }
        u.f59977a.t(CollectionsKt.K0(arrayList3, MemberTaskAdHelper.f59892r.b()));
        memberTaskAdView.u();
        return Unit.f74408a;
    }

    private final void r() {
        RecyclerView recyclerView = new RecyclerView(getContext());
        addView(recyclerView, new ConstraintLayout.b(-1, -1));
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.addItemDecoration(new d.a(16, 0, 2, (DefaultConstructorMarker) null));
        this.f59912c = recyclerView;
    }

    private final void s() {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        MemberTaskAdHelper memberTaskAdHelper = this.f59910a;
        if (memberTaskAdHelper != null) {
            boolean z15 = false;
            if (memberTaskAdHelper.v() <= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (memberTaskAdHelper.w() <= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (memberTaskAdHelper.u() <= 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (memberTaskAdHelper.t() <= 0) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (z10) {
                u uVar = u.f59977a;
                ArrayList arrayList = new ArrayList();
                for (Object next : uVar.e()) {
                    if (((v.c) next).e().ordinal() >= AdTaskState.CLAIMED_STAGE1.ordinal()) {
                        arrayList.add(next);
                    }
                }
                uVar.t(arrayList);
            }
            if (z11) {
                u.f59977a.t(CollectionsKt.l());
            }
            for (v.c cVar : u.f59977a.e()) {
                AdTaskState l11 = u.f59977a.l(cVar.i());
                if (!(l11 == null || cVar.e() == l11)) {
                    cVar.m(l11);
                }
            }
            if (z12) {
                u uVar2 = u.f59977a;
                ArrayList arrayList2 = new ArrayList();
                for (Object next2 : uVar2.d()) {
                    if (!((v.a) next2).k()) {
                        arrayList2.add(next2);
                    }
                }
                uVar2.s(arrayList2);
            }
            if (z13) {
                u uVar3 = u.f59977a;
                ArrayList arrayList3 = new ArrayList();
                for (Object next3 : uVar3.d()) {
                    if (((v.a) next3).k()) {
                        arrayList3.add(next3);
                    }
                }
                uVar3.s(arrayList3);
            }
            for (v.a aVar : u.f59977a.d()) {
                AdTaskState l12 = u.f59977a.l(aVar.i());
                if (!(l12 == null || aVar.e() == l12)) {
                    aVar.m(l12);
                }
            }
            u uVar4 = u.f59977a;
            int size = uVar4.e().size();
            MemberTaskAdHelper.a aVar2 = MemberTaskAdHelper.f59892r;
            if (size < aVar2.b()) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (uVar4.d().size() < aVar2.a()) {
                z15 = true;
            }
            if (!z10 && z14) {
                p();
            }
            if ((!z12 || !z13) && z15) {
                n();
            }
            d dVar = this.f59911b;
            if (dVar != null) {
                dVar.n1(getFullList());
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit t(MemberTaskAdView memberTaskAdView) {
        memberTaskAdView.s();
        BiddingVideoManager.Companion.b(BiddingVideoManager.f51407w, "MemberTaskRewardedScene", (Map) null, 2, (Object) null);
        return Unit.f74408a;
    }

    private final void u() {
        d dVar = this.f59911b;
        if (dVar != null) {
            dVar.n1(getFullList());
        }
    }

    private final void v(v.a aVar, int i11) {
        if (aVar.e() == AdTaskState.NORMAL || aVar.e() == AdTaskState.DOWNLOADING) {
            aVar.m(AdTaskState.INSTALLED);
            u.f59977a.v(aVar.i(), aVar.e());
            a.C0299a aVar2 = a.f27369a;
            a.C0299a.f(aVar2, "StageTaskAd", "MemberTaskAdView --> update regular index:" + i11 + " installed", false, 4, (Object) null);
            d dVar = this.f59911b;
            if (dVar != null) {
                dVar.notifyItemChanged(i11);
            }
        }
    }

    private final void w(v.c cVar, int i11) {
        if (cVar.e() == AdTaskState.NORMAL || cVar.e() == AdTaskState.DOWNLOADING) {
            cVar.m(AdTaskState.INSTALLED);
            u.f59977a.v(cVar.i(), cVar.e());
            a.C0299a aVar = a.f27369a;
            a.C0299a.f(aVar, "StageTaskAd", "MemberTaskAdView --> update stage index:" + i11 + " installed", false, 4, (Object) null);
            d dVar = this.f59911b;
            if (dVar != null) {
                dVar.notifyItemChanged(i11);
            }
        }
    }

    public final void destroy() {
        for (v.c cVar : u.f59977a.e()) {
            cVar.n(false);
            cVar.p((NativeWrapperAdView) null);
            cVar.l((r) null);
            cVar.r((u) null);
        }
        for (v.a aVar : u.f59977a.d()) {
            aVar.n(false);
            aVar.p((NativeWrapperAdView) null);
            aVar.l((r) null);
            aVar.q((u) null);
        }
        MemberTaskAdHelper memberTaskAdHelper = this.f59910a;
        if (memberTaskAdHelper != null) {
            memberTaskAdHelper.d();
        }
        this.f59910a = null;
    }

    public final void onPackageInstall(String str) {
        Intrinsics.h(str, "packageName");
        m(str);
    }

    public final void onPause() {
        MemberTaskAdHelper memberTaskAdHelper = this.f59910a;
        if (memberTaskAdHelper != null) {
            memberTaskAdHelper.o();
        }
    }

    public final void onResume() {
        MemberTaskAdHelper memberTaskAdHelper = this.f59910a;
        if (memberTaskAdHelper != null) {
            memberTaskAdHelper.p();
        }
        k();
        l();
    }

    public final void setClaimListener(BaseStageTaskAdHelper.a aVar) {
        MemberTaskAdHelper memberTaskAdHelper = this.f59910a;
        if (memberTaskAdHelper != null) {
            memberTaskAdHelper.x(aVar);
        }
    }

    public final void setCtxConfig(wp.a aVar) {
        Intrinsics.h(aVar, XLogUtil.TAG);
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        this.f59910a = new MemberTaskAdHelper(context, aVar.b());
        d dVar = new d(this.f59910a);
        this.f59911b = dVar;
        RecyclerView recyclerView = this.f59912c;
        if (recyclerView != null) {
            recyclerView.setAdapter(dVar);
        }
        MemberTaskAdHelper memberTaskAdHelper = this.f59910a;
        if (memberTaskAdHelper != null) {
            memberTaskAdHelper.f(new g(this));
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MemberTaskAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MemberTaskAdView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MemberTaskAdView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        r();
    }
}
