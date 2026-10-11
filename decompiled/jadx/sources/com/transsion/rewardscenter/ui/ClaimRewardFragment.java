package com.transsion.rewardscenter.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import com.blankj.utilcode.util.KeyboardUtils;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.R$color;
import com.transsion.baseui.dialog.BaseMemberLoadingDialog;
import com.transsion.rewardscenter.R$drawable;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.model.ClaimRewardViewModel;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenterapi.ClaimReceiverRequest;
import com.transsion.rewardscenterapi.PhoneInfo;
import com.transsnet.loginapi.bean.Country;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@SourceDebugExtension
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 L2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001MB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ%\u0010\u0015\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0017\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b%\u0010&J\u0011\u0010'\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\u0004J)\u00100\u001a\u00020\u00052\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0005H\u0016¢\u0006\u0004\b2\u0010\u0004R\u001b\u00108\u001a\u0002038BX\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0002¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010BR\u0016\u0010G\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010?R\u0014\u0010I\u001a\u00020\u001f8BX\u0004¢\u0006\u0006\u001a\u0004\bH\u0010!R\u0014\u0010K\u001a\u00020\u001f8BX\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010!¨\u0006N"}, d2 = {"Lcom/transsion/rewardscenter/ui/ClaimRewardFragment;", "Lcom/transsion/rewardscenter/ui/FitStatusBarFragment;", "Lvp/c;", "<init>", "()V", "", "M0", "Lcom/transsnet/loginapi/bean/Country;", "country", "c1", "(Lcom/transsnet/loginapi/bean/Country;)V", "d1", "", "f1", "()Z", "g1", "e1", "Landroid/view/View;", "containerView", "Landroid/widget/EditText;", "hintView", "Z0", "(Landroid/view/View;Landroid/widget/EditText;)V", "E0", "b1", "showLoading", "G0", "Landroid/view/LayoutInflater;", "inflater", "K0", "(Landroid/view/LayoutInflater;)Lvp/c;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "n0", "()Landroid/view/View;", "o0", "initViewData", "initListener", "initViewModel", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "retryLoadData", "Lcom/transsion/baseui/dialog/BaseMemberLoadingDialog;", "b", "Lkotlin/Lazy;", "I0", "()Lcom/transsion/baseui/dialog/BaseMemberLoadingDialog;", "loadingDialog", "Lcom/transsion/rewardscenter/model/ClaimRewardViewModel;", "c", "L0", "()Lcom/transsion/rewardscenter/model/ClaimRewardViewModel;", "viewModel", "d", "Ljava/lang/String;", "prizeId", "e", "Lcom/transsnet/loginapi/bean/Country;", "mainCountry", "f", "altCountry", "g", "mainPhoneCCArg", "J0", "mainPhoneCC", "H0", "altPhoneCC", "h", "a", "RewardsCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ClaimRewardFragment extends FitStatusBarFragment<vp.c> {

    /* renamed from: h  reason: collision with root package name */
    public static final a f60061h = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    public static final int f60062i = 8;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f60063b = LazyKt.b(new k());

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f60064c;

    /* renamed from: d  reason: collision with root package name */
    private String f60065d;

    /* renamed from: e  reason: collision with root package name */
    private Country f60066e;

    /* renamed from: f  reason: collision with root package name */
    private Country f60067f;

    /* renamed from: g  reason: collision with root package name */
    private String f60068g;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ClaimRewardFragment a(String str) {
            Intrinsics.h(str, "prizeId");
            ClaimRewardFragment claimRewardFragment = new ClaimRewardFragment();
            Bundle bundle = new Bundle();
            bundle.putString("prize_id", str);
            claimRewardFragment.setArguments(bundle);
            return claimRewardFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class e implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60072a;

        e(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60072a = function1;
        }

        public final Function a() {
            return this.f60072a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f60072a.invoke(obj);
        }
    }

    public ClaimRewardFragment() {
        ClaimRewardFragment$special$$inlined$viewModels$default$1 claimRewardFragment$special$$inlined$viewModels$default$1 = new ClaimRewardFragment$special$$inlined$viewModels$default$1(this);
        this.f60064c = FragmentViewModelLazyKt.a(this, Reflection.b(ClaimRewardViewModel.class), new ClaimRewardFragment$special$$inlined$viewModels$default$2(claimRewardFragment$special$$inlined$viewModels$default$1), new ClaimRewardFragment$special$$inlined$viewModels$default$3(claimRewardFragment$special$$inlined$viewModels$default$1, this));
        this.f60065d = "";
        this.f60066e = new Country();
        this.f60067f = new Country();
        this.f60068g = "";
    }

    private final void E0(View view, EditText editText) {
        if (view != null) {
            view.setBackgroundResource(R$drawable.phone_input_bg);
        }
        if (editText != null) {
            editText.setHintTextColor(androidx.core.content.b.getColor(requireContext(), R$color.base_white_30_p));
        }
    }

    static /* synthetic */ void F0(ClaimRewardFragment claimRewardFragment, View view, EditText editText, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            if (view instanceof EditText) {
                editText = (EditText) view;
            } else {
                editText = null;
            }
        }
        claimRewardFragment.E0(view, editText);
    }

    private final void G0() {
        try {
            Result.Companion companion = Result.Companion;
            I0().dismissAllowingStateLoss();
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    private final String H0() {
        String code;
        Country country = this.f60067f;
        if (country == null || (code = country.getCode()) == null) {
            return J0();
        }
        return code;
    }

    private final BaseMemberLoadingDialog I0() {
        return (BaseMemberLoadingDialog) this.f60063b.getValue();
    }

    private final String J0() {
        String code;
        Country country = this.f60066e;
        if (country == null || (code = country.getCode()) == null) {
            return this.f60068g;
        }
        return code;
    }

    private final ClaimRewardViewModel L0() {
        return (ClaimRewardViewModel) this.f60064c.getValue();
    }

    private final void M0() {
        vp.c cVar;
        EditText editText;
        Triple a11 = com.transsion.rewardscenter.utils.c.f60153a.a();
        Country country = this.f60066e;
        country.setCode((String) a11.getFirst());
        country.setCountry_s((String) a11.getSecond());
        c1(this.f60066e);
        if (!StringsKt.q0((CharSequence) a11.getThird()) && (cVar = (vp.c) getMViewBinding()) != null && (editText = cVar.f63910g) != null) {
            editText.setText((CharSequence) a11.getThird());
        }
    }

    /* access modifiers changed from: private */
    public static final void N0(ClaimRewardFragment claimRewardFragment, View view) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        FragmentActivity activity = claimRewardFragment.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.l();
        }
    }

    /* access modifiers changed from: private */
    public static final void O0(ClaimRewardFragment claimRewardFragment, View view) {
        Navigator.y(TheRouter.c("/loginapi/select_country"), claimRewardFragment, 1001, (bg.c) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void P0(ClaimRewardFragment claimRewardFragment, View view) {
        Navigator.y(TheRouter.c("/loginapi/select_country"), claimRewardFragment, 1002, (bg.c) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final Unit Q0(ClaimRewardFragment claimRewardFragment, CharSequence charSequence, int i11, int i12, int i13) {
        claimRewardFragment.d1();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void R0(ClaimRewardFragment claimRewardFragment, View view, boolean z10) {
        EditText editText;
        if (z10) {
            vp.c cVar = (vp.c) claimRewardFragment.getMViewBinding();
            if (cVar != null) {
                editText = cVar.f63909f;
            } else {
                editText = null;
            }
            F0(claimRewardFragment, editText, (EditText) null, 2, (Object) null);
            return;
        }
        claimRewardFragment.f1();
    }

    /* access modifiers changed from: private */
    public static final void S0(ClaimRewardFragment claimRewardFragment, View view, boolean z10) {
        LinearLayout linearLayout;
        if (z10) {
            vp.c cVar = (vp.c) claimRewardFragment.getMViewBinding();
            EditText editText = null;
            if (cVar != null) {
                linearLayout = cVar.f63915l;
            } else {
                linearLayout = null;
            }
            vp.c cVar2 = (vp.c) claimRewardFragment.getMViewBinding();
            if (cVar2 != null) {
                editText = cVar2.f63910g;
            }
            claimRewardFragment.E0(linearLayout, editText);
            return;
        }
        claimRewardFragment.g1();
    }

    /* access modifiers changed from: private */
    public static final void T0(ClaimRewardFragment claimRewardFragment, View view, boolean z10) {
        EditText editText;
        if (z10) {
            vp.c cVar = (vp.c) claimRewardFragment.getMViewBinding();
            if (cVar != null) {
                editText = cVar.f63906c;
            } else {
                editText = null;
            }
            F0(claimRewardFragment, editText, (EditText) null, 2, (Object) null);
            return;
        }
        claimRewardFragment.e1();
    }

    /* access modifiers changed from: private */
    public static final Unit U0(ClaimRewardFragment claimRewardFragment, View view) {
        Intrinsics.h(view, "it");
        KeyboardUtils.d(claimRewardFragment.requireActivity());
        claimRewardFragment.b1();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit V0(ClaimRewardFragment claimRewardFragment, Boolean bool) {
        if (bool.booleanValue()) {
            claimRewardFragment.showLoading();
        } else {
            claimRewardFragment.G0();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit W0(ClaimRewardFragment claimRewardFragment, Pair pair) {
        String str;
        if (Intrinsics.c((String) pair.getFirst(), "400")) {
            str = (String) pair.getSecond();
            if (str == null) {
                str = claimRewardFragment.getString(R$string.claim_failed);
                Intrinsics.g(str, "getString(...)");
            }
        } else {
            str = claimRewardFragment.getString(R$string.claim_failed);
            Intrinsics.g(str, "getString(...)");
        }
        p.a(false, str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit X0(ClaimRewardFragment claimRewardFragment, Boolean bool) {
        ClaimRewardActivity claimRewardActivity;
        if (Intrinsics.c(bool, Boolean.TRUE)) {
            FragmentActivity activity = claimRewardFragment.getActivity();
            if (activity instanceof ClaimRewardActivity) {
                claimRewardActivity = (ClaimRewardActivity) activity;
            } else {
                claimRewardActivity = null;
            }
            if (claimRewardActivity != null) {
                claimRewardActivity.G0();
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final BaseMemberLoadingDialog Y0() {
        return new BaseMemberLoadingDialog();
    }

    private final void Z0(View view, EditText editText) {
        if (view != null) {
            view.setBackgroundResource(R$drawable.phone_input_error_bg);
        }
        if (editText != null) {
            editText.setHintTextColor(androidx.core.content.b.getColor(requireContext(), com.transsion.rewardscenter.R$color.input_error_hint));
        }
    }

    static /* synthetic */ void a1(ClaimRewardFragment claimRewardFragment, View view, EditText editText, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            if (view instanceof EditText) {
                editText = (EditText) view;
            } else {
                editText = null;
            }
        }
        claimRewardFragment.Z0(view, editText);
    }

    private final void b1() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        EditText editText;
        Editable text;
        EditText editText2;
        Editable text2;
        EditText editText3;
        Editable text3;
        EditText editText4;
        Editable text4;
        EditText editText5;
        Editable text5;
        EditText editText6;
        Editable text6;
        boolean f12 = f1();
        boolean g12 = g1();
        boolean e12 = e1();
        if (f12 && g12 && e12) {
            vp.c cVar = (vp.c) getMViewBinding();
            if (cVar == null || (editText6 = cVar.f63909f) == null || (text6 = editText6.getText()) == null) {
                str = null;
            } else {
                str = text6.toString();
            }
            String str11 = "";
            if (str == null) {
                str2 = str11;
            } else {
                str2 = str;
            }
            vp.c cVar2 = (vp.c) getMViewBinding();
            if (cVar2 == null || (editText5 = cVar2.f63910g) == null || (text5 = editText5.getText()) == null) {
                str3 = null;
            } else {
                str3 = text5.toString();
            }
            if (str3 == null) {
                str3 = str11;
            }
            vp.c cVar3 = (vp.c) getMViewBinding();
            if (cVar3 == null || (editText4 = cVar3.f63907d) == null || (text4 = editText4.getText()) == null) {
                str4 = null;
            } else {
                str4 = text4.toString();
            }
            if (str4 == null) {
                str4 = str11;
            }
            if (StringsKt.q0(str4)) {
                str4 = null;
            }
            vp.c cVar4 = (vp.c) getMViewBinding();
            if (cVar4 == null || (editText3 = cVar4.f63906c) == null || (text3 = editText3.getText()) == null) {
                str5 = null;
            } else {
                str5 = text3.toString();
            }
            if (str5 == null) {
                str6 = str11;
            } else {
                str6 = str5;
            }
            vp.c cVar5 = (vp.c) getMViewBinding();
            if (cVar5 == null || (editText2 = cVar5.f63911h) == null || (text2 = editText2.getText()) == null) {
                str7 = null;
            } else {
                str7 = text2.toString();
            }
            if (str7 == null) {
                str7 = str11;
            }
            if (StringsKt.q0(str7)) {
                str8 = null;
            } else {
                str8 = str7;
            }
            vp.c cVar6 = (vp.c) getMViewBinding();
            if (cVar6 == null || (editText = cVar6.f63908e) == null || (text = editText.getText()) == null) {
                str9 = null;
            } else {
                str9 = text.toString();
            }
            if (str9 != null) {
                str11 = str9;
            }
            if (StringsKt.q0(str11)) {
                str10 = null;
            } else {
                str10 = str11;
            }
            List c11 = CollectionsKt.c();
            c11.add(new PhoneInfo(J0(), str3, this.f60066e.getCountry_s()));
            if (str4 != null) {
                c11.add(new PhoneInfo(H0(), str4, this.f60067f.getCountry_s()));
            }
            L0().h(new ClaimReceiverRequest(this.f60065d, str2, CollectionsKt.a(c11), str10, str6, str8));
        }
    }

    private final void c1(Country country) {
        TextView textView;
        TextView textView2;
        this.f60067f = country;
        String code = country.getCode();
        String str = "";
        if (code == null) {
            code = str;
        }
        String str2 = "+" + code;
        vp.c cVar = (vp.c) getMViewBinding();
        if (!(cVar == null || (textView2 = cVar.f63920q) == null)) {
            textView2.setText(str2);
        }
        String code2 = country.getCode();
        if (code2 != null) {
            str = code2;
        }
        String str3 = "+" + str;
        vp.c cVar2 = (vp.c) getMViewBinding();
        if (cVar2 != null && (textView = cVar2.f63919p) != null) {
            textView.setText(str3);
        }
    }

    private final void d1() {
        String str;
        String str2;
        boolean z10;
        AppCompatTextView appCompatTextView;
        float f11;
        EditText editText;
        Editable text;
        EditText editText2;
        Editable text2;
        EditText editText3;
        Editable text3;
        vp.c cVar = (vp.c) getMViewBinding();
        String str3 = null;
        if (cVar == null || (editText3 = cVar.f63909f) == null || (text3 = editText3.getText()) == null) {
            str = null;
        } else {
            str = text3.toString();
        }
        String str4 = "";
        if (str == null) {
            str = str4;
        }
        vp.c cVar2 = (vp.c) getMViewBinding();
        if (cVar2 == null || (editText2 = cVar2.f63910g) == null || (text2 = editText2.getText()) == null) {
            str2 = null;
        } else {
            str2 = text2.toString();
        }
        if (str2 == null) {
            str2 = str4;
        }
        vp.c cVar3 = (vp.c) getMViewBinding();
        if (!(cVar3 == null || (editText = cVar3.f63906c) == null || (text = editText.getText()) == null)) {
            str3 = text.toString();
        }
        if (str3 != null) {
            str4 = str3;
        }
        if (StringsKt.q0(str) || StringsKt.q0(J0()) || !com.transsion.rewardscenter.utils.c.f60153a.b(str2) || StringsKt.q0(str4)) {
            z10 = false;
        } else {
            z10 = true;
        }
        vp.c cVar4 = (vp.c) getMViewBinding();
        if (cVar4 != null && (appCompatTextView = cVar4.f63905b) != null) {
            if (z10) {
                f11 = 1.0f;
            } else {
                f11 = 0.5f;
            }
            appCompatTextView.setAlpha(f11);
        }
    }

    private final boolean e1() {
        EditText editText;
        EditText editText2;
        EditText editText3;
        Editable text;
        String obj;
        vp.c cVar = (vp.c) getMViewBinding();
        boolean z10 = false;
        if (!(cVar == null || (editText3 = cVar.f63906c) == null || (text = editText3.getText()) == null || (obj = text.toString()) == null || !(!StringsKt.q0(obj)))) {
            z10 = true;
        }
        if (z10) {
            vp.c cVar2 = (vp.c) getMViewBinding();
            if (cVar2 != null) {
                editText2 = cVar2.f63906c;
            } else {
                editText2 = null;
            }
            F0(this, editText2, (EditText) null, 2, (Object) null);
        } else {
            vp.c cVar3 = (vp.c) getMViewBinding();
            if (cVar3 != null) {
                editText = cVar3.f63906c;
            } else {
                editText = null;
            }
            a1(this, editText, (EditText) null, 2, (Object) null);
        }
        return z10;
    }

    private final boolean f1() {
        EditText editText;
        EditText editText2;
        EditText editText3;
        Editable text;
        String obj;
        vp.c cVar = (vp.c) getMViewBinding();
        boolean z10 = false;
        if (!(cVar == null || (editText3 = cVar.f63909f) == null || (text = editText3.getText()) == null || (obj = text.toString()) == null || !(!StringsKt.q0(obj)))) {
            z10 = true;
        }
        if (z10) {
            vp.c cVar2 = (vp.c) getMViewBinding();
            if (cVar2 != null) {
                editText2 = cVar2.f63909f;
            } else {
                editText2 = null;
            }
            F0(this, editText2, (EditText) null, 2, (Object) null);
        } else {
            vp.c cVar3 = (vp.c) getMViewBinding();
            if (cVar3 != null) {
                editText = cVar3.f63909f;
            } else {
                editText = null;
            }
            a1(this, editText, (EditText) null, 2, (Object) null);
        }
        return z10;
    }

    private final boolean g1() {
        String str;
        boolean z10;
        LinearLayout linearLayout;
        TextView textView;
        LinearLayout linearLayout2;
        EditText editText;
        TextView textView2;
        EditText editText2;
        Editable text;
        boolean q02 = StringsKt.q0(J0());
        com.transsion.rewardscenter.utils.c cVar = com.transsion.rewardscenter.utils.c.f60153a;
        vp.c cVar2 = (vp.c) getMViewBinding();
        EditText editText3 = null;
        if (cVar2 == null || (editText2 = cVar2.f63910g) == null || (text = editText2.getText()) == null) {
            str = null;
        } else {
            str = text.toString();
        }
        if (str == null) {
            str = "";
        }
        boolean b11 = cVar.b(str);
        if (q02 || !b11) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            vp.c cVar3 = (vp.c) getMViewBinding();
            if (cVar3 != null) {
                linearLayout2 = cVar3.f63915l;
            } else {
                linearLayout2 = null;
            }
            vp.c cVar4 = (vp.c) getMViewBinding();
            if (cVar4 != null) {
                editText = cVar4.f63910g;
            } else {
                editText = null;
            }
            E0(linearLayout2, editText);
            vp.c cVar5 = (vp.c) getMViewBinding();
            if (cVar5 != null) {
                textView2 = cVar5.f63920q;
            } else {
                textView2 = null;
            }
            F0(this, textView2, (EditText) null, 2, (Object) null);
        } else {
            if (q02) {
                vp.c cVar6 = (vp.c) getMViewBinding();
                if (cVar6 != null) {
                    textView = cVar6.f63920q;
                } else {
                    textView = null;
                }
                a1(this, textView, (EditText) null, 2, (Object) null);
            }
            if (!b11) {
                vp.c cVar7 = (vp.c) getMViewBinding();
                if (cVar7 != null) {
                    linearLayout = cVar7.f63915l;
                } else {
                    linearLayout = null;
                }
                vp.c cVar8 = (vp.c) getMViewBinding();
                if (cVar8 != null) {
                    editText3 = cVar8.f63910g;
                }
                Z0(linearLayout, editText3);
            }
        }
        return z10;
    }

    private final void showLoading() {
        I0().l0(this, "loading");
    }

    /* renamed from: K0 */
    public vp.c getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        vp.c c11 = vp.c.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        AppCompatTextView appCompatTextView;
        EditText editText;
        EditText editText2;
        EditText editText3;
        EditText editText4;
        EditText editText5;
        EditText editText6;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        AppCompatImageView appCompatImageView;
        vp.c cVar = (vp.c) getMViewBinding();
        if (!(cVar == null || (appCompatImageView = cVar.f63912i) == null)) {
            appCompatImageView.setOnClickListener(new a(this));
        }
        vp.c cVar2 = (vp.c) getMViewBinding();
        if (!(cVar2 == null || (linearLayout2 = cVar2.f63914k) == null)) {
            linearLayout2.setOnClickListener(new d(this));
        }
        vp.c cVar3 = (vp.c) getMViewBinding();
        if (!(cVar3 == null || (linearLayout = cVar3.f63913j) == null)) {
            linearLayout.setOnClickListener(new e(this));
        }
        f fVar = new f(this);
        vp.c cVar4 = (vp.c) getMViewBinding();
        if (!(cVar4 == null || (editText6 = cVar4.f63909f) == null)) {
            editText6.addTextChangedListener(new b(fVar));
        }
        vp.c cVar5 = (vp.c) getMViewBinding();
        if (!(cVar5 == null || (editText5 = cVar5.f63910g) == null)) {
            editText5.addTextChangedListener(new c(fVar));
        }
        vp.c cVar6 = (vp.c) getMViewBinding();
        if (!(cVar6 == null || (editText4 = cVar6.f63906c) == null)) {
            editText4.addTextChangedListener(new d(fVar));
        }
        vp.c cVar7 = (vp.c) getMViewBinding();
        if (!(cVar7 == null || (editText3 = cVar7.f63909f) == null)) {
            editText3.setOnFocusChangeListener(new g(this));
        }
        vp.c cVar8 = (vp.c) getMViewBinding();
        if (!(cVar8 == null || (editText2 = cVar8.f63910g) == null)) {
            editText2.setOnFocusChangeListener(new h(this));
        }
        vp.c cVar9 = (vp.c) getMViewBinding();
        if (!(cVar9 == null || (editText = cVar9.f63906c) == null)) {
            editText.setOnFocusChangeListener(new i(this));
        }
        vp.c cVar10 = (vp.c) getMViewBinding();
        if (cVar10 != null && (appCompatTextView = cVar10.f63905b) != null) {
            jg.c.c(appCompatTextView, 0, new j(this), 1, (Object) null);
        }
    }

    public void initViewData() {
        super.initViewData();
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("prize_id", "");
            Intrinsics.g(string, "getString(...)");
            this.f60065d = string;
        }
        M0();
    }

    public void initViewModel() {
        L0().g().j(getViewLifecycleOwner(), new e(new l(this)));
        L0().f().j(getViewLifecycleOwner(), new e(new b(this)));
        L0().e().j(getViewLifecycleOwner(), new e(new c(this)));
    }

    /* access modifiers changed from: protected */
    public View n0() {
        vp.c cVar = (vp.c) getMViewBinding();
        if (cVar != null) {
            return cVar.f63918o;
        }
        return null;
    }

    public hj.b newLogViewConfig() {
        return new hj.b("claim_reward", false, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    public View o0() {
        vp.c cVar = (vp.c) getMViewBinding();
        if (cVar != null) {
            return cVar.f63916m;
        }
        return null;
    }

    public void onActivityResult(int i11, int i12, Intent intent) {
        Object obj;
        TextView textView;
        TextView textView2;
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1) {
            Country country = null;
            if (intent != null) {
                obj = intent.getSerializableExtra("countryCode");
            } else {
                obj = null;
            }
            if (obj instanceof Country) {
                country = (Country) obj;
            }
            if (country != null) {
                if (i11 == 1001) {
                    this.f60066e = country;
                    vp.c cVar = (vp.c) getMViewBinding();
                    if (cVar != null && (textView = cVar.f63920q) != null) {
                        textView.setText("+" + country.getCode());
                    }
                } else if (i11 == 1002) {
                    this.f60067f = country;
                    vp.c cVar2 = (vp.c) getMViewBinding();
                    if (cVar2 != null && (textView2 = cVar2.f63919p) != null) {
                        textView2.setText("+" + country.getCode());
                    }
                }
            }
        }
    }

    public void retryLoadData() {
    }

    /* compiled from: source */
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function4 f60069a;

        public b(Function4 function4) {
            this.f60069a = function4;
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            this.f60069a.invoke(charSequence, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
        }

        public void afterTextChanged(Editable editable) {
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* compiled from: source */
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function4 f60070a;

        public c(Function4 function4) {
            this.f60070a = function4;
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            this.f60070a.invoke(charSequence, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
        }

        public void afterTextChanged(Editable editable) {
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* compiled from: source */
    public static final class d implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function4 f60071a;

        public d(Function4 function4) {
            this.f60071a = function4;
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            this.f60071a.invoke(charSequence, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
        }

        public void afterTextChanged(Editable editable) {
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
