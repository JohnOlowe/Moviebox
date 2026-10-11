package com.transsion.member.premium;

import ak.k;
import android.app.Activity;
import android.view.ViewTreeObserver;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.toast.core.h;
import com.transsion.member.MemberViewModel;
import com.transsion.member.dialog.MemberBasicDialog;
import com.transsion.member.dialog.MemberPromoCodeDialog;
import com.transsion.member.promotion.PromotionManager;
import com.transsion.member.view.PremiumContentView;
import com.transsion.memberapi.AllMemberRightsData;
import com.transsion.memberapi.FeatureRights;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberFeatureData;
import com.transsion.memberapi.MemberInfo;
import com.transsion.memberapi.MemberPriceData;
import com.transsion.memberapi.RightsMapData;
import com.transsion.memberapi.SkuPromotionDto;
import com.transsion.memberapi.SkuPromotionItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;
import nh.m;

/* compiled from: source */
public final class PremiumContentController {

    /* renamed from: a  reason: collision with root package name */
    private final y0 f55515a;

    /* renamed from: b  reason: collision with root package name */
    private final u f55516b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final PremiumContentView f55517c;

    /* renamed from: d  reason: collision with root package name */
    private final a f55518d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f55519e = LazyKt.b(new g(this));

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f55520f = LazyKt.b(new h());
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public MemberPriceData f55521g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public SkuPromotionDto f55522h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public volatile boolean f55523i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f55524j;

    /* renamed from: k  reason: collision with root package name */
    private Activity f55525k;

    /* renamed from: l  reason: collision with root package name */
    private final d f55526l = new d(this);

    /* renamed from: m  reason: collision with root package name */
    private boolean f55527m;

    /* compiled from: source */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final Function1 f55528a;

        /* renamed from: b  reason: collision with root package name */
        private final Function0 f55529b;

        /* renamed from: c  reason: collision with root package name */
        private final Function0 f55530c;

        public a() {
            this((Function1) null, (Function0) null, (Function0) null, 7, (DefaultConstructorMarker) null);
        }

        /* access modifiers changed from: private */
        public static final Unit d(MemberDetail memberDetail) {
            Intrinsics.h(memberDetail, "it");
            return Unit.f74408a;
        }

        /* access modifiers changed from: private */
        public static final Unit e() {
            return Unit.f74408a;
        }

        /* access modifiers changed from: private */
        public static final Unit f() {
            return Unit.f74408a;
        }

        public final Function0 g() {
            return this.f55530c;
        }

        public final Function1 h() {
            return this.f55528a;
        }

        public final Function0 i() {
            return this.f55529b;
        }

        public a(Function1 function1, Function0 function0, Function0 function02) {
            Intrinsics.h(function1, "onMemberDetailChanged");
            Intrinsics.h(function0, "onMemberDetailLoadFailed");
            Intrinsics.h(function02, "onDismissLoading");
            this.f55528a = function1;
            this.f55529b = function0;
            this.f55530c = function02;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ a(kotlin.jvm.functions.Function1 r1, kotlin.jvm.functions.Function0 r2, kotlin.jvm.functions.Function0 r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            /*
                r0 = this;
                r5 = r4 & 1
                if (r5 == 0) goto L_0x0009
                com.transsion.member.premium.i r1 = new com.transsion.member.premium.i
                r1.<init>()
            L_0x0009:
                r5 = r4 & 2
                if (r5 == 0) goto L_0x0012
                com.transsion.member.premium.j r2 = new com.transsion.member.premium.j
                r2.<init>()
            L_0x0012:
                r4 = r4 & 4
                if (r4 == 0) goto L_0x001b
                com.transsion.member.premium.k r3 = new com.transsion.member.premium.k
                r3.<init>()
            L_0x001b:
                r0.<init>(r1, r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.member.premium.PremiumContentController.a.<init>(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }

    /* compiled from: source */
    public static final class b implements Function0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PremiumContentController f55531a;

        b(PremiumContentController premiumContentController) {
            this.f55531a = premiumContentController;
        }

        public void a() {
            this.f55531a.I();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.f74408a;
        }
    }

    /* compiled from: source */
    public static final class c implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PremiumContentController f55532a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MemberDetail f55533b;

        c(PremiumContentController premiumContentController, MemberDetail memberDetail) {
            this.f55532a = premiumContentController;
            this.f55533b = memberDetail;
        }

        public void onGlobalLayout() {
            int i11;
            Integer daysLeft;
            this.f55532a.f55517c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            PremiumContentController premiumContentController = this.f55532a;
            MemberInfo memberInfo = this.f55533b.getMemberInfo();
            int i12 = 0;
            if (memberInfo != null) {
                i11 = memberInfo.getVipLevel();
            } else {
                i11 = 0;
            }
            MemberInfo memberInfo2 = this.f55533b.getMemberInfo();
            if (!(memberInfo2 == null || (daysLeft = memberInfo2.getDaysLeft()) == null)) {
                i12 = daysLeft.intValue();
            }
            premiumContentController.u(i11, i12);
        }
    }

