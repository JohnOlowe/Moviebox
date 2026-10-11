/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.b0;
import androidx.lifecycle.u;
import com.blankj.utilcode.util.KeyboardUtils;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import com.transsion.rewardscenter.R$color;
import com.transsion.rewardscenter.R$drawable;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.model.ClaimRewardViewModel;
import com.transsion.rewardscenter.ui.ClaimRewardActivity;
import com.transsion.rewardscenter.ui.ClaimRewardFragment$a;
import com.transsion.rewardscenter.ui.ClaimRewardFragment$b;
import com.transsion.rewardscenter.ui.ClaimRewardFragment$c;
import com.transsion.rewardscenter.ui.ClaimRewardFragment$d;
import com.transsion.rewardscenter.ui.ClaimRewardFragment$e;
import com.transsion.rewardscenter.ui.ClaimRewardFragment$special$$inlined$viewModels$default$1;
import com.transsion.rewardscenter.ui.ClaimRewardFragment$special$$inlined$viewModels$default$2;
import com.transsion.rewardscenter.ui.ClaimRewardFragment$special$$inlined$viewModels$default$3;
import com.transsion.rewardscenter.ui.FitStatusBarFragment;
import com.transsion.rewardscenter.ui.a;
import com.transsion.rewardscenter.ui.b;
import com.transsion.rewardscenter.ui.c;
import com.transsion.rewardscenter.ui.d;
import com.transsion.rewardscenter.ui.e;
import com.transsion.rewardscenter.ui.f;
import com.transsion.rewardscenter.ui.g;
import com.transsion.rewardscenter.ui.h;
import com.transsion.rewardscenter.ui.i;
import com.transsion.rewardscenter.ui.j;
import com.transsion.rewardscenter.ui.k;
import com.transsion.rewardscenter.ui.l;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenterapi.ClaimReceiverRequest;
import com.transsion.rewardscenterapi.PhoneInfo;
import com.transsnet.loginapi.bean.Country;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;

