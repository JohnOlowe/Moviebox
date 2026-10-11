/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import android.app.Dialog;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import com.blankj.utilcode.util.KeyboardUtils;
import com.tn.lib.dialog.BaseDialog;
import com.tn.lib.widget.TnTextView;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.baseui.util.m;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.kids.ParentVerificationDialog$a;
import com.transsion.usercenter.kids.ParentVerificationDialog$b;
import com.transsion.usercenter.kids.PinInputDialog;
import com.transsion.usercenter.kids.PinInputDialog$a;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;
import pw.a0;
import pw.x;
import pw.y;
import pw.z;

public final class ParentVerificationDialog
extends BaseDialog {
    public static final ParentVerificationDialog$a g;
    private String a;
    private int b;
    private int c;
    private TnTextView d;
    private EditText e;
    private View f;

    static {
        ParentVerificationDialog$a parentVerificationDialog$a;
        g = parentVerificationDialog$a = new ParentVerificationDialog$a(null);
    }

    public ParentVerificationDialog() {
        int n8 = R$layout.dialog_parent_verification;
        super(n8);
        this.a = "";
    }

    public static /* synthetic */ void Z(ParentVerificationDialog parentVerificationDialog, View view) {
        ParentVerificationDialog.i0(parentVerificationDialog, view);
    }

    public static /* synthetic */ Unit a0(String string2) {
        return ParentVerificationDialog.n0(string2);
    }

    public static /* synthetic */ void b0(ParentVerificationDialog parentVerificationDialog, View view) {
        ParentVerificationDialog.j0(parentVerificationDialog, view);
    }

    public static /* synthetic */ void c0(ParentVerificationDialog parentVerificationDialog) {
        ParentVerificationDialog.k0(parentVerificationDialog);
    }

    public static final /* synthetic */ View d0(ParentVerificationDialog parentVerificationDialog) {
        return parentVerificationDialog.f;
    }

    private final void e0() {
        EditText editText = this.e;
        if (editText != null) {
            KeyboardUtils.e(editText);
        }
        this.dismissAllowingStateLoss();
    }

    private final void f0() {
        int n8;
        int n9 = 10;
        float f9 = 1.4E-44f;
        Object object = new IntRange(n9, 20);
        Object object2 = Random.Default;
        this.b = n8 = RangesKt.q((IntRange)object, (Random)object2);
        int n10 = 2;
        int n11 = 5;
        object = new IntRange(n10, n11);
        this.c = n8 = RangesKt.q((IntRange)object, (Random)object2);
        object2 = this.d;
        if (object2 != null) {
            n10 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n10);
            String string2 = " \u00d7 ";
            stringBuilder.append(string2);
            stringBuilder.append(n8);
            stringBuilder.append(" = ?");
            object = stringBuilder.toString();
            ((TextView)object2).setText((CharSequence)object);
        }
        if ((object = this.e) != null) {
            object2 = "";
            ((TextView)object).setText((CharSequence)object2);
        }
        if ((object = this.f) != null) {
            n9 = 0x3F000000;
            f9 = 0.5f;
            ((View)object).setAlpha(f9);
        }
    }

    private final void g0() {
        EditText editText = this.e;
        if (editText != null) {
            ParentVerificationDialog$b parentVerificationDialog$b = new ParentVerificationDialog$b(this);
            editText.addTextChangedListener(parentVerificationDialog$b);
        }
    }

    private final void h0() {
        Object object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            int n8;
            WindowManager.LayoutParams layoutParams = ((Window)object).getAttributes();
            layoutParams.width = -1;
            layoutParams.height = n8 = -2;
            ((Window)object).setAttributes(layoutParams);
            ((Window)object).setGravity(80);
            int n9 = 20;
            ((Window)object).setSoftInputMode(n9);
        }
    }

    private static final void i0(ParentVerificationDialog parentVerificationDialog, View view) {
        parentVerificationDialog.e0();
    }

    private static final void j0(ParentVerificationDialog parentVerificationDialog, View object) {
        object = parentVerificationDialog.e;
        object = object != null && (object = ((EditText)object).getText()) != null && (object = object.toString()) != null ? ((Object)StringsKt.n1((CharSequence)object)).toString() : null;
        if (object == null) {
            object = "";
        }
        parentVerificationDialog.m0((String)object);
    }

    private static final void k0(ParentVerificationDialog parentVerificationDialog) {
        parentVerificationDialog.l0();
    }

    private final void l0() {
        EditText editText = this.e;
        if (editText != null) {
            editText.requestFocus();
        }
        if ((editText = this.e) != null) {
            KeyboardUtils.i(editText);
        }
    }

    private final void m0(String object) {
        int n8;
        Object object2;
        object = StringsKt.v((String)object);
        Object object3 = lg.a.a;
        int n9 = this.b;
        int n10 = this.c;
        n9 *= n10;
        if (object != null && (n10 = ((Integer)object).intValue()) == n9) {
            n9 = 1;
        } else {
            n9 = 0;
            object2 = null;
        }
        CharSequence charSequence = new StringBuilder();
        charSequence.append("multiplication problem verified result ");
        charSequence.append(n9 != 0);
        charSequence.append(".");
        charSequence = charSequence.toString();
        int n11 = 4;
        int n12 = 0;
        object2 = "ParentVerificationDialog";
        a0 a02 = null;
        a$a.f((a$a)object3, (String)object2, (String)charSequence, false, n11, null);
        int n13 = this.b;
        n9 = this.c;
        if (object != null && (n8 = ((Integer)object).intValue()) == (n13 *= n9)) {
            object = this.requireActivity();
            Intrinsics.g(object, "requireActivity(...)");
            this.e0();
            object2 = PinInputDialog.o;
            a02 = new a0();
            n12 = 4;
            n10 = 1;
            n11 = 0;
            object3 = PinInputDialog$a.b((PinInputDialog$a)object2, n10 != 0, a02, null, n12, null);
            object2 = "PinInputDialog";
            ((BaseDialog)object3).X((Context)object, (String)object2);
        } else {
            n8 = R$string.kids_verify_wrong_answer;
            object = this.getString(n8);
            object3 = "getString(...)";
            Intrinsics.g(object, (String)object3);
            m.b((String)object);
            this.f0();
            this.l0();
        }
    }

    private static final Unit n0(String string2) {
        Intrinsics.h(string2, "pin");
        KidsAccountManager.a.p(string2);
        return Unit.a;
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        int n8 = 2;
        String string2 = null;
        this.setStyle(n8, 0);
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "arg_kids_id")) == null) {
            object = "";
        }
        this.a = object;
    }

    public void onStart() {
        super.onStart();
        Object object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            int n8 = 17170445;
            ((Window)object).setBackgroundDrawableResource(n8);
        }
    }

    public void onViewCreated(View view, Bundle object) {
        String string2 = "view";
        Intrinsics.h(view, string2);
        super.onViewCreated(view, (Bundle)object);
        int n8 = R$id.tvMathProblem;
        this.d = object = (TnTextView)view.findViewById(n8);
        n8 = R$id.etAnswer;
        this.e = object = (EditText)view.findViewById(n8);
        n8 = R$id.btnVerify;
        this.f = object = view.findViewById(n8);
        this.h0();
        this.f0();
        this.g0();
        n8 = R$id.ivClose;
        view = view.findViewById(n8);
        if (view != null) {
            object = new x(this);
            view.setOnClickListener((View.OnClickListener)object);
        }
        if ((view = this.f) != null) {
            object = new y(this);
            view.setOnClickListener((View.OnClickListener)object);
        }
        if ((view = this.e) != null) {
            object = new z(this);
            view.post((Runnable)object);
        }
    }
}

