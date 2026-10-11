/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.commercializationapi.IInterceptReportApi;
import com.transsion.member.R$layout;
import com.transsion.member.R$string;
import com.transsion.member.a;
import com.transsion.member.dialog.MemberGuideDialog$a;
import com.transsion.member.dialog.MemberGuideDialog$b;
import com.transsion.member.dialog.MemberGuideDialog$c;
import com.transsion.member.dialog.j;
import com.transsion.member.dialog.k;
import com.transsion.member.dialog.l;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IMemberApi$a;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.MemberSource;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import wm.c;
import zm.b;

public final class MemberGuideDialog
extends BaseDialog {
    public static final MemberGuideDialog$a h;
    public static final int i;
    private MemberCheckResult c;
    private b d;
    private boolean e;
    private c f;
    private MemberSource g;

    static {
        MemberGuideDialog$a memberGuideDialog$a;
        h = memberGuideDialog$a = new MemberGuideDialog$a(null);
        i = 8;
    }

    public MemberGuideDialog() {
        int n8 = R$layout.dialog_fragment_member_guide_layout;
        super(n8);
    }

    private final void initView() {
        boolean bl;
        int n8;
        Object object = this.c;
        object = this.q0((MemberCheckResult)object);
        int n9 = com.transsion.memberapi.R$string.member_guide_dialog_get_per;
        Object object2 = this.getString(n9);
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append((String)object2);
        object = ((StringBuilder)object3).toString();
        object2 = this.f;
        if (object2 != null && (object2 = ((c)object2).i) != null) {
            ((TextView)object2).setText((CharSequence)object);
        }
        if ((object = this.f) != null && (object = ((c)object).g) != null) {
            object3 = this.getActivity();
            object2 = new LinearLayoutManager((Context)object3);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object3 = this.c;
            if (object3 != null) {
                object3 = ((MemberCheckResult)object3).getMemberRights();
            } else {
                n8 = 0;
                object3 = null;
            }
            object2 = new l((List)object3);
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
            object2 = new MemberGuideDialog$b();
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
        }
        n9 = 0;
        object2 = null;
        object3 = new Object[0];
        object = (IMemberApi)TheRouter.d(IMemberApi.class, (Object[])object3);
        if (object != null) {
            bl = object.f();
        } else {
            bl = false;
            object = null;
        }
        object3 = this.f;
        if (object3 != null && (object3 = ((c)object3).i) != null) {
            if (!bl) {
                n9 = 8;
            }
            ((View)object3).setVisibility(n9);
        }
        if ((object = this.f) != null && (object = ((c)object).j) != null) {
            object2 = ((View)object).getResources();
            n8 = R$string.member_guide_dialog_title;
            object2 = ((Resources)object2).getString(n8);
            ((TextView)object).setText((CharSequence)object2);
        }
    }

    public static /* synthetic */ void n0(MemberGuideDialog memberGuideDialog, View view) {
        MemberGuideDialog.t0(memberGuideDialog, view);
    }

    public static /* synthetic */ void o0(MemberGuideDialog memberGuideDialog, View view) {
        MemberGuideDialog.u0(memberGuideDialog, view);
    }

    public static final /* synthetic */ void p0(MemberGuideDialog memberGuideDialog, boolean bl) {
        memberGuideDialog.e = bl;
    }

    private final String q0(MemberCheckResult object) {
        String string2 = null;
        String string3 = object != null ? ((MemberCheckResult)object).getMemberPrice() : null;
        if (object != null) {
            string2 = ((MemberCheckResult)object).getCurrency();
        }
        object = new StringBuilder();
        ((StringBuilder)object).append(string3);
        string3 = " ";
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(string3);
        return ((StringBuilder)object).toString();
    }

    private final void s0() {
        View.OnClickListener onClickListener;
        Object object = this.f;
        if (object != null && (object = ((c)object).k) != null) {
            onClickListener = new j(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = this.f) != null && (object = ((c)object).e) != null) {
            onClickListener = new k(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    private static final void t0(MemberGuideDialog memberGuideDialog, View object) {
        object = null;
        Object object2 = new Object[]{};
        Class<IInterceptReportApi> clazz = IInterceptReportApi.class;
        if ((object2 = (IInterceptReportApi)TheRouter.d(clazz, (Object[])object2)) != null) {
            object2.d();
        }
        object = new Object[]{};
        object = TheRouter.d(IMemberApi.class, object);
        object2 = object;
        object2 = (IMemberApi)object;
        if (object2 != null) {
            clazz = memberGuideDialog.getActivity();
            MemberSource memberSource = memberGuideDialog.g;
            MemberGuideDialog$c memberGuideDialog$c = new MemberGuideDialog$c(memberGuideDialog);
            int n8 = 24;
            IMemberApi$a.c((IMemberApi)object2, (Activity)((Object)clazz), memberSource, memberGuideDialog$c, false, null, n8, null);
        }
    }

    private static final void u0(MemberGuideDialog memberGuideDialog, View object) {
        boolean bl = false;
        object = new Object[]{};
        Class<IInterceptReportApi> clazz = IInterceptReportApi.class;
        if ((object = (IInterceptReportApi)TheRouter.d(clazz, (Object[])object)) != null) {
            object.a();
        }
        if ((bl = memberGuideDialog.isAdded()) && !(bl = memberGuideDialog.isDetached())) {
            memberGuideDialog.dismissAllowingStateLoss();
        }
    }

    public void onCreate(Bundle parcelable) {
        super.onCreate((Bundle)parcelable);
        int n8 = R$style.center_DialogStyle;
        this.setStyle(0, n8);
        Object object = a.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onCreate()");
        string2 = stringBuilder.toString();
        ((a)object).a(string2);
        if (parcelable != null && (object = (MemberCheckResult)parcelable.getParcelable("mMemberCheckResult")) != null) {
            this.c = object;
        }
        if (parcelable != null && (parcelable = (MemberSource)parcelable.getParcelable((String)(object = "source"))) != null) {
            this.g = parcelable;
        }
    }

    public void onDismiss(DialogInterface object) {
        String string2 = "dialog";
        Intrinsics.h(object, string2);
        super.onDismiss((DialogInterface)object);
        boolean bl = this.e;
        if (bl) {
            object = this.d;
            if (object != null) {
                object.onSuccess();
            }
        } else {
            object = this.d;
            if (object != null) {
                object.a();
            }
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        Parcelable parcelable = this.c;
        bundle.putParcelable("mMemberCheckResult", parcelable);
        parcelable = this.g;
        bundle.putParcelable("source", parcelable);
    }

    public void onViewCreated(View object, Bundle object2) {
        Object[] objectArray = "view";
        Intrinsics.h(object, (String)objectArray);
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getDialog();
        if (object2 != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            int bl = -1;
            int n8 = -2;
            ((Window)object2).setLayout(bl, n8);
        }
        if ((object2 = this.getDialog()) != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            int n9 = 17;
            ((Window)object2).setGravity(n9);
        }
        if ((object2 = this.getDialog()) != null) {
            boolean bl = true;
            ((Dialog)object2).setCancelable(bl);
        }
        object2 = this.getDialog();
        boolean bl = false;
        objectArray = null;
        if (object2 != null) {
            ((Dialog)object2).setCanceledOnTouchOutside(false);
        }
        if ((object2 = (IInterceptReportApi)TheRouter.d(IInterceptReportApi.class, objectArray = new Object[0])) != null) {
            object2.c();
        }
        this.f = object = wm.c.a((View)object);
        this.initView();
        this.s0();
    }

    public final void r0(b b9) {
        Intrinsics.h(b9, "callback");
        this.d = b9;
    }

    public final void v0(MemberCheckResult memberCheckResult) {
        this.c = memberCheckResult;
    }

    public final void w0(MemberSource memberSource) {
        this.g = memberSource;
    }
}

