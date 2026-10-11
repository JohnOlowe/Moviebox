/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import ak.k;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baselib.helper.f;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.member.MemberViewModel;
import com.transsion.member.ObserveLoginAction;
import com.transsion.member.R$string;
import com.transsion.member.adapter.e;
import com.transsion.member.promotion.PromotionSelectionHelper;
import com.transsion.member.view.MemberProView$a;
import com.transsion.member.view.MemberProView$b;
import com.transsion.member.view.MemberProView$handlePurchaseSucceed$1;
import com.transsion.member.view.MemberProView$startPay$1;
import com.transsion.member.view.a0;
import com.transsion.member.view.b0;
import com.transsion.member.view.c0;
import com.transsion.member.view.d0;
import com.transsion.member.view.e0;
import com.transsion.member.view.y;
import com.transsion.member.view.z;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IMemberApi$a;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberFeatureData;
import com.transsion.memberapi.MemberInfo;
import com.transsion.memberapi.MemberPriceItem;
import com.transsion.memberapi.MemberSource;
import com.transsion.memberapi.SkuPromotionItem;
import com.transsion.memberapi.SkuPromotionSku;
import com.transsion.rewardscenterapi.IRewardsCenterApi;
import com.transsion.rewardscenterapi.Lottery;
import com.transsion.rewardscenterapi.RewardsCenterData;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import gk.b;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import lg.a$a;
import wm.u;

