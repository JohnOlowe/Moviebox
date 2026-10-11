/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import com.blankj.utilcode.util.KeyboardUtils;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.R$layout;
import com.transsion.member.R$string;
import com.transsion.member.bean.request.MemberPromoCodeRes;
import com.transsion.member.dialog.MemberPromoCodeDialog$a;
import com.transsion.member.dialog.MemberPromoCodeDialog$b;
import com.transsion.member.dialog.MemberPromoCodeDialog$c;
import com.transsion.member.dialog.MemberPromoCodeDialog$special$$inlined$viewModels$default$1;
import com.transsion.member.dialog.MemberPromoCodeDialog$special$$inlined$viewModels$default$2;
import com.transsion.member.dialog.MemberPromoCodeDialog$special$$inlined$viewModels$default$3;
import com.transsion.member.dialog.r;
import com.transsion.member.dialog.s;
import com.transsion.member.dialog.t;
import com.transsion.member.dialog.u;
import com.transsion.member.dialog.v;
import com.transsion.member.n0;
import com.transsion.member.y0;
import jg.c;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import uh.b;
import uh.b$a;
import wm.j;

public final class MemberPromoCodeDialog
extends BaseDialog {
    public static final MemberPromoCodeDialog$a f;
    public static final int g;
    private Function0 c;
    private j d;
    private final Lazy e;

    static {
        MemberPromoCodeDialog$a memberPromoCodeDialog$a;
        f = memberPromoCodeDialog$a = new MemberPromoCodeDialog$a(null);
        g = 8;
    }

    public MemberPromoCodeDialog() {
        int n8 = R$layout.dialog_member_promo_code_layout;
        super(n8);
        Object object = new MemberPromoCodeDialog$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(n0.class);
        MemberPromoCodeDialog$special$$inlined$viewModels$default$2 memberPromoCodeDialog$special$$inlined$viewModels$default$2 = new MemberPromoCodeDialog$special$$inlined$viewModels$default$2((Function0)object);
        MemberPromoCodeDialog$special$$inlined$viewModels$default$3 memberPromoCodeDialog$special$$inlined$viewModels$default$3 = new MemberPromoCodeDialog$special$$inlined$viewModels$default$3((Function0)object, this);
        this.e = object = FragmentViewModelLazyKt.a(this, kClass, memberPromoCodeDialog$special$$inlined$viewModels$default$2, memberPromoCodeDialog$special$$inlined$viewModels$default$3);
    }

    private final void initView() {
        Object object;
        Object object2 = this.d;
        if (object2 != null && (object2 = ((j)object2).f) != null) {
            object = new MemberPromoCodeDialog$b(this);
            ((TextView)object2).addTextChangedListener((TextWatcher)object);
        }
        if ((object2 = this.d) != null && (object2 = ((j)object2).b) != null) {
            object = new s(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = this.d) != null && (object2 = ((j)object2).c) != null) {
            object = new t(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = this.d) != null && (object2 = ((j)object2).d) != null) {
            object = new u(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        object2 = this.t0().e();
        object = this.getViewLifecycleOwner();
        v v8 = new v(this);
        MemberPromoCodeDialog$c memberPromoCodeDialog$c = new MemberPromoCodeDialog$c(v8);
        ((LiveData)object2).j((androidx.lifecycle.u)object, memberPromoCodeDialog$c);
    }

    public static /* synthetic */ void n0(AppCompatEditText appCompatEditText) {
        MemberPromoCodeDialog.y0(appCompatEditText);
    }

    public static /* synthetic */ Unit o0(MemberPromoCodeDialog memberPromoCodeDialog, y0 y02) {
        return MemberPromoCodeDialog.x0(memberPromoCodeDialog, y02);
    }

    public static /* synthetic */ void p0(MemberPromoCodeDialog memberPromoCodeDialog, View view) {
        MemberPromoCodeDialog.u0(memberPromoCodeDialog, view);
    }

    public static /* synthetic */ void q0(MemberPromoCodeDialog memberPromoCodeDialog, View view) {
        MemberPromoCodeDialog.v0(memberPromoCodeDialog, view);
    }

    public static /* synthetic */ void r0(MemberPromoCodeDialog memberPromoCodeDialog, View view) {
        MemberPromoCodeDialog.w0(memberPromoCodeDialog, view);
    }

    public static final /* synthetic */ j s0(MemberPromoCodeDialog memberPromoCodeDialog) {
        return memberPromoCodeDialog.d;
    }

    private final n0 t0() {
        return (n0)this.e.getValue();
    }

    private static final void u0(MemberPromoCodeDialog memberPromoCodeDialog, View view) {
        memberPromoCodeDialog.dismissAllowingStateLoss();
    }

    private static final void v0(MemberPromoCodeDialog object, View object2) {
        object = ((MemberPromoCodeDialog)object).d;
        if (object != null && (object = ((j)object).f) != null) {
            object2 = "";
            ((TextView)object).setText((CharSequence)object2);
        }
    }

    private static final void w0(MemberPromoCodeDialog memberPromoCodeDialog, View object) {
        int n8;
        object = memberPromoCodeDialog.d;
        if (object == null || (object = ((j)object).f) == null || (object = ((AppCompatEditText)object).getText()) == null || (object = object.toString()) == null || (object = ((Object)StringsKt.n1((CharSequence)object)).toString()) == null) {
            object = "";
        }
        if ((n8 = object.length()) == 0) {
            int n9 = R$string.member_promo_code_empty_tips;
            object = memberPromoCodeDialog.getString(n9);
            Intrinsics.g(object, "getString(...)");
            memberPromoCodeDialog.A0((String)object);
            return;
        }
        Object object2 = memberPromoCodeDialog.d;
        if (object2 != null && (object2 = ((j)object2).d) != null) {
            ((TextView)object2).setEnabled(false);
        }
        memberPromoCodeDialog.t0().h((String)object);
    }

    private static final Unit x0(MemberPromoCodeDialog object, y0 object2) {
        int n8 = 1;
        boolean n9 = ((y0)object2).c();
        String string2 = "getString(...)";
        if (!n9) {
            String object3;
            int n11 = Intrinsics.c(object2 = ((y0)object2).a(), object3 = "400");
            if (n11 != 0) {
                n11 = R$string.member_promo_code_error_tips;
                object2 = ((Fragment)object).getString(n11);
                Intrinsics.g(object2, string2);
                ((MemberPromoCodeDialog)object).A0((String)object2);
            } else {
                object2 = h.a;
                int n10 = com.tn.lib.widget.R$string.error_load_failed;
                ((h)object2).k(n10);
            }
            object = ((MemberPromoCodeDialog)object).d;
            if (object != null && (object = ((j)object).d) != null) {
                ((TextView)object).setEnabled(n8 != 0);
            }
        } else {
            Object object3 = ((y0)object2).b();
            if (object3 == null) {
                int n14 = R$string.member_promo_code_error_tips;
                object2 = ((Fragment)object).getString(n14);
                Intrinsics.g(object2, string2);
                ((MemberPromoCodeDialog)object).A0((String)object2);
            } else {
                object3 = ((Fragment)object).getContext();
                if (object3 != null) {
                    MemberPromoCodeRes memberPromoCodeRes = ((y0)object2).b();
                    int n11 = memberPromoCodeRes.getVipDurationDays();
                    if (n11 > 0) {
                        b$a b$a = b.a;
                        int n12 = R$layout.claim_succeed_layout;
                        n11 = R$string.member_claimed_succeed_days;
                        int n13 = ((y0)object2).b().getVipDurationDays();
                        object2 = n13;
                        Object[] objectArray = new Object[n8];
                        objectArray[0] = object2;
                        String string3 = ((Context)object3).getString(n11, objectArray);
                        Intrinsics.g(string3, string2);
                        int n14 = 8;
                        int n15 = 17;
                        b$a.h(b$a, n12, string3, n15, 0, 0, n14, null);
                    } else {
                        object2 = h.a;
                        n8 = R$string.member_enjoy_your_benefits_now;
                        ((h)object2).k(n8);
                    }
                }
                ((DialogFragment)object).dismissAllowingStateLoss();
            }
        }
        return Unit.a;
    }

    private static final void y0(AppCompatEditText appCompatEditText) {
        appCompatEditText.requestFocus();
        KeyboardUtils.i(appCompatEditText);
    }

    public final void A0(String object) {
        Object object2 = "msg";
        Intrinsics.h(object, (String)object2);
        int n8 = object.length();
        if (n8 > 0) {
            object2 = this.d;
            if (object2 != null && (object2 = ((j)object2).e) != null) {
                ((TextView)object2).setText((CharSequence)object);
            }
            if ((object = this.d) != null && (object = ((j)object).e) != null) {
                jg.c.k((View)object);
            }
        } else {
            object = this.d;
            if (object != null && (object = ((j)object).e) != null) {
                jg.c.h((View)object);
            }
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BottomInputDialogTheme;
        this.setStyle(0, n8);
    }

    public Dialog onCreateDialog(Bundle object) {
        Object object2 = this.requireContext();
        int n8 = this.getTheme();
        object = new com.google.android.material.bottomsheet.c((Context)object2, n8);
        if ((object2 = ((Dialog)object).getWindow()) != null) {
            n8 = 80;
            ((Window)object2).setGravity(n8);
        }
        ((com.google.android.material.bottomsheet.c)object).k().U0(3);
        ((com.google.android.material.bottomsheet.c)object).k().T0(true);
        return object;
    }

    public void onDismiss(DialogInterface object) {
        String string2 = "dialog";
        Intrinsics.h(object, string2);
        super.onDismiss((DialogInterface)object);
        object = this.c;
        if (object != null) {
            object.invoke();
        }
    }

    public void onStart() {
        super.onStart();
        Object object = this.d;
        if (object != null && (object = ((j)object).f) != null) {
            r r8 = new r((AppCompatEditText)object);
            long l8 = 200L;
            ((View)object).postDelayed(r8, l8);
        }
    }

    public void onViewCreated(View object, Bundle object2) {
        boolean bl;
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getDialog();
        if (object2 != null) {
            bl = true;
            ((Dialog)object2).setCancelable(bl);
        }
        if ((object2 = this.getDialog()) != null) {
            bl = false;
            string2 = null;
            ((Dialog)object2).setCanceledOnTouchOutside(false);
        }
        this.d = object = j.a((View)object);
        this.initView();
    }

    public final void z0(Function0 function0) {
        Intrinsics.h(function0, "callBack");
        this.c = function0;
    }
}

