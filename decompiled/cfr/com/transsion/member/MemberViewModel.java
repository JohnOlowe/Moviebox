/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.member.MemberViewModel$a;
import com.transsion.member.MemberViewModel$b;
import com.transsion.member.MemberViewModel$c;
import com.transsion.member.MemberViewModel$d;
import com.transsion.member.MemberViewModel$e;
import com.transsion.member.MemberViewModel$f;
import com.transsion.member.MemberViewModel$g;
import com.transsion.member.MemberViewModel$h;
import com.transsion.member.MemberViewModel$i;
import com.transsion.member.MemberViewModel$j;
import com.transsion.member.MemberViewModel$k;
import com.transsion.member.MemberViewModel$l;
import com.transsion.member.MemberViewModel$m;
import com.transsion.member.MemberViewModel$n;
import com.transsion.member.MemberViewModel$o;
import com.transsion.member.MemberViewModel$p;
import com.transsion.member.MemberViewModel$q;
import com.transsion.member.MemberViewModel$r;
import com.transsion.member.MemberViewModel$redeem$1;
import com.transsion.member.MemberViewModel$redeemProduct$1;
import com.transsion.member.bean.request.InviteUserShareInfoReq;
import com.transsion.member.c0;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberPriceData;
import com.transsion.memberapi.SkuData;
import com.transsion.memberapi.SkuItem;
import com.transsion.payment.lib.bean.HttpErrorBodyBean;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.m;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import lz.f;
import lz.g;
import lz.h;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;
import retrofit2.HttpException;
import sg.d;
import vg.a;
import zg.c;

