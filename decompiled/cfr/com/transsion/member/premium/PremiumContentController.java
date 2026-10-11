/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.premium;

import ak.k;
import android.app.Activity;
import android.content.Context;
import android.view.ViewTreeObserver;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$string;
import com.transsion.member.MemberViewModel;
import com.transsion.member.dialog.MemberBasicDialog;
import com.transsion.member.dialog.MemberPromoCodeDialog;
import com.transsion.member.dialog.MemberPromoCodeDialog$a;
import com.transsion.member.premium.PremiumContentController$a;
import com.transsion.member.premium.PremiumContentController$b;
import com.transsion.member.premium.PremiumContentController$c;
import com.transsion.member.premium.PremiumContentController$d;
import com.transsion.member.premium.PremiumContentController$e;
import com.transsion.member.premium.PremiumContentController$f;
import com.transsion.member.premium.PremiumContentController$loadInitialData$1;
import com.transsion.member.premium.a;
import com.transsion.member.premium.b;
import com.transsion.member.premium.c;
import com.transsion.member.premium.d;
import com.transsion.member.premium.e;
import com.transsion.member.premium.f;
import com.transsion.member.premium.g;
import com.transsion.member.premium.h;
import com.transsion.member.promotion.PromotionManager;
import com.transsion.member.view.PremiumContentView;
import com.transsion.memberapi.AllMemberRightsData;
import com.transsion.memberapi.FeatureRights;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberPriceData;
import com.transsion.memberapi.RightsMapData;
import com.transsion.memberapi.SkuPromotionDto;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import lg.a$a;
import nh.m;
import uh.b$a;

public final class PremiumContentController {
    private final y0 a;
    private final u b;
    private final PremiumContentView c;
    private final PremiumContentController$a d;
    private final Lazy e;
    private final Lazy f;
    private MemberPriceData g;
    private SkuPromotionDto h;
    private volatile boolean i;
    private boolean j;
    private Activity k;
    private final PremiumContentController$d l;
    private boolean m;

    public PremiumContentController(y0 object, u u8, PremiumContentView premiumContentView, PremiumContentController$a premiumContentController$a) {
        Intrinsics.h(object, "viewModelStoreOwner");
        Intrinsics.h(u8, "lifecycleOwner");
        Intrinsics.h(premiumContentView, "contentView");
        Intrinsics.h(premiumContentController$a, "callbacks");
        this.a = object;
        this.b = u8;
        this.c = premiumContentView;
        this.d = premiumContentController$a;
        object = new g(this);
        this.e = object = LazyKt.b((Function0)object);
        object = new h();
        this.f = object = LazyKt.b((Function0)object);
        this.l = object = new PremiumContentController$d(this);
    }

    private static final Unit A() {
        ak.k.h("oneroom://com.community.oneroom/profile/user_center_labels_feedback", null, 1, null);
        return Unit.a;
    }

