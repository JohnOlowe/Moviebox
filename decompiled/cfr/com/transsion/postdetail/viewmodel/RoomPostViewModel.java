/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import android.content.Context;
import android.location.Address;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$a;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$deletePost$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getPostExplore$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getPostExploreMoreCache$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getPostNearby$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getPostNewest$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getPostPopular$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getPostSubPageList$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getRecommendRooms$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$getStaggeredPostPageList$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$like$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$loadPostExploreActiveSaveCache$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$loadPostExploreBuiltInCache$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$loadPostExploreCombinedCache$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$loadPostExploreNetCache$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$loadPostSubPageCache$1;
import com.transsion.postdetail.viewmodel.RoomPostViewModel$loadStaggeredPostPageCache$1;
import com.transsion.postdetail.viewmodel.n;
import com.transsion.postdetail.viewmodel.o;
import com.transsion.postdetail.viewmodel.p;
import com.transsion.postdetail.viewmodel.q;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kn.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a$a;
import sm.f;
import zg.c;

public final class RoomPostViewModel
extends t0 {
    public static final RoomPostViewModel$a p;
    private final Lazy a;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private final b0 e;
    private final b0 f;
    private final b0 g;
    private final b0 h;
    private final b0 i;
    private final b0 j;
    private final b0 k;
    private final b0 l;
    private final b0 m;
    private final b0 n;
    private long o;

    static {
        RoomPostViewModel$a roomPostViewModel$a;
        p = roomPostViewModel$a = new RoomPostViewModel$a(null);
    }

    public RoomPostViewModel() {
        Object object = new n();
        this.a = object = LazyKt.b((Function0)object);
        object = LazyThreadSafetyMode.NONE;
        o o8 = new o();
        object = LazyKt.a((LazyThreadSafetyMode)((Object)object), o8);
        this.b = object;
        object = new p();
        object = LazyKt.b((Function0)object);
        this.c = object;
        object = new q();
        object = LazyKt.b((Function0)object);
        this.d = object;
        object = new b0();
        this.e = object;
        object = new b0();
        this.f = object;
        object = new b0();
        this.g = object;
        object = new b0();
        this.h = object;
        object = new b0();
        this.i = object;
        object = new b0();
        this.j = object;
        object = new b0();
        this.k = object;
        object = new b0();
        this.l = object;
        object = new b0();
        this.m = object;
        object = new b0();
        this.n = object;
    }

    private final yo.a A() {
        return (yo.a)this.c.getValue();
    }

    private final a B() {
        return (a)this.b.getValue();
    }

    public static /* synthetic */ void P(RoomPostViewModel roomPostViewModel, boolean bl, boolean bl2, String string2, String string3, String string4, int n8, int n9, Object object) {
        if ((n9 &= 0x20) != 0) {
            n8 = 9;
        }
        roomPostViewModel.O(bl, bl2, string2, string3, string4, n8);
    }

    private final xo.c S() {
        return (xo.c)this.a.getValue();
    }

    public static /* synthetic */ void V(RoomPostViewModel roomPostViewModel, boolean bl, boolean bl2, String string2, String string3, String string4, int n8, int n9, Object object) {
        if ((n9 &= 0x20) != 0) {
            n8 = 9;
        }
        roomPostViewModel.U(bl, bl2, string2, string3, string4, n8);
    }

    private static final boolean Y() {
        boolean bl;
        Object object = sm.f.c.a();
        Object object2 = "sa_room_post_cache";
        boolean bl2 = true;
        if ((object = ((f)object).c((String)object2, bl2)) != null && (object = ((ConfigBean)object).getValue()) != null) {
            object = StringsKt.m1((String)object);
            object2 = Boolean.TRUE;
            bl = Intrinsics.c(object, object2);
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    private final List a0(String object) {
        Class<PostSubjectBean> clazz = PostSubjectBean.class;
        if ((object = (PostSubjectBean)com.blankj.utilcode.util.o.d((String)object, clazz)) == null || (object = ((PostSubjectBean)object).getItems()) == null) {
            object = CollectionsKt.l();
        }
        return object;
    }

    public static /* synthetic */ yo.a b() {
        return RoomPostViewModel.x();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final List b0() {
        int n8;
        int n9;
        CharSequence charSequence;
        String string2;
        CharSequence charSequence2;
        Object object;
        Object object2;
        Object object3;
        block7: {
            Throwable throwable2;
            block6: {
                block5: {
                    block4: {
                        try {
                            int n10;
                            object3 = Result.Companion;
                            object3 = com.transsion.baselib.report.launch.b.a;
                            object3 = ((b)object3).b();
                            object2 = "post_explore_exposed_cache";
                            object = "";
                            object3 = ((MMKV)object3).getString((String)object2, (String)object);
                            if (object3 == null || (n10 = object3.length()) == 0) break block4;
                            object3 = this.a0((String)object3);
                            object2 = lg.a.a;
                            object = "RoomPostVM";
                            int n11 = object3.size();
                            charSequence2 = new StringBuilder();
                            string2 = "loadExposedCacheItems, size:";
                            ((StringBuilder)charSequence2).append(string2);
                            ((StringBuilder)charSequence2).append(n11);
                            charSequence = ((StringBuilder)charSequence2).toString();
                            n9 = 4;
                            n8 = 0;
                            charSequence2 = null;
                            a$a.f((a$a)object2, (String)object, (String)charSequence, false, n9, null);
                            break block5;
                        }
                        catch (Throwable throwable2) {
                            break block6;
                        }
                    }
                    object3 = CollectionsKt.l();
                }
                object3 = Result.constructor-impl(object3);
                break block7;
            }
            object2 = Result.Companion;
            object3 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object3);
        if (object2 != null) {
            object = lg.a.a;
            object2 = ((Throwable)object2).getMessage();
            charSequence = new StringBuilder();
            charSequence.append("loadExposedCacheItems failed: ");
            charSequence.append((String)object2);
            charSequence2 = charSequence.toString();
            n8 = 4;
            charSequence = "RoomPostVM";
            n9 = 0;
            string2 = null;
            a$a.l((a$a)object, (String)charSequence, (String)charSequence2, false, n8, null);
        }
        object2 = CollectionsKt.l();
        boolean bl = Result.isFailure-impl(object3);
        if (bl) {
            object3 = object2;
        }
        return (List)object3;
    }

    public static /* synthetic */ xo.c c() {
        return RoomPostViewModel.l0();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final List c0() {
        int n8;
        int n9;
        CharSequence charSequence;
        String string2;
        CharSequence charSequence2;
        Object object;
        Object object2;
        Object object3;
        block7: {
            Throwable throwable2;
            block6: {
                block5: {
                    block4: {
                        try {
                            int n10;
                            object3 = Result.Companion;
                            object3 = com.transsion.baselib.report.launch.b.a;
                            object3 = ((b)object3).b();
                            object2 = "room_cache_data";
                            object = "";
                            object3 = ((MMKV)object3).getString((String)object2, (String)object);
                            if (object3 == null || (n10 = object3.length()) == 0) break block4;
                            object3 = this.a0((String)object3);
                            object2 = lg.a.a;
                            object = "RoomPostVM";
                            int n11 = object3.size();
                            charSequence2 = new StringBuilder();
                            string2 = "loadManualCacheItems, size:";
                            ((StringBuilder)charSequence2).append(string2);
                            ((StringBuilder)charSequence2).append(n11);
                            charSequence = ((StringBuilder)charSequence2).toString();
                            n9 = 4;
                            n8 = 0;
                            charSequence2 = null;
                            a$a.f((a$a)object2, (String)object, (String)charSequence, false, n9, null);
                            break block5;
                        }
                        catch (Throwable throwable2) {
                            break block6;
                        }
                    }
                    object3 = CollectionsKt.l();
                }
                object3 = Result.constructor-impl(object3);
                break block7;
            }
            object2 = Result.Companion;
            object3 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object3);
        if (object2 != null) {
            object = lg.a.a;
            object2 = ((Throwable)object2).getMessage();
            charSequence = new StringBuilder();
            charSequence.append("loadManualCacheItems failed: ");
            charSequence.append((String)object2);
            charSequence2 = charSequence.toString();
            n8 = 4;
            charSequence = "RoomPostVM";
            n9 = 0;
            string2 = null;
            a$a.l((a$a)object, (String)charSequence, (String)charSequence2, false, n8, null);
        }
        object2 = CollectionsKt.l();
        boolean bl = Result.isFailure-impl(object3);
        if (bl) {
            object3 = object2;
        }
        return (List)object3;
    }

    public static /* synthetic */ a d() {
        return RoomPostViewModel.y();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final List d0(String object, String object2) {
        int n8;
        int n9;
        CharSequence charSequence;
        String string2;
        CharSequence charSequence2;
        int n10;
        Object object3;
        Object object4;
        block7: {
            Throwable throwable2;
            block6: {
                block5: {
                    block4: {
                        try {
                            object4 = Result.Companion;
                            object4 = com.transsion.baselib.report.launch.b.a;
                            object4 = ((b)object4).b();
                            object3 = "";
                            object = ((MMKV)object4).getString((String)object, (String)object3);
                            if (object == null || (n10 = object.length()) == 0) break block4;
                            object = this.a0((String)object);
                            object4 = lg.a.a;
                            object3 = "RoomPostVM";
                            int n11 = object.size();
                            charSequence2 = new StringBuilder();
                            ((StringBuilder)charSequence2).append((String)object2);
                            string2 = ", size:";
                            ((StringBuilder)charSequence2).append(string2);
                            ((StringBuilder)charSequence2).append(n11);
                            charSequence = ((StringBuilder)charSequence2).toString();
                            n9 = 4;
                            n8 = 0;
                            charSequence2 = null;
                            a$a.f((a$a)object4, (String)object3, (String)charSequence, false, n9, null);
                            break block5;
                        }
                        catch (Throwable throwable2) {
                            break block6;
                        }
                    }
                    object = CollectionsKt.l();
                }
                object = Result.constructor-impl(object);
                break block7;
            }
            object4 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object4 = Result.exceptionOrNull-impl(object);
        if (object4 != null) {
            object3 = lg.a.a;
            object4 = ((Throwable)object4).getMessage();
            charSequence = new StringBuilder();
            charSequence.append((String)object2);
            object2 = " failed: ";
            charSequence.append((String)object2);
            charSequence.append((String)object4);
            charSequence2 = charSequence.toString();
            n8 = 4;
            charSequence = "RoomPostVM";
            n9 = 0;
            string2 = null;
            a$a.l((a$a)object3, (String)charSequence, (String)charSequence2, false, n8, null);
        }
        object2 = CollectionsKt.l();
        n10 = Result.isFailure-impl(object) ? 1 : 0;
        if (n10 != 0) {
            object = object2;
        }
        return (List)object;
    }

    public static /* synthetic */ boolean e() {
        return RoomPostViewModel.Y();
    }

    public static final /* synthetic */ yo.a f(RoomPostViewModel roomPostViewModel) {
        return roomPostViewModel.A();
    }

    public static final /* synthetic */ long g(RoomPostViewModel roomPostViewModel) {
        return roomPostViewModel.o;
    }

    public static final /* synthetic */ a h(RoomPostViewModel roomPostViewModel) {
        return roomPostViewModel.B();
    }

    public static final /* synthetic */ b0 i(RoomPostViewModel roomPostViewModel) {
        return roomPostViewModel.j;
    }

    public static final /* synthetic */ b0 j(RoomPostViewModel roomPostViewModel) {
        return roomPostViewModel.e;
    }

    public static final /* synthetic */ b0 k(RoomPostViewModel roomPostViewModel) {
        return roomPostViewModel.f;
    }

    private final PostSubjectBean k0(List list2, List list3, List list4) {
        boolean bl;
        Object object;
        PostSubjectItem postSubjectItem;
        boolean bl2;
        boolean bl3;
        Object object2;
        Object e9;
        boolean bl4;
        ArrayList<PostSubjectItem> arrayList = list4;
        arrayList = list4;
        Object object3 = new ArrayList();
        arrayList = arrayList.iterator();
        while (bl4 = arrayList.hasNext()) {
            boolean bl5;
            e9 = arrayList.next();
            object2 = e9;
            object2 = (PostSubjectItem)e9;
            bl3 = ((PostSubjectItem)object2).isRoomCacheListStart();
            if (bl3 || (bl5 = ((PostSubjectItem)object2).isRoomCacheListEnd())) continue;
            object3.add(e9);
        }
        boolean bl6 = list2.isEmpty();
        bl4 = false;
        e9 = null;
        if (bl6 && (bl6 = list3.isEmpty()) && (bl6 = object3.isEmpty())) {
            return null;
        }
        arrayList = new ArrayList<PostSubjectItem>();
        object2 = new LinkedHashSet();
        ArrayList<Object> arrayList2 = list2;
        arrayList2 = ((Iterable)list2).iterator();
        while (bl2 = arrayList2.hasNext()) {
            postSubjectItem = (PostSubjectItem)arrayList2.next();
            object = postSubjectItem.getPostId();
            if (object != null) {
                object2.add(object);
            }
            arrayList.add(postSubjectItem);
        }
        arrayList2 = list3;
        arrayList2 = ((Iterable)list3).iterator();
        while (bl2 = arrayList2.hasNext()) {
            postSubjectItem = (PostSubjectItem)arrayList2.next();
            object = postSubjectItem.getPostId();
            if (object != null) {
                object = postSubjectItem.getPostId();
                Intrinsics.e(object);
                bl = object2.add(object);
                if (!bl) continue;
            }
            arrayList.add(postSubjectItem);
        }
        bl3 = object3.isEmpty();
        bl2 = true;
        if (!bl3) {
            boolean bl7;
            String string2;
            Object object4;
            arrayList2 = new ArrayList<Object>();
            object3 = object3.iterator();
            while (bl = object3.hasNext()) {
                object4 = object = object3.next();
                object4 = (PostSubjectItem)object;
                string2 = ((PostSubjectItem)object4).getPostId();
                if (string2 != null) {
                    object4 = ((PostSubjectItem)object4).getPostId();
                    Intrinsics.e(object4);
                    bl7 = object2.add(object4);
                    if (!bl7) continue;
                }
                arrayList2.add(object);
            }
            boolean bl8 = arrayList2.isEmpty();
            if (!bl8) {
                object = object3;
                int n8 = 1;
                bl7 = false;
                object4 = null;
                string2 = null;
                int n9 = -1;
                object3 = new PostSubjectItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, null, false, null, false, false, false, false, null, n9, n8, null);
                ((PostSubjectItem)object3).setRoomCacheListStart(bl2);
                ((PostSubjectItem)object3).setRoomCache(bl2);
                arrayList.add((PostSubjectItem)object3);
                arrayList.addAll(arrayList2);
                int n10 = 1;
                int n11 = -1;
                object3 = new PostSubjectItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, null, false, null, false, false, false, false, null, n11, n10, null);
                ((PostSubjectItem)object3).setRoomCacheListEnd(bl2);
                ((PostSubjectItem)object3).setRoomCache(bl2);
                arrayList.add((PostSubjectItem)object3);
            }
        }
        object3 = new PostSubjectBean(arrayList, null, null, null);
        ((PostSubjectBean)object3).setRefresh(bl2);
        return object3;
    }

    public static final /* synthetic */ b0 l(RoomPostViewModel roomPostViewModel) {
        return roomPostViewModel.g;
    }

    private static final xo.c l0() {
        return (xo.c)zg.c.e.a().h(xo.c.class);
    }

    public static final /* synthetic */ b0 m(RoomPostViewModel roomPostViewModel) {
        return roomPostViewModel.i;
    }

    public static final /* synthetic */ b0 n(RoomPostViewModel roomPostViewModel) {
        return roomPostViewModel.h;
    }

    public static final /* synthetic */ b0 o(RoomPostViewModel roomPostViewModel) {
        return roomPostViewModel.k;
    }

    public static final /* synthetic */ xo.c p(RoomPostViewModel roomPostViewModel) {
        return roomPostViewModel.S();
    }

    public static final /* synthetic */ b0 q(RoomPostViewModel roomPostViewModel) {
        return roomPostViewModel.n;
    }

    public static final /* synthetic */ b0 r(RoomPostViewModel roomPostViewModel) {
        return roomPostViewModel.m;
    }

    public static final /* synthetic */ List s(RoomPostViewModel roomPostViewModel) {
        return roomPostViewModel.b0();
    }

    public static final /* synthetic */ List t(RoomPostViewModel roomPostViewModel) {
        return roomPostViewModel.c0();
    }

    public static final /* synthetic */ List u(RoomPostViewModel roomPostViewModel, String string2, String string3) {
        return roomPostViewModel.d0(string2, string3);
    }

    public static final /* synthetic */ PostSubjectBean v(RoomPostViewModel roomPostViewModel, List list2, List list3, List list4) {
        return roomPostViewModel.k0(list2, list3, list4);
    }

    public static final /* synthetic */ void w(RoomPostViewModel roomPostViewModel, long l8) {
        roomPostViewModel.o = l8;
    }

    private static final yo.a x() {
        yo.a a9 = new yo.a();
        return a9;
    }

    private static final a y() {
        return (a)zg.c.e.a().h(a.class);
    }

    public final b0 C() {
        return this.j;
    }

    public final b0 D() {
        return this.e;
    }

    public final b0 E() {
        return this.f;
    }

    public final int F() {
        int n8;
        Object object = sm.f.c.a();
        boolean bl = true;
        object = ((f)object).c("sa_room_post_cache_count", bl);
        Integer n9 = null;
        if (object != null) {
            object = ((ConfigBean)object).getValue();
        } else {
            n8 = 0;
            object = null;
        }
        if (object != null) {
            n9 = StringsKt.v((String)object);
        }
        n8 = n9 != null ? n9 : 24;
        return n8;
    }

    public final b0 G() {
        return this.g;
    }

    public final b0 H() {
        return this.i;
    }

    public final b0 I() {
        return this.h;
    }

    public final void J(Context object, boolean bl, boolean n8, String string2, int n9, String string3) {
        int n10;
        Object object2;
        Object object3 = "context";
        Intrinsics.h(object, (String)object3);
        boolean bl2 = this.X();
        if (!bl2) {
            this.e0();
        }
        if (bl) {
            object3 = lg.a.a;
            bl2 = this.X();
            object = bl2 ? "\u5b9e\u9a8c\u7ec4-\u65b0\u7f13\u5b58\u7b56\u7565" : "\u5bf9\u7167\u7ec4-\u65e7\u7f13\u5b58\u7b56\u7565";
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("getPostExplore [AB:");
            ((StringBuilder)object2).append((String)object);
            object = "]";
            ((StringBuilder)object2).append((String)object);
            String string4 = ((StringBuilder)object2).toString();
            n10 = 4;
            object2 = "RoomPostVM";
            a$a.f((a$a)object3, (String)object2, string4, false, n10, null);
            bl2 = this.X();
            if (bl2) {
                this.g0();
            } else {
                this.h0();
            }
            this.f0();
        }
        object3 = u0.a(this);
        object2 = object;
        n10 = n8;
        object = new RoomPostViewModel$getPostExplore$1(bl, this, n8 != 0, string2, n9, string3, null);
        kotlinx.coroutines.i.d((n0)object3, null, null, (Function2)object, 3, null);
    }

    public final void K(boolean bl, String string2, int n8, String string3) {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        RoomPostViewModel$getPostExploreMoreCache$1 roomPostViewModel$getPostExploreMoreCache$1 = new RoomPostViewModel$getPostExploreMoreCache$1(this, string2, n8, string3, bl, null);
        kotlinx.coroutines.i.d(n02, i02, null, roomPostViewModel$getPostExploreMoreCache$1, 2, null);
    }

    public final void L(boolean bl, String object, int n8, double d9, double d10) {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        RoomPostViewModel$getPostNearby$1 roomPostViewModel$getPostNearby$1 = new RoomPostViewModel$getPostNearby$1(this, (String)object, n8, d10, d9, bl, null);
        object = i02;
        int n9 = 2;
        kotlinx.coroutines.i.d(n02, i02, null, roomPostViewModel$getPostNearby$1, n9, null);
    }

    public final void M(boolean bl, String string2, String string3, int n8, String string4, boolean bl2) {
        Intrinsics.h(string4, "sortType");
        n0 n02 = u0.a(this);
        RoomPostViewModel$getPostNewest$1 roomPostViewModel$getPostNewest$1 = new RoomPostViewModel$getPostNewest$1(this, string2, string3, n8, string4, bl2, bl, null);
        int n9 = 3;
        kotlinx.coroutines.i.d(n02, null, null, roomPostViewModel$getPostNewest$1, n9, null);
    }

    public final void N(boolean bl, String string2, String string3, int n8, boolean bl2) {
        Intrinsics.h(string2, "groupId");
        n0 n02 = u0.a(this);
        RoomPostViewModel$getPostPopular$1 roomPostViewModel$getPostPopular$1 = new RoomPostViewModel$getPostPopular$1(this, string2, string3, n8, bl2, bl, null);
        kotlinx.coroutines.i.d(n02, null, null, roomPostViewModel$getPostPopular$1, 3, null);
    }

    public final void O(boolean bl, boolean bl2, String string2, String object, String string3, int n8) {
        RoomPostViewModel$getPostSubPageList$1 roomPostViewModel$getPostSubPageList$1;
        Object object2 = "tabId";
        Intrinsics.h(string2, (String)object2);
        if (bl) {
            this.i0(string2);
        }
        n0 n02 = u0.a(this);
        object2 = roomPostViewModel$getPostSubPageList$1;
        roomPostViewModel$getPostSubPageList$1 = new RoomPostViewModel$getPostSubPageList$1(bl, string2, bl2, this, (String)object, n8, string3, null);
        object = roomPostViewModel$getPostSubPageList$1;
        int n9 = 3;
        kotlinx.coroutines.i.d(n02, null, null, roomPostViewModel$getPostSubPageList$1, n9, null);
    }

    public final void Q(double d9, double d10, Address address) {
        n0 n02 = u0.a(this);
        RoomPostViewModel$getRecommendRooms$1 roomPostViewModel$getRecommendRooms$1 = new RoomPostViewModel$getRecommendRooms$1(this, d9, d10, address, null);
        kotlinx.coroutines.i.d(n02, null, null, roomPostViewModel$getRecommendRooms$1, 3, null);
    }

    public final b0 R() {
        return this.k;
    }

    public final b0 T() {
        return this.n;
    }

    public final void U(boolean bl, boolean bl2, String string2, String object, String string3, int n8) {
        RoomPostViewModel$getStaggeredPostPageList$1 roomPostViewModel$getStaggeredPostPageList$1;
        Object object2 = "tabId";
        Intrinsics.h(string2, (String)object2);
        if (bl) {
            this.j0(string2);
        }
        n0 n02 = u0.a(this);
        object2 = roomPostViewModel$getStaggeredPostPageList$1;
        roomPostViewModel$getStaggeredPostPageList$1 = new RoomPostViewModel$getStaggeredPostPageList$1(bl, string2, bl2, this, (String)object, n8, string3, null);
        object = roomPostViewModel$getStaggeredPostPageList$1;
        int n9 = 3;
        kotlinx.coroutines.i.d(n02, null, null, roomPostViewModel$getStaggeredPostPageList$1, n9, null);
    }

    public final b0 W() {
        return this.m;
    }

    public final boolean X() {
        return (Boolean)this.d.getValue();
    }

    public final void Z(String string2, int n8) {
        n0 n02 = u0.a(this);
        RoomPostViewModel$like$1 roomPostViewModel$like$1 = new RoomPostViewModel$like$1(string2, n8, this, null);
        kotlinx.coroutines.i.d(n02, null, null, roomPostViewModel$like$1, 3, null);
    }

    public final void e0() {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        RoomPostViewModel$loadPostExploreActiveSaveCache$1 roomPostViewModel$loadPostExploreActiveSaveCache$1 = new RoomPostViewModel$loadPostExploreActiveSaveCache$1(this, null);
        kotlinx.coroutines.i.d(n02, i02, null, roomPostViewModel$loadPostExploreActiveSaveCache$1, 2, null);
    }

    public final void f0() {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        RoomPostViewModel$loadPostExploreBuiltInCache$1 roomPostViewModel$loadPostExploreBuiltInCache$1 = new RoomPostViewModel$loadPostExploreBuiltInCache$1(this, null);
        kotlinx.coroutines.i.d(n02, i02, null, roomPostViewModel$loadPostExploreBuiltInCache$1, 2, null);
    }

    public final void g0() {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        RoomPostViewModel$loadPostExploreCombinedCache$1 roomPostViewModel$loadPostExploreCombinedCache$1 = new RoomPostViewModel$loadPostExploreCombinedCache$1(this, null);
        kotlinx.coroutines.i.d(n02, i02, null, roomPostViewModel$loadPostExploreCombinedCache$1, 2, null);
    }

    public final void h0() {
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        RoomPostViewModel$loadPostExploreNetCache$1 roomPostViewModel$loadPostExploreNetCache$1 = new RoomPostViewModel$loadPostExploreNetCache$1(this, null);
        kotlinx.coroutines.i.d(n02, i02, null, roomPostViewModel$loadPostExploreNetCache$1, 2, null);
    }

    public final void i0(String string2) {
        Intrinsics.h(string2, "tabId");
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        RoomPostViewModel$loadPostSubPageCache$1 roomPostViewModel$loadPostSubPageCache$1 = new RoomPostViewModel$loadPostSubPageCache$1(string2, this, null);
        kotlinx.coroutines.i.d(n02, i02, null, roomPostViewModel$loadPostSubPageCache$1, 2, null);
    }

    public final void j0(String string2) {
        Intrinsics.h(string2, "tabId");
        n0 n02 = u0.a(this);
        i0 i02 = y0.b();
        RoomPostViewModel$loadStaggeredPostPageCache$1 roomPostViewModel$loadStaggeredPostPageCache$1 = new RoomPostViewModel$loadStaggeredPostPageCache$1(string2, this, null);
        kotlinx.coroutines.i.d(n02, i02, null, roomPostViewModel$loadStaggeredPostPageCache$1, 2, null);
    }

    public final void z(String string2) {
        n0 n02 = u0.a(this);
        RoomPostViewModel$deletePost$1 roomPostViewModel$deletePost$1 = new RoomPostViewModel$deletePost$1(string2, this, null);
        kotlinx.coroutines.i.d(n02, null, null, roomPostViewModel$deletePost$1, 3, null);
    }
}

