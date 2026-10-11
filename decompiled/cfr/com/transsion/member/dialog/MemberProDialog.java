/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.MemberViewModel;
import com.transsion.member.R$layout;
import com.transsion.member.dialog.MemberProDialog$a;
import com.transsion.member.dialog.MemberProDialog$loadPromotionConcurrently$1;
import com.transsion.member.dialog.MemberProDialog$special$$inlined$viewModels$default$1;
import com.transsion.member.dialog.MemberProDialog$special$$inlined$viewModels$default$2;
import com.transsion.member.dialog.MemberProDialog$special$$inlined$viewModels$default$3;
import com.transsion.member.dialog.n;
import com.transsion.member.dialog.o;
import com.transsion.member.dialog.p;
import com.transsion.member.dialog.q;
import com.transsion.member.promotion.PromotionManager;
import com.transsion.member.view.MemberProView;
import com.transsion.memberapi.AllMemberRightsData;
import com.transsion.memberapi.FeatureRights;
import com.transsion.memberapi.MemberPriceData;
import com.transsion.memberapi.RightsMapData;
import com.transsion.memberapi.SkuPromotionDto;
import java.util.ArrayList;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.i;
import zm.f;

public final class MemberProDialog
extends BaseDialog {
    private final Lazy c;
    private wm.i d;
    private f e;
    private String f;
    private String g;
    private String h;
    private String i;
    private final Lazy j;
    private MemberPriceData k;
    private SkuPromotionDto l;
    private volatile boolean m;

    public MemberProDialog() {
        int n8 = R$layout.dialog_member_pro_layout;
        super(n8);
        Object object = new MemberProDialog$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(MemberViewModel.class);
        MemberProDialog$special$$inlined$viewModels$default$2 memberProDialog$special$$inlined$viewModels$default$2 = new MemberProDialog$special$$inlined$viewModels$default$2((Function0)object);
        MemberProDialog$special$$inlined$viewModels$default$3 memberProDialog$special$$inlined$viewModels$default$3 = new MemberProDialog$special$$inlined$viewModels$default$3((Function0)object, this);
        this.c = object = FragmentViewModelLazyKt.a(this, kClass, memberProDialog$special$$inlined$viewModels$default$2, memberProDialog$special$$inlined$viewModels$default$3);
        this.f = object = "";
        this.g = object;
        this.h = object;
        this.i = object;
        object = new n();
        this.j = object = LazyKt.b((Function0)object);
    }

    private static final Unit A0(MemberProDialog memberProDialog, MemberPriceData memberPriceData) {
        boolean bl = memberProDialog.m;
        if (bl) {
            Object object = memberProDialog.l;
            if (object != null) {
                object = ((SkuPromotionDto)object).getItems();
            } else {
                bl = false;
                object = null;
            }
            memberProDialog.x0(memberPriceData, (List)object);
        } else {
            memberProDialog.k = memberPriceData;
        }
        return Unit.a;
    }

    private static final Unit B0(wm.i object, AllMemberRightsData object2) {
        if (object2 != null && (object2 = ((AllMemberRightsData)object2).getRightsMap()) != null && (object2 = ((RightsMapData)object2).getPro()) != null && (object2 = ((FeatureRights)object2).getRights()) != null) {
            object = ((wm.i)object).d;
            ((MemberProView)object).setFeatureData((List)object2);
        }
        return Unit.a;
    }

    private static final Unit C0(MemberProDialog memberProDialog, View view) {
        Intrinsics.h(view, "it");
        memberProDialog.dismissAllowingStateLoss();
        return Unit.a;
    }

    private final void D0() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        MemberProDialog$loadPromotionConcurrently$1 memberProDialog$loadPromotionConcurrently$1 = new MemberProDialog$loadPromotionConcurrently$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, memberProDialog$loadPromotionConcurrently$1, 3, null);
    }

    private static final PromotionManager E0() {
        PromotionManager promotionManager = new PromotionManager();
        return promotionManager;
    }

    private final void initView() {
        Object object = this.d;
        if (object != null) {
            Object object2 = ((wm.i)object).d;
            int n8 = 15;
            q q8 = null;
            Object object3 = null;
            ImageView imageView = null;
            MemberProView.init$default((MemberProView)object2, null, null, null, null, n8, null);
            object2 = ((wm.i)object).d;
            Object object4 = this.h;
            ((MemberProView)object2).setSubjectId((String)object4);
            object2 = ((wm.i)object).d;
            object4 = this.f;
            ((MemberProView)object2).setPageName((String)object4);
            object2 = ((wm.i)object).d;
            object4 = this.g;
            ((MemberProView)object2).setTraceId((String)object4);
            object2 = ((wm.i)object).d;
            object4 = this.i;
            ((MemberProView)object2).setSceneId((String)object4);
            object2 = ((wm.i)object).d;
            object4 = "pro_semi";
            ((MemberProView)object2).setModuleName((String)object4);
            object2 = this.e;
            if (object2 != null) {
                object4 = ((wm.i)object).d;
                Intrinsics.e(object2);
                ((MemberProView)object4).setOnPurchaseListener((f)object2);
            }
            if ((object2 = this.getActivity()) != null) {
                object2 = ((wm.i)object).d;
                object4 = this.requireActivity();
                object3 = "requireActivity(...)";
                Intrinsics.g(object4, (String)object3);
                ((MemberProView)object2).setActivity((Activity)object4);
            }
            this.y0().x();
            this.y0().u();
            object2 = this.y0().E();
            object4 = new o(this);
            object3 = new MemberProDialog$a((Function1)object4);
            ((LiveData)object2).j(this, (c0)object3);
            object2 = this.y0().A();
            object4 = new p((wm.i)object);
            object3 = new MemberProDialog$a((Function1)object4);
            ((LiveData)object2).j(this, (c0)object3);
            imageView = ((wm.i)object).b;
            object = "ivMemberClose";
            Intrinsics.g(imageView, (String)object);
            q8 = new q(this);
            int n9 = 1;
            long l8 = 0L;
            jg.c.c(imageView, l8, q8, n9, null);
        }
    }

    public static /* synthetic */ Unit n0(wm.i i8, AllMemberRightsData allMemberRightsData) {
        return MemberProDialog.B0(i8, allMemberRightsData);
    }

    public static /* synthetic */ PromotionManager o0() {
        return MemberProDialog.E0();
    }

    public static /* synthetic */ Unit p0(MemberProDialog memberProDialog, MemberPriceData memberPriceData) {
        return MemberProDialog.A0(memberProDialog, memberPriceData);
    }

    public static /* synthetic */ Unit q0(MemberProDialog memberProDialog, View view) {
        return MemberProDialog.C0(memberProDialog, view);
    }

    public static final /* synthetic */ void r0(MemberProDialog memberProDialog, MemberPriceData memberPriceData, List list2) {
        memberProDialog.x0(memberPriceData, list2);
    }

    public static final /* synthetic */ MemberPriceData s0(MemberProDialog memberProDialog) {
        return memberProDialog.k;
    }

    public static final /* synthetic */ SkuPromotionDto t0(MemberProDialog memberProDialog) {
        return memberProDialog.l;
    }

    public static final /* synthetic */ PromotionManager u0(MemberProDialog memberProDialog) {
        return memberProDialog.z0();
    }

    public static final /* synthetic */ void v0(MemberProDialog memberProDialog, SkuPromotionDto skuPromotionDto) {
        memberProDialog.l = skuPromotionDto;
    }

    public static final /* synthetic */ void w0(MemberProDialog memberProDialog, boolean bl) {
        memberProDialog.m = bl;
    }

    private final void x0(MemberPriceData arrayList, List list2) {
        Object object = this.d;
        if (object != null && (object = ((wm.i)object).d) != null) {
            if (arrayList == null || (arrayList = ((MemberPriceData)((Object)arrayList)).getProMembers()) == null) {
                arrayList = new ArrayList();
            }
            ((MemberProView)object).setMemberGoodsData(arrayList, list2);
        }
    }

    private final MemberViewModel y0() {
        return (MemberViewModel)this.c.getValue();
    }

    private final PromotionManager z0() {
        return (PromotionManager)this.j.getValue();
    }

    public final void F0(f f9) {
        this.e = f9;
    }

    public final void G0(String string2) {
        Intrinsics.h(string2, "pageName");
        this.f = string2;
    }

    public final void H0(String string2) {
        Intrinsics.h(string2, "sceneId");
        this.i = string2;
    }

    public final void I0(String string2) {
        Intrinsics.h(string2, "subjectId");
        this.h = string2;
    }

    public final void J0(String string2) {
        Intrinsics.h(string2, "traceId");
        this.g = string2;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.center_DialogStyle;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getDialog();
        if (object2 != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            float f9;
            ((Window)object2).setLayout(-1, -2);
            ((Window)object2).setGravity(80);
            Object object3 = new ColorDrawable(0);
            ((Window)object2).setBackgroundDrawable((Drawable)object3);
            object3 = ((Window)object2).getAttributes();
            ((WindowManager.LayoutParams)object3).dimAmount = f9 = 0.7f;
            ((Window)object2).setAttributes((WindowManager.LayoutParams)object3);
            int n8 = 2;
            ((Window)object2).addFlags(n8);
        }
        this.d = object = wm.i.a((View)object);
        object = this.getDialog();
        if (object != null) {
            boolean bl = true;
            ((Dialog)object).setCancelable(bl);
        }
        if ((object = this.getDialog()) != null) {
            ((Dialog)object).setCanceledOnTouchOutside(false);
        }
        this.y0().O();
        this.D0();
        this.initView();
    }
}

