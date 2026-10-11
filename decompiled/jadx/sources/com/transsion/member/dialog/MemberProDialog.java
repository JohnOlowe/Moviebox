package com.transsion.member.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.MemberViewModel;
import com.transsion.member.R$layout;
import com.transsion.member.promotion.PromotionManager;
import com.transsion.member.view.MemberProView;
import com.transsion.memberapi.AllMemberRightsData;
import com.transsion.memberapi.FeatureRights;
import com.transsion.memberapi.MemberFeatureData;
import com.transsion.memberapi.MemberPriceData;
import com.transsion.memberapi.MemberSource;
import com.transsion.memberapi.RightsMapData;
import com.transsion.memberapi.SkuPromotionDto;
import com.transsion.memberapi.SkuPromotionItem;
import java.util.ArrayList;
import java.util.List;
import jg.c;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import wm.i;
import zm.f;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J)\u0010\f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010\u001dJ\u0015\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001a¢\u0006\u0004\b!\u0010\u001dJ\u0015\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u001a¢\u0006\u0004\b#\u0010\u001dR\u001b\u0010)\u001a\u00020$8BX\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010\u001e\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00102R\u0016\u0010 \u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0016\u0010\"\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00102R\u001b\u0010:\u001a\u0002068BX\u0002¢\u0006\f\n\u0004\b7\u0010&\u001a\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lcom/transsion/member/dialog/MemberProDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "initView", "D0", "Lcom/transsion/memberapi/MemberPriceData;", "data", "", "Lcom/transsion/memberapi/SkuPromotionItem;", "promotionItems", "x0", "(Lcom/transsion/memberapi/MemberPriceData;Ljava/util/List;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lzm/f;", "listener", "F0", "(Lzm/f;)V", "", "pageName", "G0", "(Ljava/lang/String;)V", "traceId", "J0", "subjectId", "I0", "sceneId", "H0", "Lcom/transsion/member/MemberViewModel;", "c", "Lkotlin/Lazy;", "y0", "()Lcom/transsion/member/MemberViewModel;", "memberViewModel", "Lwm/i;", "d", "Lwm/i;", "bind", "e", "Lzm/f;", "onPurchaseListener", "f", "Ljava/lang/String;", "g", "h", "i", "Lcom/transsion/member/promotion/PromotionManager;", "j", "z0", "()Lcom/transsion/member/promotion/PromotionManager;", "promotionManager", "k", "Lcom/transsion/memberapi/MemberPriceData;", "pendingGoodsData", "Lcom/transsion/memberapi/SkuPromotionDto;", "l", "Lcom/transsion/memberapi/SkuPromotionDto;", "pendingSkuPromotionDto", "", "m", "Z", "promotionReady", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class MemberProDialog extends BaseDialog {

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f55385c;

    /* renamed from: d  reason: collision with root package name */
    private i f55386d;

    /* renamed from: e  reason: collision with root package name */
    private f f55387e;

    /* renamed from: f  reason: collision with root package name */
    private String f55388f = "";

    /* renamed from: g  reason: collision with root package name */
    private String f55389g = "";

    /* renamed from: h  reason: collision with root package name */
    private String f55390h = "";

    /* renamed from: i  reason: collision with root package name */
    private String f55391i = "";

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f55392j = LazyKt.b(new n());
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public MemberPriceData f55393k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public SkuPromotionDto f55394l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public volatile boolean f55395m;

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f55396a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f55396a = function1;
        }

        public final Function a() {
            return this.f55396a;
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
            this.f55396a.invoke(obj);
        }
    }

    public MemberProDialog() {
        super(R$layout.dialog_member_pro_layout);
        MemberProDialog$special$$inlined$viewModels$default$1 memberProDialog$special$$inlined$viewModels$default$1 = new MemberProDialog$special$$inlined$viewModels$default$1(this);
        this.f55385c = FragmentViewModelLazyKt.a(this, Reflection.b(MemberViewModel.class), new MemberProDialog$special$$inlined$viewModels$default$2(memberProDialog$special$$inlined$viewModels$default$1), new MemberProDialog$special$$inlined$viewModels$default$3(memberProDialog$special$$inlined$viewModels$default$1, this));
    }

    /* access modifiers changed from: private */
    public static final Unit A0(MemberProDialog memberProDialog, MemberPriceData memberPriceData) {
        List<SkuPromotionItem> list;
        if (memberProDialog.f55395m) {
            SkuPromotionDto skuPromotionDto = memberProDialog.f55394l;
            if (skuPromotionDto != null) {
                list = skuPromotionDto.getItems();
            } else {
                list = null;
            }
            memberProDialog.x0(memberPriceData, list);
        } else {
            memberProDialog.f55393k = memberPriceData;
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit B0(i iVar, AllMemberRightsData allMemberRightsData) {
        RightsMapData rightsMap;
        FeatureRights pro;
        List<MemberFeatureData> rights;
        if (!(allMemberRightsData == null || (rightsMap = allMemberRightsData.getRightsMap()) == null || (pro = rightsMap.getPro()) == null || (rights = pro.getRights()) == null)) {
            iVar.f64075d.setFeatureData(rights);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit C0(MemberProDialog memberProDialog, View view) {
        Intrinsics.h(view, "it");
        memberProDialog.dismissAllowingStateLoss();
        return Unit.f74408a;
    }

    private final void D0() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new MemberProDialog$loadPromotionConcurrently$1(this, (Continuation<? super MemberProDialog$loadPromotionConcurrently$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final PromotionManager E0() {
        return new PromotionManager();
    }

    private final void initView() {
        i iVar = this.f55386d;
        if (iVar != null) {
            MemberProView.init$default(iVar.f64075d, (Function0) null, (Function0) null, (MemberSource) null, (Function2) null, 15, (Object) null);
            iVar.f64075d.setSubjectId(this.f55390h);
            iVar.f64075d.setPageName(this.f55388f);
            iVar.f64075d.setTraceId(this.f55389g);
            iVar.f64075d.setSceneId(this.f55391i);
            iVar.f64075d.setModuleName("pro_semi");
            f fVar = this.f55387e;
            if (fVar != null) {
                MemberProView memberProView = iVar.f64075d;
                Intrinsics.e(fVar);
                memberProView.setOnPurchaseListener(fVar);
            }
            if (getActivity() != null) {
                MemberProView memberProView2 = iVar.f64075d;
                FragmentActivity requireActivity = requireActivity();
                Intrinsics.g(requireActivity, "requireActivity(...)");
                memberProView2.setActivity(requireActivity);
            }
            y0().x();
            y0().u();
            y0().E().j(this, new a(new o(this)));
            y0().A().j(this, new a(new p(iVar)));
            ImageView imageView = iVar.f64073b;
            Intrinsics.g(imageView, "ivMemberClose");
            c.c(imageView, 0, new q(this), 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void x0(MemberPriceData memberPriceData, List list) {
        MemberProView memberProView;
        List list2;
        i iVar = this.f55386d;
        if (iVar != null && (memberProView = iVar.f64075d) != null) {
            if (memberPriceData == null || (list2 = memberPriceData.getProMembers()) == null) {
                list2 = new ArrayList();
            }
            memberProView.setMemberGoodsData(list2, list);
        }
    }

    private final MemberViewModel y0() {
        return (MemberViewModel) this.f55385c.getValue();
    }

    /* access modifiers changed from: private */
    public final PromotionManager z0() {
        return (PromotionManager) this.f55392j.getValue();
    }

    public final void F0(f fVar) {
        this.f55387e = fVar;
    }

    public final void G0(String str) {
        Intrinsics.h(str, "pageName");
        this.f55388f = str;
    }

    public final void H0(String str) {
        Intrinsics.h(str, "sceneId");
        this.f55391i = str;
    }

    public final void I0(String str) {
        Intrinsics.h(str, "subjectId");
        this.f55390h = str;
    }

    public final void J0(String str) {
        Intrinsics.h(str, "traceId");
        this.f55389g = str;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.center_DialogStyle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.7f;
            window.setAttributes(attributes);
            window.addFlags(2);
        }
        this.f55386d = i.a(view);
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCancelable(true);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setCanceledOnTouchOutside(false);
        }
        y0().O();
        D0();
        initView();
    }
}
