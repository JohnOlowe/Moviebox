package com.transsion.postdetail.viewmodel;

import android.content.Context;
import android.location.Address;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.o;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.moviedetailapi.bean.CommentBean;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Link;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.Stat;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import sm.f;
import xo.c;

/* compiled from: source */
public final class RoomPostViewModel extends t0 {

    /* renamed from: p  reason: collision with root package name */
    public static final a f59116p = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f59117a = LazyKt.b(new n());

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f59118b = LazyKt.a(LazyThreadSafetyMode.NONE, new o());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f59119c = LazyKt.b(new p());

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f59120d = LazyKt.b(new q());
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final b0 f59121e = new b0();
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final b0 f59122f = new b0();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final b0 f59123g = new b0();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final b0 f59124h = new b0();
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final b0 f59125i = new b0();
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final b0 f59126j = new b0();
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public final b0 f59127k = new b0();

    /* renamed from: l  reason: collision with root package name */
    private final b0 f59128l = new b0();
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final b0 f59129m = new b0();
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public final b0 f59130n = new b0();
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public long f59131o;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public final yo.a A() {
        return (yo.a) this.f59119c.getValue();
    }

    /* access modifiers changed from: private */
    public final kn.a B() {
        return (kn.a) this.f59118b.getValue();
    }

    public static /* synthetic */ void P(RoomPostViewModel roomPostViewModel, boolean z10, boolean z11, String str, String str2, String str3, int i11, int i12, Object obj) {
        if ((i12 & 32) != 0) {
            i11 = 9;
        }
        roomPostViewModel.O(z10, z11, str, str2, str3, i11);
    }

    /* access modifiers changed from: private */
    public final c S() {
        return (c) this.f59117a.getValue();
    }

    public static /* synthetic */ void V(RoomPostViewModel roomPostViewModel, boolean z10, boolean z11, String str, String str2, String str3, int i11, int i12, Object obj) {
        if ((i12 & 32) != 0) {
            i11 = 9;
        }
        roomPostViewModel.U(z10, z11, str, str2, str3, i11);
    }

    /* access modifiers changed from: private */
    public static final boolean Y() {
        String value;
        ConfigBean c11 = f.f2508c.a().c("sa_room_post_cache", true);
        if (c11 == null || (value = c11.getValue()) == null) {
            return false;
        }
        return Intrinsics.c(StringsKt.m1(value), Boolean.TRUE);
    }

