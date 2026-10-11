/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.w;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.content.b;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.cloud.hisavana.sdk.common.util.n0;
import com.google.android.material.R$id;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.ui.PhoneBottomSheetFragment$a;
import com.transsion.rewardscenter.ui.PhoneBottomSheetFragment$b;
import com.transsion.rewardscenter.ui.n;
import com.transsion.rewardscenter.ui.o;
import com.transsion.rewardscenter.ui.p;
import com.transsion.rewardscenter.ui.q;
import com.transsion.rewardscenter.ui.r;
import com.transsion.rewardscenter.ui.s;
import com.transsion.rewardscenter.ui.t;
import com.transsion.rewardscenter.ui.u;
import com.transsion.rewardscenter.utils.c;
import com.transsion.rewardscenterapi.SkuPoint;
import com.transsion.rewardscenterapi.TopUpType;
import com.transsnet.loginapi.bean.Country;
import f.a;
import f.j;
import java.math.BigDecimal;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import vp.e;

public final class PhoneBottomSheetFragment
extends BottomSheetDialogFragment {
    public static final PhoneBottomSheetFragment$a e;
    public static final int f;
    private e b;
    private Country c;
    private final androidx.activity.result.b d;

    static {
        PhoneBottomSheetFragment$a phoneBottomSheetFragment$a;
        e = phoneBottomSheetFragment$a = new PhoneBottomSheetFragment$a(null);
        f = 8;
    }

    public PhoneBottomSheetFragment() {
        Object object = new Country();
        this.c = object;
        object = new j();
        o o8 = new o(this);
        object = this.registerForActivityResult((a)object, o8);
        Intrinsics.g(object, "registerForActivityResult(...)");
        this.d = object;
    }

    public static /* synthetic */ void b0(com.google.android.material.bottomsheet.c c9, DialogInterface dialogInterface) {
        PhoneBottomSheetFragment.w0(c9, dialogInterface);
    }

    public static /* synthetic */ void c0(PhoneBottomSheetFragment phoneBottomSheetFragment, View view) {
        PhoneBottomSheetFragment.u0(phoneBottomSheetFragment, view);
    }

    public static /* synthetic */ void d0(PhoneBottomSheetFragment phoneBottomSheetFragment, View view) {
        PhoneBottomSheetFragment.p0(phoneBottomSheetFragment, view);
    }

    public static /* synthetic */ void e0(PhoneBottomSheetFragment phoneBottomSheetFragment, View view) {
        PhoneBottomSheetFragment.q0(phoneBottomSheetFragment, view);
    }

    public static /* synthetic */ void f0(PhoneBottomSheetFragment phoneBottomSheetFragment, ActivityResult activityResult) {
        PhoneBottomSheetFragment.l0(phoneBottomSheetFragment, activityResult);
    }

    public static /* synthetic */ void g0(PhoneBottomSheetFragment phoneBottomSheetFragment, View view) {
        PhoneBottomSheetFragment.o0(phoneBottomSheetFragment, view);
    }

    public static /* synthetic */ void h0(PhoneBottomSheetFragment phoneBottomSheetFragment) {
        PhoneBottomSheetFragment.x0(phoneBottomSheetFragment);
    }

    public static /* synthetic */ void i0(PhoneBottomSheetFragment phoneBottomSheetFragment, View view) {
        PhoneBottomSheetFragment.r0(phoneBottomSheetFragment, view);
    }

    private final void j0(boolean bl) {
        float f9;
        int n8;
        CharSequence charSequence = this.m0().c.getText();
        if (charSequence != null) {
            charSequence = ((Object)charSequence).toString();
        } else {
            n8 = 0;
            charSequence = null;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        Object object = com.transsion.rewardscenter.utils.c.a;
        boolean n9 = ((c)object).b((String)charSequence);
        ((View)this.m0().b).setEnabled(n9);
        Object object2 = this.m0().b;
        if (n9) {
            int n10 = 1065353216;
            f9 = 1.0f;
        } else {
            int n11 = 1053609165;
            f9 = 0.4f;
        }
        ((View)object2).setAlpha(f9);
        object = this.m0().e;
        object2 = "ivClear";
        Intrinsics.g(object, (String)object2);
        int n12 = charSequence.length();
        int n13 = 0;
        if (n12 > 0) {
            n12 = 1;
        } else {
            n12 = 0;
            object2 = null;
        }
        if (n12 == 0) {
            n13 = 8;
        }
        ((View)object).setVisibility(n13);
        if (bl) {
            AppCompatEditText appCompatEditText = this.m0().c;
            n8 = ((String)charSequence).length();
            appCompatEditText.setSelection(n8);
        }
    }

    static /* synthetic */ void k0(PhoneBottomSheetFragment phoneBottomSheetFragment, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        phoneBottomSheetFragment.j0(bl);
    }

    private static final void l0(PhoneBottomSheetFragment object, ActivityResult object2) {
        Object object3 = "result";
        Intrinsics.h(object2, (String)object3);
        int n8 = ((ActivityResult)object2).getResultCode();
        int n9 = -1;
        if (n8 == n9) {
            String string2;
            object2 = ((ActivityResult)object2).getData();
            n8 = 0;
            object3 = null;
            if (object2 != null) {
                string2 = "countryCode";
                object2 = ((Intent)object2).getSerializableExtra(string2);
            } else {
                object2 = null;
            }
            n9 = object2 instanceof Country;
            if (n9 != 0) {
                object3 = object2;
                object3 = (Country)object2;
            }
            if (object3 != null) {
                ((PhoneBottomSheetFragment)object).c = object3;
                object = ((PhoneBottomSheetFragment)object).b;
                if (object != null) {
                    object = ((e)object).j;
                    object2 = ((Country)object3).getCode();
                    object3 = new StringBuilder();
                    string2 = "+";
                    ((StringBuilder)object3).append(string2);
                    ((StringBuilder)object3).append((String)object2);
                    object2 = ((StringBuilder)object3).toString();
                    ((TextView)object).setText((CharSequence)object2);
                }
            }
        }
    }

    private final e m0() {
        e e9 = this.b;
        Intrinsics.e(e9);
        return e9;
    }

    private final void n0() {
        View view = this.m0().d;
        View.OnClickListener onClickListener = new r(this);
        view.setOnClickListener(onClickListener);
        view = this.m0().f;
        onClickListener = new s(this);
        view.setOnClickListener(onClickListener);
        view = this.m0().g;
        onClickListener = new t(this);
        view.setOnClickListener(onClickListener);
        view = this.m0().b;
        onClickListener = new u(this);
        view.setOnClickListener(onClickListener);
    }

    private static final void o0(PhoneBottomSheetFragment phoneBottomSheetFragment, View view) {
        phoneBottomSheetFragment.dismiss();
    }

    private static final void p0(PhoneBottomSheetFragment phoneBottomSheetFragment, View view) {
        phoneBottomSheetFragment.dismiss();
    }

    private static final void q0(PhoneBottomSheetFragment phoneBottomSheetFragment, View object) {
        object = TheRouter.c("/loginapi/select_country");
        Context context = phoneBottomSheetFragment.requireContext();
        object = ((Navigator)object).l(context);
        phoneBottomSheetFragment.d.a(object);
    }

    private static final void r0(PhoneBottomSheetFragment object, View view) {
        Object object2;
        boolean bl;
        int n8 = 1;
        Object object3 = ((PhoneBottomSheetFragment)object).b;
        if (object3 == null) {
            return;
        }
        Object object4 = ((e)object3).c.getText();
        int n9 = 0;
        Object object5 = null;
        if ((object4 = object4 != null ? object4.toString() : null) == null) {
            object4 = "";
        }
        if (!(bl = StringsKt.q0((CharSequence)object4)) && (bl = ((c)(object2 = com.transsion.rewardscenter.utils.c.a)).b((String)object4))) {
            object5 = ((Fragment)object).getArguments();
            object2 = "source";
            if (object5 != null) {
                n9 = ((BaseBundle)object5).getInt((String)object2);
            } else {
                object5 = TopUpType.BANNER;
                n9 = ((TopUpType)((Object)object5)).getValue();
            }
            ((View)((e)object3).b).setEnabled(false);
            ((e)object3).b.setAlpha(0.4f);
            object3 = ((Fragment)object).getParentFragmentManager();
            object5 = n9;
            object5 = TuplesKt.a(object2, object5);
            object2 = ((PhoneBottomSheetFragment)object).c.getCode();
            object2 = TuplesKt.a("cc", object2);
            object = ((PhoneBottomSheetFragment)object).c.getCountry_s();
            object = TuplesKt.a("iso", object);
            object4 = TuplesKt.a("number", object4);
            Pair[] pairArray = new Pair[4];
            pairArray[0] = object5;
            pairArray[n8] = object2;
            pairArray[2] = object;
            pairArray[3] = object4;
            object = androidx.core.os.d.b(pairArray);
            ((FragmentManager)object3).F1("phone_bottom_sheet_result", (Bundle)object);
            return;
        }
        PhoneBottomSheetFragment.k0((PhoneBottomSheetFragment)object, false, n8, null);
    }

    private final void s0() {
        boolean bl;
        Object object = com.transsion.rewardscenter.utils.c.a.a();
        Object object2 = this.c;
        CharSequence charSequence = (String)((Triple)object).getFirst();
        ((Country)object2).setCode((String)charSequence);
        charSequence = (String)((Triple)object).getSecond();
        ((Country)object2).setCountry_s((String)charSequence);
        Object object3 = lg.a.a;
        object2 = this.c;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("initCountry --> country: ");
        ((StringBuilder)charSequence).append(object2);
        String string2 = ((StringBuilder)charSequence).toString();
        int n8 = 4;
        String string3 = "RewardsCenter";
        a$a.f((a$a)object3, string3, string2, false, n8, null);
        object2 = this.c.getCode();
        if (object2 != null) {
            bl = StringsKt.q0((CharSequence)object2);
            boolean bl2 = true;
            if ((bl ^= bl2) == bl2) {
                object2 = this.m0().j;
                charSequence = this.c.getCode();
                object3 = new StringBuilder();
                string3 = "+";
                ((StringBuilder)object3).append(string3);
                ((StringBuilder)object3).append((String)charSequence);
                charSequence = ((StringBuilder)object3).toString();
                ((TextView)object2).setText(charSequence);
            }
        }
        if (!(bl = StringsKt.q0((CharSequence)(object2 = (CharSequence)((Triple)object).getThird())))) {
            object2 = this.m0().c;
            object = (CharSequence)((Triple)object).getThird();
            ((TextView)object2).setText((CharSequence)object);
        }
    }

    private final void t0() {
        this.j0(true);
        View view = this.m0().c;
        Intrinsics.g(view, "etPhone");
        Object object = new PhoneBottomSheetFragment$b(this);
        ((TextView)view).addTextChangedListener((TextWatcher)object);
        view = this.m0().e;
        object = new q(this);
        view.setOnClickListener((View.OnClickListener)object);
    }

    private static final void u0(PhoneBottomSheetFragment phoneBottomSheetFragment, View view) {
        phoneBottomSheetFragment.m0().c.setText("");
    }

    private final void v0() {
        int n8;
        Object object;
        Object object2 = this.getArguments();
        if (object2 != null) {
            object = "source";
            n8 = ((BaseBundle)object2).getInt((String)object);
        } else {
            object2 = TopUpType.BANNER;
            n8 = ((TopUpType)((Object)object2)).getValue();
        }
        object = TopUpType.PHONE_CREDIT;
        int n9 = ((TopUpType)((Object)object)).getValue();
        Object object3 = "tvSubtitle";
        CharSequence charSequence = "tvPrice";
        int n10 = 8;
        if (n8 == n9) {
            object2 = this.m0().k;
            Intrinsics.g(object2, (String)charSequence);
            ((View)object2).setVisibility(n10);
            object2 = this.m0().m;
            Intrinsics.g(object2, (String)object3);
            ((View)object2).setVisibility(n10);
            object2 = this.m0().b;
            n9 = R$string.redeem_continue;
            object = this.getString(n9);
            ((TextView)object2).setText((CharSequence)object);
            return;
        }
        object2 = this.getArguments();
        n9 = 0;
        object = null;
        if (object2 != null) {
            String string2 = "sku_point";
            object2 = ((Bundle)object2).getSerializable(string2);
        } else {
            n8 = 0;
            object2 = null;
        }
        boolean bl = object2 instanceof SkuPoint;
        if (bl) {
            object = object2;
            object = (SkuPoint)object2;
        }
        if (object == null) {
            object2 = this.m0().k;
            Intrinsics.g(object2, (String)charSequence);
            ((View)object2).setVisibility(n10);
            object2 = this.m0().m;
            Intrinsics.g(object2, (String)object3);
            ((View)object2).setVisibility(n10);
            return;
        }
        object2 = ((SkuPoint)object).getCurrencySymbol();
        if (object2 == null) {
            object2 = "";
        }
        object = String.valueOf(((SkuPoint)object).getPrice());
        object3 = new BigDecimal((String)object);
        object = n0.a((BigDecimal)object3).toPlainString();
        object3 = this.m0().k;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append((String)object2);
        ((StringBuilder)charSequence).append((String)object);
        charSequence = ((StringBuilder)charSequence).toString();
        ((TextView)object3).setText(charSequence);
        object3 = this.m0().m;
        int n11 = R$string.payment_sheet_tips;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append((String)object);
        object2 = stringBuilder.toString();
        object = new Object[]{object2};
        object2 = this.getString(n11, (Object[])object);
        ((TextView)object3).setText((CharSequence)object2);
    }

    private static final void w0(com.google.android.material.bottomsheet.c object, DialogInterface dialogInterface) {
        int n8 = R$id.design_bottom_sheet;
        if ((object = ((w)object).findViewById(n8)) != null) {
            object = BottomSheetBehavior.m0((View)object);
            ((BottomSheetBehavior)object).U0(3);
            n8 = 1;
            ((BottomSheetBehavior)object).T0(n8 != 0);
        }
    }

    private static final void x0(PhoneBottomSheetFragment object) {
        Object object2 = ((PhoneBottomSheetFragment)object).b;
        if (object2 == null) {
            return;
        }
        if ((object = ((Fragment)object).getContext()) == null) {
            return;
        }
        ((e)object2).c.requestFocus();
        Class<InputMethodManager> clazz = InputMethodManager.class;
        object = (InputMethodManager)androidx.core.content.b.getSystemService((Context)object, clazz);
        if (object != null) {
            object2 = ((e)object2).c;
            int n8 = 1;
            ((InputMethodManager)object).showSoftInput((View)object2, n8);
        }
    }

    public Dialog onCreateDialog(Bundle object) {
        object = super.onCreateDialog((Bundle)object);
        Intrinsics.f(object, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        object = (com.google.android.material.bottomsheet.c)object;
        Object object2 = ((Dialog)object).getWindow();
        if (object2 != null) {
            int n8 = 16;
            ((Window)object2).setSoftInputMode(n8);
        }
        object2 = new p((com.google.android.material.bottomsheet.c)object);
        ((Dialog)object).setOnShowListener((DialogInterface.OnShowListener)object2);
        return object;
    }

    public View onCreateView(LayoutInflater object, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.h(object, "inflater");
        this.b = object = vp.e.c((LayoutInflater)object, viewGroup, false);
        object = this.m0().b();
        Intrinsics.g(object, "getRoot(...)");
        return object;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.b = null;
    }

    public void onViewCreated(View view, Bundle object) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, (Bundle)object);
        this.s0();
        this.v0();
        this.t0();
        this.n0();
        view = this.m0().c;
        object = new n(this);
        view.post((Runnable)object);
    }
}