    private final void B() {
        this.v().u();
        this.v().x();
        this.v().O();
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this.b);
        PremiumContentController$loadInitialData$1 premiumContentController$loadInitialData$1 = new PremiumContentController$loadInitialData$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, premiumContentController$loadInitialData$1, 3, null);
    }

    private static final MemberViewModel C(PremiumContentController object) {
        object = ((PremiumContentController)object).a;
        v0 v02 = new v0((y0)object);
        return (MemberViewModel)v02.a(MemberViewModel.class);
    }

    private final void D() {
        LiveData liveData = this.v().D();
        u u8 = this.b;
        Function1 function1 = new d(this);
        PremiumContentController$f premiumContentController$f = new PremiumContentController$f(function1);
        liveData.j(u8, premiumContentController$f);
        liveData = this.v().E();
        u8 = this.b;
        function1 = new e(this);
        premiumContentController$f = new PremiumContentController$f(function1);
        liveData.j(u8, premiumContentController$f);
        liveData = this.v().A();
        u8 = this.b;
        function1 = new f(this);
        premiumContentController$f = new PremiumContentController$f(function1);
        liveData.j(u8, premiumContentController$f);
    }

    private static final Unit E(PremiumContentController premiumContentController, MemberDetail object) {
        if (object != null) {
            premiumContentController.c.setMemberDetail((MemberDetail)object);
            premiumContentController.d.h().invoke(object);
            ViewTreeObserver viewTreeObserver = premiumContentController.c.getViewTreeObserver();
            PremiumContentController$c premiumContentController$c = new PremiumContentController$c(premiumContentController, (MemberDetail)object);
            viewTreeObserver.addOnGlobalLayoutListener(premiumContentController$c);
        } else {
            premiumContentController.d.i().invoke();
            object = nh.m.a;
            boolean bl = ((m)object).e();
            if (!bl) {
                object = uh.b.a;
                int n8 = R$string.no_network_toast;
                ((b$a)object).d(n8);
            } else {
                object = com.tn.lib.widget.toast.core.h.a;
                int n9 = R$string.failed_toast;
                ((com.tn.lib.widget.toast.core.h)object).k(n9);
            }
        }
        premiumContentController.d.g().invoke();
        return Unit.a;
    }

    private static final Unit F(PremiumContentController premiumContentController, MemberPriceData memberPriceData) {
        Object object = lg.a.a;
        boolean bl = premiumContentController.i;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("MemberGoods\u8fd4\u56de\uff01promotionReady ->");
        charSequence.append(bl);
        charSequence = charSequence.toString();
        int n8 = 4;
        String string2 = "liyang";
        a$a.f((a$a)object, string2, (String)charSequence, false, n8, null);
        boolean bl2 = premiumContentController.i;
        if (bl2) {
            object = premiumContentController.h;
            if (object != null) {
                object = ((SkuPromotionDto)object).getItems();
            } else {
                bl2 = false;
                object = null;
            }
            premiumContentController.s(memberPriceData, (List)object);
        } else {
            premiumContentController.g = memberPriceData;
        }
        return Unit.a;
    }

    private static final Unit G(PremiumContentController premiumContentController, AllMemberRightsData parcelable) {
        List list2;
        PremiumContentView premiumContentView = premiumContentController.c;
        List list3 = null;
        list2 = parcelable != null && (list2 = ((AllMemberRightsData)parcelable).getRightsMap()) != null && (list2 = ((RightsMapData)((Object)list2)).getFeatures()) != null ? ((FeatureRights)((Object)list2)).getRights() : null;
        premiumContentView.refreshFeaturesList(list2);
        premiumContentView = premiumContentController.c;
        list2 = parcelable != null && (list2 = ((AllMemberRightsData)parcelable).getRightsMap()) != null && (list2 = ((RightsMapData)((Object)list2)).getPro()) != null ? ((FeatureRights)((Object)list2)).getRights() : null;
        premiumContentView.setProFeatureData(list2);
        premiumContentView = premiumContentController.c;
        if (parcelable != null && (parcelable = ((AllMemberRightsData)parcelable).getRightsMap()) != null && (parcelable = ((RightsMapData)parcelable).getBasic()) != null) {
            list3 = ((FeatureRights)parcelable).getRights();
        }
        premiumContentView.setBasicFeatureData(list3);
        premiumContentController.d.g().invoke();
        return Unit.a;
    }

    private static final PromotionManager H() {
        PromotionManager promotionManager = new PromotionManager();
        return promotionManager;
    }

    private final void J() {
        this.v().v();
    }

    private final void M() {
        MemberBasicDialog memberBasicDialog = new MemberBasicDialog();
        Object object = this.l;
        memberBasicDialog.F0((zm.f)object);
        memberBasicDialog.G0("member/memberdetail");
        object = this.k;
        memberBasicDialog.k0((Context)object, "MemberBasicDialog");
    }

    public static /* synthetic */ Unit a(PremiumContentController premiumContentController, MemberDetail memberDetail) {
        return PremiumContentController.E(premiumContentController, memberDetail);
    }

    public static /* synthetic */ Unit b(PremiumContentController premiumContentController, MemberPriceData memberPriceData) {
        return PremiumContentController.F(premiumContentController, memberPriceData);
    }

    public static /* synthetic */ Unit c(Activity activity, PremiumContentController premiumContentController) {
        return PremiumContentController.z(activity, premiumContentController);
    }

    public static /* synthetic */ MemberViewModel d(PremiumContentController premiumContentController) {
        return PremiumContentController.C(premiumContentController);
    }

    public static /* synthetic */ Unit e() {
        return PremiumContentController.A();
    }

    public static /* synthetic */ Unit f(PremiumContentController premiumContentController) {
        return PremiumContentController.y(premiumContentController);
    }

    public static /* synthetic */ Unit g(PremiumContentController premiumContentController, AllMemberRightsData allMemberRightsData) {
        return PremiumContentController.G(premiumContentController, allMemberRightsData);
    }

    public static /* synthetic */ PromotionManager h() {
        return PremiumContentController.H();
    }

    public static final /* synthetic */ void i(PremiumContentController premiumContentController, MemberPriceData memberPriceData, List list2) {
        premiumContentController.s(memberPriceData, list2);
    }

    public static final /* synthetic */ void j(PremiumContentController premiumContentController, int n8, int n9) {
        premiumContentController.u(n8, n9);
    }

    public static final /* synthetic */ PremiumContentView k(PremiumContentController premiumContentController) {
        return premiumContentController.c;
    }

    public static final /* synthetic */ MemberViewModel l(PremiumContentController premiumContentController) {
        return premiumContentController.v();
    }

    public static final /* synthetic */ MemberPriceData m(PremiumContentController premiumContentController) {
        return premiumContentController.g;
    }

    public static final /* synthetic */ SkuPromotionDto n(PremiumContentController premiumContentController) {
        return premiumContentController.h;
    }

    public static final /* synthetic */ PromotionManager o(PremiumContentController premiumContentController) {
        return premiumContentController.w();
    }

    public static final /* synthetic */ void p(PremiumContentController premiumContentController) {
        premiumContentController.J();
    }

    public static final /* synthetic */ void q(PremiumContentController premiumContentController, SkuPromotionDto skuPromotionDto) {
        premiumContentController.h = skuPromotionDto;
    }

    public static final /* synthetic */ void r(PremiumContentController premiumContentController, boolean bl) {
        premiumContentController.i = bl;
    }

    private final void s(MemberPriceData arrayList, List list2) {
        List list3;
        PremiumContentView premiumContentView = this.c;
        if (arrayList == null || (list3 = ((MemberPriceData)((Object)arrayList)).getProMembers()) == null) {
            list3 = new ArrayList();
        }
        if (arrayList == null || (arrayList = ((MemberPriceData)((Object)arrayList)).getBasicMember()) == null) {
            arrayList = new ArrayList();
        }
        premiumContentView.setMemberGoodsData(list3, arrayList, list2);
    }

    private final void u(int n8, int n9) {
        String string2;
        String string3;
        int n10;
        boolean bl = false;
        Object object = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        if ((object = (IMemberApi)TheRouter.d(clazz, (Object[])object)) != null) {
            bl = object.f();
        }
        if (n8 == (n10 = 1) && n9 <= (n8 = 7) && (n8 = (int)(this.m ? 1 : 0)) == 0 && bl && (n8 = (int)(Intrinsics.c(string3 = "video_detail/vip_banner", string2 = this.c.getSceneId()) ? 1 : 0)) != 0) {
            this.m = n10;
            this.M();
        }
    }

    private final MemberViewModel v() {
        return (MemberViewModel)this.e.getValue();
    }

    private final PromotionManager w() {
        return (PromotionManager)this.f.getValue();
    }

    private final void x(Activity callback) {
        this.k = callback;
        Object object = this.c;
        Object object2 = this.l;
        ((PremiumContentView)object).setOnPurchaseListener((zm.f)object2);
        object = this.c;
        object2 = new a(this);
        ((PremiumContentView)object).setOnBasicRenewClickListener((Function0)object2);
        this.c.initMemberCard((Activity)callback);
        object = this.c;
        object2 = new b((Activity)callback, this);
        ((PremiumContentView)object).setOnPromoCodeClickListener((Function0)object2);
        callback = this.c;
        object = new c();
        ((PremiumContentView)callback).setOnFeedbackClickListener((Function0)object);
    }

    private static final Unit y(PremiumContentController premiumContentController) {
        premiumContentController.M();
        return Unit.a;
    }

    private static final Unit z(Activity activity, PremiumContentController premiumContentController) {
        MemberPromoCodeDialog$a memberPromoCodeDialog$a = MemberPromoCodeDialog.f;
        PremiumContentController$b premiumContentController$b = new PremiumContentController$b(premiumContentController);
        memberPromoCodeDialog$a.a(premiumContentController$b).k0(activity, "MemberPromoCodeDialog");
        return Unit.a;
    }

    public final void I() {
        this.v().w();
    }

    public final void K() {
        this.m = false;
        ViewTreeObserver viewTreeObserver = this.c.getViewTreeObserver();
        PremiumContentController$e premiumContentController$e = new PremiumContentController$e(this);
        viewTreeObserver.addOnGlobalLayoutListener(premiumContentController$e);
    }

    public final void L(boolean bl) {
        this.m = bl;
    }

    public final void t(Activity activity) {
        String string2 = "activity";
        Intrinsics.h(activity, string2);
        boolean bl = this.j;
        if (bl) {
            return;
        }
        this.j = true;
        this.x(activity);
        this.D();
        this.B();
    }
}