    private final List a0(String str) {
        List<PostSubjectItem> items;
        PostSubjectBean postSubjectBean = (PostSubjectBean) o.d(str, PostSubjectBean.class);
        if (postSubjectBean == null || (items = postSubjectBean.getItems()) == null) {
            return CollectionsKt.l();
        }
        return items;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0081  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List b0() {
        /*
            r8 = this;
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x003d }
            com.transsion.baselib.report.launch.b r0 = com.transsion.baselib.report.launch.b.f1681a     // Catch:{ all -> 0x003d }
            com.tencent.mmkv.MMKV r0 = r0.b()     // Catch:{ all -> 0x003d }
            java.lang.String r1 = "post_explore_exposed_cache"
            java.lang.String r2 = ""
            java.lang.String r0 = r0.getString(r1, r2)     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x003f
            int r1 = r0.length()     // Catch:{ all -> 0x003d }
            if (r1 != 0) goto L_0x0019
            goto L_0x003f
        L_0x0019:
            java.util.List r0 = r8.a0(r0)     // Catch:{ all -> 0x003d }
            lg.a$a r1 = lg.a.f27369a     // Catch:{ all -> 0x003d }
            java.lang.String r2 = "RoomPostVM"
            int r3 = r0.size()     // Catch:{ all -> 0x003d }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x003d }
            r4.<init>()     // Catch:{ all -> 0x003d }
            java.lang.String r5 = "loadExposedCacheItems, size:"
            r4.append(r5)     // Catch:{ all -> 0x003d }
            r4.append(r3)     // Catch:{ all -> 0x003d }
            java.lang.String r3 = r4.toString()     // Catch:{ all -> 0x003d }
            r5 = 4
            r6 = 0
            r4 = 0
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x003d }
            goto L_0x0043
        L_0x003d:
            r0 = move-exception
            goto L_0x0048
        L_0x003f:
            java.util.List r0 = kotlin.collections.CollectionsKt.l()     // Catch:{ all -> 0x003d }
        L_0x0043:
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x003d }
            goto L_0x0052
        L_0x0048:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x0052:
            java.lang.Throwable r1 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r1 == 0) goto L_0x0077
            lg.a$a r2 = lg.a.f27369a
            java.lang.String r1 = r1.getMessage()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "loadExposedCacheItems failed: "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r4 = r3.toString()
            r6 = 4
            r7 = 0
            java.lang.String r3 = "RoomPostVM"
            r5 = 0
            lg.a.C0299a.l(r2, r3, r4, r5, r6, r7)
        L_0x0077:
            java.util.List r1 = kotlin.collections.CollectionsKt.l()
            boolean r2 = kotlin.Result.m7isFailureimpl(r0)
            if (r2 == 0) goto L_0x0082
            r0 = r1
        L_0x0082:
            java.util.List r0 = (java.util.List) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.viewmodel.RoomPostViewModel.b0():java.util.List");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0081  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List c0() {
        /*
            r8 = this;
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x003d }
            com.transsion.baselib.report.launch.b r0 = com.transsion.baselib.report.launch.b.f1681a     // Catch:{ all -> 0x003d }
            com.tencent.mmkv.MMKV r0 = r0.b()     // Catch:{ all -> 0x003d }
            java.lang.String r1 = "room_cache_data"
            java.lang.String r2 = ""
            java.lang.String r0 = r0.getString(r1, r2)     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x003f
            int r1 = r0.length()     // Catch:{ all -> 0x003d }
            if (r1 != 0) goto L_0x0019
            goto L_0x003f
        L_0x0019:
            java.util.List r0 = r8.a0(r0)     // Catch:{ all -> 0x003d }
            lg.a$a r1 = lg.a.f27369a     // Catch:{ all -> 0x003d }
            java.lang.String r2 = "RoomPostVM"
            int r3 = r0.size()     // Catch:{ all -> 0x003d }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x003d }
            r4.<init>()     // Catch:{ all -> 0x003d }
            java.lang.String r5 = "loadManualCacheItems, size:"
            r4.append(r5)     // Catch:{ all -> 0x003d }
            r4.append(r3)     // Catch:{ all -> 0x003d }
            java.lang.String r3 = r4.toString()     // Catch:{ all -> 0x003d }
            r5 = 4
            r6 = 0
            r4 = 0
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x003d }
            goto L_0x0043
        L_0x003d:
            r0 = move-exception
            goto L_0x0048
        L_0x003f:
            java.util.List r0 = kotlin.collections.CollectionsKt.l()     // Catch:{ all -> 0x003d }
        L_0x0043:
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x003d }
            goto L_0x0052
        L_0x0048:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x0052:
            java.lang.Throwable r1 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r1 == 0) goto L_0x0077
            lg.a$a r2 = lg.a.f27369a
            java.lang.String r1 = r1.getMessage()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "loadManualCacheItems failed: "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r4 = r3.toString()
            r6 = 4
            r7 = 0
            java.lang.String r3 = "RoomPostVM"
            r5 = 0
            lg.a.C0299a.l(r2, r3, r4, r5, r6, r7)
        L_0x0077:
            java.util.List r1 = kotlin.collections.CollectionsKt.l()
            boolean r2 = kotlin.Result.m7isFailureimpl(r0)
            if (r2 == 0) goto L_0x0082
            r0 = r1
        L_0x0082:
            java.util.List r0 = (java.util.List) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.viewmodel.RoomPostViewModel.c0():java.util.List");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0085  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List d0(java.lang.String r8, java.lang.String r9) {
        /*
            r7 = this;
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x003e }
            com.transsion.baselib.report.launch.b r0 = com.transsion.baselib.report.launch.b.f1681a     // Catch:{ all -> 0x003e }
            com.tencent.mmkv.MMKV r0 = r0.b()     // Catch:{ all -> 0x003e }
            java.lang.String r1 = ""
            java.lang.String r8 = r0.getString(r8, r1)     // Catch:{ all -> 0x003e }
            if (r8 == 0) goto L_0x0040
            int r0 = r8.length()     // Catch:{ all -> 0x003e }
            if (r0 != 0) goto L_0x0017
            goto L_0x0040
        L_0x0017:
            java.util.List r8 = r7.a0(r8)     // Catch:{ all -> 0x003e }
            lg.a$a r0 = lg.a.f27369a     // Catch:{ all -> 0x003e }
            java.lang.String r1 = "RoomPostVM"
            int r2 = r8.size()     // Catch:{ all -> 0x003e }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x003e }
            r3.<init>()     // Catch:{ all -> 0x003e }
            r3.append(r9)     // Catch:{ all -> 0x003e }
            java.lang.String r4 = ", size:"
            r3.append(r4)     // Catch:{ all -> 0x003e }
            r3.append(r2)     // Catch:{ all -> 0x003e }
            java.lang.String r2 = r3.toString()     // Catch:{ all -> 0x003e }
            r4 = 4
            r5 = 0
            r3 = 0
            lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)     // Catch:{ all -> 0x003e }
            goto L_0x0044
        L_0x003e:
            r8 = move-exception
            goto L_0x0049
        L_0x0040:
            java.util.List r8 = kotlin.collections.CollectionsKt.l()     // Catch:{ all -> 0x003e }
        L_0x0044:
            java.lang.Object r8 = kotlin.Result.m1constructorimpl(r8)     // Catch:{ all -> 0x003e }
            goto L_0x0053
        L_0x0049:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.a(r8)
            java.lang.Object r8 = kotlin.Result.m1constructorimpl(r8)
        L_0x0053:
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r8)
            if (r0 == 0) goto L_0x007b
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r0 = r0.getMessage()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r9)
            java.lang.String r9 = " failed: "
            r2.append(r9)
            r2.append(r0)
            java.lang.String r3 = r2.toString()
            r5 = 4
            r6 = 0
            java.lang.String r2 = "RoomPostVM"
            r4 = 0
            lg.a.C0299a.l(r1, r2, r3, r4, r5, r6)
        L_0x007b:
            java.util.List r9 = kotlin.collections.CollectionsKt.l()
            boolean r0 = kotlin.Result.m7isFailureimpl(r8)
            if (r0 == 0) goto L_0x0086
            r8 = r9
        L_0x0086:
            java.util.List r8 = (java.util.List) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.viewmodel.RoomPostViewModel.d0(java.lang.String, java.lang.String):java.util.List");
    }

    /* access modifiers changed from: private */
    public final PostSubjectBean k0(List list, List list2, List list3) {
        ArrayList arrayList = new ArrayList();
        for (Object next : list3) {
            PostSubjectItem postSubjectItem = (PostSubjectItem) next;
            if (!postSubjectItem.isRoomCacheListStart() && !postSubjectItem.isRoomCacheListEnd()) {
                arrayList.add(next);
            }
        }
        if (list.isEmpty() && list2.isEmpty() && arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PostSubjectItem postSubjectItem2 = (PostSubjectItem) it.next();
            String postId = postSubjectItem2.getPostId();
            if (postId != null) {
                linkedHashSet.add(postId);
            }
            arrayList2.add(postSubjectItem2);
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            PostSubjectItem postSubjectItem3 = (PostSubjectItem) it2.next();
            if (postSubjectItem3.getPostId() != null) {
                String postId2 = postSubjectItem3.getPostId();
                Intrinsics.e(postId2);
                if (!linkedHashSet.add(postId2)) {
                }
            }
            arrayList2.add(postSubjectItem3);
        }
        if (!arrayList.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            for (Object next2 : arrayList) {
                PostSubjectItem postSubjectItem4 = (PostSubjectItem) next2;
                if (postSubjectItem4.getPostId() != null) {
                    String postId3 = postSubjectItem4.getPostId();
                    Intrinsics.e(postId3);
                    if (!linkedHashSet.add(postId3)) {
                    }
                }
                arrayList3.add(next2);
            }
            if (!arrayList3.isEmpty()) {
                PostSubjectItem postSubjectItem5 = new PostSubjectItem((String) null, (String) null, (Group) null, (Boolean) null, (Boolean) null, (Link) null, (Media) null, (String) null, (Stat) null, (Integer) null, (Subject) null, (Integer) null, (String) null, (String) null, (User) null, (String) null, (String) null, (Integer) null, (String) null, false, (Float) null, (Float) null, (String) null, (String) null, false, (List) null, false, (BiddingNativeManager) null, false, false, false, false, (CommentBean) null, -1, 1, (DefaultConstructorMarker) null);
                postSubjectItem5.setRoomCacheListStart(true);
                postSubjectItem5.setRoomCache(true);
                arrayList2.add(postSubjectItem5);
                arrayList2.addAll(arrayList3);
                PostSubjectItem postSubjectItem6 = new PostSubjectItem((String) null, (String) null, (Group) null, (Boolean) null, (Boolean) null, (Link) null, (Media) null, (String) null, (Stat) null, (Integer) null, (Subject) null, (Integer) null, (String) null, (String) null, (User) null, (String) null, (String) null, (Integer) null, (String) null, false, (Float) null, (Float) null, (String) null, (String) null, false, (List) null, false, (BiddingNativeManager) null, false, false, false, false, (CommentBean) null, -1, 1, (DefaultConstructorMarker) null);
                postSubjectItem6.setRoomCacheListEnd(true);
                postSubjectItem6.setRoomCache(true);
                arrayList2.add(postSubjectItem6);
            }
        }
        PostSubjectBean postSubjectBean = new PostSubjectBean(arrayList2, (Pager) null, (Subject) null, (Group) null);
        postSubjectBean.setRefresh(true);
        return postSubjectBean;
    }

    /* access modifiers changed from: private */
    public static final c l0() {
        return (c) zg.c.f2522e.a().h(c.class);
    }

    /* access modifiers changed from: private */
    public static final yo.a x() {
        return new yo.a();
    }

    /* access modifiers changed from: private */
    public static final kn.a y() {
        return (kn.a) zg.c.f2522e.a().h(kn.a.class);
    }

    public final b0 C() {
        return this.f59126j;
    }

    public final b0 D() {
        return this.f59121e;
    }

    public final b0 E() {
        return this.f59122f;
    }

    public final int F() {
        String str;
        ConfigBean c11 = f.f2508c.a().c("sa_room_post_cache_count", true);
        Integer num = null;
        if (c11 != null) {
            str = c11.getValue();
        } else {
            str = null;
        }
        if (str != null) {
            num = StringsKt.v(str);
        }
        if (num != null) {
            return num.intValue();
        }
        return 24;
    }

    public final b0 G() {
        return this.f59123g;
    }

    public final b0 H() {
        return this.f59125i;
    }

    public final b0 I() {
        return this.f59124h;
    }

    public final void J(Context context, boolean z10, boolean z11, String str, int i11, String str2) {
        String str3;
        Intrinsics.h(context, "context");
        if (!X()) {
            e0();
        }
        if (z10) {
            a.C0299a aVar = lg.a.f27369a;
            if (X()) {
                str3 = "实验组-新缓存策略";
            } else {
                str3 = "对照组-旧缓存策略";
            }
            a.C0299a.f(aVar, "RoomPostVM", "getPostExplore [AB:" + str3 + "]", false, 4, (Object) null);
            if (X()) {
                g0();
            } else {
                h0();
            }
            f0();
        }
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RoomPostViewModel$getPostExplore$1(z10, this, z11, str, i11, str2, (Continuation<? super RoomPostViewModel$getPostExplore$1>) null), 3, (Object) null);
    }

    public final void K(boolean z10, String str, int i11, String str2) {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new RoomPostViewModel$getPostExploreMoreCache$1(this, str, i11, str2, z10, (Continuation<? super RoomPostViewModel$getPostExploreMoreCache$1>) null), 2, (Object) null);
    }

