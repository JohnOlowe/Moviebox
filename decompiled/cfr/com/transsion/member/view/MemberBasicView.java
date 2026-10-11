/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.blankj.utilcode.util.a0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.helper.f;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import com.transsion.baseui.widget.GradientTextView;
import com.transsion.member.MemberViewModel;
import com.transsion.member.R$string;
import com.transsion.member.adapter.e;
import com.transsion.member.promotion.PromotionSelectionHelper;
import com.transsion.member.view.MemberBasicView$a;
import com.transsion.member.view.MemberBasicView$startPay$1;
import com.transsion.member.view.g;
import com.transsion.member.view.h;
import com.transsion.member.view.i;
import com.transsion.member.view.j;
import com.transsion.member.view.k;
import com.transsion.member.view.l;
import com.transsion.member.view.m;
import com.transsion.memberapi.IMemberApi;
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
import java.util.Iterator;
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
import lg.a$a;
import wm.s;

public final class MemberBasicView
extends LinearLayout
implements a {
    public static final int $stable = 0;
    public static final MemberBasicView$a Companion;
    public static final int SCREEN_ALL = 0;
    public static final int SCREEN_HALF = 1;
    private final s a;
    private final Lazy b;
    private Function0 c;
    private Function0 d;
    private MemberSource e;
    private Function2 f;
    private MemberDetail g;
    private e h;
    private MemberPriceItem i;
    private SkuPromotionItem j;
    private boolean k;
    private final Lazy l;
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
        MemberBasicView$a memberBasicView$a;
        Companion = memberBasicView$a = new MemberBasicView$a(null);
        $stable = 8;
    }

    public MemberBasicView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public MemberBasicView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public MemberBasicView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object2 = LayoutInflater.from((Context)object);
        n8 = 1;
        object2 = wm.s.c((LayoutInflater)object2, this, n8 != 0);
        Intrinsics.g(object2, "inflate(...)");
        this.a = object2;
        object2 = new h(this, (Context)object);
        this.b = object = LazyKt.b((Function0)object2);
        object = new i();
        this.l = object = LazyKt.b((Function0)object);
        this.m = -1;
        this.q = object = "";
        this.r = object;
        this.s = object;
        this.t = object;
        this.u = object;
        this.v = object;
        object = new j();
        this.x = object = LazyKt.b((Function0)object);
        this.setOrientation(n8);
    }

    public /* synthetic */ MemberBasicView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ Unit a(MemberBasicView memberBasicView, View view) {
        return MemberBasicView.i(memberBasicView, view);
    }

    public static final /* synthetic */ WeakReference access$getHostActivity$p(MemberBasicView memberBasicView) {
        return memberBasicView.z;
    }

    public static final /* synthetic */ ILoginApi access$getMLoginApi(MemberBasicView memberBasicView) {
        return memberBasicView.getMLoginApi();
    }

    public static final /* synthetic */ Function0 access$getOnPurchaseSucceed$p(MemberBasicView memberBasicView) {
        return memberBasicView.d;
    }

    public static final /* synthetic */ zm.f access$getPurchaseListener$p(MemberBasicView memberBasicView) {
        return memberBasicView.y;
    }

    public static final /* synthetic */ MemberPriceItem access$getSelectedSkuItem$p(MemberBasicView memberBasicView) {
        return memberBasicView.i;
    }

    public static final /* synthetic */ void access$jumpToFeedBack(MemberBasicView memberBasicView) {
        memberBasicView.j();
    }

    public static final /* synthetic */ void access$reportPurchaseFailure(MemberBasicView memberBasicView, String string2, Integer n8, String string3) {
        memberBasicView.p(string2, n8, string3);
    }

    public static final /* synthetic */ void access$reportPurchaseSuccess(MemberBasicView memberBasicView, String string2) {
        memberBasicView.q(string2);
    }

    public static final /* synthetic */ AppCompatActivity access$safeActivity(MemberBasicView memberBasicView) {
        return memberBasicView.r();
    }

    public static final /* synthetic */ void access$setShouldRefreshPurchasedInfo$p(MemberBasicView memberBasicView, boolean bl) {
        memberBasicView.n = bl;
    }

    public static /* synthetic */ Unit b(MemberBasicView memberBasicView, SkuPromotionItem skuPromotionItem) {
        return MemberBasicView.t(memberBasicView, skuPromotionItem);
    }

    public static /* synthetic */ Unit c(MemberBasicView memberBasicView, String string2, String string3) {
        return MemberBasicView.w(memberBasicView, string2, string3);
    }

    public static /* synthetic */ BaseMemberLoadingDialog d() {
        return MemberBasicView.l();
    }

    public static /* synthetic */ MemberViewModel e(MemberBasicView memberBasicView, Context context) {
        return MemberBasicView.n(memberBasicView, context);
    }

    public static /* synthetic */ ILoginApi f() {
        return MemberBasicView.m();
    }

    public static /* synthetic */ Unit g(MemberBasicView memberBasicView, MemberPriceItem memberPriceItem, SkuPromotionItem skuPromotionItem, boolean bl, View view) {
        return MemberBasicView.s(memberBasicView, memberPriceItem, skuPromotionItem, bl, view);
    }

    private final BaseMemberLoadingDialog getMLoadingDialog() {
        return (BaseMemberLoadingDialog)this.x.getValue();
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi)this.l.getValue();
    }

    private final MemberViewModel getMemberViewModel() {
        return (MemberViewModel)this.b.getValue();
    }

    private final void h() {
        GradientTextView gradientTextView = this.a.q;
        Intrinsics.g(gradientTextView, "tvPayBtn");
        g g9 = new g(this);
        jg.c.c(gradientTextView, 0L, g9, 1, null);
    }

    private static final Unit i(MemberBasicView object, View object2) {
        boolean bl;
        Intrinsics.h(object2, "it");
        int n8 = 0;
        object2 = null;
        Object object3 = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        object3 = (IMemberApi)TheRouter.d(clazz, (Object[])object3);
        if (object3 != null) {
            bl = object3.f();
        } else {
            bl = false;
            object3 = null;
        }
        clazz = null;
        if (bl) {
            object3 = ((MemberBasicView)object).j;
            int n9 = 2;
            Object object4 = "";
            if (object3 != null) {
                if (object3 != null) {
                    if ((object3 = ((SkuPromotionItem)object3).getSku()) != null && (object3 = ((SkuPromotionSku)object3).getSkuId()) != null) {
                        object4 = object3;
                    }
                    MemberBasicView.v((MemberBasicView)object, (String)object4, false, n9, null);
                }
            } else {
                object3 = ((MemberBasicView)object).i;
                if (object3 != null) {
                    if ((object3 = ((MemberPriceItem)object3).getSkuId()) != null) {
                        object4 = object3;
                    }
                    MemberBasicView.v((MemberBasicView)object, (String)object4, false, n9, null);
                }
            }
        } else {
            object = TheRouter.c("/rewards/center");
            object2 = "source";
            object3 = "memberdetail";
            object = ((Navigator)object).K((String)object2, (String)object3);
            n8 = 3;
            Navigator.x((Navigator)object, null, null, n8, null);
        }
        return Unit.a;
    }

    public static /* synthetic */ void init$default(MemberBasicView memberBasicView, Function0 function0, Function0 function02, MemberSource memberSource, Function2 function2, int n8, Object object) {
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
        memberBasicView.init(function0, function02, memberSource, function2);
    }

    private final void j() {
        ak.k.h("oneroom://com.community.oneroom/profile/user_center_labels_feedback", null, 1, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void k() {
        Throwable throwable2;
        block7: {
            int n8;
            int n9;
            Object object;
            Object object2;
            int n10;
            Object object3;
            block6: {
                block5: {
                    try {
                        object3 = Result.Companion;
                        object3 = IMemberApi.class;
                        n10 = 0;
                        object2 = null;
                        object = new Object[]{};
                        object3 = TheRouter.d((Class)object3, (Object[])object);
                        object3 = (IMemberApi)object3;
                        if (object3 == null) break block5;
                        n9 = object3.f();
                        break block6;
                    }
                    catch (Throwable throwable2) {
                        break block7;
                    }
                }
                n9 = 0;
                object3 = null;
            }
            object = this.a;
            object = ((s)object).c;
            String string2 = "ivSkuList";
            Intrinsics.g(object, string2);
            if (n9 == 0) {
                n10 = 8;
            }
            ((View)object).setVisibility(n10);
            object2 = this.a;
            object2 = ((s)object2).b();
            object2 = ((View)object2).getLayoutParams();
            if (n9 != 0) {
                n8 = -2;
            } else {
                n8 = 250;
                n8 = gk.b.a(n8);
            }
            ((ViewGroup.LayoutParams)object2).height = n8;
            object2 = this.a;
            object2 = ((s)object2).q;
            object = this.getContext();
            n9 = n9 != 0 ? R$string.member_pay_now : R$string.member_redeem;
            object3 = ((Context)object).getString(n9);
            ((TextView)object2).setText((CharSequence)object3);
            object3 = Unit.a;
            Result.constructor-impl(object3);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object = ResultKt.a(throwable2);
        Result.constructor-impl(object);
    }

    private static final BaseMemberLoadingDialog l() {
        BaseMemberLoadingDialog baseMemberLoadingDialog = new BaseMemberLoadingDialog();
        return baseMemberLoadingDialog;
    }

    private static final ILoginApi m() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private static final MemberViewModel n(MemberBasicView object, Context object2) {
        boolean bl;
        object = ((MemberBasicView)object).z;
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
                ((StringBuilder)object3).append("MemberBasicView \u5fc5\u987b\u5728 ViewModelStoreOwner \u4e0a\u4e0b\u6587\u4e2d\u4f7f\u7528\uff0c\u5f53\u524d context: ");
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

    private final void o() {
        this.getMemberViewModel().w();
        this.getMemberViewModel().z();
    }

    private final void p(String object, Integer object2, String string2) {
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
        object2 = this.s;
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
        object2 = this.u;
        ((hj.i)object).s((String)object2, "purchase", hashMap);
    }

    private final void q(String object) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = "pay_result";
        hashMap.put("opt_type", string2);
        hashMap.put("sku_id", object);
        Object object2 = this.v;
        hashMap.put("order_id", object2);
        object2 = this.s;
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
        object2 = this.u;
        ((hj.i)object).s((String)object2, "purchase", hashMap);
    }

    private final AppCompatActivity r() {
        Context context = this.getContext();
        boolean bl = context instanceof AppCompatActivity;
        Context context2 = null;
        context = bl ? (AppCompatActivity)context : null;
        if (context != null && !(bl = ((Activity)context).isDestroyed()) && !(bl = ((Activity)context).isFinishing())) {
            context2 = context;
        }
        return context2;
    }

    private static final Unit s(MemberBasicView memberBasicView, MemberPriceItem memberPriceItem, SkuPromotionItem skuPromotionItem, boolean bl, View view) {
        Intrinsics.h(memberPriceItem, "item");
        Intrinsics.h(view, "<unused var>");
        memberBasicView.i = memberPriceItem;
        memberBasicView.j = skuPromotionItem;
        memberBasicView.k = bl;
        return Unit.a;
    }

    public static /* synthetic */ void setOnClose$default(MemberBasicView memberBasicView, Function0 function0, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            function0 = null;
        }
        memberBasicView.setOnClose(function0);
    }

    private static final Unit t(MemberBasicView memberBasicView, SkuPromotionItem skuPromotionItem) {
        Intrinsics.h(skuPromotionItem, "it");
        memberBasicView.k = true;
        return Unit.a;
    }

    private final void u(String object, boolean bl) {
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
                object6 = this.j;
                object5 = null;
                if (object6 != null && (n9 = this.k) != 0) {
                    object = com.tn.lib.widget.toast.core.h.a;
                    Context context = this.getContext();
                    if (context != null) {
                        n9 = R$string.member_promotion_end;
                        object5 = context.getString(n9);
                    }
                    ((com.tn.lib.widget.toast.core.h)object).l((CharSequence)object5);
                    return;
                }
                object6 = this.g;
                object4 = null;
                if (object6 != null && (object6 = ((MemberDetail)object6).getMemberInfo()) != null) {
                    n9 = ((MemberInfo)object6).isActive() ? 1 : 0;
                } else {
                    n9 = 0;
                    object6 = null;
                }
                n8 = 2;
                if (n9 == 0) break block17;
                object6 = this.g;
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
        object6 = this.i;
        if (object6 != null) {
            object6 = ((MemberPriceItem)object6).getPrice();
        } else {
            n9 = 0;
            object6 = null;
        }
        LinkedHashMap<Object, Object> linkedHashMap = new LinkedHashMap<Object, Object>();
        object4 = this.j;
        if (object4 != null && (n8 = (int)(this.k ? 1 : 0)) == 0) {
            if (object4 == null || (object6 = ((SkuPromotionItem)object4).getSku()) == null || (object6 = ((SkuPromotionSku)object6).getDiscountPrice()) == null) {
                object6 = this.j;
                if (object6 != null && (object6 = ((SkuPromotionItem)object6).getSku()) != null) {
                    object6 = ((SkuPromotionSku)object6).getPrice();
                } else {
                    n9 = 0;
                    object6 = null;
                }
            }
            if ((object4 = this.j) == null || (object4 = ((SkuPromotionItem)object4).getMarketingActivityId()) == null) {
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
        MemberBasicView$startPay$1 memberBasicView$startPay$1 = new MemberBasicView$startPay$1(this, (String)object);
        m m8 = new m(this, (String)object);
        object3 = object;
        ((com.transsion.payment.lib.f)object4).e((AppCompatActivity)object2, (String)object, (Double)object7, null, bl, linkedHashMap, memberBasicView$startPay$1, m8);
    }

    static /* synthetic */ void v(MemberBasicView memberBasicView, String string2, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        memberBasicView.u(string2, bl);
    }

    private static final Unit w(MemberBasicView memberBasicView, String string2, String string3) {
        Intrinsics.h(string3, "orderId");
        memberBasicView.v = string3;
        f f9 = com.transsion.baselib.helper.f.a;
        String string4 = memberBasicView.u;
        String string5 = memberBasicView.q;
        String string6 = memberBasicView.s;
        String string7 = memberBasicView.r;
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
        this.h();
        this.updateZeroTreasureState();
        this.k();
    }

    public final void onDestroy() {
        this.c = null;
        this.d = null;
        this.f = null;
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        this.o();
    }

    public void onLogout() {
        this.o();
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
                object3 = this.s;
                boolean bl3 = TextUtils.isEmpty((CharSequence)object3);
                if (bl3) {
                    object3 = UUID.randomUUID().toString();
                    object = "toString(...)";
                    Intrinsics.g(object3, (String)object);
                    this.s = object3;
                }
                object2 = com.transsion.baselib.helper.f.a;
                String string2 = this.u;
                String string3 = this.q;
                String string4 = this.s;
                String string5 = this.r;
                String string6 = this.t;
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
        ImageView imageView = ((s)object2).j;
        Object object3 = ((s)object2).k;
        Object object4 = ((s)object2).l;
        ImageView imageView2 = ((s)object2).m;
        object2 = ((s)object2).n;
        int n8 = 5;
        Object object5 = new ImageView[n8];
        int n9 = 0;
        object5[0] = imageView;
        int n10 = 1;
        object5[n10] = object3;
        int n11 = 2;
        object5[n11] = object4;
        int n12 = 3;
        object5[n12] = imageView2;
        int n13 = 4;
        object5[n13] = object2;
        object2 = CollectionsKt.o(object5);
        object5 = this.a;
        TextView textView = object5.e;
        TextView textView2 = object5.f;
        TextView textView3 = object5.g;
        TextView textView4 = object5.h;
        object5 = object5.i;
        Object object6 = new TextView[n8];
        object6[0] = textView;
        object6[n10] = textView2;
        object6[n11] = textView3;
        object6[n12] = textView4;
        object6[n13] = object5;
        object3 = CollectionsKt.o((Object[])object6);
        object = ((Iterable)object).iterator();
        while ((n12 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            object4 = object.next();
            n13 = n9 + 1;
            if (n9 < 0) {
                CollectionsKt.u();
            }
            object4 = (MemberFeatureData)object4;
            n8 = object2.size();
            if (n9 < n8) {
                object6 = Glide.with(this.getContext());
                object5 = ((MemberFeatureData)object4).getFeatureIcon();
                object6 = ((RequestManager)object6).load((String)object5);
                int n14 = 20;
                int n15 = gk.b.a(n14);
                n14 = gk.b.a(n14);
                object6 = (RequestBuilder)((BaseRequestOptions)object6).override(n15, n14);
                object5 = (ImageView)object2.get(n9);
                ((RequestBuilder)object6).into((ImageView)object5);
                object6 = (TextView)object3.get(n9);
                object4 = ((MemberFeatureData)object4).getFeatureName();
                ((TextView)object6).setText((CharSequence)object4);
            }
            n9 = n13;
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
        object4 = this.h;
        int n10 = 1;
        if (object4 == null) {
            object3 = object;
            object3 = CollectionsKt.U0((Collection)object);
            object4 = new e((List)object3);
            object3 = new k(this);
            ((e)object4).I1((Function4)object3);
            object3 = new l(this);
            ((e)object4).J1((Function1)object3);
            ((e)object4).L1(n10);
            this.h = object4;
            object4 = this.a.c;
            object2 = ((View)object4).getContext();
            int n11 = 3;
            object3 = new NpaGridLayoutManager((Context)object2, n11);
            ((RecyclerView)object4).setLayoutManager((RecyclerView$m)object3);
            n9 = ((RecyclerView)object4).getItemDecorationCount();
            if (n9 <= 0) {
                float f9 = 8.0f;
                int n12 = a0.a(f9);
                object3 = new com.transsion.member.adapter.a(n11, n12);
                ((RecyclerView)object4).addItemDecoration((RecyclerView$l)object3);
            }
            object3 = this.h;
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
            object4 = this.h;
            if (object4 != null) {
                ((BaseQuickAdapter)object4).n1((Collection)object3);
            }
        }
        object4 = this.h;
        if (object4 != null) {
            ((e)object4).M1((List)((Object)iterator));
        }
        object4 = iterator;
        object4 = (Collection)((Object)iterator);
        n9 = 0;
        object3 = null;
        double d9 = Double.MAX_VALUE;
        if (object4 != null && !(bl = object4.isEmpty())) {
            int n13;
            Object object5;
            boolean bl2;
            object4 = object;
            object4 = (Iterable)object;
            Object object6 = new ArrayList();
            Iterator iterator2 = object4.iterator();
            while (bl2 = iterator2.hasNext()) {
                Object object7;
                block42: {
                    object5 = (MemberPriceItem)iterator2.next();
                    Iterator iterator3 = iterator;
                    iterator3 = ((Iterable)((Object)iterator)).iterator();
                    while ((n13 = iterator3.hasNext()) != 0) {
                        String string2;
                        boolean bl3;
                        object7 = iterator3.next();
                        Object object8 = object7;
                        object8 = ((SkuPromotionItem)object7).getSku();
                        if (object8 != null) {
                            object8 = ((SkuPromotionSku)object8).getSkuId();
                        } else {
                            bl3 = false;
                            object8 = null;
                        }
                        if (!(bl3 = Intrinsics.c(object8, string2 = ((MemberPriceItem)object5).getSkuId()))) continue;
                        break block42;
                    }
                    n13 = 0;
                    object7 = null;
                }
                object7 = (SkuPromotionItem)object7;
                if (object7 != null) {
                    object5 = TuplesKt.a(object5, object7);
                } else {
                    bl2 = false;
                    object5 = null;
                }
                if (object5 == null) continue;
                object6.add(object5);
            }
            n8 = object6.isEmpty();
            if (n8 != 0) {
                int n14;
                iterator = object4.iterator();
                bl = iterator.hasNext();
                if (!bl) {
                    bl = false;
                    object4 = null;
                } else {
                    object4 = iterator.next();
                    n10 = iterator.hasNext() ? 1 : 0;
                    if (n10 != 0) {
                        Object object9 = object4;
                        object9 = ((MemberPriceItem)object4).getPrice();
                        double d10 = object9 != null ? (Double)object9 : d9;
                        do {
                            object5 = object9 = iterator.next();
                            object5 = ((MemberPriceItem)object9).getPrice();
                            double d11 = object5 != null ? (Double)object5 : d9;
                            n13 = Double.compare(d10, d11);
                            if (n13 <= 0) continue;
                            object4 = object9;
                            d10 = d11;
                        } while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0);
                    }
                }
                object4 = (MemberPriceItem)object4;
                this.m = n14 = RangesKt.f(CollectionsKt.n0((List)object, object4), 0);
                this.i = object4;
                this.j = null;
            } else {
                n8 = object6.size();
                if (n8 == n10) {
                    iterator = (Pair)CollectionsKt.i0(object6);
                    Object object10 = (MemberPriceItem)((Pair)((Object)iterator)).component1();
                    object6 = PromotionSelectionHelper.a;
                    boolean bl4 = ((PromotionSelectionHelper)object6).b((SkuPromotionItem)((Object)(iterator = (SkuPromotionItem)((Pair)((Object)iterator)).component2())));
                    if (bl4) {
                        int n15;
                        n8 = (object4 = object4.iterator()).hasNext() ? 1 : 0;
                        if (n8 == 0) {
                            n8 = 0;
                            iterator = null;
                        } else {
                            iterator = object4.next();
                            n10 = object4.hasNext() ? 1 : 0;
                            if (n10 != 0) {
                                object10 = iterator;
                                object10 = ((MemberPriceItem)((Object)iterator)).getPrice();
                                double d12 = object10 != null ? (Double)object10 : d9;
                                do {
                                    object5 = object10 = object4.next();
                                    object5 = ((MemberPriceItem)object10).getPrice();
                                    double d13 = object5 != null ? (Double)object5 : d9;
                                    n13 = Double.compare(d12, d13);
                                    if (n13 <= 0) continue;
                                    iterator = object10;
                                    d12 = d13;
                                } while ((n10 = (int)(object4.hasNext() ? 1 : 0)) != 0);
                            }
                        }
                        iterator = (MemberPriceItem)((Object)iterator);
                        this.m = n15 = RangesKt.f(CollectionsKt.n0((List)object, iterator), 0);
                        this.i = iterator;
                        this.j = null;
                    } else {
                        int n16;
                        this.m = n16 = object.indexOf(object10);
                        this.i = object10;
                        this.j = iterator;
                    }
                } else {
                    iterator = PromotionSelectionHelper.a.a((List)object6);
                    if (iterator != null) {
                        int n17;
                        object4 = (MemberPriceItem)((Pair)((Object)iterator)).component1();
                        iterator = (SkuPromotionItem)((Pair)((Object)iterator)).component2();
                        this.m = n17 = object.indexOf(object4);
                        this.i = object4;
                        this.j = iterator;
                    } else {
                        int n18;
                        iterator = object4.iterator();
                        bl = iterator.hasNext();
                        if (!bl) {
                            bl = false;
                            object4 = null;
                        } else {
                            object4 = iterator.next();
                            n10 = iterator.hasNext() ? 1 : 0;
                            if (n10 != 0) {
                                Object object11 = object4;
                                object11 = ((MemberPriceItem)object4).getPrice();
                                double d14 = object11 != null ? (Double)object11 : d9;
                                do {
                                    object5 = object11 = iterator.next();
                                    object5 = ((MemberPriceItem)object11).getPrice();
                                    double d15 = object5 != null ? (Double)object5 : d9;
                                    n13 = Double.compare(d14, d15);
                                    if (n13 <= 0) continue;
                                    object4 = object11;
                                    d14 = d15;
                                } while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0);
                            }
                        }
                        object4 = (MemberPriceItem)object4;
                        this.m = n18 = RangesKt.f(CollectionsKt.n0((List)object, object4), 0);
                        this.i = object4;
                        this.j = null;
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
                n10 = iterator.hasNext() ? 1 : 0;
                if (n10 != 0) {
                    Object object12 = object4;
                    object12 = ((MemberPriceItem)object4).getPrice();
                    double d16 = object12 != null ? (Double)object12 : d9;
                    do {
                        Object object13 = object12 = iterator.next();
                        object13 = ((MemberPriceItem)object12).getPrice();
                        double d17 = object13 != null ? (Double)object13 : d9;
                        int n20 = Double.compare(d16, d17);
                        if (n20 <= 0) continue;
                        object4 = object12;
                        d16 = d17;
                    } while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0);
                }
            }
            object4 = (MemberPriceItem)object4;
            this.m = n19 = RangesKt.f(CollectionsKt.n0((List)object, object4), 0);
            this.i = object4;
            this.j = null;
        }
        object = this.h;
        if (object != null) {
            n8 = this.m;
            ((e)object).K1(n8);
        }
    }

    public final void setModuleName(String string2) {
        Intrinsics.h(string2, "moduleName");
        this.r = string2;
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
        this.u = string2;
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
        this.t = string2;
    }

    public final void setTraceId(String string2) {
        Intrinsics.h(string2, "traceId");
        this.s = string2;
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
                ((LinearLayout.LayoutParams)object4).topMargin = n9 = gk.b.a(16);
            }
        }
        this.a.q.requestLayout();
    }
}

