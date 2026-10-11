/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.a0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.BaseRequestOptions;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.R$layout;
import com.transsion.member.R$mipmap;
import com.transsion.member.R$string;
import com.transsion.member.a;
import com.transsion.member.dialog.ClaimMemberDialog$onStart$1;
import com.transsion.member.dialog.ClaimMemberDialog$onStart$2;
import com.transsion.member.dialog.b;
import com.transsion.member.dialog.c;
import com.transsion.member.dialog.d;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IMemberApi$a;
import com.transsion.memberapi.MemberTaskItem;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.flow.i1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import kotlinx.coroutines.y0;
import wm.h;

public final class ClaimMemberDialog
extends BaseDialog {
    private MemberTaskItem c;
    private int d;
    private final long e;
    private t1 f;
    private t1 g;

    public ClaimMemberDialog() {
        int n8 = R$layout.dialog_member_claim_layout;
        super(n8);
        this.d = n8 = a0.a(50.0f);
        this.e = 3500L;
    }

    public static /* synthetic */ void n0(ClaimMemberDialog claimMemberDialog, View view) {
        ClaimMemberDialog.v0(claimMemberDialog, view);
    }

    public static /* synthetic */ void o0(ClaimMemberDialog claimMemberDialog, View view) {
        ClaimMemberDialog.u0(claimMemberDialog, view);
    }

    public static /* synthetic */ Unit p0(ClaimMemberDialog claimMemberDialog) {
        return ClaimMemberDialog.w0(claimMemberDialog);
    }

    public static final /* synthetic */ long q0(ClaimMemberDialog claimMemberDialog) {
        return claimMemberDialog.e;
    }

    private final void t0(View object) {
        object = h.a((View)object);
        Intrinsics.g(object, "bind(...)");
        Object object2 = ((h)object).d;
        Object object3 = new b(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((h)object).b;
        object3 = new c(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = this.c;
        if (object2 != null) {
            object3 = ((h)object).g;
            String string2 = ((MemberTaskItem)object2).getTitle();
            String string3 = "";
            if (string2 == null) {
                string2 = string3;
            }
            ((TextView)object3).setText(string2);
            object3 = ((h)object).f;
            string2 = ((MemberTaskItem)object2).getSubTitle();
            if (string2 != null) {
                string3 = string2;
            }
            ((TextView)object3).setText(string3);
            object3 = ((h)object).b;
            string2 = ((MemberTaskItem)object2).getButtonName();
            if (string2 == null) {
                int n8 = R$string.member_claim_now;
                string2 = this.getString(n8);
                string3 = "getString(...)";
                Intrinsics.g(string2, string3);
            }
            ((TextView)object3).setText(string2);
            object3 = Glide.with(this.requireContext());
            object2 = ((MemberTaskItem)object2).getIcon();
            object2 = ((RequestManager)object3).load((String)object2);
            int n9 = R$mipmap.ic_premium_mask;
            object2 = (RequestBuilder)((BaseRequestOptions)object2).placeholder(n9);
            n9 = R$mipmap.ic_premium_mask;
            object2 = (RequestBuilder)((BaseRequestOptions)object2).error(n9);
            object = ((h)object).e;
            ((RequestBuilder)object2).into((ImageView)object);
        }
    }

    private static final void u0(ClaimMemberDialog claimMemberDialog, View view) {
        claimMemberDialog.r0();
    }

    private static final void v0(ClaimMemberDialog claimMemberDialog, View object) {
        object = new Object[]{};
        Class<IMemberApi> clazz = IMemberApi.class;
        if ((object = (IMemberApi)TheRouter.d(clazz, object)) != null) {
            clazz = new d(claimMemberDialog);
            int n8 = 1;
            IMemberApi$a.b((IMemberApi)object, null, (Function0)((Object)clazz), n8, null);
        }
    }

    private static final Unit w0(ClaimMemberDialog claimMemberDialog) {
        claimMemberDialog.r0();
        return Unit.a;
    }

    private final void x0() {
        Object object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            int n8;
            Object object2 = this.getDialog();
            if (object2 != null) {
                n8 = 1;
                ((Dialog)object2).setCanceledOnTouchOutside(n8 != 0);
            }
            ((Window)object).setDimAmount(0.0f);
            ((Window)object).setLayout(-1, -2);
            int n9 = 48;
            ((Window)object).setGravity(n9);
            object2 = ((Window)object).getAttributes();
            String string2 = "getAttributes(...)";
            Intrinsics.g(object2, string2);
            ((WindowManager.LayoutParams)object2).flags = n8 = ((WindowManager.LayoutParams)object2).flags | 0x20;
            ((Window)object).setAttributes((WindowManager.LayoutParams)object2);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.center_DialogStyle;
        this.setStyle(0, n8);
    }

    public void onDestroy() {
        super.onDestroy();
        t1 t12 = this.f;
        int n8 = 1;
        if (t12 != null) {
            t1$a.b(t12, null, n8, null);
        }
        this.f = null;
        t12 = this.g;
        if (t12 != null) {
            t1$a.b(t12, null, n8, null);
        }
        this.g = null;
    }

    public void onStart() {
        try {
            super.onStart();
        }
        catch (Exception exception) {
            this.dismiss();
        }
        Object object = v.a(this);
        Object object2 = y0.c();
        ClaimMemberDialog$onStart$1 claimMemberDialog$onStart$1 = new ClaimMemberDialog$onStart$1(this, null);
        int n8 = 2;
        this.f = object = i.d((n0)object, (CoroutineContext)object2, null, claimMemberDialog$onStart$1, n8, null);
        object = new Object[]{};
        object2 = IMemberApi.class;
        object = (IMemberApi)TheRouter.d((Class)object2, (Object[])object);
        object = object != null ? object.d() : null;
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        a2 a22 = y0.c();
        ClaimMemberDialog$onStart$2 claimMemberDialog$onStart$2 = new ClaimMemberDialog$onStart$2((i1)object, this, null);
        this.g = object = i.d(lifecycleCoroutineScope, a22, null, claimMemberDialog$onStart$2, 2, null);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.x0();
        this.t0(view);
    }

    public final void r0() {
        boolean bl;
        Object object = a.a;
        Object object2 = this.getLifecycle().b();
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "ClaimMemberDialog lifecycle:";
        stringBuilder.append(string2);
        stringBuilder.append(object2);
        object2 = stringBuilder.toString();
        ((a)object).a((String)object2);
        object = this.f;
        int n8 = 1;
        stringBuilder = null;
        if (object != null) {
            t1$a.b((t1)object, null, n8, null);
        }
        if ((object = this.g) != null) {
            t1$a.b((t1)object, null, n8, null);
        }
        if (bl = ((Lifecycle$State)((Object)(object = this.getLifecycle().b()))).isAtLeast((Lifecycle$State)((Object)(object2 = Lifecycle$State.RESUMED)))) {
            try {
                this.dismiss();
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public final MemberTaskItem s0() {
        return this.c;
    }

    public final void y0(MemberTaskItem memberTaskItem) {
        this.c = memberTaskItem;
    }

    public final void z0(int n8) {
        this.d = n8;
    }
}