public final class MemberViewModel
extends b {
    public static final MemberViewModel$a t;
    public static final int u;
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
    private final b0 o;
    private Map p;
    private io.reactivex.rxjava3.disposables.c q;
    private io.reactivex.rxjava3.disposables.c r;
    private io.reactivex.rxjava3.disposables.c s;

    static {
        MemberViewModel$a memberViewModel$a;
        t = memberViewModel$a = new MemberViewModel$a(null);
        u = 8;
    }

    public MemberViewModel(Application linkedHashMap) {
        Intrinsics.h(linkedHashMap, "application");
        super((Application)((Object)linkedHashMap));
        linkedHashMap = new LinkedHashMap();
        linkedHashMap = LazyKt.b((Function0)((Object)linkedHashMap));
        this.b = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        linkedHashMap = LazyKt.b((Function0)((Object)linkedHashMap));
        this.c = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        linkedHashMap = LazyKt.b((Function0)((Object)linkedHashMap));
        this.d = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.e = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.f = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.g = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.h = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.i = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.j = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.k = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.l = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.m = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.n = linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        this.o = linkedHashMap;
        this.p = linkedHashMap = new LinkedHashMap();
    }

    private final vm.a C() {
        return (vm.a)this.b.getValue();
    }

    private final IMemberApi F() {
        return (IMemberApi)this.d.getValue();
    }

    private final IPremiumApi G() {
        return (IPremiumApi)this.c.getValue();
    }

    private static final vm.a P() {
        return (vm.a)zg.c.e.a().h(vm.a.class);
    }

    private static final IMemberApi Q() {
        Object[] objectArray = new Object[]{};
        return (IMemberApi)TheRouter.d(IMemberApi.class, objectArray);
    }

    private static final IPremiumApi R() {
        Object[] objectArray = new Object[]{};
        return (IPremiumApi)TheRouter.d(IPremiumApi.class, objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object S(SkuItem var1_1, Continuation var2_4) {
        var3_5 = var2_4 instanceof MemberViewModel$redeem$1;
        if (!var3_5) ** GOTO lbl-1000
        var4_6 = var2_4;
        var4_6 = (MemberViewModel$redeem$1)var2_4;
        var5_7 = var4_6.label;
        var6_8 = -1 << -1;
        var7_9 = var5_7 & var6_8;
        if (var7_9 != 0) {
            var4_6.label = var5_7 -= var6_8;
        } else lbl-1000:
        // 2 sources

        {
            var4_6 = new MemberViewModel$redeem$1(this, (Continuation)var2_4);
        }
        var2_4 = var4_6.result;
        var8_10 = IntrinsicsKt.f();
        var6_8 = var4_6.label;
        var7_9 = 1;
        if (var6_8 != 0) {
            if (var6_8 != var7_9) {
                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var1_1;
            }
            try {
                ResultKt.b(var2_4);
                return var2_4;
            }
            catch (Throwable var1_2) {}
        } else {
            ResultKt.b(var2_4);
            {
                var2_4 = Result.Companion;
                var2_4 = new JSONObject();
                var9_11 = "skuId";
                var10_13 = var1_1.getSkuId();
                var2_4.put((String)var9_11, var10_13);
                var9_11 = this.p;
                var10_13 = var1_1.getSkuId();
                var9_11 = var9_11.get(var10_13);
                var10_13 = "clientOrderId";
                if (var9_11 != null) {
                    var9_11 = this.p;
                    var1_1 = var1_1.getSkuId();
                    var1_1 = var9_11.get(var1_1);
                    var2_4.put(var10_13, var1_1);
                } else {
                    var9_11 = UUID.randomUUID();
                    var9_11 = var9_11.toString();
                    var2_4.put(var10_13, var9_11);
                    var9_11 = this.p;
                    var1_1 = var1_1.getSkuId();
                    var10_13 = var2_4.getString(var10_13);
                    var9_11.put(var1_1, var10_13);
                }
                var1_1 = RequestBody.Companion;
                var2_4 = var2_4.toString();
                var9_11 = "toString(...)";
                Intrinsics.g(var2_4, (String)var9_11);
                var9_11 = MediaType.Companion;
                var10_13 = "application/json";
                var9_11 = var9_11.parse(var10_13);
                var1_1 = var1_1.create((String)var2_4, (MediaType)var9_11);
                var2_4 = this.C();
                var9_11 = a.a;
                var9_11 = var9_11.a();
                var4_6.label = var7_9;
                var2_4 = var2_4.a((String)var9_11, (RequestBody)var1_1, var4_6);
                if (var2_4 != var8_10) return var2_4;
                return var8_10;
            }
        }
        var2_4 = Result.Companion;
        var1_3 = Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.a(var1_2)));
        if (var1_3 == null) {
            var1_3 = new KotlinNothingValueException();
            throw var1_3;
        }
        var11_15 = var1_3 instanceof HttpException;
        var3_5 = false;
        var4_6 = null;
        if (!var11_15) {
            var10_14 = lg.a.a;
            var2_4 = new StringBuilder();
            var2_4.append("it = ");
            var2_4.append(var1_3);
            var13_17 = var2_4.toString();
            a$a.l(var10_14, "MemberViewModel", var13_17, false, 4, null);
            return null;
        }
        var2_4 = HttpErrorBodyBean.Companion;
        var1_3 = (HttpException)var1_3;
        var1_3 = var2_4.a((HttpException)var1_3);
        var8_10 = "";
        if (var1_3 == null || (var9_12 = var1_3.getMessage()) == null) {
            var9_12 = var8_10;
        }
        if (var1_3 == null || (var12_16 = var1_3.getCode()) == null) {
            var12_16 = var8_10;
        }
        if (var1_3 == null) return new BaseDto((String)var9_12, (String)var12_16, null, (String)var8_10);
        if ((var1_3 = var1_3.getReason()) != null) {
            var8_10 = var1_3;
        }
        return new BaseDto((String)var9_12, (String)var12_16, null, (String)var8_10);
    }

    public static /* synthetic */ IPremiumApi c() {
        return MemberViewModel.R();
    }

    public static /* synthetic */ IMemberApi d() {
        return MemberViewModel.Q();
    }

    public static /* synthetic */ vm.a e() {
        return MemberViewModel.P();
    }

    public static final /* synthetic */ b0 f(MemberViewModel memberViewModel) {
        return memberViewModel.h;
    }

    public static final /* synthetic */ b0 g(MemberViewModel memberViewModel) {
        return memberViewModel.l;
    }

    public static final /* synthetic */ b0 h(MemberViewModel memberViewModel) {
        return memberViewModel.e;
    }

    public static final /* synthetic */ b0 i(MemberViewModel memberViewModel) {
        return memberViewModel.o;
    }

    public static final /* synthetic */ Map j(MemberViewModel memberViewModel) {
        return memberViewModel.p;
    }

    public static final /* synthetic */ b0 k(MemberViewModel memberViewModel) {
        return memberViewModel.g;
    }

    public static final /* synthetic */ b0 l(MemberViewModel memberViewModel) {
        return memberViewModel.m;
    }

    public static final /* synthetic */ b0 m(MemberViewModel memberViewModel) {
        return memberViewModel.f;
    }

    public static final /* synthetic */ b0 n(MemberViewModel memberViewModel) {
        return memberViewModel.j;
    }

    public static final /* synthetic */ b0 o(MemberViewModel memberViewModel) {
        return memberViewModel.k;
    }

    public static final /* synthetic */ b0 p(MemberViewModel memberViewModel) {
        return memberViewModel.i;
    }

    public static final /* synthetic */ Object q(MemberViewModel memberViewModel, SkuItem skuItem, Continuation continuation) {
        return memberViewModel.S(skuItem, continuation);
    }

    public static final /* synthetic */ void r(MemberViewModel memberViewModel, io.reactivex.rxjava3.disposables.c c9) {
        memberViewModel.q = c9;
    }

    public static final /* synthetic */ void s(MemberViewModel memberViewModel, io.reactivex.rxjava3.disposables.c c9) {
        memberViewModel.s = c9;
    }

    public static final /* synthetic */ void t(MemberViewModel memberViewModel, io.reactivex.rxjava3.disposables.c c9) {
        memberViewModel.r = c9;
    }

    public final LiveData A() {
        return this.h;
    }

    public final LiveData B() {
        return this.l;
    }

    public final LiveData D() {
        return this.e;
    }

    public final LiveData E() {
        return this.o;
    }

    public final LiveData H() {
        return this.g;
    }

    public final LiveData I() {
        return this.m;
    }

    public final SkuData J() {
        return (SkuData)this.f.f();
    }

    public final LiveData K() {
        return this.f;
    }

    public final LiveData L() {
        return this.j;
    }

    public final LiveData M() {
        return this.k;
    }

    public final LiveData N() {
        return this.i;
    }

    public final void O() {
        String string2;
        Object object;
        int n8;
        Object object2 = c0.a.b();
        Object object3 = "MEMBER_JSON";
        CharSequence charSequence = null;
        if ((object2 = ((MMKV)object2).getString((String)object3, null)) != null && (n8 = object2.length()) != 0) {
            object3 = MemberDetail.class;
            object2 = com.blankj.utilcode.util.o.d((String)object2, (Class)object3);
            object2 = (MemberDetail)object2;
            object3 = this.e;
            try {
                ((b0)object3).q(object2);
            }
            catch (Exception exception) {
                object = lg.a.a;
                object3 = new StringBuilder();
                ((StringBuilder)object3).append("No member detail cache ");
                ((StringBuilder)object3).append(exception);
                String string3 = ((StringBuilder)object3).toString();
                int n9 = 4;
                string2 = "MemberViewModel";
                a$a.f((a$a)object, string2, string3, false, n9, null);
            }
        }
        object2 = c0.a.b();
        object3 = "MEMBER_GOODS_JSON";
        if ((object2 = ((MMKV)object2).getString((String)object3, null)) != null && (n8 = object2.length()) != 0) {
            object3 = MemberPriceData.class;
            object2 = com.blankj.utilcode.util.o.d((String)object2, (Class)object3);
            object2 = (MemberPriceData)object2;
            object3 = this.o;
            try {
                ((b0)object3).q(object2);
            }
            catch (Exception exception) {
                object3 = lg.a.a;
                charSequence = new StringBuilder();
                charSequence.append("No member goods cache ");
                charSequence.append(exception);
                object = charSequence.toString();
                int n10 = 4;
                charSequence = "MemberViewModel";
                string2 = null;
                a$a.f((a$a)object3, (String)charSequence, (String)object, false, n10, null);
            }
        }
    }

    public final void T(SkuItem skuItem) {
        Intrinsics.h(skuItem, "skuItem");
        n0 n02 = o0.a(y0.c());
        MemberViewModel$redeemProduct$1 memberViewModel$redeemProduct$1 = new MemberViewModel$redeemProduct$1(this, skuItem, null);
        kotlinx.coroutines.i.d(n02, null, null, memberViewModel$redeemProduct$1, 3, null);
    }

    public final void U(int n8, int n9) {
        j j8 = vm.a$a.c(this.C(), null, n8, n9, 1, null);
        Object object = sg.d.a.c();
        j8 = j8.f((n)object);
        object = new MemberViewModel$m(this);
        j8.subscribe((o)object);
    }

    public final void V() {
        InviteUserShareInfoReq inviteUserShareInfoReq;
        InviteUserShareInfoReq inviteUserShareInfoReq2;
        Object object = this.C();
        Object object2 = inviteUserShareInfoReq2;
        inviteUserShareInfoReq2 = new InviteUserShareInfoReq(null, "WhatsApp", null, 5, null);
        int n8 = 1;
        object = vm.a$a.d((vm.a)object, null, inviteUserShareInfoReq2, n8, null);
        Object object3 = this.C();
        Object object4 = inviteUserShareInfoReq;
        inviteUserShareInfoReq = new InviteUserShareInfoReq(null, "Telegram", null, 5, null);
        object3 = vm.a$a.d((vm.a)object3, null, inviteUserShareInfoReq, n8, null);
        object4 = this.C();
        InviteUserShareInfoReq inviteUserShareInfoReq3 = new InviteUserShareInfoReq(null, "CopyLink", null, 5, null);
        object2 = vm.a$a.d((vm.a)object4, null, inviteUserShareInfoReq3, n8, null);
        Object object5 = MemberViewModel$n.a;
        object = io.reactivex.rxjava3.core.j.H((m)object, (m)object3, (m)object2, (g)object5);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new MemberViewModel$o(this);
        object5 = new MemberViewModel$p(this);
        ((j)object).B((f)object2, (f)object5);
    }

    public final void W(int n8) {
        j j8 = vm.a$a.m(this.C(), null, null, 3, null);
        Object object = sg.d.a.c();
        j8 = j8.f((n)object);
        object = new MemberViewModel$q(this, n8);
        j8.subscribe((o)object);
    }

    public final void X(int n8, String string2, int n9, int n10) {
        MemberViewModel$r memberViewModel$r;
        Intrinsics.h(string2, "rewardId");
        j j8 = vm.a$a.k(this.C(), null, string2, 1, null);
        Object object = sg.d.a.c();
        j8 = j8.f((n)object);
        object = memberViewModel$r;
        memberViewModel$r = new MemberViewModel$r(this, n8, string2, n9, n10);
        j8.subscribe(memberViewModel$r);
    }

    public final void u() {
        j j8 = vm.a$a.b(this.C(), null, 1, null);
        Object object = sg.d.a.c();
        j8 = j8.f((n)object);
        object = new MemberViewModel$b(this);
        j8.subscribe((o)object);
    }

    public final void v() {
        boolean bl;
        Object object = this.q;
        if (object != null && !(bl = object.isDisposed()) && (object = this.q) != null) {
            object.dispose();
        }
        object = vm.a$a.e(this.C(), null, 1, null);
        Object object2 = qz.a.c();
        object = ((j)object).v((Scheduler)object2);
        object2 = MemberViewModel$c.a;
        object = ((j)object).h((f)object2);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new MemberViewModel$d(this);
        ((j)object).subscribe((o)object2);
    }

    public final void w() {
        IPremiumApi iPremiumApi = this.G();
        if (iPremiumApi != null) {
            MemberViewModel$e memberViewModel$e = new MemberViewModel$e(this);
            iPremiumApi.g(memberViewModel$e);
        }
    }

    public final void x() {
        boolean bl;
        Object object = this.s;
        if (object != null && !(bl = object.isDisposed()) && (object = this.s) != null) {
            object.dispose();
        }
        object = vm.a$a.f(this.C(), null, 1, null);
        Object object2 = qz.a.c();
        object = ((j)object).v((Scheduler)object2);
        object2 = MemberViewModel$f.a;
        object = ((j)object).x((h)object2);
        object2 = MemberViewModel$g.a;
        object = ((j)object).h((f)object2);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new MemberViewModel$h(this);
        ((j)object).subscribe((o)object2);
    }

    public final void y() {
        IMemberApi iMemberApi = this.F();
        if (iMemberApi != null) {
            MemberViewModel$i memberViewModel$i = new MemberViewModel$i(this);
            iMemberApi.s(memberViewModel$i);
        }
    }

    public final void z() {
        boolean bl;
        Object object = this.r;
        if (object != null && !(bl = object.isDisposed()) && (object = this.r) != null) {
            object.dispose();
        }
        object = vm.a$a.i(this.C(), null, 1, null);
        Object object2 = qz.a.c();
        object = ((j)object).v((Scheduler)object2);
        object2 = MemberViewModel$j.a;
        object = ((j)object).x((h)object2);
        object2 = MemberViewModel$k.a;
        object = ((j)object).h((f)object2);
        object2 = sg.d.a.c();
        object = ((j)object).f((n)object2);
        object2 = new MemberViewModel$l(this);
        ((j)object).subscribe((o)object2);
    }
}