public final class ClaimRewardFragment
extends FitStatusBarFragment {
    public static final ClaimRewardFragment$a h;
    public static final int i;
    private final Lazy b;
    private final Lazy c;
    private String d;
    private Country e;
    private Country f;
    private String g;

    static {
        ClaimRewardFragment$a claimRewardFragment$a;
        h = claimRewardFragment$a = new ClaimRewardFragment$a(null);
        i = 8;
    }

    public ClaimRewardFragment() {
        Object object = new k();
        this.b = object = LazyKt.b((Function0)object);
        object = new ClaimRewardFragment$special$$inlined$viewModels$default$1(this);
        Object object2 = Reflection.b(ClaimRewardViewModel.class);
        ClaimRewardFragment$special$$inlined$viewModels$default$2 claimRewardFragment$special$$inlined$viewModels$default$2 = new ClaimRewardFragment$special$$inlined$viewModels$default$2((Function0)object);
        ClaimRewardFragment$special$$inlined$viewModels$default$3 claimRewardFragment$special$$inlined$viewModels$default$3 = new ClaimRewardFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.c = object = FragmentViewModelLazyKt.a(this, (KClass)object2, claimRewardFragment$special$$inlined$viewModels$default$2, claimRewardFragment$special$$inlined$viewModels$default$3);
        this.d = object = "";
        this.e = object2 = new Country();
        this.f = object2 = new Country();
        this.g = object;
    }

    public static /* synthetic */ void A0(ClaimRewardFragment claimRewardFragment, View view, boolean bl) {
        ClaimRewardFragment.R0(claimRewardFragment, view, bl);
    }

    public static /* synthetic */ Unit B0(ClaimRewardFragment claimRewardFragment, Boolean bl) {
        return ClaimRewardFragment.X0(claimRewardFragment, bl);
    }

    public static /* synthetic */ void C0(ClaimRewardFragment claimRewardFragment, View view, boolean bl) {
        ClaimRewardFragment.T0(claimRewardFragment, view, bl);
    }

    public static /* synthetic */ void D0(ClaimRewardFragment claimRewardFragment, View view) {
        ClaimRewardFragment.P0(claimRewardFragment, view);
    }

    private final void E0(View object, EditText editText) {
        int n8;
        if (object != null) {
            n8 = R$drawable.phone_input_bg;
            ((View)object).setBackgroundResource(n8);
        }
        if (editText != null) {
            object = this.requireContext();
            n8 = com.transsion.baseui.R$color.base_white_30_p;
            int n9 = androidx.core.content.b.getColor((Context)object, n8);
            editText.setHintTextColor(n9);
        }
    }

    static /* synthetic */ void F0(ClaimRewardFragment claimRewardFragment, View view, EditText view2, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            boolean bl = view instanceof EditText;
            if (bl) {
                view2 = view;
                view2 = (EditText)view;
            } else {
                bl = false;
                view2 = null;
            }
        }
        claimRewardFragment.E0(view, (EditText)view2);
    }

    private final void G0() {
        Object object = Result.Companion;
        object = this.I0();
        ((DialogFragment)object).dismissAllowingStateLoss();
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            Object object2 = ResultKt.a(throwable);
            Result.constructor-impl(object2);
        }
    }

    private final String H0() {
        Object object = this.f;
        if (object == null || (object = ((Country)object).getCode()) == null) {
            object = this.J0();
        }
        return object;
    }

    private final BaseMemberLoadingDialog I0() {
        return (BaseMemberLoadingDialog)this.b.getValue();
    }

    private final String J0() {
        Object object = this.e;
        if (object == null || (object = ((Country)object).getCode()) == null) {
            object = this.g;
        }
        return object;
    }

    private final ClaimRewardViewModel L0() {
        return (ClaimRewardViewModel)this.c.getValue();
    }

    private final void M0() {
        Object object = com.transsion.rewardscenter.utils.c.a.a();
        Object object2 = this.e;
        String string2 = (String)((Triple)object).getFirst();
        ((Country)object2).setCode(string2);
        string2 = (String)((Triple)object).getSecond();
        ((Country)object2).setCountry_s(string2);
        object2 = this.e;
        this.c1((Country)object2);
        object2 = (CharSequence)((Triple)object).getThird();
        boolean bl = StringsKt.q0((CharSequence)object2);
        if (!bl && (object2 = (vp.c)this.getMViewBinding()) != null && (object2 = ((vp.c)object2).g) != null) {
            object = (CharSequence)((Triple)object).getThird();
            ((TextView)object2).setText((CharSequence)object);
        }
    }

    private static final void N0(ClaimRewardFragment object, View view) {
        if ((object = ((Fragment)object).getActivity()) != null && (object = ((ComponentActivity)object).getOnBackPressedDispatcher()) != null) {
            ((OnBackPressedDispatcher)object).l();
        }
    }

    private static final void O0(ClaimRewardFragment claimRewardFragment, View view) {
        Navigator.y(TheRouter.c("/loginapi/select_country"), claimRewardFragment, 1001, null, 4, null);
    }

    private static final void P0(ClaimRewardFragment claimRewardFragment, View view) {
        Navigator.y(TheRouter.c("/loginapi/select_country"), claimRewardFragment, 1002, null, 4, null);
    }

    private static final Unit Q0(ClaimRewardFragment claimRewardFragment, CharSequence charSequence, int n8, int n9, int n10) {
        claimRewardFragment.d1();
        return Unit.a;
    }

    private static final void R0(ClaimRewardFragment claimRewardFragment, View object, boolean bl) {
        if (bl) {
            object = (vp.c)claimRewardFragment.getMViewBinding();
            bl = false;
            object = object != null ? ((vp.c)object).f : null;
            int n8 = 2;
            ClaimRewardFragment.F0(claimRewardFragment, (View)object, null, n8, null);
        } else {
            claimRewardFragment.f1();
        }
    }

    private static final void S0(ClaimRewardFragment claimRewardFragment, View object, boolean bl) {
        if (bl) {
            object = (vp.c)claimRewardFragment.getMViewBinding();
            bl = false;
            EditText editText = null;
            object = object != null ? ((vp.c)object).l : null;
            vp.c c9 = (vp.c)claimRewardFragment.getMViewBinding();
            if (c9 != null) {
                editText = c9.g;
            }
            claimRewardFragment.E0((View)object, editText);
        } else {
            claimRewardFragment.g1();
        }
    }

    private static final void T0(ClaimRewardFragment claimRewardFragment, View object, boolean bl) {
        if (bl) {
            object = (vp.c)claimRewardFragment.getMViewBinding();
            bl = false;
            object = object != null ? ((vp.c)object).c : null;
            int n8 = 2;
            ClaimRewardFragment.F0(claimRewardFragment, (View)object, null, n8, null);
        } else {
            claimRewardFragment.e1();
        }
    }

    private static final Unit U0(ClaimRewardFragment claimRewardFragment, View view) {
        Intrinsics.h(view, "it");
        KeyboardUtils.d(claimRewardFragment.requireActivity());
        claimRewardFragment.b1();
        return Unit.a;
    }

    private static final Unit V0(ClaimRewardFragment claimRewardFragment, Boolean bl) {
        boolean bl2 = bl;
        if (bl2) {
            claimRewardFragment.showLoading();
        } else {
            claimRewardFragment.G0();
        }
        return Unit.a;
    }

    private static final Unit W0(ClaimRewardFragment claimRewardFragment, Pair object) {
        String string2 = (String)((Pair)object).getFirst();
        boolean bl = Intrinsics.c(string2, "400");
        String string3 = "getString(...)";
        if (bl) {
            if ((object = (String)((Pair)object).getSecond()) == null) {
                int n8 = R$string.claim_failed;
                object = claimRewardFragment.getString(n8);
                Intrinsics.g(object, string3);
            }
        } else {
            int n9 = R$string.claim_failed;
            object = claimRewardFragment.getString(n9);
            Intrinsics.g(object, string3);
        }
        p.a(false, (String)object);
        return Unit.a;
    }

    private static final Unit X0(ClaimRewardFragment e9, Boolean bl) {
        Boolean bl2 = Boolean.TRUE;
        boolean bl3 = Intrinsics.c(bl, bl2);
        if (bl3 && (e9 = (bl3 = (e9 = ((Fragment)e9).getActivity()) instanceof ClaimRewardActivity) ? (ClaimRewardActivity)e9 : null) != null) {
            ((ClaimRewardActivity)e9).G0();
        }
        return Unit.a;
    }

    private static final BaseMemberLoadingDialog Y0() {
        BaseMemberLoadingDialog baseMemberLoadingDialog = new BaseMemberLoadingDialog();
        return baseMemberLoadingDialog;
    }

    private final void Z0(View object, EditText editText) {
        int n8;
        if (object != null) {
            n8 = R$drawable.phone_input_error_bg;
            ((View)object).setBackgroundResource(n8);
        }
        if (editText != null) {
            object = this.requireContext();
            n8 = R$color.input_error_hint;
            int n9 = androidx.core.content.b.getColor((Context)object, n8);
            editText.setHintTextColor(n9);
        }
    }

    static /* synthetic */ void a1(ClaimRewardFragment claimRewardFragment, View view, EditText view2, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            boolean bl = view instanceof EditText;
            if (bl) {
                view2 = view;
                view2 = (EditText)view;
            } else {
                bl = false;
                view2 = null;
            }
        }
        claimRewardFragment.Z0(view, (EditText)view2);
    }

    private final void b1() {
        boolean bl = this.f1();
        boolean bl2 = this.g1();
        boolean bl3 = this.e1();
        if (bl && bl2 && bl3) {
            boolean bl4;
            Object object;
            boolean bl5;
            Object object2;
            Object object3 = (vp.c)this.getMViewBinding();
            bl2 = false;
            Object object4 = null;
            if (object3 != null && (object3 = ((vp.c)object3).f) != null && (object3 = ((EditText)object3).getText()) != null) {
                object3 = object3.toString();
            } else {
                bl = false;
                object3 = null;
            }
            Object object5 = "";
            Object object6 = object3 == null ? object5 : object3;
            object3 = (vp.c)this.getMViewBinding();
            if (object3 != null && (object3 = ((vp.c)object3).g) != null && (object3 = ((EditText)object3).getText()) != null) {
                object3 = object3.toString();
            } else {
                bl = false;
                object3 = null;
            }
            if (object3 == null) {
                object3 = object5;
            }
            if ((object2 = (object2 = (vp.c)this.getMViewBinding()) != null && (object2 = ((vp.c)object2).d) != null && (object2 = ((EditText)object2).getText()) != null ? object2.toString() : null) == null) {
                object2 = object5;
            }
            if (bl5 = StringsKt.q0((CharSequence)object2)) {
                object2 = null;
            }
            if ((object = (vp.c)this.getMViewBinding()) != null && (object = ((vp.c)object).c) != null && (object = ((EditText)object).getText()) != null) {
                object = object.toString();
            } else {
                bl5 = false;
                object = null;
            }
            Object object7 = object == null ? object5 : object;
            object = (vp.c)this.getMViewBinding();
            if (object != null && (object = ((vp.c)object).h) != null && (object = ((EditText)object).getText()) != null) {
                object = object.toString();
            } else {
                bl5 = false;
                object = null;
            }
            if (object == null) {
                object = object5;
            }
            Object object8 = (bl4 = StringsKt.q0((CharSequence)object)) ? null : object;
            object = (vp.c)this.getMViewBinding();
            if (object != null && (object = ((vp.c)object).e) != null && (object = ((EditText)object).getText()) != null) {
                object = object.toString();
            } else {
                bl5 = false;
                object = null;
            }
            if (object != null) {
                object5 = object;
            }
            bl5 = StringsKt.q0((CharSequence)object5);
            Object object9 = bl5 ? null : object5;
            object4 = CollectionsKt.c();
            object = this.J0();
            Object object10 = this.e.getCountry_s();
            object5 = new PhoneInfo((String)object, (String)object3, (String)object10);
            object4.add(object5);
            if (object2 != null) {
                object5 = this.H0();
                object = this.f.getCountry_s();
                object3 = new PhoneInfo((String)object5, (String)object2, (String)object);
                object4.add(object3);
            }
            object10 = CollectionsKt.a((List)object4);
            object3 = this.L0();
            object = this.d;
            object2 = object4;
            object4 = new ClaimReceiverRequest((String)object, (String)object6, (List)object10, (String)object9, (String)object7, (String)object8);
            ((ClaimRewardViewModel)object3).h((ClaimReceiverRequest)object4);
        }
    }

    private final void c1(Country object) {
        this.f = object;
        Object object2 = ((Country)object).getCode();
        Object object3 = "";
        if (object2 == null) {
            object2 = object3;
        }
        Object object4 = new StringBuilder();
        String string2 = "+";
        ((StringBuilder)object4).append(string2);
        ((StringBuilder)object4).append((String)object2);
        object2 = ((StringBuilder)object4).toString();
        object4 = (vp.c)this.getMViewBinding();
        if (object4 != null && (object4 = ((vp.c)object4).q) != null) {
            ((TextView)object4).setText((CharSequence)object2);
        }
        if ((object = ((Country)object).getCode()) != null) {
            object3 = object;
        }
        object = new StringBuilder();
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append((String)object3);
        object = ((StringBuilder)object).toString();
        object2 = (vp.c)this.getMViewBinding();
        if (object2 != null && (object2 = ((vp.c)object2).p) != null) {
            ((TextView)object2).setText((CharSequence)object);
        }
    }

    private final void d1() {
        Object object;
        Object object2;
        float f9;
        int n8;
        Object object3 = (vp.c)this.getMViewBinding();
        Object object4 = null;
        if (object3 != null && (object3 = ((vp.c)object3).f) != null && (object3 = ((EditText)object3).getText()) != null) {
            object3 = object3.toString();
        } else {
            n8 = 0;
            object3 = null;
            f9 = 0.0f;
        }
        String string2 = "";
        if (object3 == null) {
            object3 = string2;
        }
        if ((object2 = (object2 = (vp.c)this.getMViewBinding()) != null && (object2 = ((vp.c)object2).g) != null && (object2 = ((EditText)object2).getText()) != null ? object2.toString() : null) == null) {
            object2 = string2;
        }
        if ((object = (vp.c)this.getMViewBinding()) != null && (object = ((vp.c)object).c) != null && (object = ((EditText)object).getText()) != null) {
            object4 = object.toString();
        }
        if (object4 != null) {
            string2 = object4;
        }
        n8 = StringsKt.q0((CharSequence)object3);
        if (n8 == 0 && (n8 = StringsKt.q0((CharSequence)(object3 = this.J0()))) == 0 && (n8 = ((com.transsion.rewardscenter.utils.c)(object3 = com.transsion.rewardscenter.utils.c.a)).b((String)object2)) != 0 && (n8 = StringsKt.q0(string2)) == 0) {
            n8 = 1;
            f9 = Float.MIN_VALUE;
        } else {
            n8 = 0;
            f9 = 0.0f;
            object3 = null;
        }
        object4 = (vp.c)this.getMViewBinding();
        if (object4 != null && (object4 = ((vp.c)object4).b) != null) {
            if (n8 != 0) {
                n8 = 1065353216;
                f9 = 1.0f;
            } else {
                n8 = 0x3F000000;
                f9 = 0.5f;
            }
            ((View)object4).setAlpha(f9);
        }
    }

    private final boolean e1() {
        int n8;
        int n9;
        Object object = (vp.c)this.getMViewBinding();
        int n10 = 0;
        if (object != null && (object = ((vp.c)object).c) != null && (object = ((EditText)object).getText()) != null && (object = object.toString()) != null) {
            n9 = StringsKt.q0((CharSequence)object) ? 1 : 0;
            n8 = 1;
            if ((n9 ^= n8) == n8) {
                n10 = n8;
            }
        }
        n9 = 2;
        n8 = 0;
        if (n10 != 0) {
            Object object2 = (vp.c)this.getMViewBinding();
            object2 = object2 != null ? ((vp.c)object2).c : null;
            ClaimRewardFragment.F0(this, (View)object2, null, n9, null);
        } else {
            Object object3 = (vp.c)this.getMViewBinding();
            object3 = object3 != null ? ((vp.c)object3).c : null;
            ClaimRewardFragment.a1(this, (View)object3, null, n9, null);
        }
        return n10 != 0;
    }

    private final boolean f1() {
        int n8;
        int n9;
        Object object = (vp.c)this.getMViewBinding();
        int n10 = 0;
        if (object != null && (object = ((vp.c)object).f) != null && (object = ((EditText)object).getText()) != null && (object = object.toString()) != null) {
            n9 = StringsKt.q0((CharSequence)object) ? 1 : 0;
            n8 = 1;
            if ((n9 ^= n8) == n8) {
                n10 = n8;
            }
        }
        n9 = 2;
        n8 = 0;
        if (n10 != 0) {
            Object object2 = (vp.c)this.getMViewBinding();
            object2 = object2 != null ? ((vp.c)object2).f : null;
            ClaimRewardFragment.F0(this, (View)object2, null, n9, null);
        } else {
            Object object3 = (vp.c)this.getMViewBinding();
            object3 = object3 != null ? ((vp.c)object3).f : null;
            ClaimRewardFragment.a1(this, (View)object3, null, n9, null);
        }
        return n10 != 0;
    }

    private final boolean g1() {
        boolean bl;
        Object object = this.J0();
        boolean bl2 = StringsKt.q0((CharSequence)object);
        Object object2 = com.transsion.rewardscenter.utils.c.a;
        Object object3 = (vp.c)this.getMViewBinding();
        EditText editText = null;
        if (object3 != null && (object3 = ((vp.c)object3).g) != null && (object3 = ((EditText)object3).getText()) != null) {
            object3 = object3.toString();
        } else {
            bl = false;
            object3 = null;
        }
        if (object3 == null) {
            object3 = "";
        }
        boolean bl3 = ((com.transsion.rewardscenter.utils.c)object2).b((String)object3);
        if (!bl2 && bl3) {
            bl = true;
        } else {
            bl = false;
            object3 = null;
        }
        int n8 = 2;
        if (bl) {
            object = (vp.c)this.getMViewBinding();
            if (object != null) {
                object = ((vp.c)object).l;
            } else {
                bl2 = false;
                object = null;
            }
            object2 = (vp.c)this.getMViewBinding();
            if (object2 != null) {
                object2 = ((vp.c)object2).g;
            } else {
                bl3 = false;
                object2 = null;
            }
            this.E0((View)object, (EditText)object2);
            object = (vp.c)this.getMViewBinding();
            if (object != null) {
                object = ((vp.c)object).q;
            } else {
                bl2 = false;
                object = null;
            }
            ClaimRewardFragment.F0(this, (View)object, null, n8, null);
        } else {
            if (bl2) {
                object = (vp.c)this.getMViewBinding();
                if (object != null) {
                    object = ((vp.c)object).q;
                } else {
                    bl2 = false;
                    object = null;
                }
                ClaimRewardFragment.a1(this, (View)object, null, n8, null);
            }
            if (!bl3) {
                object = (vp.c)this.getMViewBinding();
                if (object != null) {
                    object = ((vp.c)object).l;
                } else {
                    bl2 = false;
                    object = null;
                }
                object2 = (vp.c)this.getMViewBinding();
                if (object2 != null) {
                    editText = ((vp.c)object2).g;
                }
                this.Z0((View)object, editText);
            }
        }
        return bl;
    }

    public static /* synthetic */ Unit s0(ClaimRewardFragment claimRewardFragment, View view) {
        return ClaimRewardFragment.U0(claimRewardFragment, view);
    }

    private final void showLoading() {
        this.I0().l0(this, "loading");
    }

    public static /* synthetic */ BaseMemberLoadingDialog t0() {
        return ClaimRewardFragment.Y0();
    }

    public static /* synthetic */ void u0(ClaimRewardFragment claimRewardFragment, View view) {
        ClaimRewardFragment.O0(claimRewardFragment, view);
    }

    public static /* synthetic */ Unit v0(ClaimRewardFragment claimRewardFragment, CharSequence charSequence, int n8, int n9, int n10) {
        return ClaimRewardFragment.Q0(claimRewardFragment, charSequence, n8, n9, n10);
    }

    public static /* synthetic */ void w0(ClaimRewardFragment claimRewardFragment, View view) {
        ClaimRewardFragment.N0(claimRewardFragment, view);
    }

    public static /* synthetic */ void x0(ClaimRewardFragment claimRewardFragment, View view, boolean bl) {
        ClaimRewardFragment.S0(claimRewardFragment, view, bl);
    }

    public static /* synthetic */ Unit y0(ClaimRewardFragment claimRewardFragment, Boolean bl) {
        return ClaimRewardFragment.V0(claimRewardFragment, bl);
    }

    public static /* synthetic */ Unit z0(ClaimRewardFragment claimRewardFragment, Pair pair) {
        return ClaimRewardFragment.W0(claimRewardFragment, pair);
    }

    public vp.c K0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = vp.c.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        TextWatcher textWatcher;
        Object object;
        Object object2 = (vp.c)this.getMViewBinding();
        if (object2 != null && (object2 = ((vp.c)object2).i) != null) {
            object = new a(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = (vp.c)this.getMViewBinding()) != null && (object2 = ((vp.c)object2).k) != null) {
            object = new d(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = (vp.c)this.getMViewBinding()) != null && (object2 = ((vp.c)object2).j) != null) {
            object = new e(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        object2 = new f(this);
        object = (vp.c)this.getMViewBinding();
        if (object != null && (object = ((vp.c)object).f) != null) {
            textWatcher = new ClaimRewardFragment$b((Function4)object2);
            ((TextView)object).addTextChangedListener(textWatcher);
        }
        if ((object = (vp.c)this.getMViewBinding()) != null && (object = ((vp.c)object).g) != null) {
            textWatcher = new ClaimRewardFragment$c((Function4)object2);
            ((TextView)object).addTextChangedListener(textWatcher);
        }
        if ((object = (vp.c)this.getMViewBinding()) != null && (object = ((vp.c)object).c) != null) {
            textWatcher = new ClaimRewardFragment$d((Function4)object2);
            ((TextView)object).addTextChangedListener(textWatcher);
        }
        if ((object2 = (vp.c)this.getMViewBinding()) != null && (object2 = ((vp.c)object2).f) != null) {
            object = new g(this);
            ((View)object2).setOnFocusChangeListener((View.OnFocusChangeListener)object);
        }
        if ((object2 = (vp.c)this.getMViewBinding()) != null && (object2 = ((vp.c)object2).g) != null) {
            object = new h(this);
            ((View)object2).setOnFocusChangeListener((View.OnFocusChangeListener)object);
        }
        if ((object2 = (vp.c)this.getMViewBinding()) != null && (object2 = ((vp.c)object2).c) != null) {
            object = new i(this);
            ((View)object2).setOnFocusChangeListener((View.OnFocusChangeListener)object);
        }
        if ((object2 = (vp.c)this.getMViewBinding()) != null && (object = ((vp.c)object2).b) != null) {
            j j8 = new j(this);
            int n8 = 1;
            long l8 = 0L;
            jg.c.c((View)object, l8, j8, n8, null);
        }
    }

    public void initViewData() {
        super.initViewData();
        Object object = this.getArguments();
        if (object != null) {
            String string2 = "";
            object = ((BaseBundle)object).getString("prize_id", string2);
            String string3 = "getString(...)";
            Intrinsics.g(object, string3);
            this.d = object;
        }
        this.M0();
    }

    public void initViewModel() {
        b0 b02 = this.L0().g();
        u u8 = this.getViewLifecycleOwner();
        Function1 function1 = new l(this);
        ClaimRewardFragment$e claimRewardFragment$e = new ClaimRewardFragment$e(function1);
        b02.j(u8, claimRewardFragment$e);
        b02 = this.L0().f();
        u8 = this.getViewLifecycleOwner();
        function1 = new b(this);
        claimRewardFragment$e = new ClaimRewardFragment$e(function1);
        b02.j(u8, claimRewardFragment$e);
        b02 = this.L0().e();
        u8 = this.getViewLifecycleOwner();
        function1 = new c(this);
        claimRewardFragment$e = new ClaimRewardFragment$e(function1);
        b02.j(u8, claimRewardFragment$e);
    }

    protected View n0() {
        Object object = (vp.c)this.getMViewBinding();
        object = object != null ? ((vp.c)object).o : null;
        return object;
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("claim_reward", false, 2, null);
        return b9;
    }

    protected View o0() {
        Object object = (vp.c)this.getMViewBinding();
        object = object != null ? ((vp.c)object).m : null;
        return object;
    }

    public void onActivityResult(int n8, int n9, Intent object) {
        int n10;
        String string2;
        super.onActivityResult(n8, n9, (Intent)object);
        int n11 = -1;
        if (n9 != n11) {
            return;
        }
        n9 = 0;
        Object object2 = null;
        if (object != null) {
            string2 = "countryCode";
            object = ((Intent)object).getSerializableExtra(string2);
        } else {
            n10 = 0;
            object = null;
        }
        n11 = object instanceof Country;
        if (n11 != 0) {
            object2 = object;
            object2 = (Country)object;
        }
        if (object2 == null) {
            return;
        }
        n10 = 1001;
        string2 = "+";
        if (n8 != n10) {
            n10 = 1002;
            if (n8 == n10) {
                this.f = object2;
                Object object3 = (vp.c)this.getMViewBinding();
                if (object3 != null && (object3 = ((vp.c)object3).p) != null) {
                    object2 = ((Country)object2).getCode();
                    object = new StringBuilder();
                    ((StringBuilder)object).append(string2);
                    ((StringBuilder)object).append((String)object2);
                    object2 = ((StringBuilder)object).toString();
                    ((TextView)object3).setText((CharSequence)object2);
                }
            }
        } else {
            this.e = object2;
            Object object4 = (vp.c)this.getMViewBinding();
            if (object4 != null && (object4 = ((vp.c)object4).q) != null) {
                object2 = ((Country)object2).getCode();
                object = new StringBuilder();
                ((StringBuilder)object).append(string2);
                ((StringBuilder)object).append((String)object2);
                object2 = ((StringBuilder)object).toString();
                ((TextView)object4).setText((CharSequence)object2);
            }
        }
    }

    public void retryLoadData() {
    }
}

