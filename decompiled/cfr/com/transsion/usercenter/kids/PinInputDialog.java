/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import android.app.Dialog;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.KeyboardUtils;
import com.tn.lib.dialog.BaseDialog;
import com.tn.lib.widget.TnTextView;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.baseui.util.m;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.kids.ParentVerificationDialog;
import com.transsion.usercenter.kids.PinInputDialog$PinMode;
import com.transsion.usercenter.kids.PinInputDialog$a;
import com.transsion.usercenter.kids.PinInputDialog$b;
import com.transsion.usercenter.kids.PinInputDialog$c;
import hj.i;
import java.util.HashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;
import pw.d0;
import pw.e0;
import pw.f0;
import pw.g0;

public final class PinInputDialog
extends BaseDialog {
    public static final PinInputDialog$a o;
    private static Function1 p;
    private static Function0 q;
    private static Function0 r;
    private String a;
    private PinInputDialog$PinMode b;
    private String c;
    private boolean d;
    private boolean e;
    private int f;
    private String g;
    private TnTextView h;
    private TnTextView i;
    private View j;
    private EditText k;
    private final View[] l;
    private final View[] m;
    private final View[] n;

    static {
        PinInputDialog$a pinInputDialog$a;
        o = pinInputDialog$a = new PinInputDialog$a(null);
    }

    public PinInputDialog() {
        int n8 = R$layout.dialog_pin_input;
        super(n8);
        View[] viewArray = "";
        this.a = viewArray;
        View[] viewArray2 = PinInputDialog$PinMode.SET;
        this.b = viewArray2;
        this.c = viewArray;
        this.f = 1;
        this.g = viewArray;
        n8 = 4;
        viewArray2 = new View[n8];
        this.l = viewArray2;
        viewArray2 = new View[n8];
        this.m = viewArray2;
        viewArray = new View[n8];
        this.n = viewArray;
    }

    private final void A0() {
        Object object = this.b;
        PinInputDialog$PinMode pinInputDialog$PinMode = PinInputDialog$PinMode.VERIFY;
        if (object == pinInputDialog$PinMode) {
            boolean bl;
            int n8;
            object = this.h;
            if (object != null) {
                n8 = R$string.kids_pin_verify_title;
                ((TextView)object).setText(n8);
            }
            if (bl = this.d) {
                object = this.i;
                if (object != null) {
                    n8 = R$string.kids_pin_delete_verify_desc;
                    ((TextView)object).setText(n8);
                }
            } else {
                object = this.i;
                if (object != null) {
                    n8 = 8;
                    ((View)object).setVisibility(n8);
                }
            }
        } else {
            boolean bl;
            int n9 = this.f;
            int n10 = 1;
            if (n9 == n10 && (bl = this.e)) {
                object = this.h;
                if (object != null) {
                    n10 = R$string.kids_pin_reset_title;
                    ((TextView)object).setText(n10);
                }
                if ((object = this.i) != null) {
                    n10 = 4;
                    ((View)object).setVisibility(n10);
                }
            } else if (n9 == n10) {
                object = this.h;
                if (object != null) {
                    n10 = R$string.kids_pin_set_title;
                    ((TextView)object).setText(n10);
                }
                if ((object = this.i) != null) {
                    n10 = R$string.kids_pin_set_desc;
                    ((TextView)object).setText(n10);
                }
            } else {
                object = this.h;
                if (object != null) {
                    n10 = R$string.kids_pin_confirm_title;
                    ((TextView)object).setText(n10);
                }
                if ((object = this.i) != null) {
                    n10 = 0;
                    pinInputDialog$PinMode = null;
                    ((View)object).setVisibility(0);
                }
                if ((object = this.i) != null) {
                    n10 = R$string.kids_pin_confirm_desc;
                    ((TextView)object).setText(n10);
                }
            }
        }
    }

    public static /* synthetic */ void Z(PinInputDialog pinInputDialog, View view) {
        PinInputDialog.t0(pinInputDialog, view);
    }

    public static /* synthetic */ void a0(PinInputDialog pinInputDialog) {
        PinInputDialog.w0(pinInputDialog);
    }

    public static /* synthetic */ void b0(PinInputDialog pinInputDialog, View view) {
        PinInputDialog.v0(pinInputDialog, view);
    }

    public static /* synthetic */ Unit c0(String string2) {
        return PinInputDialog.s0(string2);
    }

    public static /* synthetic */ void d0(PinInputDialog pinInputDialog, View view, boolean bl) {
        PinInputDialog.p0(pinInputDialog, view, bl);
    }

    public static /* synthetic */ void e0(PinInputDialog pinInputDialog, View view) {
        PinInputDialog.u0(pinInputDialog, view);
    }

    public static final /* synthetic */ void f0(PinInputDialog pinInputDialog, String string2) {
        pinInputDialog.n0(string2);
    }

    public static final /* synthetic */ void g0(Function0 function0) {
        r = function0;
    }

    public static final /* synthetic */ void h0(Function1 function1) {
        p = function1;
    }

    public static final /* synthetic */ void i0(Function0 function0) {
        q = function0;
    }

    public static final /* synthetic */ void j0(PinInputDialog pinInputDialog, int n8) {
        pinInputDialog.z0(n8);
    }

    private final void k0() {
        EditText editText = this.k;
        if (editText != null) {
            String string2 = "";
            editText.setText(string2);
        }
    }

    private final void l0() {
        EditText editText = this.k;
        if (editText != null) {
            KeyboardUtils.e(editText);
        }
        this.dismissAllowingStateLoss();
    }

    private final void m0() {
        Object object = this.requireContext().getSystemService("keyguard");
        Intrinsics.f(object, "null cannot be cast to non-null type android.app.KeyguardManager");
        object = (KeyguardManager)object;
        Object object2 = lg.a.a;
        boolean n8 = ((KeyguardManager)object).isDeviceSecure();
        CharSequence charSequence = new StringBuilder();
        charSequence.append("start handleForgetPin, is device secure ");
        charSequence.append(n8);
        charSequence = charSequence.toString();
        int n9 = 4;
        String string2 = "PinInputDialog";
        a$a.f((a$a)object2, string2, (String)charSequence, false, n9, null);
        boolean bl = ((KeyguardManager)object).isDeviceSecure();
        if (bl) {
            int n10 = R$string.kids_parent_verify_title;
            object2 = this.getString(n10);
            int n11 = R$string.kids_parent_verify_desc;
            string2 = this.getString(n11);
            object = ((KeyguardManager)object).createConfirmDeviceCredentialIntent((CharSequence)object2, string2);
            int n12 = 9001;
            this.startActivityForResult((Intent)object, n12);
        } else {
            object = this.requireActivity();
            Intrinsics.g(object, "requireActivity(...)");
            object2 = this.c;
            this.l0();
            object2 = ParentVerificationDialog.g.a((String)object2);
            string2 = "ParentVerificationDialog";
            ((BaseDialog)object2).X((Context)object, string2);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void n0(String object) {
        Object object2 = this.b;
        Object object3 = PinInputDialog$b.a;
        int n8 = ((Enum)object2).ordinal();
        n8 = object3[n8];
        int n9 = 1;
        String string2 = "getString(...)";
        if (n8 != n9) {
            int n10 = 2;
            if (n8 != n10) {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            n8 = this.f;
            if (n8 == n9) {
                this.g = object;
                this.f = n10;
                this.k0();
                this.A0();
                return;
            }
            object2 = this.g;
            n8 = Intrinsics.c(object, object2) ? 1 : 0;
            if (n8 == 0) {
                a$a a$a = lg.a.a;
                int n11 = 4;
                String string3 = "PinInputDialog";
                String string4 = "PIN set not match.";
                a$a.f(a$a, string3, string4, false, n11, null);
                int n12 = R$string.kids_pin_no_match;
                object = this.getString(n12);
                Intrinsics.g(object, string2);
                com.transsion.baseui.util.m.b((String)object);
                this.k0();
                return;
            }
            a$a a$a = lg.a.a;
            int n13 = 4;
            String string5 = "PinInputDialog";
            String string6 = "PIN set success.";
            a$a.f(a$a, string5, string6, false, n13, null);
            n8 = R$string.kids_pin_saved;
            object2 = this.getString(n8);
            Intrinsics.g(object2, string2);
            r = null;
            this.l0();
            object3 = p;
            if (object3 != null) {
                object3.invoke(object);
            }
            p = null;
            com.transsion.baseui.util.m.b((String)object2);
            return;
        }
        object2 = KidsAccountManager.a;
        int n14 = ((KidsAccountManager)object2).q((String)object);
        if (n14 == 0) {
            a$a a$a = lg.a.a;
            int n15 = 4;
            String string7 = "PinInputDialog";
            String string8 = "PIN verify failed.";
            a$a.f(a$a, string7, string8, false, n15, null);
            n14 = R$string.kids_pin_incorrect;
            object = this.getString(n14);
            Intrinsics.g(object, string2);
            com.transsion.baseui.util.m.b((String)object);
            this.k0();
            return;
        }
        a$a a$a = lg.a.a;
        int n16 = 4;
        String string9 = "PinInputDialog";
        String string10 = "PIN verify success.";
        a$a.f(a$a, string9, string10, false, n16, null);
        this.l0();
        object = q;
        if (object != null) {
            object.invoke();
        }
        q = null;
    }

    private final void o0() {
        Object object;
        EditText editText = this.k;
        if (editText != null) {
            object = new PinInputDialog$c(this);
            editText.addTextChangedListener((TextWatcher)object);
        }
        if ((editText = this.k) != null) {
            object = new g0(this);
            editText.setOnFocusChangeListener((View.OnFocusChangeListener)object);
        }
        this.z0(0);
    }

    private static final void p0(PinInputDialog pinInputDialog, View object, boolean bl) {
        int n8;
        object = pinInputDialog.k;
        if (object != null && (object = ((EditText)object).getText()) != null) {
            n8 = object.length();
        } else {
            n8 = 0;
            object = null;
        }
        pinInputDialog.z0(n8);
    }

    private final void q0() {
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

    private final void r0() {
        FragmentActivity fragmentActivity = this.requireActivity();
        Intrinsics.g(fragmentActivity, "requireActivity(...)");
        this.l0();
        PinInputDialog$a pinInputDialog$a = o;
        f0 f02 = new f0();
        PinInputDialog$a.b(pinInputDialog$a, true, f02, null, 4, null).X(fragmentActivity, "PinInputDialog");
    }

    private static final Unit s0(String string2) {
        Intrinsics.h(string2, "pin");
        KidsAccountManager.a.p(string2);
        return Unit.a;
    }

    private static final void t0(PinInputDialog pinInputDialog, View view) {
        pinInputDialog.m0();
    }

    private static final void u0(PinInputDialog pinInputDialog, View object) {
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string2 = "PinInputDialog";
        String string3 = "close click.";
        a$a.f(a$a, string2, string3, false, n8, null);
        object = r;
        a$a = null;
        r = null;
        pinInputDialog.l0();
        if (object != null) {
            object.invoke();
        }
    }

    private static final void v0(PinInputDialog pinInputDialog, View view) {
        pinInputDialog.y0();
    }

    private static final void w0(PinInputDialog pinInputDialog) {
        pinInputDialog.y0();
    }

    private final void x0() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("dialog_name", "pin_set");
        i i8 = hj.i.a;
        String string2 = this.a;
        i8.s(string2, "dialog_show", hashMap);
    }

    private final void y0() {
        EditText editText = this.k;
        if (editText != null) {
            boolean bl = true;
            editText.setFocusableInTouchMode(bl);
        }
        if ((editText = this.k) != null) {
            editText.requestFocus();
        }
        if ((editText = this.k) != null) {
            KeyboardUtils.i(editText);
        }
    }

    private final void z0(int n8) {
        boolean bl;
        EditText editText = this.k;
        boolean bl2 = true;
        if (editText != null && (bl = editText.hasFocus()) == bl2) {
            bl = bl2;
        } else {
            bl = false;
            editText = null;
        }
        Object object = this.k;
        object = object != null && (object = ((EditText)object).getText()) != null ? object.toString() : null;
        String string2 = "";
        if (object == null) {
            object = string2;
        }
        View[] viewArray = this.m;
        int n9 = viewArray.length;
        int n10 = 0;
        View view = null;
        for (int i8 = 0; i8 < n9; ++i8) {
            Object object2;
            boolean bl3;
            View view2 = viewArray[i8];
            int n11 = n10 + 1;
            int n12 = view2 instanceof TnTextView;
            if (n12 != 0) {
                view2 = (TnTextView)view2;
            } else {
                bl3 = false;
                view2 = null;
            }
            n12 = 8;
            if (n10 < n8) {
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                if (view2 != null) {
                    object2 = StringsKt.v1((CharSequence)object, n10);
                    object2 = object2 != null ? object2.toString() : null;
                    if (object2 == null) {
                        object2 = string2;
                    }
                    ((TextView)view2).setText((CharSequence)object2);
                }
            } else {
                if (view2 != null) {
                    view2.setVisibility(n12);
                }
                if (view2 != null) {
                    ((TextView)view2).setText(string2);
                }
            }
            if (n10 == n8 && bl) {
                bl3 = bl2;
            } else {
                bl3 = false;
                view2 = null;
            }
            object2 = this.l[n10];
            if (object2 != null) {
                object2.setSelected(bl3);
            }
            object2 = this.n;
            view = object2[n10];
            if (bl3) {
                if (view != null) {
                    view.setVisibility(0);
                }
            } else if (view != null) {
                view.setVisibility(n12);
            }
            n10 = n11;
        }
    }

    public void onActivityResult(int n8, int n9, Intent intent) {
        super.onActivityResult(n8, n9, intent);
        int n10 = 9001;
        if (n8 == n10 && n9 == (n8 = -1)) {
            a$a a$a = lg.a.a;
            int n11 = 4;
            String string2 = "PinInputDialog";
            String string3 = "device secure verified success.";
            a$a.f(a$a, string2, string3, false, n11, null);
            this.r0();
        }
    }

    public void onAttach(Context object) {
        Intrinsics.h(object, "context");
        super.onAttach((Context)object);
        object = this.requireActivity().getClass().getSimpleName();
        Intrinsics.g(object, "getSimpleName(...)");
        this.a = object;
    }

    public void onCreate(Bundle object) {
        Object object2;
        super.onCreate((Bundle)object);
        int n8 = 2;
        boolean bl = false;
        StringBuilder stringBuilder = null;
        this.setStyle(n8, 0);
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "arg_mode"))) == null) {
            object = "SET";
        }
        object = PinInputDialog$PinMode.valueOf((String)object);
        this.b = object;
        object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString((String)(object2 = "arg_kids_id"))) == null) {
            object = "";
        }
        this.c = object;
        object = this.getArguments();
        if (object != null) {
            object2 = "arg_show_forget_pin";
            n8 = ((BaseBundle)object).getBoolean((String)object2, false) ? 1 : 0;
        } else {
            n8 = 0;
            object = null;
        }
        this.d = n8;
        object = this.getArguments();
        if (object != null) {
            object2 = "arg_is_reset";
            bl = ((BaseBundle)object).getBoolean((String)object2, false);
        }
        this.e = bl;
        object2 = lg.a.a;
        object = this.b;
        stringBuilder = new StringBuilder();
        stringBuilder.append("dialog show, mode ");
        stringBuilder.append(object);
        String string2 = stringBuilder.toString();
        a$a.f((a$a)object2, "PinInputDialog", string2, false, 4, null);
        this.x0();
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
        Intrinsics.h(view, "view");
        super.onViewCreated(view, (Bundle)object);
        int n8 = R$id.tvTitle;
        this.h = object = (TnTextView)view.findViewById(n8);
        n8 = R$id.tvDesc;
        this.i = object = (TnTextView)view.findViewById(n8);
        n8 = R$id.tvForgetPin;
        this.j = object = view.findViewById(n8);
        n8 = R$id.etHiddenPin;
        this.k = object = (EditText)view.findViewById(n8);
        object = this.l;
        int n9 = R$id.pinBox0;
        Object object2 = view.findViewById(n9);
        object[0] = object2;
        object = this.l;
        n9 = R$id.pinBox1;
        object2 = view.findViewById(n9);
        int n10 = 1;
        object[n10] = object2;
        object = this.l;
        n9 = R$id.pinBox2;
        object2 = view.findViewById(n9);
        int n11 = 2;
        object[n11] = object2;
        object = this.l;
        n9 = R$id.pinBox3;
        object2 = view.findViewById(n9);
        int n12 = 3;
        object[n12] = object2;
        object = this.n;
        n9 = R$id.pinCursor0;
        object2 = view.findViewById(n9);
        object[0] = object2;
        object = this.n;
        n9 = R$id.pinCursor1;
        object2 = view.findViewById(n9);
        object[n10] = object2;
        object = this.n;
        n9 = R$id.pinCursor2;
        object2 = view.findViewById(n9);
        object[n11] = object2;
        object = this.n;
        n9 = R$id.pinCursor3;
        object2 = view.findViewById(n9);
        object[n12] = object2;
        object = this.m;
        n9 = R$id.pinDot0;
        object2 = view.findViewById(n9);
        object[0] = object2;
        object = this.m;
        n9 = R$id.pinDot1;
        object2 = view.findViewById(n9);
        object[n10] = object2;
        object = this.m;
        n9 = R$id.pinDot2;
        object2 = view.findViewById(n9);
        object[n11] = object2;
        object = this.m;
        n9 = R$id.pinDot3;
        object2 = view.findViewById(n9);
        object[n12] = object2;
        this.q0();
        this.A0();
        this.o0();
        object = this.b;
        object2 = PinInputDialog$PinMode.VERIFY;
        if (object == object2) {
            object = this.j;
            if (object != null) {
                ((View)object).setVisibility(0);
            }
            if ((object = this.j) != null) {
                object2 = new Object(this);
                ((View)object).setOnClickListener((View.OnClickListener)object2);
            }
        }
        if ((object = (ImageView)view.findViewById(n8 = R$id.ivClose)) != null) {
            object2 = new Object(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((view = view.findViewById(n8 = R$id.layoutPinBoxes)) != null) {
            object = new d0(this);
            view.setOnClickListener((View.OnClickListener)object);
        }
        if ((view = this.k) != null) {
            object = new e0(this);
            long l8 = 200L;
            view.postDelayed((Runnable)object, l8);
        }
    }
}

