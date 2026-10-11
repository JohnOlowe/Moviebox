/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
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
import com.transsion.member.dialog.MemberBasicDialog$a;
import com.transsion.member.dialog.MemberBasicDialog$loadPromotionConcurrently$1;
import com.transsion.member.dialog.MemberBasicDialog$special$$inlined$viewModels$default$1;
import com.transsion.member.dialog.MemberBasicDialog$special$$inlined$viewModels$default$2;
import com.transsion.member.dialog.MemberBasicDialog$special$$inlined$viewModels$default$3;
import com.transsion.member.dialog.e;
import com.transsion.member.dialog.f;
import com.transsion.member.dialog.g;
import com.transsion.member.dialog.h;
import com.transsion.member.promotion.PromotionManager;
import com.transsion.member.view.MemberBasicView;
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

public final class MemberBasicDialog
extends BaseDialog {
    private final Lazy c;
    private wm.f d;
    private zm.f e;
    private String f;
    private String g;
    private String h;
    private String i;
    private final Lazy j;
    private MemberPriceData k;
    private SkuPromotionDto l;
    private volatile boolean m;

    public MemberBasicDialog() {
        int n8 = R$layout.dialog_member_basic_layout;
        super(n8);
        Object object = new MemberBasicDialog$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(MemberViewModel.class);
        MemberBasicDialog$special$$inlined$viewModels$default$2 memberBasicDialog$special$$inlined$viewModels$default$2 = new MemberBasicDialog$special$$inlined$viewModels$default$2((Function0)object);
        MemberBasicDialog$special$$inlined$viewModels$default$3 memberBasicDialog$special$$inlined$viewModels$default$3 = new MemberBasicDialog$special$$inlined$viewModels$default$3((Function0)object, this);
        this.c = object = FragmentViewModelLazyKt.a(this, kClass, memberBasicDialog$special$$inlined$viewModels$default$2, memberBasicDialog$special$$inlined$viewModels$default$3);
        this.f = object = "";
        this.g = object;
        this.h = object;
        this.i = object;
        object = new e();
        this.j = object = LazyKt.b((Function0)object);
    }

    private static final Unit A0(MemberBasicDialog memberBasicDialog, MemberPriceData memberPriceData) {
        boolean bl = memberBasicDialog.m;
        if (bl) {
            Object object = memberBasicDialog.l;
            if (object != null) {
                object = ((SkuPromotionDto)object).getItems();
            } else {
                bl = false;
                object = null;
            }
            memberBasicDialog.x0(memberPriceData, (List)object);
        } else {
            memberBasicDialog.k = memberPriceData;
        }
        return Unit.a;
    }

    private static final Unit B0(wm.f object, AllMemberRightsData object2) {
        if (object2 != null && (object2 = ((AllMemberRightsData)object2).getRightsMap()) != null && (object2 = ((RightsMapData)object2).getBasic()) != null && (object2 = ((FeatureRights)object2).getRights()) != null) {
            object = ((wm.f)object).d;
            ((MemberBasicView)object).setFeatureData((List)object2);
        }
        return Unit.a;
    }

    private static final Unit C0(MemberBasicDialog memberBasicDialog, View view) {
        Intrinsics.h(view, "it");
        memberBasicDialog.dismissAllowingStateLoss();
        return Unit.a;
    }

    private final void D0() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        MemberBasicDialog$loadPromotionConcurrently$1 memberBasicDialog$loadPromotionConcurrently$1 = new MemberBasicDialog$loadPromotionConcurrently$1(this, null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, memberBasicDialog$loadPromotionConcurrently$1, 3, null);
    }

    private static final PromotionManager E0() {
        PromotionManager promotionManager = new PromotionManager();
        return promotionManager;
    }

    private final void initView() {
        Object object = this.d;
        if (object != null) {
            ((wm.f)object).d.setModuleName("basic_semi");
            Object object2 = ((wm.f)object).d;
            Object object3 = this.i;
            ((MemberBasicView)object2).setSceneId((String)object3);
            Object object4 = ((wm.f)object).d;
            int n8 = 15;
            ImageView imageView = null;
            h h9 = null;
            MemberBasicView.init$default((MemberBasicView)object4, null, null, null, null, n8, null);
            object2 = this.e;
            if (object2 != null) {
                object3 = ((wm.f)object).d;
                Intrinsics.e(object2);
                ((MemberBasicView)object3).setOnPurchaseListener((zm.f)object2);
            }
            if ((object2 = this.getActivity()) != null) {
                object2 = ((wm.f)object).d;
                object3 = this.requireActivity();
                object4 = "requireActivity(...)";
                Intrinsics.g(object3, (String)object4);
                ((MemberBasicView)object2).setActivity((Activity)object3);
            }
            this.y0().x();
            this.y0().u();
            object2 = this.y0().E();
            object3 = new f(this);
            object4 = new MemberBasicDialog$a((Function1)object3);
            ((LiveData)object2).j(this, (c0)object4);
            object2 = this.y0().A();
            object3 = new g((wm.f)object);
            object4 = new MemberBasicDialog$a((Function1)object3);
            ((LiveData)object2).j(this, (c0)object4);
            imageView = ((wm.f)object).b;
            object = "ivMemberClose";
            Intrinsics.g(imageView, (String)object);
            h9 = new h(this);
            n8 = 1;
            long l8 = 0L;
            jg.c.c(imageView, l8, h9, n8, null);
        }
    }

    public static /* synthetic */ PromotionManager n0() {
        return MemberBasicDialog.E0();
    }

    public static /* synthetic */ Unit o0(MemberBasicDialog memberBasicDialog, MemberPriceData memberPriceData) {
        return MemberBasicDialog.A0(memberBasicDialog, memberPriceData);
    }

    public static /* synthetic */ Unit p0(MemberBasicDialog memberBasicDialog, View view) {
        return MemberBasicDialog.C0(memberBasicDialog, view);
    }

    public static /* synthetic */ Unit q0(wm.f f9, AllMemberRightsData allMemberRightsData) {
        return MemberBasicDialog.B0(f9, allMemberRightsData);
    }

    public static final /* synthetic */ void r0(MemberBasicDialog memberBasicDialog, MemberPriceData memberPriceData, List list2) {
        memberBasicDialog.x0(memberPriceData, list2);
    }

    public static final /* synthetic */ MemberPriceData s0(MemberBasicDialog memberBasicDialog) {
        return memberBasicDialog.k;
    }

    public static final /* synthetic */ SkuPromotionDto t0(MemberBasicDialog memberBasicDialog) {
        return memberBasicDialog.l;
    }

    public static final /* synthetic */ PromotionManager u0(MemberBasicDialog memberBasicDialog) {
        return memberBasicDialog.z0();
    }

    public static final /* synthetic */ void v0(MemberBasicDialog memberBasicDialog, SkuPromotionDto skuPromotionDto) {
        memberBasicDialog.l = skuPromotionDto;
    }

    public static final /* synthetic */ void w0(MemberBasicDialog memberBasicDialog, boolean bl) {
        memberBasicDialog.m = bl;
    }

    private final void x0(MemberPriceData arrayList, List list2) {
        Object object = this.d;
        if (object != null && (object = ((wm.f)object).d) != null) {
            if (arrayList == null || (arrayList = ((MemberPriceData)((Object)arrayList)).getBasicMember()) == null) {
                arrayList = new ArrayList();
            }
            ((MemberBasicView)object).setMemberGoodsData(arrayList, list2);
        }
    }

    private final MemberViewModel y0() {
        return (MemberViewModel)this.c.getValue();
    }

    private final PromotionManager z0() {
        return (PromotionManager)this.j.getValue();
    }

    public final void F0(zm.f f9) {
        this.e = f9;
    }

    public final void G0(String string2) {
        Intrinsics.h(string2, "sceneId");
        this.i = string2;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.center_DialogStyle;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getDialog();
        int n8 = 1;
        if (object2 != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            float f9;
            int n9;
            int n10;
            Object object3;
            int n11;
            Object object4 = this.requireActivity();
            int n12 = ((Activity)object4).getRequestedOrientation();
            if (n12 == (n11 = 6)) {
                n12 = n8;
            } else {
                n12 = 0;
                object4 = null;
            }
            n11 = 2;
            String string3 = "getContext(...)";
            if (n12 != 0) {
                oh.h h9 = oh.h.a;
                object3 = ((Window)object2).getContext();
                Intrinsics.g(object3, string3);
                n10 = h9.e((Context)object3) / n11;
            } else {
                n10 = -1;
            }
            if (n12 != 0) {
                object3 = oh.h.a;
                Context context = ((Window)object2).getContext();
                Intrinsics.g(context, string3);
                n9 = ((oh.h)object3).c(context);
            } else {
                n9 = -2;
                f9 = 0.0f / 0.0f;
            }
            ((Window)object2).setLayout(n10, n9);
            n12 = n12 != 0 ? 0x800005 : 80;
            ((Window)object2).setGravity(n12);
            object4 = new ColorDrawable(0);
            ((Window)object2).setBackgroundDrawable((Drawable)object4);
            object4 = ((Window)object2).getAttributes();
            n9 = 0x3F333333;
            ((WindowManager.LayoutParams)object4).dimAmount = f9 = 0.7f;
            ((Window)object2).setAttributes((WindowManager.LayoutParams)object4);
            ((Window)object2).addFlags(n11);
        }
        this.d = object = wm.f.a((View)object);
        object = this.getDialog();
        if (object != null) {
            ((Dialog)object).setCancelable(n8 != 0);
        }
        if ((object = this.getDialog()) != null) {
            ((Dialog)object).setCanceledOnTouchOutside(false);
        }
        this.y0().O();
        this.D0();
        this.initView();
    }
}

