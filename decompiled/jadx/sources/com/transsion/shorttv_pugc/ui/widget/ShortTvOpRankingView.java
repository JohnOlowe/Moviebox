package com.transsion.shorttv_pugc.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import bg.c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.shorttv_pugc.bean.AppointSubject;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.Subject;
import com.transsion.shorttv_pugc.ui.adapter.ShortTvOpRankingAdapter;
import com.transsion.shorttv_pugc.utils.ShortTvExtKt;
import com.transsion.web.api.WebConstants;
import hj.i;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ms.j;

@Metadata(d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\b*\u0001.\u0018\u0000 42\u00020\u0001:\u0001\u001eBA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010B1\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0011B;\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020&8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u00103\u001a\u00020.8BX\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/widget/ShortTvOpRankingView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "pageName", "Lcom/transsion/shorttv_pugc/bean/OperateItem;", "item", "", "tabId", "", "isTablet", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/OperateItem;IZLandroid/content/Context;Landroid/util/AttributeSet;I)V", "(Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/OperateItem;IZLandroid/content/Context;)V", "(Ljava/lang/String;Lcom/transsion/shorttv_pugc/bean/OperateItem;IZLandroid/content/Context;Landroid/util/AttributeSet;)V", "isHorizontal", "", "r", "(Lcom/transsion/shorttv_pugc/bean/OperateItem;Z)V", "Lcom/transsion/shorttv_pugc/bean/Subject;", "position", "operateItem", "s", "(Lcom/transsion/shorttv_pugc/bean/Subject;ILcom/transsion/shorttv_pugc/bean/OperateItem;Z)V", "updateData", "(Lcom/transsion/shorttv_pugc/bean/OperateItem;)V", "a", "Ljava/lang/String;", "b", "Lcom/transsion/shorttv_pugc/bean/OperateItem;", "c", "I", "d", "Z", "Lms/j;", "e", "Lms/j;", "viewBinding", "Lcom/transsion/shorttv_pugc/ui/adapter/ShortTvOpRankingAdapter;", "f", "Lcom/transsion/shorttv_pugc/ui/adapter/ShortTvOpRankingAdapter;", "mAdapter", "com/transsion/shorttv_pugc/ui/widget/ShortTvOpRankingView$b", "g", "Lkotlin/Lazy;", "getCustomRecycledViewPool", "()Lcom/transsion/shorttv_pugc/ui/widget/ShortTvOpRankingView$b;", "customRecycledViewPool", "Companion", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvOpRankingView extends ConstraintLayout {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    public static final int MAX_COUNT = 30;
    public static final int VIEW_TYPE_MORE = 100;

    /* renamed from: a  reason: collision with root package name */
    private final String f66544a;

    /* renamed from: b  reason: collision with root package name */
    private final OperateItem f66545b;

    /* renamed from: c  reason: collision with root package name */
    private final int f66546c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f66547d;

    /* renamed from: e  reason: collision with root package name */
    private final j f66548e;

    /* renamed from: f  reason: collision with root package name */
    private ShortTvOpRankingAdapter f66549f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f66550g;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.s {
        b() {
            m(100, 1);
            m(0, 16);
        }

        public void k(RecyclerView.b0 b0Var) {
            super.k(b0Var);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ShortTvOpRankingView(java.lang.String r18, com.transsion.shorttv_pugc.bean.OperateItem r19, int r20, boolean r21, android.content.Context r22, android.util.AttributeSet r23, int r24) {
        /*
            r17 = this;
            r0 = r17
            r9 = r18
            r10 = r19
            r11 = r22
            java.lang.String r1 = "pageName"
            kotlin.jvm.internal.Intrinsics.h(r9, r1)
            java.lang.String r1 = "item"
            kotlin.jvm.internal.Intrinsics.h(r10, r1)
            java.lang.String r1 = "context"
            kotlin.jvm.internal.Intrinsics.h(r11, r1)
            r1 = r23
            r2 = r24
            r0.<init>(r11, r1, r2)
            r0.f66544a = r9
            r0.f66545b = r10
            r12 = r20
            r0.f66546c = r12
            r6 = r21
            r0.f66547d = r6
            com.transsion.shorttv_pugc.ui.widget.q r1 = new com.transsion.shorttv_pugc.ui.widget.q
            r1.<init>()
            kotlin.Lazy r1 = kotlin.LazyKt.b(r1)
            r0.f66550g = r1
            int r1 = com.transsion.shorttv.R$layout.pugc_short_tv_op_ranking
            android.view.View.inflate(r11, r1, r0)
            ms.j r1 = ms.j.a(r17)
            java.lang.String r2 = "bind(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)
            r0.f66548e = r1
            com.transsion.shorttv_pugc.bean.RankingData r2 = r19.getRankingData()
            if (r2 == 0) goto L_0x0054
            boolean r2 = r2.getRankingHorizontal()
            r3 = 1
            if (r2 != r3) goto L_0x0054
            r14 = r3
            goto L_0x0055
        L_0x0054:
            r14 = 0
        L_0x0055:
            com.transsion.shorttv_pugc.base.widget.TnTextView r2 = r1.f75804d
            java.lang.String r3 = "mainOperationMovieRankTitle"
            kotlin.jvm.internal.Intrinsics.g(r2, r3)
            java.lang.String r3 = r19.getTitle()
            r2.setText(r3)
            com.transsion.shorttv_pugc.base.widget.TnTextView r3 = r1.f75802b
            java.lang.String r4 = "mainOperationMovieMoreText"
            kotlin.jvm.internal.Intrinsics.g(r3, r4)
            java.lang.String r4 = r19.getDeepLink()
            if (r4 == 0) goto L_0x008b
            int r4 = r4.length()
            if (r4 != 0) goto L_0x0077
            goto L_0x008b
        L_0x0077:
            ct.b.d(r3)
            com.transsion.shorttv_pugc.ui.widget.r r4 = new com.transsion.shorttv_pugc.ui.widget.r
            r4.<init>(r0, r14)
            r2.setOnClickListener(r4)
            com.transsion.shorttv_pugc.ui.widget.s r2 = new com.transsion.shorttv_pugc.ui.widget.s
            r2.<init>(r0, r14)
            r3.setOnClickListener(r2)
            goto L_0x008e
        L_0x008b:
            ct.b.c(r3)
        L_0x008e:
            androidx.recyclerview.widget.RecyclerView r15 = r1.f75803c
            java.lang.String r1 = "mainOperationMovieRankRecycler"
            kotlin.jvm.internal.Intrinsics.g(r15, r1)
            com.transsion.shorttv_pugc.ui.adapter.ShortTvOpRankingAdapter r8 = new com.transsion.shorttv_pugc.ui.adapter.ShortTvOpRankingAdapter
            r7 = 1
            r16 = 0
            r2 = 0
            r1 = r8
            r3 = r20
            r4 = r18
            r5 = r14
            r6 = r21
            r13 = r8
            r8 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r0.f66549f = r13
            r15.setAdapter(r13)
            androidx.recyclerview.widget.LinearLayoutManager r1 = new androidx.recyclerview.widget.LinearLayoutManager
            r2 = 0
            r1.<init>(r11, r2, r2)
            r15.setLayoutManager(r1)
            androidx.recyclerview.widget.RecyclerView$s r1 = r15.getRecycledViewPool()
            com.transsion.shorttv_pugc.ui.widget.ShortTvOpRankingView$b r2 = r17.getCustomRecycledViewPool()
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r2)
            if (r1 != 0) goto L_0x00cc
            com.transsion.shorttv_pugc.ui.widget.ShortTvOpRankingView$b r1 = r17.getCustomRecycledViewPool()
            r15.setRecycledViewPool(r1)
        L_0x00cc:
            int r1 = r15.getItemDecorationCount()
            if (r1 != 0) goto L_0x00e2
            com.transsion.shorttv_pugc.base.widget.k r1 = new com.transsion.shorttv_pugc.base.widget.k
            r6 = 2
            r7 = 0
            r3 = 1090519040(0x41000000, float:8.0)
            r4 = 0
            r5 = 1094713344(0x41400000, float:12.0)
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7)
            r15.addItemDecoration(r1)
        L_0x00e2:
            java.util.List r1 = r19.getSubjects()
            if (r1 != 0) goto L_0x00ed
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L_0x00ed:
            int r2 = r1.size()
            r3 = 30
            if (r2 <= r3) goto L_0x00fc
            r2 = 31
            r3 = 0
            java.util.List r1 = r1.subList(r3, r2)
        L_0x00fc:
            java.util.Collection r1 = (java.util.Collection) r1
            r13.n1(r1)
            com.transsion.shorttv_pugc.ui.widget.t r1 = new com.transsion.shorttv_pugc.ui.widget.t
            r1.<init>(r0, r13, r14)
            r13.w1(r1)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            if (r14 == 0) goto L_0x0113
            java.lang.String r2 = "browse_rank_horiz_more"
            goto L_0x0115
        L_0x0113:
            java.lang.String r2 = "browse_rank_more"
        L_0x0115:
            java.lang.String r3 = "event_type"
            r1.put(r3, r2)
            java.lang.String r2 = r19.getDeepLink()
            java.lang.String r3 = ""
            if (r2 != 0) goto L_0x0123
            r2 = r3
        L_0x0123:
            java.lang.String r4 = "deepLink"
            r1.put(r4, r2)
            java.lang.String r2 = r19.getTitle()
            if (r2 != 0) goto L_0x012f
            goto L_0x0130
        L_0x012f:
            r3 = r2
        L_0x0130:
            java.lang.String r2 = "title"
            r1.put(r2, r3)
            java.lang.String r2 = "tabId"
            java.lang.String r3 = java.lang.String.valueOf(r20)
            r1.put(r2, r3)
            com.transsion.shorttv_pugc.utils.ShortTvExtKt.a(r10, r1)
            java.lang.String r2 = r19.getType()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = "_RANK_MORE"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "opt_type"
            r1.put(r3, r2)
            hj.i r2 = hj.i.f61672a
            r2.p(r9, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.ui.widget.ShortTvOpRankingView.<init>(java.lang.String, com.transsion.shorttv_pugc.bean.OperateItem, int, boolean, android.content.Context, android.util.AttributeSet, int):void");
    }

    private final b getCustomRecycledViewPool() {
        return (b) this.f66550g.getValue();
    }

    /* access modifiers changed from: private */
    public static final void n(ShortTvOpRankingView shortTvOpRankingView, boolean z10, View view) {
        shortTvOpRankingView.r(shortTvOpRankingView.f66545b, z10);
    }

    /* access modifiers changed from: private */
    public static final void o(ShortTvOpRankingView shortTvOpRankingView, boolean z10, View view) {
        shortTvOpRankingView.r(shortTvOpRankingView.f66545b, z10);
    }

    /* access modifiers changed from: private */
    public static final void p(ShortTvOpRankingView shortTvOpRankingView, ShortTvOpRankingAdapter shortTvOpRankingAdapter, boolean z10, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        int i12;
        List<AppointSubject> subjects;
        AppointSubject appointSubject;
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        List<AppointSubject> subjects2 = shortTvOpRankingView.f66545b.getSubjects();
        if (subjects2 != null) {
            i12 = subjects2.size();
        } else {
            i12 = 0;
        }
        if (i11 < i12 && (subjects = shortTvOpRankingView.f66545b.getSubjects()) != null && (appointSubject = subjects.get(i11)) != null) {
            if (shortTvOpRankingAdapter.getItemViewType(i11) == 100) {
                shortTvOpRankingView.r(shortTvOpRankingView.f66545b, z10);
            } else {
                shortTvOpRankingView.s(appointSubject, i11, shortTvOpRankingView.f66545b, z10);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final b q() {
        return new b();
    }

    private final void r(OperateItem operateItem, boolean z10) {
        String str;
        String deepLink = operateItem.getDeepLink();
        if (deepLink != null) {
            ht.b.d(deepLink, (String) null, 1, (Object) null);
        }
        HashMap hashMap = new HashMap();
        if (z10) {
            str = "click_rank_horiz_more";
        } else {
            str = "click_rank_more";
        }
        hashMap.put("event_type", str);
        String deepLink2 = operateItem.getDeepLink();
        String str2 = "";
        if (deepLink2 == null) {
            deepLink2 = str2;
        }
        hashMap.put("deepLink", deepLink2);
        String title = operateItem.getTitle();
        if (title != null) {
            str2 = title;
        }
        hashMap.put(CampaignEx.JSON_KEY_TITLE, str2);
        hashMap.put("tabId", String.valueOf(this.f66546c));
        ShortTvExtKt.a(operateItem, hashMap);
        String type = operateItem.getType();
        hashMap.put("opt_type", type + "_RANK_MORE");
        i.f61672a.p(this.f66544a, hashMap);
    }

    private final void s(Subject subject, int i11, OperateItem operateItem, boolean z10) {
        String str;
        Navigator.x(TheRouter.c(ls.a.f75642a.b()).K("id", subject.getSubjectId()).K("ops", subject.getOps()), getContext(), (c) null, 2, (Object) null);
        HashMap hashMap = new HashMap();
        if (z10) {
            str = "click_rank_horiz_item";
        } else {
            str = "click_rank_item";
        }
        hashMap.put("event_type", str);
        hashMap.put("sequence", String.valueOf(i11));
        hashMap.put("tabId", String.valueOf(this.f66546c));
        if (operateItem != null) {
            ShortTvExtKt.a(operateItem, hashMap);
        }
        ShortTvExtKt.c(subject, hashMap);
        i.f61672a.p(this.f66544a, hashMap);
    }

    /* access modifiers changed from: private */
    public static final void t(ShortTvOpRankingView shortTvOpRankingView, OperateItem operateItem, boolean z10, View view) {
        shortTvOpRankingView.r(operateItem, z10);
    }

    /* access modifiers changed from: private */
    public static final void u(ShortTvOpRankingView shortTvOpRankingView, OperateItem operateItem, boolean z10, View view) {
        shortTvOpRankingView.r(operateItem, z10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0018, code lost:
        if (r0.getRankingHorizontal() == true) goto L_0x001c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void updateData(com.transsion.shorttv_pugc.bean.OperateItem r6) {
        /*
            r5 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.h(r6, r0)
            com.transsion.shorttv_pugc.ui.adapter.ShortTvOpRankingAdapter r0 = r5.f66549f
            if (r0 == 0) goto L_0x000c
            r0.D1(r6)
        L_0x000c:
            com.transsion.shorttv_pugc.bean.RankingData r0 = r6.getRankingData()
            r1 = 0
            if (r0 == 0) goto L_0x001b
            boolean r0 = r0.getRankingHorizontal()
            r2 = 1
            if (r0 != r2) goto L_0x001b
            goto L_0x001c
        L_0x001b:
            r2 = r1
        L_0x001c:
            ms.j r0 = r5.f66548e
            com.transsion.shorttv_pugc.base.widget.TnTextView r0 = r0.f75804d
            java.lang.String r3 = "mainOperationMovieRankTitle"
            kotlin.jvm.internal.Intrinsics.g(r0, r3)
            java.lang.String r3 = r6.getTitle()
            r0.setText(r3)
            ms.j r3 = r5.f66548e
            com.transsion.shorttv_pugc.base.widget.TnTextView r3 = r3.f75802b
            java.lang.String r4 = "mainOperationMovieMoreText"
            kotlin.jvm.internal.Intrinsics.g(r3, r4)
            java.lang.String r4 = r6.getDeepLink()
            if (r4 == 0) goto L_0x0056
            int r4 = r4.length()
            if (r4 != 0) goto L_0x0042
            goto L_0x0056
        L_0x0042:
            ct.b.d(r3)
            com.transsion.shorttv_pugc.ui.widget.o r4 = new com.transsion.shorttv_pugc.ui.widget.o
            r4.<init>(r5, r6, r2)
            r0.setOnClickListener(r4)
            com.transsion.shorttv_pugc.ui.widget.p r0 = new com.transsion.shorttv_pugc.ui.widget.p
            r0.<init>(r5, r6, r2)
            r3.setOnClickListener(r0)
            goto L_0x0059
        L_0x0056:
            ct.b.c(r3)
        L_0x0059:
            java.util.List r6 = r6.getSubjects()
            if (r6 != 0) goto L_0x0064
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L_0x0064:
            int r0 = r6.size()
            r2 = 30
            if (r0 <= r2) goto L_0x0072
            r0 = 31
            java.util.List r6 = r6.subList(r1, r0)
        L_0x0072:
            com.transsion.shorttv_pugc.ui.adapter.ShortTvOpRankingAdapter r0 = r5.f66549f
            if (r0 == 0) goto L_0x007b
            java.util.Collection r6 = (java.util.Collection) r6
            r0.n1(r6)
        L_0x007b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.ui.widget.ShortTvOpRankingView.updateData(com.transsion.shorttv_pugc.bean.OperateItem):void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvOpRankingView(String str, OperateItem operateItem, int i11, boolean z10, Context context) {
        this(str, operateItem, i11, z10, context, (AttributeSet) null);
        Intrinsics.h(str, "pageName");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ShortTvOpRankingView(String str, OperateItem operateItem, int i11, boolean z10, Context context, AttributeSet attributeSet) {
        this(str, operateItem, i11, z10, context, attributeSet, 0);
        Intrinsics.h(str, "pageName");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        Intrinsics.h(context, "context");
    }
}