    public final void L(boolean z10, String str, int i11, double d11, double d12) {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new RoomPostViewModel$getPostNearby$1(this, str, i11, d12, d11, z10, (Continuation<? super RoomPostViewModel$getPostNearby$1>) null), 2, (Object) null);
    }

    public final void M(boolean z10, String str, String str2, int i11, String str3, boolean z11) {
        String str4 = str3;
        Intrinsics.h(str4, "sortType");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RoomPostViewModel$getPostNewest$1(this, str, str2, i11, str4, z11, z10, (Continuation<? super RoomPostViewModel$getPostNewest$1>) null), 3, (Object) null);
    }

    public final void N(boolean z10, String str, String str2, int i11, boolean z11) {
        Intrinsics.h(str, "groupId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RoomPostViewModel$getPostPopular$1(this, str, str2, i11, z11, z10, (Continuation<? super RoomPostViewModel$getPostPopular$1>) null), 3, (Object) null);
    }

    public final void O(boolean z10, boolean z11, String str, String str2, String str3, int i11) {
        String str4 = str;
        Intrinsics.h(str, "tabId");
        if (z10) {
            i0(str);
        }
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RoomPostViewModel$getPostSubPageList$1(z10, str, z11, this, str2, i11, str3, (Continuation<? super RoomPostViewModel$getPostSubPageList$1>) null), 3, (Object) null);
    }

    public final void Q(double d11, double d12, Address address) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RoomPostViewModel$getRecommendRooms$1(this, d11, d12, address, (Continuation<? super RoomPostViewModel$getRecommendRooms$1>) null), 3, (Object) null);
    }

    public final b0 R() {
        return this.f59127k;
    }

    public final b0 T() {
        return this.f59130n;
    }

    public final void U(boolean z10, boolean z11, String str, String str2, String str3, int i11) {
        String str4 = str;
        Intrinsics.h(str, "tabId");
        if (z10) {
            j0(str);
        }
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RoomPostViewModel$getStaggeredPostPageList$1(z10, str, z11, this, str2, i11, str3, (Continuation<? super RoomPostViewModel$getStaggeredPostPageList$1>) null), 3, (Object) null);
    }

    public final b0 W() {
        return this.f59129m;
    }

    public final boolean X() {
        return ((Boolean) this.f59120d.getValue()).booleanValue();
    }

    public final void Z(String str, int i11) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RoomPostViewModel$like$1(str, i11, this, (Continuation<? super RoomPostViewModel$like$1>) null), 3, (Object) null);
    }

    public final void e0() {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new RoomPostViewModel$loadPostExploreActiveSaveCache$1(this, (Continuation<? super RoomPostViewModel$loadPostExploreActiveSaveCache$1>) null), 2, (Object) null);
    }

    public final void f0() {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new RoomPostViewModel$loadPostExploreBuiltInCache$1(this, (Continuation<? super RoomPostViewModel$loadPostExploreBuiltInCache$1>) null), 2, (Object) null);
    }

    public final void g0() {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new RoomPostViewModel$loadPostExploreCombinedCache$1(this, (Continuation<? super RoomPostViewModel$loadPostExploreCombinedCache$1>) null), 2, (Object) null);
    }

    public final void h0() {
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new RoomPostViewModel$loadPostExploreNetCache$1(this, (Continuation<? super RoomPostViewModel$loadPostExploreNetCache$1>) null), 2, (Object) null);
    }

    public final void i0(String str) {
        Intrinsics.h(str, "tabId");
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new RoomPostViewModel$loadPostSubPageCache$1(str, this, (Continuation<? super RoomPostViewModel$loadPostSubPageCache$1>) null), 2, (Object) null);
    }

    public final void j0(String str) {
        Intrinsics.h(str, "tabId");
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new RoomPostViewModel$loadStaggeredPostPageCache$1(str, this, (Continuation<? super RoomPostViewModel$loadStaggeredPostPageCache$1>) null), 2, (Object) null);
    }

    public final void z(String str) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new RoomPostViewModel$deletePost$1(str, this, (Continuation<? super RoomPostViewModel$deletePost$1>) null), 3, (Object) null);
    }
}
