/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.KeyboardUtils;
import com.noober.background.view.BLTextView;
import com.tn.lib.dialog.BaseDialog;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.baselib.kids.KidsProfile;
import com.transsion.usercenter.R$drawable;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.kids.AccountSwitchDialog;
import com.transsion.usercenter.kids.AccountSwitchDialog$a;
import com.transsion.usercenter.kids.CreateKidsProfileDialog$a;
import com.transsion.usercenter.kids.CreateKidsProfileDialog$b;
import com.transsion.usercenter.kids.PinInputDialog;
import com.transsion.usercenter.kids.PinInputDialog$a;
import hj.i;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;
import pw.j;
import pw.k;
import pw.l;
import pw.m;
import pw.n;
import pw.o;
import pw.p;

public final class CreateKidsProfileDialog
extends BaseDialog {
    public static final CreateKidsProfileDialog$a h;
    private String a;
    private boolean b;
    private boolean c;
    private boolean d;
    private EditText e;
    private ImageView f;
    private BLTextView g;

    static {
        CreateKidsProfileDialog$a createKidsProfileDialog$a;
        h = createKidsProfileDialog$a = new CreateKidsProfileDialog$a(null);
    }

    public CreateKidsProfileDialog() {
        int n8 = R$layout.dialog_create_kids_profile;
        super(n8);
        this.a = "";
        n8 = 1;
        this.b = n8;
        this.d = n8;
    }

    public static /* synthetic */ void Z(CreateKidsProfileDialog createKidsProfileDialog) {
        CreateKidsProfileDialog.o0(createKidsProfileDialog);
    }

    public static /* synthetic */ void a0(CreateKidsProfileDialog createKidsProfileDialog, View view) {
        CreateKidsProfileDialog.m0(createKidsProfileDialog, view);
    }

    public static /* synthetic */ void b0(View view, boolean bl) {
        CreateKidsProfileDialog.l0(view, bl);
    }

    public static /* synthetic */ Unit c0(String string2, FragmentManager fragmentManager) {
        return CreateKidsProfileDialog.j0(string2, fragmentManager);
    }

    public static /* synthetic */ Unit d0(String string2, FragmentActivity fragmentActivity) {
        return CreateKidsProfileDialog.i0(string2, fragmentActivity);
    }

    public static /* synthetic */ Unit e0(KidsProfile kidsProfile, Function0 function0, String string2) {
        return CreateKidsProfileDialog.k0(kidsProfile, function0, string2);
    }

    public static /* synthetic */ void f0(CreateKidsProfileDialog createKidsProfileDialog, View view) {
        CreateKidsProfileDialog.h0(createKidsProfileDialog, view);
    }

    public static final /* synthetic */ void g0(CreateKidsProfileDialog createKidsProfileDialog, boolean bl) {
        createKidsProfileDialog.r0(bl);
    }

    private static final void h0(CreateKidsProfileDialog object, View object2) {
        Object object3;
        object2 = ((CreateKidsProfileDialog)object).e;
        if (object2 != null && (object2 = ((EditText)object2).getText()) != null && (object2 = object2.toString()) != null && (object3 = (object2 = StringsKt.n1((CharSequence)object2)).toString()) != null) {
            KidsProfile kidsProfile;
            int n8 = object3.length();
            if (n8 == 0) {
                return;
            }
            ((CreateKidsProfileDialog)object).p0("create");
            object2 = ak.o.a.c();
            int n9 = R$drawable.ic_kids_avatar;
            int n10 = 504;
            p p8 = null;
            int n11 = 0;
            Object object4 = kidsProfile;
            Object object5 = object2;
            kidsProfile = new KidsProfile((String)object2, (String)object3, n9, null, null, null, null, null, null, n10, null);
            object4 = KidsAccountManager.a;
            boolean bl = true;
            ((KidsAccountManager)object4).m(kidsProfile, bl);
            object4 = ((Fragment)object).requireActivity();
            Intrinsics.g(object4, "requireActivity(...)");
            object5 = ((Fragment)object).getParentFragmentManager();
            Intrinsics.g(object5, "getParentFragmentManager(...)");
            object3 = ((CreateKidsProfileDialog)object).e;
            if (object3 != null) {
                KeyboardUtils.e((View)object3);
            }
            ((DialogFragment)object).dismissAllowingStateLoss();
            boolean bl2 = ((CreateKidsProfileDialog)object).b;
            object = bl2 ? new n((String)object2, (FragmentActivity)object4) : new o((String)object2, (FragmentManager)object5);
            object3 = PinInputDialog.o;
            p8 = new p(kidsProfile, (Function0)object);
            n11 = 1;
            n9 = 0;
            object = PinInputDialog$a.b((PinInputDialog$a)object3, false, p8, (Function0)object, n11, null);
            object2 = "PinInputDialog";
            ((BaseDialog)object).X((Context)object4, (String)object2);
        }
    }

    private static final Unit i0(String string2, FragmentActivity fragmentActivity) {
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("kids account created, kidsId ");
        stringBuilder.append(string2);
        stringBuilder.append(", prepare AccountSwitchDialog.");
        String string3 = stringBuilder.toString();
        a$a.f(a$a, "CreateKidsProfileDialog", string3, false, 4, null);
        AccountSwitchDialog$a.b(AccountSwitchDialog.g, false, 1, null).X(fragmentActivity, "AccountSwitchDialog");
        return Unit.a;
    }

    private final void initView() {
        Object object;
        this.r0(false);
        View view = this.e;
        if (view != null) {
            object = new CreateKidsProfileDialog$b(this);
            ((TextView)view).addTextChangedListener((TextWatcher)object);
        }
        if ((view = this.e) != null) {
            object = new k();
            view.setOnFocusChangeListener((View.OnFocusChangeListener)object);
        }
        if ((view = this.f) != null) {
            object = new l(this);
            view.setOnClickListener((View.OnClickListener)object);
        }
        if ((view = this.g) != null) {
            object = new m(this);
            view.setOnClickListener((View.OnClickListener)object);
        }
    }

    private static final Unit j0(String string2, FragmentManager fragmentManager) {
        Object object = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("kids account created, kidsId ");
        stringBuilder.append(string2);
        stringBuilder.append(", back to ManageProfilesFragment.");
        String string3 = stringBuilder.toString();
        a$a.f((a$a)object, "CreateKidsProfileDialog", string3, false, 4, null);
        object = Bundle.EMPTY;
        fragmentManager.F1("result_kids_created", (Bundle)object);
        return Unit.a;
    }

    private static final Unit k0(KidsProfile kidsProfile, Function0 function0, String string2) {
        Intrinsics.h(string2, "pin");
        kidsProfile = KidsProfile.copy$default(kidsProfile, null, null, 0, null, null, string2, null, null, null, 479, null);
        KidsAccountManager.a.m(kidsProfile, true);
        function0.invoke();
        return Unit.a;
    }

    private static final void l0(View view, boolean bl) {
        if (bl) {
            KeyboardUtils.i(view);
        }
    }

    private static final void m0(CreateKidsProfileDialog createKidsProfileDialog, View object) {
        boolean bl = createKidsProfileDialog.c;
        if (bl) {
            object = KidsAccountManager.a;
            ((KidsAccountManager)object).k();
        }
        if ((object = createKidsProfileDialog.e) != null) {
            KeyboardUtils.e((View)object);
        }
        createKidsProfileDialog.dismissAllowingStateLoss();
        createKidsProfileDialog.p0("close");
    }

    private final void n0() {
        Object object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            int n8;
            WindowManager.LayoutParams layoutParams = ((Window)object).getAttributes();
            layoutParams.width = -1;
            layoutParams.height = n8 = -2;
            ((Window)object).setAttributes(layoutParams);
            ((Window)object).setGravity(80);
            int n9 = this.d;
            n9 = n9 != 0 ? 20 : 18;
            ((Window)object).setSoftInputMode(n9);
        }
    }

    private static final void o0(CreateKidsProfileDialog object) {
        boolean bl = ((Fragment)object).isAdded();
        if (bl && !(bl = ((Fragment)object).isStateSaved())) {
            EditText editText = ((CreateKidsProfileDialog)object).e;
            if (editText != null) {
                editText.requestFocus();
            }
            if ((object = ((CreateKidsProfileDialog)object).e) != null) {
                KeyboardUtils.i((View)object);
            }
        }
    }

    private final void p0(String object) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("dialog_name", "study_profile_create");
        hashMap.put("module_name", (String)object);
        object = i.a;
        String string2 = this.a;
        ((i)object).p(string2, hashMap);
    }

    private final void q0() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("dialog_name", "study_profile_create");
        i i8 = i.a;
        String string2 = this.a;
        i8.s(string2, "dialog_show", hashMap);
    }

    private final void r0(boolean bl) {
        BLTextView bLTextView = this.g;
        if (bLTextView != null) {
            ((View)bLTextView).setEnabled(bl);
        }
        if ((bLTextView = this.g) != null) {
            float f9;
            if (bl) {
                int n8 = 1065353216;
                f9 = 1.0f;
            } else {
                int n9 = 0x3EB33333;
                f9 = 0.35f;
            }
            bLTextView.setAlpha(f9);
        }
    }

    public void onAttach(Context object) {
        Intrinsics.h(object, "context");
        super.onAttach((Context)object);
        object = this.requireActivity().getClass().getSimpleName();
        Intrinsics.g(object, "getSimpleName(...)");
        this.a = object;
    }

    /*
     * WARNING - void declaration
     */
    public void onCreate(Bundle bundle) {
        void var2_5;
        String string2;
        super.onCreate(bundle);
        int bl = 2;
        boolean bl2 = false;
        String string3 = null;
        this.setStyle(bl, 0);
        bundle = this.getArguments();
        boolean bl3 = true;
        if (bundle != null) {
            string2 = "arg_show_switch_on_done";
            boolean bl4 = bundle.getBoolean(string2, bl3);
        } else {
            boolean bl5 = bl3;
        }
        this.b = var2_5;
        bundle = this.getArguments();
        if (bundle != null) {
            string2 = "arg_record_dismiss_on_close";
            bl2 = bundle.getBoolean(string2, false);
        }
        this.c = bl2;
        bundle = this.getArguments();
        if (bundle != null) {
            string3 = "arg_auto_show_soft_input";
            bl3 = bundle.getBoolean(string3, bl3);
        }
        this.d = bl3;
        this.q0();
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
        int n8 = R$id.etProfileName;
        this.e = object = (EditText)view.findViewById(n8);
        n8 = R$id.ivClose;
        this.f = object = (ImageView)view.findViewById(n8);
        n8 = R$id.tvCreate;
        this.g = object = (BLTextView)view.findViewById(n8);
        this.n0();
        this.initView();
        n8 = this.d ? 1 : 0;
        if (n8 != 0) {
            object = new j(this);
            long l8 = 200L;
            view.postDelayed((Runnable)object, l8);
        }
    }
}

