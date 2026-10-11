/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import android.content.Context;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.ad.scene.a;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper$a;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper$b;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper$c;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper$filterAds$$inlined$sortedByDescending$1;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper$loadRegularAd$1;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper$loadRewardAd$1;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper$loadStageAd$1;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper$rewardAdListener$1;
import com.transsion.rewardscenter.task.ad.d0;
import com.transsion.rewardscenter.task.ad.e;
import com.transsion.rewardscenter.task.ad.f;
import com.transsion.rewardscenter.task.ad.u;
import com.transsion.rewardscenter.task.ad.v$a;
import com.transsion.rewardscenter.task.ad.v$c;
import com.transsion.rewardscenter.task.ad.w;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a$a;

public final class MemberTaskAdHelper
extends BaseStageTaskAdHelper {
    public static final MemberTaskAdHelper$a r;
    public static final int s;
    private static final Lazy t;
    private static final Lazy u;
    private final Context g;
    private final n0 h;
    private BiddingSspNativeManager i;
    private Function1 j;
    private BiddingSspNativeManager k;
    private Function1 l;
    private BiddingVideoManager m;
    private Function1 n;
    private final MemberTaskAdHelper$c o;
    private final MemberTaskAdHelper$b p;
    private final MemberTaskAdHelper$rewardAdListener$1 q;

    static {
        Object object = new MemberTaskAdHelper$a(null);
        r = object;
        s = 8;
        object = new e();
        t = LazyKt.b((Function0)object);
        object = new f();
        u = LazyKt.b((Function0)object);
    }

    public MemberTaskAdHelper(Context object, n0 n02) {
        Intrinsics.h(object, "context");
        super((Context)object, n02);
        this.g = object;
        this.h = n02;
        this.o = object = new MemberTaskAdHelper$c(this);
        this.p = object = new MemberTaskAdHelper$b(this);
        this.q = object = new MemberTaskAdHelper$rewardAdListener$1(this);
    }

    public static /* synthetic */ int B() {
        return MemberTaskAdHelper.b0();
    }

    public static /* synthetic */ int C() {
        return MemberTaskAdHelper.a0();
    }

    public static final /* synthetic */ List D(MemberTaskAdHelper memberTaskAdHelper, String string2, List list2, Boolean bl) {
        return memberTaskAdHelper.W(string2, list2, bl);
    }

    public static final /* synthetic */ Context E(MemberTaskAdHelper memberTaskAdHelper) {
        return memberTaskAdHelper.g;
    }

    public static final /* synthetic */ n0 F(MemberTaskAdHelper memberTaskAdHelper) {
        return memberTaskAdHelper.h;
    }

    public static final /* synthetic */ Lazy G() {
        return u;
    }

    public static final /* synthetic */ Lazy H() {
        return t;
    }

    public static final /* synthetic */ Function1 I(MemberTaskAdHelper memberTaskAdHelper) {
        return memberTaskAdHelper.l;
    }

    public static final /* synthetic */ BiddingSspNativeManager J(MemberTaskAdHelper memberTaskAdHelper) {
        return memberTaskAdHelper.k;
    }

    public static final /* synthetic */ BiddingVideoManager K(MemberTaskAdHelper memberTaskAdHelper) {
        return memberTaskAdHelper.m;
    }

    public static final /* synthetic */ Function1 L(MemberTaskAdHelper memberTaskAdHelper) {
        return memberTaskAdHelper.n;
    }

    public static final /* synthetic */ MemberTaskAdHelper$rewardAdListener$1 M(MemberTaskAdHelper memberTaskAdHelper) {
        return memberTaskAdHelper.q;
    }

    public static final /* synthetic */ Function1 N(MemberTaskAdHelper memberTaskAdHelper) {
        return memberTaskAdHelper.j;
    }

    public static final /* synthetic */ BiddingSspNativeManager O(MemberTaskAdHelper memberTaskAdHelper) {
        return memberTaskAdHelper.i;
    }

    public static final /* synthetic */ void P(MemberTaskAdHelper memberTaskAdHelper, BiddingVideoManager biddingVideoManager) {
        memberTaskAdHelper.m = biddingVideoManager;
    }

    private final void T() {
        BiddingSspNativeManager biddingSspNativeManager = this.k;
        if (biddingSspNativeManager != null) {
            biddingSspNativeManager.N0(null);
        }
        if ((biddingSspNativeManager = this.k) != null) {
            biddingSspNativeManager.V();
        }
        this.k = null;
    }

    private final void U() {
        BiddingVideoManager biddingVideoManager = this.m;
        if (biddingVideoManager != null) {
            biddingVideoManager.N0(null);
        }
        if ((biddingVideoManager = this.m) != null) {
            biddingVideoManager.V();
        }
        this.m = null;
    }

    private final void V() {
        BiddingSspNativeManager biddingSspNativeManager = this.i;
        if (biddingSspNativeManager != null) {
            biddingSspNativeManager.N0(null);
        }
        if ((biddingSspNativeManager = this.i) != null) {
            biddingSspNativeManager.V();
        }
        this.i = null;
    }

    private final List W(String object, List arrayList, Boolean bl) {
        boolean bl2;
        boolean bl3;
        int n8;
        String string2;
        boolean bl4;
        Object object2;
        Object object3;
        Object object4;
        CharSequence charSequence;
        String string3;
        String string4;
        boolean bl5;
        Object object5 = arrayList.iterator();
        while (true) {
            bl5 = object5.hasNext();
            string4 = "MemberTaskAdHelper ----> ";
            string3 = "Regular";
            charSequence = "Stage";
            if (!bl5) break;
            object4 = (BiddingIntermediateMaterialBean)object5.next();
            object3 = lg.a.a;
            object2 = Boolean.TRUE;
            bl4 = Intrinsics.c(bl, object2);
            if (bl4) {
                string3 = charSequence;
            }
            object4 = this.g((BiddingIntermediateMaterialBean)object4);
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append(string4);
            ((StringBuilder)charSequence).append(string3);
            string4 = " loaded item, packageName: ";
            ((StringBuilder)charSequence).append(string4);
            ((StringBuilder)charSequence).append((String)object4);
            string2 = ((StringBuilder)charSequence).toString();
            n8 = 4;
            object2 = "StageTaskAd";
            a$a.f((a$a)object3, (String)object2, string2, false, n8, null);
        }
        arrayList = arrayList;
        object5 = new MemberTaskAdHelper$filterAds$$inlined$sortedByDescending$1();
        arrayList = CollectionsKt.I0(arrayList, (Comparator)object5);
        object5 = new HashSet();
        object4 = new ArrayList();
        arrayList = arrayList.iterator();
        while (bl3 = arrayList.hasNext()) {
            object2 = object3 = arrayList.next();
            object2 = (BiddingIntermediateMaterialBean)object3;
            bl4 = ((HashSet)object5).add(object2 = this.g((BiddingIntermediateMaterialBean)object2));
            if (!bl4) continue;
            ((ArrayList)object4).add(object3);
        }
        arrayList = new ArrayList();
        object5 = object4.iterator();
        while (bl5 = object5.hasNext()) {
            object3 = object4 = object5.next();
            object3 = (BiddingIntermediateMaterialBean)object4;
            object2 = com.transsion.rewardscenter.task.ad.u.a;
            bl3 = ((u)object2).m((String)object, (String)(object3 = this.g((BiddingIntermediateMaterialBean)object3)));
            if (bl3) continue;
            arrayList.add(object4);
        }
        object = arrayList.iterator();
        while (bl2 = object.hasNext()) {
            object5 = (BiddingIntermediateMaterialBean)object.next();
            object3 = lg.a.a;
            object4 = Boolean.TRUE;
            bl5 = Intrinsics.c(bl, object4);
            object4 = bl5 ? charSequence : string3;
            object5 = this.g((BiddingIntermediateMaterialBean)object5);
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(string4);
            ((StringBuilder)object2).append((String)object4);
            object4 = " filtered item, packageName: ";
            ((StringBuilder)object2).append((String)object4);
            ((StringBuilder)object2).append((String)object5);
            string2 = ((StringBuilder)object2).toString();
            n8 = 4;
            object2 = "StageTaskAd";
            a$a.f((a$a)object3, (String)object2, string2, false, n8, null);
        }
        return arrayList;
    }

    private static final int a0() {
        return a.a.g("MemberTaskRegularNativeScene");
    }

    private static final int b0() {
        return a.a.g("MemberTaskStageNativeScene");
    }

    public final void Q(v$a object) {
        Object object2 = "data";
        Intrinsics.h(object, (String)object2);
        boolean bl = ((v$a)object).f();
        if (bl) {
            return;
        }
        bl = true;
        ((v$a)object).n(bl);
        Object object3 = lg.a.a;
        int n8 = 4;
        Object object4 = "StageTaskAd";
        Object object5 = "MemberTaskAdHelper ----> bindRegularNativeAd";
        a$a.f((a$a)object3, (String)object4, (String)object5, false, n8, null);
        object2 = this.k;
        if (object2 == null) {
            this.R();
        }
        object3 = this.g;
        int n9 = 2;
        object5 = null;
        object2 = new NativeWrapperAdView((Context)object3, null, n9, null);
        ((v$a)object).p((NativeWrapperAdView)object2);
        object3 = this.g;
        object2 = new d0((Context)object3);
        ((v$a)object).l((r)object2);
        object3 = this.g;
        object2 = new w((Context)object3);
        ((v$a)object).q((com.transsion.ad.bidding.base.u)object2);
        object2 = ((v$a)object).h();
        if (object2 != null) {
            object3 = this.k;
            object4 = ((v$a)object).d();
            object5 = ((v$a)object).j();
            object = ((v$a)object).c();
            ((NativeWrapperAdView)object2).bindSspNativeView((BiddingSspNativeManager)object3, (r)object4, (com.transsion.ad.bidding.base.u)object5, (BiddingIntermediateMaterialBean)object);
        }
    }

    public final void R() {
        BiddingSspNativeManager biddingSspNativeManager;
        this.k = biddingSspNativeManager = new BiddingSspNativeManager();
        biddingSspNativeManager.O0("MemberTaskRegularNativeScene");
        MemberTaskAdHelper$b memberTaskAdHelper$b = this.p;
        biddingSspNativeManager.N0(memberTaskAdHelper$b);
    }

    public final void S() {
        BiddingSspNativeManager biddingSspNativeManager;
        this.i = biddingSspNativeManager = new BiddingSspNativeManager();
        biddingSspNativeManager.O0("MemberTaskStageNativeScene");
        MemberTaskAdHelper$c memberTaskAdHelper$c = this.o;
        biddingSspNativeManager.N0(memberTaskAdHelper$c);
    }

    public final void X(Function1 function1) {
        Object object = "callback";
        Intrinsics.h(function1, (String)object);
        this.l = function1;
        int n8 = this.u();
        if (n8 <= 0 && (n8 = this.t()) <= 0) {
            return;
        }
        this.T();
        this.R();
        object = this.h;
        if (object != null) {
            i0 i02 = y0.b();
            n8 = 0;
            function1 = null;
            MemberTaskAdHelper$loadRegularAd$1 memberTaskAdHelper$loadRegularAd$1 = new MemberTaskAdHelper$loadRegularAd$1(this, null);
            int n9 = 2;
            kotlinx.coroutines.i.d((n0)object, i02, null, memberTaskAdHelper$loadRegularAd$1, n9, null);
        }
    }

    public final void Y(Function1 function1) {
        String string2 = "callback";
        Intrinsics.h(function1, string2);
        this.n = function1;
        this.U();
        n0 n02 = this.h;
        if (n02 != null) {
            i0 i02 = y0.b();
            function1 = null;
            MemberTaskAdHelper$loadRewardAd$1 memberTaskAdHelper$loadRewardAd$1 = new MemberTaskAdHelper$loadRewardAd$1(this, null);
            int n8 = 2;
            kotlinx.coroutines.i.d(n02, i02, null, memberTaskAdHelper$loadRewardAd$1, n8, null);
        }
    }

    public final void Z(Function1 function1) {
        Object object = "callback";
        Intrinsics.h(function1, (String)object);
        this.j = function1;
        int n8 = this.v();
        if (n8 <= 0) {
            return;
        }
        this.V();
        object = this.h;
        if (object != null) {
            i0 i02 = y0.b();
            n8 = 0;
            function1 = null;
            MemberTaskAdHelper$loadStageAd$1 memberTaskAdHelper$loadStageAd$1 = new MemberTaskAdHelper$loadStageAd$1(this, null);
            int n9 = 2;
            kotlinx.coroutines.i.d((n0)object, i02, null, memberTaskAdHelper$loadStageAd$1, n9, null);
        }
    }

    public void c(v$c object) {
        Object object2 = "data";
        Intrinsics.h(object, (String)object2);
        boolean bl = ((v$c)object).f();
        if (bl) {
            return;
        }
        bl = true;
        ((v$c)object).n(bl);
        object2 = this.i;
        if (object2 == null) {
            this.S();
        }
        Object object3 = this.g;
        int n8 = 2;
        com.transsion.ad.bidding.base.u u8 = null;
        object2 = new NativeWrapperAdView((Context)object3, null, n8, null);
        ((v$c)object).p((NativeWrapperAdView)object2);
        object3 = this.g;
        object2 = new d0((Context)object3);
        ((v$c)object).l((r)object2);
        object3 = this.g;
        object2 = new w((Context)object3);
        ((v$c)object).r((com.transsion.ad.bidding.base.u)object2);
        object2 = ((v$c)object).h();
        if (object2 != null) {
            object3 = this.i;
            r r8 = ((v$c)object).d();
            u8 = ((v$c)object).k();
            object = ((v$c)object).c();
            ((NativeWrapperAdView)object2).bindSspNativeView((BiddingSspNativeManager)object3, r8, u8, (BiddingIntermediateMaterialBean)object);
        }
    }

    public void d() {
        super.d();
        BiddingSspNativeManager biddingSspNativeManager = this.i;
        if (biddingSspNativeManager != null) {
            biddingSspNativeManager.N0(null);
        }
        this.i = null;
        biddingSspNativeManager = this.k;
        if (biddingSspNativeManager != null) {
            biddingSspNativeManager.N0(null);
        }
        this.k = null;
        this.U();
        this.j = null;
        this.l = null;
        this.n = null;
    }
}