    /* compiled from: source */
    public static final class e implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PremiumContentController f55535a;

        e(PremiumContentController premiumContentController) {
            this.f55535a = premiumContentController;
        }

        public void onGlobalLayout() {
            int i11;
            MemberInfo memberInfo;
            Integer daysLeft;
            MemberInfo memberInfo2;
            this.f55535a.f55517c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            PremiumContentController premiumContentController = this.f55535a;
            MemberDetail memberDetail = (MemberDetail) premiumContentController.v().D().f();
            int i12 = 0;
            if (memberDetail == null || (memberInfo2 = memberDetail.getMemberInfo()) == null) {
                i11 = 0;
            } else {
                i11 = memberInfo2.getVipLevel();
            }
            MemberDetail memberDetail2 = (MemberDetail) this.f55535a.v().D().f();
            if (!(memberDetail2 == null || (memberInfo = memberDetail2.getMemberInfo()) == null || (daysLeft = memberInfo.getDaysLeft()) == null)) {
                i12 = daysLeft.intValue();
            }
            premiumContentController.u(i11, i12);
        }
    }

    /* compiled from: source */
    static final class f implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f55536a;

        f(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f55536a = function1;
        }

        public final Function a() {
            return this.f55536a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f55536a.invoke(obj);
        }
    }

    public PremiumContentController(y0 y0Var, u uVar, PremiumContentView premiumContentView, a aVar) {
        Intrinsics.h(y0Var, "viewModelStoreOwner");
        Intrinsics.h(uVar, "lifecycleOwner");
        Intrinsics.h(premiumContentView, "contentView");
        Intrinsics.h(aVar, "callbacks");
        this.f55515a = y0Var;
        this.f55516b = uVar;
        this.f55517c = premiumContentView;
        this.f55518d = aVar;
    }

    /* access modifiers changed from: private */
    public static final Unit A() {
        k.h("oneroom://com.community.oneroom/profile/user_center_labels_feedback", (String) null, 1, (Object) null);
        return Unit.f74408a;
    }

    private final void B() {
        v().u();
        v().x();
        v().O();
        t1 unused = k.d(v.a(this.f55516b), (CoroutineContext) null, (CoroutineStart) null, new PremiumContentController$loadInitialData$1(this, (Continuation<? super PremiumContentController$loadInitialData$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final MemberViewModel C(PremiumContentController premiumContentController) {
        return (MemberViewModel) new v0(premiumContentController.f55515a).a(MemberViewModel.class);
    }

    private final void D() {
        v().D().j(this.f55516b, new f(new d(this)));
        v().E().j(this.f55516b, new f(new e(this)));
        v().A().j(this.f55516b, new f(new f(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit E(PremiumContentController premiumContentController, MemberDetail memberDetail) {
        if (memberDetail != null) {
            premiumContentController.f55517c.setMemberDetail(memberDetail);
            premiumContentController.f55518d.h().invoke(memberDetail);
            premiumContentController.f55517c.getViewTreeObserver().addOnGlobalLayoutListener(new c(premiumContentController, memberDetail));
        } else {
            premiumContentController.f55518d.i().invoke();
            if (!m.f34545a.e()) {
                uh.b.f35468a.d(R$string.no_network_toast);
            } else {
                h.f33286a.k(R$string.failed_toast);
            }
        }
        premiumContentController.f55518d.g().invoke();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit F(PremiumContentController premiumContentController, MemberPriceData memberPriceData) {
        List<SkuPromotionItem> list;
        a.C0299a aVar = lg.a.f27369a;
        boolean z10 = premiumContentController.f55523i;
        a.C0299a.f(aVar, "liyang", "MemberGoods返回！promotionReady ->" + z10, false, 4, (Object) null);
        if (premiumContentController.f55523i) {
            SkuPromotionDto skuPromotionDto = premiumContentController.f55522h;
            if (skuPromotionDto != null) {
                list = skuPromotionDto.getItems();
            } else {
                list = null;
            }
            premiumContentController.s(memberPriceData, list);
        } else {
            premiumContentController.f55521g = memberPriceData;
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit G(PremiumContentController premiumContentController, AllMemberRightsData allMemberRightsData) {
        List<MemberFeatureData> list;
        List<MemberFeatureData> list2;
        RightsMapData rightsMap;
        FeatureRights basic;
        RightsMapData rightsMap2;
        FeatureRights pro;
        RightsMapData rightsMap3;
        FeatureRights features;
        PremiumContentView premiumContentView = premiumContentController.f55517c;
        List<MemberFeatureData> list3 = null;
        if (allMemberRightsData == null || (rightsMap3 = allMemberRightsData.getRightsMap()) == null || (features = rightsMap3.getFeatures()) == null) {
            list = null;
        } else {
            list = features.getRights();
        }
        premiumContentView.refreshFeaturesList(list);
        PremiumContentView premiumContentView2 = premiumContentController.f55517c;
        if (allMemberRightsData == null || (rightsMap2 = allMemberRightsData.getRightsMap()) == null || (pro = rightsMap2.getPro()) == null) {
            list2 = null;
        } else {
            list2 = pro.getRights();
        }
        premiumContentView2.setProFeatureData(list2);
        PremiumContentView premiumContentView3 = premiumContentController.f55517c;
        if (!(allMemberRightsData == null || (rightsMap = allMemberRightsData.getRightsMap()) == null || (basic = rightsMap.getBasic()) == null)) {
            list3 = basic.getRights();
        }
        premiumContentView3.setBasicFeatureData(list3);
        premiumContentController.f55518d.g().invoke();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final PromotionManager H() {
        return new PromotionManager();
    }

    /* access modifiers changed from: private */
    public final void J() {
        v().v();
    }

    private final void M() {
        MemberBasicDialog memberBasicDialog = new MemberBasicDialog();
        memberBasicDialog.F0(this.f55526l);
        memberBasicDialog.G0("member/memberdetail");
        memberBasicDialog.k0(this.f55525k, "MemberBasicDialog");
    }

    /* access modifiers changed from: private */
    public final void s(MemberPriceData memberPriceData, List list) {
        List list2;
        List list3;
        PremiumContentView premiumContentView = this.f55517c;
        if (memberPriceData == null || (list2 = memberPriceData.getProMembers()) == null) {
            list2 = new ArrayList();
        }
        if (memberPriceData == null || (list3 = memberPriceData.getBasicMember()) == null) {
            list3 = new ArrayList();
        }
        premiumContentView.setMemberGoodsData(list2, list3, list);
    }

    /* access modifiers changed from: private */
    public final void u(int i11, int i12) {
        boolean z10 = false;
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            z10 = iMemberApi.f();
        }
        if (i11 == 1 && i12 <= 7 && !this.f55527m && z10 && Intrinsics.c("video_detail/vip_banner", this.f55517c.getSceneId())) {
            this.f55527m = true;
            M();
        }
    }

    /* access modifiers changed from: private */
    public final MemberViewModel v() {
        return (MemberViewModel) this.f55519e.getValue();
    }

    /* access modifiers changed from: private */
    public final PromotionManager w() {
        return (PromotionManager) this.f55520f.getValue();
    }

    private final void x(Activity activity) {
        this.f55525k = activity;
        this.f55517c.setOnPurchaseListener(this.f55526l);
        this.f55517c.setOnBasicRenewClickListener(new a(this));
        this.f55517c.initMemberCard(activity);
        this.f55517c.setOnPromoCodeClickListener(new b(activity, this));
        this.f55517c.setOnFeedbackClickListener(new c());
    }

    /* access modifiers changed from: private */
    public static final Unit y(PremiumContentController premiumContentController) {
        premiumContentController.M();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit z(Activity activity, PremiumContentController premiumContentController) {
        MemberPromoCodeDialog.f55397f.a(new b(premiumContentController)).k0(activity, "MemberPromoCodeDialog");
        return Unit.f74408a;
    }

    public final void I() {
        v().w();
    }

    public final void K() {
        this.f55527m = false;
        this.f55517c.getViewTreeObserver().addOnGlobalLayoutListener(new e(this));
    }

    public final void L(boolean z10) {
        this.f55527m = z10;
    }

    public final void t(Activity activity) {
        Intrinsics.h(activity, "activity");
        if (!this.f55524j) {
            this.f55524j = true;
            x(activity);
            D();
            B();
        }
    }

    /* compiled from: source */
    public static final class d implements zm.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PremiumContentController f55534a;

        d(PremiumContentController premiumContentController) {
            this.f55534a = premiumContentController;
        }

        public void b() {
            this.f55534a.J();
        }

        public void a(Integer num, String str) {
        }
    }
}
