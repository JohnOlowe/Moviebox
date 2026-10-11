package com.transsion.member.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.core.view.GravityCompat;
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
import com.transsion.member.view.MemberBasicView;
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
import oh.h;
import wm.f;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J)\u0010\f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0016\u00101\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010,R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010,R\u001b\u00107\u001a\u0002038BX\u0002¢\u0006\f\n\u0004\b4\u0010 \u001a\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006C"}, d2 = {"Lcom/transsion/member/dialog/MemberBasicDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "initView", "D0", "Lcom/transsion/memberapi/MemberPriceData;", "data", "", "Lcom/transsion/memberapi/SkuPromotionItem;", "promotionItems", "x0", "(Lcom/transsion/memberapi/MemberPriceData;Ljava/util/List;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lzm/f;", "listener", "F0", "(Lzm/f;)V", "", "sceneId", "G0", "(Ljava/lang/String;)V", "Lcom/transsion/member/MemberViewModel;", "c", "Lkotlin/Lazy;", "y0", "()Lcom/transsion/member/MemberViewModel;", "memberViewModel", "Lwm/f;", "d", "Lwm/f;", "bind", "e", "Lzm/f;", "onPurchaseListener", "f", "Ljava/lang/String;", "pageName", "g", "traceId", "h", "subjectId", "i", "Lcom/transsion/member/promotion/PromotionManager;", "j", "z0", "()Lcom/transsion/member/promotion/PromotionManager;", "promotionManager", "k", "Lcom/transsion/memberapi/MemberPriceData;", "pendingGoodsData", "Lcom/transsion/memberapi/SkuPromotionDto;", "l", "Lcom/transsion/memberapi/SkuPromotionDto;", "pendingSkuPromotionDto", "", "m", "Z", "promotionReady", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class MemberBasicDialog extends BaseDialog {

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f55358c;

    /* renamed from: d  reason: collision with root package name */
    private f f55359d;

    /* renamed from: e  reason: collision with root package name */
    private zm.f f55360e;

    /* renamed from: f  reason: collision with root package name */
    private String f55361f = "";

    /* renamed from: g  reason: collision with root package name */
    private String f55362g = "";

    /* renamed from: h  reason: collision with root package name */
    private String f55363h = "";

    /* renamed from: i  reason: collision with root package name */
    private String f55364i = "";

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f55365j = LazyKt.b(new e());
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public MemberPriceData f55366k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public SkuPromotionDto f55367l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public volatile boolean f55368m;

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f55369a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f55369a = function1;
        }

        public final Function a() {
            return this.f55369a;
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
            this.f55369a.invoke(obj);
        }
    }

    public MemberBasicDialog() {
        super(R$layout.dialog_member_basic_layout);
        MemberBasicDialog$special$$inlined$viewModels$default$1 memberBasicDialog$special$$inlined$viewModels$default$1 = new MemberBasicDialog$special$$inlined$viewModels$default$1(this);
        this.f55358c = FragmentViewModelLazyKt.a(this, Reflection.b(MemberViewModel.class), new MemberBasicDialog$special$$inlined$viewModels$default$2(memberBasicDialog$special$$inlined$viewModels$default$1), new MemberBasicDialog$special$$inlined$viewModels$default$3(memberBasicDialog$special$$inlined$viewModels$default$1, this));
    }

    /* access modifiers changed from: private */
    public static final Unit A0(MemberBasicDialog memberBasicDialog, MemberPriceData memberPriceData) {
        List<SkuPromotionItem> list;
        if (memberBasicDialog.f55368m) {
            SkuPromotionDto skuPromotionDto = memberBasicDialog.f55367l;
            if (skuPromotionDto != null) {
                list = skuPromotionDto.getItems();
            } else {
                list = null;
            }
            memberBasicDialog.x0(memberPriceData, list);
        } else {
            memberBasicDialog.f55366k = memberPriceData;
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit B0(f fVar, AllMemberRightsData allMemberRightsData) {
        RightsMapData rightsMap;
        FeatureRights basic;
        List<MemberFeatureData> rights;
        if (!(allMemberRightsData == null || (rightsMap = allMemberRightsData.getRightsMap()) == null || (basic = rightsMap.getBasic()) == null || (rights = basic.getRights()) == null)) {
            fVar.f64054d.setFeatureData(rights);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit C0(MemberBasicDialog memberBasicDialog, View view) {
        Intrinsics.h(view, "it");
        memberBasicDialog.dismissAllowingStateLoss();
        return Unit.f74408a;
    }

    private final void D0() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new MemberBasicDialog$loadPromotionConcurrently$1(this, (Continuation<? super MemberBasicDialog$loadPromotionConcurrently$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final PromotionManager E0() {
        return new PromotionManager();
    }

    private final void initView() {
        f fVar = this.f55359d;
        if (fVar != null) {
            fVar.f64054d.setModuleName("basic_semi");
            fVar.f64054d.setSceneId(this.f55364i);
            MemberBasicView.init$default(fVar.f64054d, (Function0) null, (Function0) null, (MemberSource) null, (Function2) null, 15, (Object) null);
            zm.f fVar2 = this.f55360e;
            if (fVar2 != null) {
                MemberBasicView memberBasicView = fVar.f64054d;
                Intrinsics.e(fVar2);
                memberBasicView.setOnPurchaseListener(fVar2);
            }
            if (getActivity() != null) {
                MemberBasicView memberBasicView2 = fVar.f64054d;
                FragmentActivity requireActivity = requireActivity();
                Intrinsics.g(requireActivity, "requireActivity(...)");
                memberBasicView2.setActivity(requireActivity);
            }
            y0().x();
            y0().u();
            y0().E().j(this, new a(new f(this)));
            y0().A().j(this, new a(new g(fVar)));
            ImageView imageView = fVar.f64052b;
            Intrinsics.g(imageView, "ivMemberClose");
            c.c(imageView, 0, new h(this), 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void x0(MemberPriceData memberPriceData, List list) {
        MemberBasicView memberBasicView;
        List list2;
        f fVar = this.f55359d;
        if (fVar != null && (memberBasicView = fVar.f64054d) != null) {
            if (memberPriceData == null || (list2 = memberPriceData.getBasicMember()) == null) {
                list2 = new ArrayList();
            }
            memberBasicView.setMemberGoodsData(list2, list);
        }
    }

    private final MemberViewModel y0() {
        return (MemberViewModel) this.f55358c.getValue();
    }

    /* access modifiers changed from: private */
    public final PromotionManager z0() {
        return (PromotionManager) this.f55365j.getValue();
    }

    public final void F0(zm.f fVar) {
        this.f55360e = fVar;
    }

    public final void G0(String str) {
        Intrinsics.h(str, "sceneId");
        this.f55364i = str;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.center_DialogStyle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        boolean z10;
        int i11;
        int i12;
        int i13;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            if (requireActivity().getRequestedOrientation() == 6) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                h hVar = h.f34729a;
                Context context = window.getContext();
                Intrinsics.g(context, "getContext(...)");
                i11 = hVar.e(context) / 2;
            } else {
                i11 = -1;
            }
            if (z10) {
                h hVar2 = h.f34729a;
                Context context2 = window.getContext();
                Intrinsics.g(context2, "getContext(...)");
                i12 = hVar2.c(context2);
            } else {
                i12 = -2;
            }
            window.setLayout(i11, i12);
            if (z10) {
                i13 = GravityCompat.END;
            } else {
                i13 = 80;
            }
            window.setGravity(i13);
            window.setBackgroundDrawable(new ColorDrawable(0));
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.7f;
            window.setAttributes(attributes);
            window.addFlags(2);
        }
        this.f55359d = f.a(view);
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
