/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import ak.o;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.noober.background.view.BLConstraintLayout;
import com.therouter.TheRouter;
import com.tn.lib.dialog.BaseDialog;
import com.tn.lib.widget.TnTextView;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.baselib.kids.KidsProfile;
import com.transsion.usercenter.R$drawable;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.kids.AccountSwitchDialog$a;
import com.transsion.usercenter.kids.CreateKidsProfileDialog;
import com.transsion.usercenter.kids.CreateKidsProfileDialog$a;
import com.transsion.usercenter.kids.ManageProfilesActivity;
import com.transsion.usercenter.kids.PinInputDialog;
import com.transsion.usercenter.kids.PinInputDialog$a;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f;
import ej.f$a;
import ej.f$b;
import hj.i;
import java.io.File;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import pw.a;
import pw.b;
import pw.c;
import pw.d;
import pw.e;
import pw.g;
import pw.h;

public final class AccountSwitchDialog
extends BaseDialog {
    public static final AccountSwitchDialog$a g;
    private final Lazy a;
    private String b;
    private boolean c;
    private boolean d;
    private FrameLayout e;
    private FrameLayout f;

    static {
        AccountSwitchDialog$a accountSwitchDialog$a;
        g = accountSwitchDialog$a = new AccountSwitchDialog$a(null);
    }

    public AccountSwitchDialog() {
        int n8 = R$layout.dialog_account_switch;
        super(n8);
        Object object = new b();
        this.a = object = LazyKt.b((Function0)object);
        this.b = "";
        this.d = true;
    }

    public static /* synthetic */ void Z(AccountSwitchDialog accountSwitchDialog, View view) {
        AccountSwitchDialog.q0(accountSwitchDialog, view);
    }

    public static /* synthetic */ void a0(AccountSwitchDialog accountSwitchDialog, String string2, String string3, View view) {
        AccountSwitchDialog.m0(accountSwitchDialog, string2, string3, view);
    }

    public static /* synthetic */ void b0(AccountSwitchDialog accountSwitchDialog, View view) {
        AccountSwitchDialog.l0(accountSwitchDialog, view);
    }

    public static /* synthetic */ void c0(AccountSwitchDialog accountSwitchDialog, View view) {
        AccountSwitchDialog.j0(accountSwitchDialog, view);
    }

    public static /* synthetic */ ILoginApi d0() {
        return AccountSwitchDialog.mLoginApi_delegate$lambda$0();
    }

    public static /* synthetic */ void e0(AccountSwitchDialog accountSwitchDialog, KidsProfile kidsProfile, View view) {
        AccountSwitchDialog.n0(accountSwitchDialog, kidsProfile, view);
    }

    public static /* synthetic */ void f0(AccountSwitchDialog accountSwitchDialog, View view) {
        AccountSwitchDialog.o0(accountSwitchDialog, view);
    }

    public static /* synthetic */ Unit g0() {
        return AccountSwitchDialog.u0();
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi)this.a.getValue();
    }

    public static /* synthetic */ void h0(AccountSwitchDialog accountSwitchDialog, View view) {
        AccountSwitchDialog.k0(accountSwitchDialog, view);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void i0(View view) {
        int n8;
        BLConstraintLayout bLConstraintLayout;
        Object object;
        int n9;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        Object object2;
        AccountSwitchDialog accountSwitchDialog;
        block25: {
            TnTextView tnTextView;
            Object object3;
            block27: {
                block28: {
                    Throwable throwable2;
                    Object object4;
                    block24: {
                        Object object5;
                        block23: {
                            int n10;
                            block22: {
                                ImageView imageView;
                                block26: {
                                    boolean bl;
                                    accountSwitchDialog = this;
                                    object2 = view;
                                    int n11 = R$id.ivAdultAvatar;
                                    object3 = (ImageView)view.findViewById(n11);
                                    int n12 = R$id.tvAdultName;
                                    object4 = (TnTextView)view.findViewById(n12);
                                    int n13 = R$id.ivAdultLoginArrow;
                                    Object object6 = (ImageView)view.findViewById(n13);
                                    int n14 = R$id.layoutAdultAccount;
                                    Object object7 = (LinearLayout)view.findViewById(n14);
                                    int n15 = R$id.layoutKidsAccount;
                                    linearLayout2 = (LinearLayout)view.findViewById(n15);
                                    int n16 = R$id.ivKidsAvatar;
                                    imageView = (ImageView)view.findViewById(n16);
                                    int n17 = R$id.tvKidsName;
                                    tnTextView = (TnTextView)view.findViewById(n17);
                                    int n18 = R$id.layoutAddKids;
                                    linearLayout = (LinearLayout)view.findViewById(n18);
                                    n9 = R$id.layoutAddBtn;
                                    object = (BLConstraintLayout)view.findViewById(n9);
                                    int n19 = R$id.tvManageProfiles;
                                    object2 = view.findViewById(n19);
                                    Object object8 = this.getMLoginApi();
                                    if (object8 != null) {
                                        object8 = object8.i();
                                    } else {
                                        n19 = 0;
                                        object8 = null;
                                    }
                                    ILoginApi iLoginApi = this.getMLoginApi();
                                    if (iLoginApi != null) {
                                        bl = iLoginApi.a();
                                    } else {
                                        bl = false;
                                        iLoginApi = null;
                                    }
                                    String string2 = object8 != null ? ((UserInfo)object8).getNickname() : null;
                                    if (object8 != null) {
                                        object8 = ((UserInfo)object8).getAvatar();
                                    } else {
                                        n19 = 0;
                                        object8 = null;
                                    }
                                    object5 = ej.f.a;
                                    Context context = this.requireContext();
                                    bLConstraintLayout = object;
                                    Intrinsics.g(context, "requireContext(...)");
                                    object = ((f$a)object5).m(context).g((String)object8);
                                    n10 = R$drawable.ic_default_avatar;
                                    object = ((f$b)object).i(n10);
                                    Intrinsics.e(object3);
                                    ((f$b)object).d((ImageView)object3);
                                    n9 = 8;
                                    if (bl) {
                                        if (object4 != null) {
                                            object3 = string2 == null ? "" : string2;
                                            ((TextView)object4).setText((CharSequence)object3);
                                        }
                                        if (object6 != null) {
                                            ((ImageView)object6).setVisibility(n9);
                                        }
                                        if (object7 != null) {
                                            object3 = new c(accountSwitchDialog);
                                            ((View)object7).setOnClickListener((View.OnClickListener)object3);
                                        }
                                    } else {
                                        if (object4 != null) {
                                            n14 = R$string.profile_setting_log_in;
                                            object7 = accountSwitchDialog.getString(n14);
                                            ((TextView)object4).setText((CharSequence)object7);
                                        }
                                        if (object6 != null) {
                                            n14 = 0;
                                            object7 = null;
                                            ((ImageView)object6).setVisibility(0);
                                        }
                                        object6 = new d(accountSwitchDialog);
                                        ((View)object3).setOnClickListener((View.OnClickListener)object6);
                                        if (object4 != null) {
                                            object3 = new e(accountSwitchDialog);
                                            ((View)object4).setOnClickListener((View.OnClickListener)object3);
                                        }
                                    }
                                    if (object2 != null) {
                                        object3 = new pw.f(accountSwitchDialog, string2, (String)object8);
                                        ((View)object2).setOnClickListener((View.OnClickListener)object3);
                                    }
                                    accountSwitchDialog.d = n8 = o.a.i() ^ 1;
                                    this.v0();
                                    object2 = KidsAccountManager.a;
                                    object3 = ((KidsAccountManager)object2).f();
                                    if (object3 == null) break block25;
                                    if (linearLayout2 != null) {
                                        n8 = 0;
                                        object2 = null;
                                        linearLayout2.setVisibility(0);
                                    }
                                    if (linearLayout != null) {
                                        linearLayout.setVisibility(n9);
                                    }
                                    if ((object2 = ((KidsProfile)object3).getAvatarLocalPath()) == null || (n12 = object2.length()) == 0) break block26;
                                    object4 = Glide.with(this.requireContext());
                                    object6 = new File((String)object2);
                                    object2 = ((RequestManager)object4).load((File)object6).into(imageView);
                                    Intrinsics.e(object2);
                                    break block27;
                                }
                                try {
                                    object2 = Result.Companion;
                                    if (imageView == null) break block22;
                                    n8 = R$drawable.ic_kids_avatar;
                                    imageView.setImageResource(n8);
                                    object5 = Unit.a;
                                    break block23;
                                }
                                catch (Throwable throwable2) {
                                    break block24;
                                }
                            }
                            n10 = 0;
                            object5 = null;
                        }
                        object2 = Result.constructor-impl(object5);
                        break block28;
                    }
                    object4 = Result.Companion;
                    object2 = Result.constructor-impl(ResultKt.a(throwable2));
                }
                Result.box-impl(object2);
            }
            if (tnTextView != null) {
                object2 = ((KidsProfile)object3).getName();
                tnTextView.setText((CharSequence)object2);
            }
            object2 = new g(accountSwitchDialog, (KidsProfile)object3);
            linearLayout2.setOnClickListener((View.OnClickListener)object2);
            return;
        }
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(n9);
        }
        if (linearLayout != null) {
            n8 = 0;
            object2 = null;
            linearLayout.setVisibility(0);
        }
        if (bLConstraintLayout == null) return;
        object2 = new h(accountSwitchDialog);
        object = bLConstraintLayout;
        bLConstraintLayout.setOnClickListener((View.OnClickListener)object2);
    }

    private static final void j0(AccountSwitchDialog accountSwitchDialog, View view) {
        accountSwitchDialog.t0();
    }

    private static final void k0(AccountSwitchDialog accountSwitchDialog, View view) {
        accountSwitchDialog.t0();
    }

    private static final void l0(AccountSwitchDialog object, View object2) {
        object2 = ((Fragment)object).requireContext();
        Intrinsics.g(object2, "requireContext(...)");
        ((DialogFragment)object).dismissAllowingStateLoss();
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string2 = "AccountSwitchDialog";
        String string3 = "login adult account.";
        a$a.f(a$a, string2, string3, false, n8, null);
        object = new Object[]{};
        Class<ILoginApi> clazz = ILoginApi.class;
        object = (ILoginApi)TheRouter.d(clazz, (Object[])object);
        if (object != null) {
            object.j((Context)object2);
        }
    }

    private static final void m0(AccountSwitchDialog accountSwitchDialog, String string2, String string3, View view) {
        a$a.f(lg.a.a, "AccountSwitchDialog", "enter manage profile.", false, 4, null);
        accountSwitchDialog.dismissAllowingStateLoss();
        accountSwitchDialog.r0("manage_profile");
        ManageProfilesActivity.a.a(string2, string3);
    }

    private static final ILoginApi mLoginApi_delegate$lambda$0() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private static final void n0(AccountSwitchDialog accountSwitchDialog, KidsProfile object, View object2) {
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string2 = "AccountSwitchDialog";
        String string3 = "switch to kids.";
        a$a.f(a$a, string2, string3, false, n8, null);
        object2 = o.a;
        boolean bl = ((o)object2).i();
        if (!bl) {
            bl = false;
            accountSwitchDialog.d = false;
            accountSwitchDialog.v0();
            object2 = KidsAccountManager.a;
            ((KidsAccountManager)object2).c((KidsProfile)object);
            accountSwitchDialog.dismissAllowingStateLoss();
            object = "profile";
            accountSwitchDialog.r0((String)object);
        } else {
            accountSwitchDialog.dismissAllowingStateLoss();
        }
    }

    private static final void o0(AccountSwitchDialog accountSwitchDialog, View callback) {
        a$a.f(lg.a.a, "AccountSwitchDialog", "start create kids account.", false, 4, null);
        callback = accountSwitchDialog.requireActivity();
        Intrinsics.g(callback, "requireActivity(...)");
        accountSwitchDialog.dismissAllowingStateLoss();
        CreateKidsProfileDialog$a.b(CreateKidsProfileDialog.h, false, false, false, 7, null).X((Context)((Object)callback), "CreateKidsProfileDialog");
    }

    private final void p0() {
        Object object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            int n8;
            WindowManager.LayoutParams layoutParams = ((Window)object).getAttributes();
            layoutParams.width = -1;
            layoutParams.height = n8 = -2;
            ((Window)object).setAttributes(layoutParams);
            int n9 = 80;
            ((Window)object).setGravity(n9);
        }
    }

    private static final void q0(AccountSwitchDialog accountSwitchDialog, View object) {
        boolean bl = accountSwitchDialog.c;
        if (bl) {
            object = KidsAccountManager.a;
            ((KidsAccountManager)object).l();
        }
        accountSwitchDialog.dismissAllowingStateLoss();
        accountSwitchDialog.r0("close");
    }

    private final void r0(String object) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("dialog_name", "profile_select");
        hashMap.put("module_name", (String)object);
        object = i.a;
        String string2 = this.b;
        ((i)object).p(string2, hashMap);
    }

    private final void s0() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("dialog_name", "profile_select");
        i i8 = i.a;
        String string2 = this.b;
        i8.s(string2, "dialog_show", hashMap);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final void t0() {
        Object object = lg.a.a;
        int n8 = 4;
        Object object2 = "AccountSwitchDialog";
        Object object3 = "switch to adult.";
        PinInputDialog$a pinInputDialog$a = null;
        a$a.f((a$a)object, (String)object2, (String)object3, false, n8, null);
        this.r0("profile");
        object = o.a;
        boolean bl = ((o)object).i();
        if (bl) {
            String string2;
            this.d = bl = true;
            this.v0();
            object = this.requireActivity();
            Intrinsics.g(object, "requireActivity(...)");
            object2 = KidsAccountManager.a;
            object3 = ((KidsAccountManager)object2).f();
            if (object3 == null || (string2 = ((KidsProfile)object3).getKidsId()) == null) return;
            this.dismissAllowingStateLoss();
            boolean bl2 = ((KidsAccountManager)object2).i();
            if (bl2) {
                pinInputDialog$a = PinInputDialog.o;
                pw.i i8 = new pw.i();
                int n9 = 2;
                object2 = PinInputDialog$a.d(pinInputDialog$a, string2, false, i8, n9, null);
                object3 = "PinInputDialog";
                ((BaseDialog)object2).X((Context)object, (String)object3);
                return;
            } else {
                ((KidsAccountManager)object2).d();
            }
            return;
        } else {
            this.dismissAllowingStateLoss();
        }
    }

    private static final Unit u0() {
        KidsAccountManager.a.d();
        return Unit.a;
    }

    private final void v0() {
        boolean bl;
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            bl = this.d;
            frameLayout.setSelected(bl);
        }
        if ((frameLayout = this.f) != null) {
            bl = this.d ^ true;
            frameLayout.setSelected(bl);
        }
    }

    public void onAttach(Context object) {
        Intrinsics.h(object, "context");
        super.onAttach((Context)object);
        object = this.requireActivity().getClass().getSimpleName();
        Intrinsics.g(object, "getSimpleName(...)");
        this.b = object;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Object object = lg.a.a;
        int n8 = 4;
        String string2 = "AccountSwitchDialog";
        String string3 = "dialog show.";
        a$a.f((a$a)object, string2, string3, false, n8, null);
        int n9 = 2;
        boolean bl = false;
        object = null;
        this.setStyle(n9, 0);
        bundle = this.getArguments();
        if (bundle != null) {
            object = "arg_record_dismiss_on_close";
            bl = bundle.getBoolean((String)object);
        }
        this.c = bl;
        this.s0();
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
        int n8 = R$id.ringAdult;
        this.e = object = (FrameLayout)view.findViewById(n8);
        n8 = R$id.ringKids;
        this.f = object = (FrameLayout)view.findViewById(n8);
        this.p0();
        this.i0(view);
        n8 = R$id.ivClose;
        view = (ImageView)view.findViewById(n8);
        if (view != null) {
            object = new a(this);
            view.setOnClickListener((View.OnClickListener)object);
        }
    }
}