public final class MemberProView
extends LinearLayout
implements a {
    public static final int $stable = 0;
    public static final MemberProView$a Companion;
    public static final int SCREEN_ALL = 0;
    public static final int SCREEN_HALF = 1;
    private final u a;
    private final Lazy b;
    private Function0 c;
    private Function0 d;
    private MemberSource e;
    private Function2 f;
    private final Lazy g;
    private MemberDetail h;
    private e i;
    private MemberPriceItem j;
    private SkuPromotionItem k;
    private boolean l;
    private int m;
    private boolean n;
    private boolean o;
    private int p;
    private String q;
    private String r;
    private String s;
    private String t;
    private String u;
    private String v;
    private Boolean w;
    private final Lazy x;
    private zm.f y;
    private WeakReference z;

    static {
        MemberProView$a memberProView$a;
        Companion = memberProView$a = new MemberProView$a(null);
        $stable = 8;
    }

    public MemberProView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public MemberProView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public MemberProView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object2 = LayoutInflater.from((Context)object);
        n8 = 1;
        object2 = wm.u.c((LayoutInflater)object2, this, n8 != 0);
        Intrinsics.g(object2, "inflate(...)");
        this.a = object2;
        object2 = new b0(this, (Context)object);
        this.b = object = LazyKt.b((Function0)object2);
        object = new c0();
        this.g = object = LazyKt.b((Function0)object);
        this.m = -1;
        this.q = object = "";
        this.r = object;
        this.s = object;
        this.t = object;
        this.u = object;
        this.v = object;
        object = new d0();
        this.x = object = LazyKt.b((Function0)object);
        this.setOrientation(n8);
    }

    public /* synthetic */ MemberProView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ Unit a(MemberProView memberProView, MemberPriceItem memberPriceItem, SkuPromotionItem skuPromotionItem, boolean bl, View view) {
        return MemberProView.u(memberProView, memberPriceItem, skuPromotionItem, bl, view);
    }

    public static final /* synthetic */ WeakReference access$getHostActivity$p(MemberProView memberProView) {
        return memberProView.z;
    }

    public static final /* synthetic */ ILoginApi access$getMLoginApi(MemberProView memberProView) {
        return memberProView.getMLoginApi();
    }

    public static final /* synthetic */ Function0 access$getOnPurchaseSucceed$p(MemberProView memberProView) {
        return memberProView.d;
    }

    public static final /* synthetic */ zm.f access$getPurchaseListener$p(MemberProView memberProView) {
        return memberProView.y;
    }

    public static final /* synthetic */ MemberPriceItem access$getSelectedSkuItem$p(MemberProView memberProView) {
        return memberProView.j;
    }

    public static final /* synthetic */ void access$jumpToFeedBack(MemberProView memberProView) {
        memberProView.k();
    }

    public static final /* synthetic */ void access$reportPurchaseFailure(MemberProView memberProView, String string2, Integer n8, String string3) {
        memberProView.r(string2, n8, string3);
    }

    public static final /* synthetic */ void access$reportPurchaseSuccess(MemberProView memberProView, String string2) {
        memberProView.s(string2);
    }

    public static final /* synthetic */ AppCompatActivity access$safeActivity(MemberProView memberProView) {
        return memberProView.t();
    }

    public static final /* synthetic */ void access$setShouldRefreshPurchasedInfo$p(MemberProView memberProView, boolean bl) {
        memberProView.n = bl;
    }

    public static /* synthetic */ Unit b(MemberProView memberProView, View view) {
        return MemberProView.j(memberProView, view);
    }

    public static /* synthetic */ Unit c(MemberProView memberProView, String string2, String string3) {
        return MemberProView.y(memberProView, string2, string3);
    }

    public static /* synthetic */ Unit d(MemberProView memberProView, SkuPromotionItem skuPromotionItem) {
        return MemberProView.v(memberProView, skuPromotionItem);
    }

    public static /* synthetic */ BaseMemberLoadingDialog e() {
        return MemberProView.m();
    }

    public static /* synthetic */ MemberViewModel f(MemberProView memberProView, Context context) {
        return MemberProView.o(memberProView, context);
    }

    public static /* synthetic */ ILoginApi g() {
        return MemberProView.n();
    }

    private final BaseMemberLoadingDialog getMLoadingDialog() {
        return (BaseMemberLoadingDialog)this.x.getValue();
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi)this.g.getValue();
    }

    private final MemberViewModel getMemberViewModel() {
        return (MemberViewModel)this.b.getValue();
    }

    private final void h() {
        int n8;
        int[] nArray;
        int n9;
        Object object;
        boolean bl = this.o;
        if (bl) {
            object = this.getContext();
            n9 = R$string.member_successfully_renewed;
            object = object.getString(n9);
        } else {
            object = this.getContext();
            n9 = R$string.member_successfully_upgraded_to_premium;
            object = object.getString(n9);
        }
        Intrinsics.e(object);
        Class<IMemberApi> clazz = this.e;
        if (clazz == null) {
            n9 = -1;
        } else {
            nArray = MemberProView$b.a;
            n9 = ((Enum)((Object)clazz)).ordinal();
            n9 = nArray[n9];
        }
        switch (n9) {
            default: {
                clazz = this.getContext();
                n8 = R$string.member_explore_now;
                clazz = ((Context)((Object)clazz)).getString(n8);
                break;
            }
            case 3: 
            case 4: 
            case 5: 
            case 6: {
                clazz = this.getContext();
                n8 = R$string.member_back_to_download;
                clazz = ((Context)((Object)clazz)).getString(n8);
                break;
            }
            case 2: {
                clazz = this.getContext();
                n8 = R$string.member_back;
                clazz = ((Context)((Object)clazz)).getString(n8);
                break;
            }
            case 1: {
                clazz = this.getContext();
                n8 = R$string.member_back_to_watch;
                clazz = ((Context)((Object)clazz)).getString(n8);
            }
        }
        Intrinsics.e(clazz);
        n0 n02 = o0.a(kotlinx.coroutines.y0.c());
        n8 = 0;
        nArray = null;
        MemberProView$handlePurchaseSucceed$1 memberProView$handlePurchaseSucceed$1 = new MemberProView$handlePurchaseSucceed$1(this, (String)object, (String)((Object)clazz), null);
        int n10 = 3;
        kotlinx.coroutines.i.d(n02, null, null, memberProView$handlePurchaseSucceed$1, n10, null);
        bl = false;
        object = new Object[]{};
        clazz = IMemberApi.class;
        object = (IMemberApi)TheRouter.d(clazz, object);
        if (object != null) {
            n9 = 1;
            IMemberApi$a.a((IMemberApi)object, null, n9, null);
        }
        ObserveLoginAction.c.a().i();
    }

    private final void i() {
        GradientTextView gradientTextView = this.a.q;
        Intrinsics.g(gradientTextView, "tvPayBtn");
        a0 a02 = new a0(this);
        jg.c.c(gradientTextView, 0L, a02, 1, null);
    }

    public static /* synthetic */ void init$default(MemberProView memberProView, Function0 function0, Function0 function02, MemberSource memberSource, Function2 function2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            function0 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            function02 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            memberSource = null;
        }
        if ((n8 &= 8) != 0) {
            function2 = null;
        }
        memberProView.init(function0, function02, memberSource, function2);
    }

    private static final Unit j(MemberProView memberProView, View object) {
        String string2 = "it";
        Intrinsics.h(object, string2);
        object = memberProView.j;
        if (object != null) {
            if ((object = ((MemberPriceItem)object).getSkuId()) == null) {
                object = "";
            }
            int n8 = 2;
            MemberProView.x(memberProView, (String)object, false, n8, null);
        }
        return Unit.a;
    }

    private final void k() {
        ak.k.h("oneroom://com.community.oneroom/profile/user_center_labels_feedback", null, 1, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void l() {
        Throwable throwable2;
        block5: {
            boolean bl;
            int n8;
            Object object;
            Object object2;
            block4: {
                Object object3;
                block3: {
                    object2 = IPremiumApi.class;
                    try {
                        object = Result.Companion;
                        n8 = 0;
                        object = null;
                        object3 = new Object[]{};
                        object3 = TheRouter.d(object2, (Object[])object3);
                        object3 = (IPremiumApi)object3;
                        if (object3 == null) break block3;
                        bl = object3.k();
                        break block4;
                    }
                    catch (Throwable throwable2) {
                        break block5;
                    }
                }
                bl = false;
                object3 = null;
            }
            Object object4 = new Object[]{};
            object2 = TheRouter.d(object2, (Object[])object4);
            object2 = (IPremiumApi)object2;
            if (object2 != null) {
                n8 = object2.u();
            }
            object2 = this.a;
            object2 = ((u)object2).q;
            object4 = this.getContext();
            n8 = n8 != 0 ? R$string.member_retention_dialog_renew : (bl ? com.tn.lib.widget.R$string.me_vip_upgrade : R$string.member_pay_now);
            object = ((Context)object4).getString(n8);
            ((TextView)object2).setText((CharSequence)object);
            object2 = Unit.a;
            Result.constructor-impl(object2);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object = ResultKt.a(throwable2);
        Result.constructor-impl(object);
    }

    private static final BaseMemberLoadingDialog m() {
        BaseMemberLoadingDialog baseMemberLoadingDialog = new BaseMemberLoadingDialog();
        return baseMemberLoadingDialog;
    }

    private static final ILoginApi n() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private static final MemberViewModel o(MemberProView object, Context object2) {
        boolean bl;
        object = ((MemberProView)object).z;
        Object object3 = null;
        if (object != null) {
            object = (Activity)((Reference)object).get();
        } else {
            bl = false;
            object = null;
        }
        boolean bl2 = object instanceof y0;
        if (bl2) {
            object = (y0)object;
        } else {
            bl = false;
            object = null;
        }
        if (object == null) {
            bl = object2 instanceof y0;
            if (bl) {
                object3 = object2;
                object3 = (y0)object2;
            }
            if (object3 != null) {
                object = object3;
            } else {
                object2 = object2.getClass().getSimpleName();
                object3 = new StringBuilder();
                ((StringBuilder)object3).append("MemberProView \u5fc5\u987b\u5728 ViewModelStoreOwner \u4e0a\u4e0b\u6587\u4e2d\u4f7f\u7528\uff0c\u5f53\u524d context: ");
                ((StringBuilder)object3).append((String)object2);
                ((StringBuilder)object3).append("\u3002\u82e5\u5728 Dialog \u4e2d\u4f7f\u7528\u8bf7\u5148\u8c03\u7528 setActivity()\u3002");
                object2 = ((StringBuilder)object3).toString();
                object = new IllegalStateException((String)object2);
                throw object;
            }
        }
        object2 = new v0((y0)object);
        return (MemberViewModel)((v0)object2).a(MemberViewModel.class);
    }

    private final void p() {
        this.getMemberViewModel().w();
    }

    private final void q() {
        boolean bl = this.n;
        if (!bl) {
            return;
        }
        this.h();
        this.n = false;
    }

    private final void r(String object, Integer object2, String string2) {
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        String string3 = "pay_result";
        hashMap.put("opt_type", string3);
        String string4 = "sku_id";
        hashMap.put(string4, object);
        object = String.valueOf(object2);
        object2 = "fail_code";
        hashMap.put(object2, object);
        if (string2 == null) {
            string2 = "";
        }
        hashMap.put("fail_message", string2);
        object2 = this.v;
        hashMap.put("order_id", object2);
        object2 = this.r;
        hashMap.put("trace_id", object2);
        hashMap.put("result_type", "result_fail");
        object2 = this.q;
        hashMap.put("scene_id", object2);
        object = new Object[]{};
        object2 = IPremiumApi.class;
        object = (IPremiumApi)TheRouter.d(object2, (Object[])object);
        if (object == null || (object = object.m()) == null) {
            object = "non-vip";
        }
        hashMap.put("membership_status", object);
        object = hj.i.a;
        object2 = this.t;
        ((hj.i)object).s((String)object2, "purchase", hashMap);
    }

    private final void s(String object) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = "pay_result";
        hashMap.put("opt_type", string2);
        hashMap.put("sku_id", object);
        Object object2 = this.v;
        hashMap.put("order_id", object2);
        object2 = this.r;
        hashMap.put("trace_id", object2);
        hashMap.put("result_type", "result_success");
        object2 = this.q;
        hashMap.put("scene_id", object2);
        object = new Object[]{};
        object2 = IPremiumApi.class;
        object = (IPremiumApi)TheRouter.d((Class)object2, (Object[])object);
        if (object == null || (object = object.m()) == null) {
            object = "non-vip";
        }
        hashMap.put("membership_status", object);
        object = hj.i.a;
        object2 = this.t;
        ((hj.i)object).s((String)object2, "purchase", hashMap);
    }

    private final void setMemberDetail(MemberDetail memberDetail) {
        this.updateZeroTreasureState();
        this.q();
    }

    public static /* synthetic */ void setOnClose$default(MemberProView memberProView, Function0 function0, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            function0 = null;
        }
        memberProView.setOnClose(function0);
    }

    private final AppCompatActivity t() {
        Context context = this.getContext();
        boolean bl = context instanceof AppCompatActivity;
        Context context2 = null;
        context = bl ? (AppCompatActivity)context : null;
        if (context != null && !(bl = ((Activity)context).isDestroyed()) && !(bl = ((Activity)context).isFinishing())) {
            context2 = context;
        }
        return context2;
    }

    private static final Unit u(MemberProView memberProView, MemberPriceItem memberPriceItem, SkuPromotionItem skuPromotionItem, boolean bl, View view) {
        Intrinsics.h(memberPriceItem, "item");
        Intrinsics.h(view, "<unused var>");
        memberProView.j = memberPriceItem;
        memberProView.k = skuPromotionItem;
        memberProView.l = bl;
        return Unit.a;
    }

    private static final Unit v(MemberProView memberProView, SkuPromotionItem skuPromotionItem) {
        Intrinsics.h(skuPromotionItem, "it");
        memberProView.l = true;
        return Unit.a;
    }

    private final void w(String object, boolean bl) {
        Object object2;
        Object object3;
        boolean bl2;
        int n8;
        Object object4;
        int n9;
        Object object5;
        Object object6;
        block18: {
            block17: {
                object6 = this.k;
                object5 = null;
                if (object6 != null && (n9 = this.l) != 0) {
                    object = com.tn.lib.widget.toast.core.h.a;
                    Context context = this.getContext();
                    if (context != null) {
                        n9 = R$string.member_promotion_end;
                        object5 = context.getString(n9);
                    }
                    ((h)object).l((CharSequence)object5);
                    return;
                }
                object6 = this.h;
                object4 = null;
                if (object6 != null && (object6 = ((MemberDetail)object6).getMemberInfo()) != null) {
                    n9 = ((MemberInfo)object6).isActive() ? 1 : 0;
                } else {
                    n9 = 0;
                    object6 = null;
                }
                n8 = 2;
                if (n9 == 0) break block17;
                object6 = this.h;
                bl2 = true;
                if (object6 != null && (object6 = ((MemberDetail)object6).getMemberInfo()) != null && (n9 = ((MemberInfo)object6).getMemberType()) == n8) {
                    n9 = bl2 ? 1 : 0;
                } else {
                    n9 = 0;
                    object6 = null;
                }
                if (n9 != 0) break block18;
            }
            bl2 = false;
            object3 = null;
        }
        this.o = bl2;
        object6 = lg.a.a;
        Object object7 = new StringBuilder();
        String string2 = "MemberLayoutView before pay isPremium: ";
        ((StringBuilder)object7).append(string2);
        ((StringBuilder)object7).append(bl2);
        object3 = ((StringBuilder)object7).toString();
        a$a.g((a$a)object6, (String)object3, false, n8, null);
        object6 = this.j;
        if (object6 != null) {
            object6 = ((MemberPriceItem)object6).getPrice();
        } else {
            n9 = 0;
            object6 = null;
        }
        LinkedHashMap<Object, Object> linkedHashMap = new LinkedHashMap<Object, Object>();
        object4 = this.k;
        if (object4 != null && (n8 = (int)(this.l ? 1 : 0)) == 0) {
            if (object4 == null || (object6 = ((SkuPromotionItem)object4).getSku()) == null || (object6 = ((SkuPromotionSku)object6).getDiscountPrice()) == null) {
                object6 = this.k;
                if (object6 != null && (object6 = ((SkuPromotionItem)object6).getSku()) != null) {
                    object6 = ((SkuPromotionSku)object6).getPrice();
                } else {
                    n9 = 0;
                    object6 = null;
                }
            }
            if ((object4 = this.k) == null || (object4 = ((SkuPromotionItem)object4).getMarketingActivityId()) == null) {
                object4 = "";
            }
            object2 = "marketingActivityId";
            linkedHashMap.put(object2, object4);
        }
        object7 = object6;
        object4 = com.transsion.payment.lib.f.b.a();
        object6 = this.z;
        if (object6 != null) {
            object5 = object6 = ((Reference)object6).get();
            object5 = (Activity)object6;
        }
        Intrinsics.f(object5, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        object2 = object5;
        object2 = (AppCompatActivity)object5;
        MemberProView$startPay$1 memberProView$startPay$1 = new MemberProView$startPay$1(this, (String)object);
        e0 e02 = new e0(this, (String)object);
        object3 = object;
        ((com.transsion.payment.lib.f)object4).e((AppCompatActivity)object2, (String)object, (Double)object7, null, bl, linkedHashMap, memberProView$startPay$1, e02);
    }

    static /* synthetic */ void x(MemberProView memberProView, String string2, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        memberProView.w(string2, bl);
    }

    private static final Unit y(MemberProView memberProView, String string2, String string3) {
        Intrinsics.h(string3, "orderId");
        memberProView.v = string3;
        f f9 = com.transsion.baselib.helper.f.a;
        String string4 = memberProView.t;
        String string5 = memberProView.q;
        String string6 = memberProView.r;
        String string7 = memberProView.u;
        f9.a(string4, string5, string3, string6, string2, string7);
        return Unit.a;
    }

    public final int getScreenState() {
        return this.p;
    }

    public final void init(Function0 function0, Function0 function02, MemberSource memberSource, Function2 function2) {
        this.c = function0;
        this.d = function02;
        this.e = memberSource;
        this.f = function2;
        this.i();
        this.updateZeroTreasureState();
        this.l();
    }

    public final void onDestroy() {
        this.c = null;
        this.d = null;
        this.f = null;
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        this.p();
    }

    public void onLogout() {
        this.p();
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        dz.a$a.c(this, userInfo);
    }

    public void onVisibilityAggregated(boolean bl) {
        super.onVisibilityAggregated(bl);
        Object object = this.w;
        Object object2 = bl;
        boolean bl2 = Intrinsics.c(object, object2);
        if (bl2) {
            return;
        }
        object = bl;
        this.w = object;
        if (bl) {
            Object object3 = this.a.c;
            object = "ivSkuList";
            Intrinsics.g(object3, (String)object);
            int n8 = ((View)object3).getVisibility();
            if (n8 == 0) {
                object3 = this.r;
                boolean bl3 = TextUtils.isEmpty((CharSequence)object3);
                if (bl3) {
                    object3 = UUID.randomUUID().toString();
                    object = "toString(...)";
                    Intrinsics.g(object3, (String)object);
                    this.r = object3;
                }
                object2 = com.transsion.baselib.helper.f.a;
                String string2 = this.t;
                String string3 = this.q;
                String string4 = this.r;
                String string5 = this.u;
                String string6 = this.s;
                ((f)object2).d(string2, string3, string4, string5, string6);
            }
        }
    }

    public final void setActivity(Activity activity) {
        WeakReference<Activity> weakReference;
        Intrinsics.h(activity, "activity");
        this.z = weakReference = new WeakReference<Activity>(activity);
    }

    public final void setFeatureData(List object) {
        Intrinsics.h(object, "featureData");
        Object object2 = this.a;
        ImageView imageView = ((u)object2).j;
        ImageView imageView2 = ((u)object2).k;
        Object object3 = ((u)object2).l;
        View view = ((u)object2).m;
        object2 = ((u)object2).n;
        int n8 = 5;
        Object object4 = new ImageView[n8];
        object4[0] = imageView;
        int n9 = 1;
        object4[n9] = imageView2;
        int n10 = 2;
        object4[n10] = object3;
        int n11 = 3;
        object4[n11] = view;
        int n12 = 4;
        object4[n12] = object2;
        object2 = CollectionsKt.o((Object[])object4);
        object4 = this.a;
        Object object5 = ((u)object4).e;
        Object object6 = ((u)object4).f;
        Object object7 = ((u)object4).g;
        TextView textView = ((u)object4).h;
        object4 = ((u)object4).i;
        Object object8 = new TextView[n8];
        object8[0] = object5;
        object8[n9] = object6;
        object8[n10] = object7;
        object8[n11] = textView;
        object8[n12] = object4;
        object4 = CollectionsKt.o(object8);
        object5 = this.a;
        object6 = ((u)object5).s;
        object7 = ((u)object5).t;
        textView = ((u)object5).r;
        object8 = ((u)object5).u;
        object5 = ((u)object5).v;
        Object object9 = new TextView[n8];
        object9[0] = object6;
        object9[n9] = object7;
        object9[n10] = textView;
        object9[n11] = object8;
        object9[n12] = object5;
        object3 = CollectionsKt.o((Object[])object9);
        object = ((Iterable)object).iterator();
        n12 = 0;
        view = null;
        while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            object9 = object.next();
            int n13 = n12 + 1;
            if (n12 < 0) {
                CollectionsKt.u();
            }
            object9 = (MemberFeatureData)object9;
            int n14 = object2.size();
            if (n12 < n14) {
                object6 = Glide.with(this.getContext());
                object7 = ((MemberFeatureData)object9).getFeatureIcon();
                object6 = ((RequestManager)object6).load((String)object7);
                int n15 = 20;
                int n16 = gk.b.a(n15);
                n15 = gk.b.a(n15);
                object6 = (RequestBuilder)((BaseRequestOptions)object6).override(n16, n15);
                object7 = (ImageView)object2.get(n12);
                ((RequestBuilder)object6).into((ImageView)object7);
                object6 = (TextView)object4.get(n12);
                object7 = ((MemberFeatureData)object9).getFeatureName();
                ((TextView)object6).setText((CharSequence)object7);
                object9 = ((MemberFeatureData)object9).getPro();
                if (object9 != null) {
                    n8 = (Integer)object9;
                } else {
                    n8 = 0;
                    object9 = null;
                }
                if (n8 < n10) {
                    view = object3.get(n12);
                    object9 = "get(...)";
                    Intrinsics.g(view, (String)object9);
                    view = view;
                    n8 = 8;
                    view.setVisibility(n8);
                } else {
                    view = (TextView)object3.get(n12);
                    object6 = new StringBuilder();
                    object7 = "x";
                    ((StringBuilder)object6).append((String)object7);
                    ((StringBuilder)object6).append(n8);
                    object9 = ((StringBuilder)object6).toString();
                    ((TextView)view).setText((CharSequence)object9);
                }
            }
            n12 = n13;
        }
    }

    public final void setMemberGoodsData(List object, List iterator) {
        int n8;
        int n9;
        Object object2;
        Object object3;
        Object object4 = "data";
        Intrinsics.h(object, (String)object4);
        boolean bl = object.isEmpty();
        if (bl) {
            return;
        }
        object4 = this.i;
        if (object4 == null) {
            object3 = object;
            object3 = CollectionsKt.U0((Collection)object);
            object4 = new e((List)object3);
            object3 = new y(this);
            ((e)object4).I1((Function4)object3);
            object3 = new z(this);
            ((e)object4).J1((Function1)object3);
            ((e)object4).L1(2);
            this.i = object4;
            object4 = this.a.c;
            object2 = ((View)object4).getContext();
            int n10 = 3;
            object3 = new NpaGridLayoutManager((Context)object2, n10);
            ((RecyclerView)object4).setLayoutManager((RecyclerView$m)object3);
            n9 = ((RecyclerView)object4).getItemDecorationCount();
            if (n9 <= 0) {
                float f9 = 8.0f;
                int n11 = com.blankj.utilcode.util.a0.a(f9);
                object3 = new com.transsion.member.adapter.a(n10, n11);
                ((RecyclerView)object4).addItemDecoration((RecyclerView$l)object3);
            }
            object3 = this.i;
            ((RecyclerView)object4).setAdapter((RecyclerView$Adapter)object3);
        } else {
            if (object4 != null) {
                object4 = ((BaseQuickAdapter)object4).getData();
            } else {
                bl = false;
                object4 = null;
            }
            object3 = object;
            object3 = (Collection)object;
            object2 = CollectionsKt.U0((Collection)object3);
            bl = Intrinsics.c(object4, object2);
            if (bl) {
                return;
            }
            object4 = this.i;
            if (object4 != null) {
                ((BaseQuickAdapter)object4).n1((Collection)object3);
            }
        }
        object4 = this.i;
        if (object4 != null) {
            ((e)object4).M1((List)((Object)iterator));
        }
        object4 = iterator;
        object4 = (Collection)((Object)iterator);
        n9 = 0;
        object3 = null;
        double d9 = Double.MAX_VALUE;
        if (object4 != null && !(bl = object4.isEmpty())) {
            int n12;
            Object object5;
            Object object6;
            boolean bl2;
            object4 = object;
            object4 = (Iterable)object;
            Object object7 = new ArrayList();
            Object object8 = object4.iterator();
            while (bl2 = object8.hasNext()) {
                Object object9;
                block42: {
                    boolean bl3;
                    object6 = (MemberPriceItem)object8.next();
                    object5 = iterator;
                    object5 = ((Iterable)((Object)iterator)).iterator();
                    while (bl3 = object5.hasNext()) {
                        String string2;
                        object9 = object5.next();
                        Object object10 = object9;
                        object10 = ((SkuPromotionItem)object9).getSku();
                        if (object10 != null) {
                            object10 = ((SkuPromotionSku)object10).getSkuId();
                        } else {
                            n12 = 0;
                            object10 = null;
                        }
                        if ((n12 = Intrinsics.c(object10, string2 = ((MemberPriceItem)object6).getSkuId())) == 0) continue;
                        break block42;
                    }
                    bl3 = false;
                    object9 = null;
                }
                object9 = (SkuPromotionItem)object9;
                if (object9 != null) {
                    object6 = TuplesKt.a(object6, object9);
                } else {
                    bl2 = false;
                    object6 = null;
                }
                if (object6 == null) continue;
                object7.add(object6);
            }
            n8 = object7.isEmpty();
            if (n8 != 0) {
                int n13;
                iterator = object4.iterator();
                bl = iterator.hasNext();
                if (!bl) {
                    bl = false;
                    object4 = null;
                } else {
                    object4 = iterator.next();
                    boolean bl4 = iterator.hasNext();
                    if (bl4) {
                        object7 = object4;
                        object7 = ((MemberPriceItem)object4).getPrice();
                        double d10 = object7 != null ? (Double)object7 : d9;
                        do {
                            object5 = object6 = iterator.next();
                            object5 = ((MemberPriceItem)object6).getPrice();
                            double d11 = object5 != null ? (Double)object5 : d9;
                            n12 = Double.compare(d10, d11);
                            if (n12 <= 0) continue;
                            object4 = object6;
                            d10 = d11;
                        } while (bl2 = iterator.hasNext());
                    }
                }
                object4 = (MemberPriceItem)object4;
                this.m = n13 = RangesKt.f(CollectionsKt.n0((List)object, object4), 0);
                this.j = object4;
                this.k = null;
            } else {
                int n14;
                n8 = object7.size();
                if (n8 == (n14 = 1)) {
                    iterator = (Pair)CollectionsKt.i0(object7);
                    object7 = (MemberPriceItem)((Pair)((Object)iterator)).component1();
                    object8 = PromotionSelectionHelper.a;
                    n14 = ((PromotionSelectionHelper)object8).b((SkuPromotionItem)((Object)(iterator = (SkuPromotionItem)((Pair)((Object)iterator)).component2()))) ? 1 : 0;
                    if (n14 != 0) {
                        int n15;
                        n8 = (object4 = object4.iterator()).hasNext() ? 1 : 0;
                        if (n8 == 0) {
                            n8 = 0;
                            iterator = null;
                        } else {
                            iterator = object4.next();
                            boolean bl5 = object4.hasNext();
                            if (bl5) {
                                object7 = iterator;
                                object7 = ((MemberPriceItem)((Object)iterator)).getPrice();
                                double d12 = object7 != null ? (Double)object7 : d9;
                                do {
                                    object5 = object6 = object4.next();
                                    object5 = ((MemberPriceItem)object6).getPrice();
                                    double d13 = object5 != null ? (Double)object5 : d9;
                                    n12 = Double.compare(d12, d13);
                                    if (n12 <= 0) continue;
                                    iterator = object6;
                                    d12 = d13;
                                } while (bl2 = object4.hasNext());
                            }
                        }
                        iterator = (MemberPriceItem)((Object)iterator);
                        this.m = n15 = RangesKt.f(CollectionsKt.n0((List)object, iterator), 0);
                        this.j = iterator;
                        this.k = null;
                    } else {
                        int n16;
                        this.m = n16 = object.indexOf(object7);
                        this.j = object7;
                        this.k = iterator;
                    }
                } else {
                    iterator = PromotionSelectionHelper.a.a((List)object7);
                    if (iterator != null) {
                        int n17;
                        object4 = (MemberPriceItem)((Pair)((Object)iterator)).component1();
                        iterator = (SkuPromotionItem)((Pair)((Object)iterator)).component2();
                        this.m = n17 = object.indexOf(object4);
                        this.j = object4;
                        this.k = iterator;
                    } else {
                        int n18;
                        iterator = object4.iterator();
                        bl = iterator.hasNext();
                        if (!bl) {
                            bl = false;
                            object4 = null;
                        } else {
                            object4 = iterator.next();
                            boolean bl6 = iterator.hasNext();
                            if (bl6) {
                                object7 = object4;
                                object7 = ((MemberPriceItem)object4).getPrice();
                                double d14 = object7 != null ? (Double)object7 : d9;
                                do {
                                    object5 = object6 = iterator.next();
                                    object5 = ((MemberPriceItem)object6).getPrice();
                                    double d15 = object5 != null ? (Double)object5 : d9;
                                    n12 = Double.compare(d14, d15);
                                    if (n12 <= 0) continue;
                                    object4 = object6;
                                    d14 = d15;
                                } while (bl2 = iterator.hasNext());
                            }
                        }
                        object4 = (MemberPriceItem)object4;
                        this.m = n18 = RangesKt.f(CollectionsKt.n0((List)object, object4), 0);
                        this.j = object4;
                        this.k = null;
                    }
                }
            }
        } else {
            int n19;
            iterator = object;
            iterator = ((Iterable)object).iterator();
            bl = iterator.hasNext();
            if (!bl) {
                bl = false;
                object4 = null;
            } else {
                object4 = iterator.next();
                boolean bl7 = iterator.hasNext();
                if (bl7) {
                    boolean bl8;
                    Object object11 = object4;
                    object11 = ((MemberPriceItem)object4).getPrice();
                    double d16 = object11 != null ? (Double)object11 : d9;
                    do {
                        Object t8 = iterator.next();
                        Object object12 = t8;
                        object12 = ((MemberPriceItem)t8).getPrice();
                        double d17 = object12 != null ? (Double)object12 : d9;
                        int n20 = Double.compare(d16, d17);
                        if (n20 <= 0) continue;
                        object4 = t8;
                        d16 = d17;
                    } while (bl8 = iterator.hasNext());
                }
            }
            object4 = (MemberPriceItem)object4;
            this.m = n19 = RangesKt.f(CollectionsKt.n0((List)object, object4), 0);
            this.j = object4;
            this.k = null;
        }
        object = this.i;
        if (object != null) {
            n8 = this.m;
            ((e)object).K1(n8);
        }
    }

    public final void setModuleName(String string2) {
        Intrinsics.h(string2, "moduleName");
        this.u = string2;
    }

    public final void setOnClose(Function0 function0) {
        this.c = function0;
    }

    public final void setOnPurchaseListener(zm.f f9) {
        Intrinsics.h(f9, "listener");
        this.y = f9;
    }

    public final void setPageName(String string2) {
        Intrinsics.h(string2, "pageName");
        this.t = string2;
    }

    public final void setSceneId(String string2) {
        Intrinsics.h(string2, "sceneId");
        this.q = string2;
    }

    public final void setScreenState(int n8) {
        this.p = n8;
    }

    public final void setSubjectId(String string2) {
        Intrinsics.h(string2, "subjectId");
        this.s = string2;
    }

    public final void setTraceId(String string2) {
        Intrinsics.h(string2, "traceId");
        this.r = string2;
    }

    public final void updateZeroTreasureState() {
        Object object;
        int n8;
        int n9 = 0;
        Object object2 = null;
        Object object3 = new Object[]{};
        object3 = (IRewardsCenterApi)TheRouter.d(IRewardsCenterApi.class, (Object[])object3);
        Object object4 = null;
        if (object3 != null) {
            object3 = object3.a();
        } else {
            n8 = 0;
            object3 = null;
        }
        if (object3 == null || (object = ((RewardsCenterData)object3).getLottery()) == null || (object = ((Lottery)object).getActivityId()) == null) {
            object = "0";
        }
        int n10 = Integer.parseInt((String)object);
        String string2 = "ivZeroTreasure";
        if (n10 > 0) {
            object = this.a.d;
            Intrinsics.g(object, string2);
            ((View)object).setVisibility(0);
            object2 = this.a.q.getLayoutParams();
            n10 = object2 instanceof LinearLayout.LayoutParams;
            if (n10 != 0) {
                object2 = (LinearLayout.LayoutParams)object2;
            } else {
                n9 = 0;
                object2 = null;
            }
            if (object2 != null) {
                ((LinearLayout.LayoutParams)object2).topMargin = n10 = gk.b.a(-20);
            }
            object2 = Glide.with(this.getContext());
            if (object3 != null && (object3 = ((RewardsCenterData)object3).getLottery()) != null) {
                object4 = ((Lottery)object3).getBgImage();
            }
            object2 = ((RequestManager)object2).load((String)object4);
            n8 = R$color.transparent;
            object2 = (RequestBuilder)((BaseRequestOptions)object2).placeholder(n8);
            object3 = this.a.d;
            object2 = ((RequestBuilder)object2).into((ImageView)object3);
            Intrinsics.e(object2);
        } else {
            object2 = this.a.d;
            Intrinsics.g(object2, string2);
            ((View)object2).setVisibility(8);
            object2 = this.a.q.getLayoutParams();
            n8 = object2 instanceof LinearLayout.LayoutParams;
            if (n8 != 0) {
                object4 = object2;
                object4 = (LinearLayout.LayoutParams)object2;
            }
            if (object4 != null) {
                ((LinearLayout.LayoutParams)object4).topMargin = n9 = gk.b.a(12);
            }
        }
        this.a.q.requestLayout();
    }
}

