package com.transsion.rewardscenter.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.os.d;
import com.cloud.hisavana.sdk.common.util.n0;
import com.cloud.tmc.integration.event.EventConstants;
import com.google.android.material.R$id;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.utils.c;
import com.transsion.rewardscenterapi.SkuPoint;
import com.transsion.rewardscenterapi.TopUpType;
import com.transsnet.loginapi.bean.Country;
import f.j;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg.a;
import vp.e;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010*\u001a\u0010\u0012\f\u0012\n '*\u0004\u0018\u00010&0&0%8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\u001d8BX\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/transsion/rewardscenter/ui/PhoneBottomSheetFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "", "s0", "v0", "t0", "n0", "", "setCursor", "j0", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lvp/e;", "b", "Lvp/e;", "_binding", "Lcom/transsnet/loginapi/bean/Country;", "c", "Lcom/transsnet/loginapi/bean/Country;", "country", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "d", "Landroidx/activity/result/b;", "countryPickerLauncher", "m0", "()Lvp/e;", "binding", "e", "a", "RewardsCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class PhoneBottomSheetFragment extends BottomSheetDialogFragment {

    /* renamed from: e  reason: collision with root package name */
    public static final a f60074e = new a((DefaultConstructorMarker) null);

    /* renamed from: f  reason: collision with root package name */
    public static final int f60075f = 8;

    /* renamed from: b  reason: collision with root package name */
    private e f60076b;

    /* renamed from: c  reason: collision with root package name */
    private Country f60077c = new Country();

    /* renamed from: d  reason: collision with root package name */
    private final androidx.activity.result.b f60078d;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PhoneBottomSheetFragment a(TopUpType topUpType, SkuPoint skuPoint) {
            Intrinsics.h(topUpType, "topUpType");
            PhoneBottomSheetFragment phoneBottomSheetFragment = new PhoneBottomSheetFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(EventConstants.KEY_SOURCE, topUpType.getValue());
            bundle.putSerializable("sku_point", skuPoint);
            phoneBottomSheetFragment.setArguments(bundle);
            return phoneBottomSheetFragment;
        }

        private a() {
        }
    }

    public PhoneBottomSheetFragment() {
        androidx.activity.result.b registerForActivityResult = registerForActivityResult(new j(), new o(this));
        Intrinsics.g(registerForActivityResult, "registerForActivityResult(...)");
        this.f60078d = registerForActivityResult;
    }

    private final void j0(boolean z10) {
        String str;
        float f11;
        boolean z11;
        Editable text = m0().f63943c.getText();
        if (text != null) {
            str = text.toString();
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        boolean b11 = c.f60153a.b(str);
        m0().f63942b.setEnabled(b11);
        AppCompatButton appCompatButton = m0().f63942b;
        if (b11) {
            f11 = 1.0f;
        } else {
            f11 = 0.4f;
        }
        appCompatButton.setAlpha(f11);
        AppCompatImageView appCompatImageView = m0().f63945e;
        Intrinsics.g(appCompatImageView, "ivClear");
        int i11 = 0;
        if (str.length() > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            i11 = 8;
        }
        appCompatImageView.setVisibility(i11);
        if (z10) {
            m0().f63943c.setSelection(str.length());
        }
    }

    static /* synthetic */ void k0(PhoneBottomSheetFragment phoneBottomSheetFragment, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        phoneBottomSheetFragment.j0(z10);
    }

    /* access modifiers changed from: private */
    public static final void l0(PhoneBottomSheetFragment phoneBottomSheetFragment, ActivityResult activityResult) {
        Object obj;
        Intrinsics.h(activityResult, "result");
        if (activityResult.getResultCode() == -1) {
            Intent data = activityResult.getData();
            Country country = null;
            if (data != null) {
                obj = data.getSerializableExtra("countryCode");
            } else {
                obj = null;
            }
            if (obj instanceof Country) {
                country = (Country) obj;
            }
            if (country != null) {
                phoneBottomSheetFragment.f60077c = country;
                e eVar = phoneBottomSheetFragment.f60076b;
                if (eVar != null) {
                    eVar.f63950j.setText("+" + country.getCode());
                }
            }
        }
    }

    private final e m0() {
        e eVar = this.f60076b;
        Intrinsics.e(eVar);
        return eVar;
    }

    private final void n0() {
        m0().f63944d.setOnClickListener(new r(this));
        m0().f63946f.setOnClickListener(new s(this));
        m0().f63947g.setOnClickListener(new t(this));
        m0().f63942b.setOnClickListener(new u(this));
    }

    /* access modifiers changed from: private */
    public static final void o0(PhoneBottomSheetFragment phoneBottomSheetFragment, View view) {
        phoneBottomSheetFragment.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void p0(PhoneBottomSheetFragment phoneBottomSheetFragment, View view) {
        phoneBottomSheetFragment.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void q0(PhoneBottomSheetFragment phoneBottomSheetFragment, View view) {
        phoneBottomSheetFragment.f60078d.a(TheRouter.c("/loginapi/select_country").l(phoneBottomSheetFragment.requireContext()));
    }

    /* access modifiers changed from: private */
    public static final void r0(PhoneBottomSheetFragment phoneBottomSheetFragment, View view) {
        String str;
        int i11;
        e eVar = phoneBottomSheetFragment.f60076b;
        if (eVar != null) {
            Editable text = eVar.f63943c.getText();
            if (text != null) {
                str = text.toString();
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            if (StringsKt.q0(str) || !c.f60153a.b(str)) {
                k0(phoneBottomSheetFragment, false, 1, (Object) null);
                return;
            }
            Bundle arguments = phoneBottomSheetFragment.getArguments();
            if (arguments != null) {
                i11 = arguments.getInt(EventConstants.KEY_SOURCE);
            } else {
                i11 = TopUpType.BANNER.getValue();
            }
            eVar.f63942b.setEnabled(false);
            eVar.f63942b.setAlpha(0.4f);
            phoneBottomSheetFragment.getParentFragmentManager().F1("phone_bottom_sheet_result", d.b(TuplesKt.a(EventConstants.KEY_SOURCE, Integer.valueOf(i11)), TuplesKt.a("cc", phoneBottomSheetFragment.f60077c.getCode()), TuplesKt.a("iso", phoneBottomSheetFragment.f60077c.getCountry_s()), TuplesKt.a("number", str)));
        }
    }

    private final void s0() {
        Triple a11 = c.f60153a.a();
        Country country = this.f60077c;
        country.setCode((String) a11.getFirst());
        country.setCountry_s((String) a11.getSecond());
        a.C0299a aVar = lg.a.f27369a;
        Country country2 = this.f60077c;
        a.C0299a.f(aVar, "RewardsCenter", "initCountry --> country: " + country2, false, 4, (Object) null);
        String code = this.f60077c.getCode();
        if (code != null && (!StringsKt.q0(code))) {
            AppCompatTextView appCompatTextView = m0().f63950j;
            String code2 = this.f60077c.getCode();
            appCompatTextView.setText("+" + code2);
        }
        if (!StringsKt.q0((CharSequence) a11.getThird())) {
            m0().f63943c.setText((CharSequence) a11.getThird());
        }
    }

    private final void t0() {
        j0(true);
        AppCompatEditText appCompatEditText = m0().f63943c;
        Intrinsics.g(appCompatEditText, "etPhone");
        appCompatEditText.addTextChangedListener(new b(this));
        m0().f63945e.setOnClickListener(new q(this));
    }

    /* access modifiers changed from: private */
    public static final void u0(PhoneBottomSheetFragment phoneBottomSheetFragment, View view) {
        phoneBottomSheetFragment.m0().f63943c.setText("");
    }

    private final void v0() {
        int i11;
        Object obj;
        Bundle arguments = getArguments();
        if (arguments != null) {
            i11 = arguments.getInt(EventConstants.KEY_SOURCE);
        } else {
            i11 = TopUpType.BANNER.getValue();
        }
        if (i11 == TopUpType.PHONE_CREDIT.getValue()) {
            AppCompatTextView appCompatTextView = m0().f63951k;
            Intrinsics.g(appCompatTextView, "tvPrice");
            appCompatTextView.setVisibility(8);
            AppCompatTextView appCompatTextView2 = m0().f63953m;
            Intrinsics.g(appCompatTextView2, "tvSubtitle");
            appCompatTextView2.setVisibility(8);
            m0().f63942b.setText(getString(R$string.redeem_continue));
            return;
        }
        Bundle arguments2 = getArguments();
        SkuPoint skuPoint = null;
        if (arguments2 != null) {
            obj = arguments2.getSerializable("sku_point");
        } else {
            obj = null;
        }
        if (obj instanceof SkuPoint) {
            skuPoint = (SkuPoint) obj;
        }
        if (skuPoint == null) {
            AppCompatTextView appCompatTextView3 = m0().f63951k;
            Intrinsics.g(appCompatTextView3, "tvPrice");
            appCompatTextView3.setVisibility(8);
            AppCompatTextView appCompatTextView4 = m0().f63953m;
            Intrinsics.g(appCompatTextView4, "tvSubtitle");
            appCompatTextView4.setVisibility(8);
            return;
        }
        String currencySymbol = skuPoint.getCurrencySymbol();
        if (currencySymbol == null) {
            currencySymbol = "";
        }
        String plainString = n0.a(new BigDecimal(String.valueOf(skuPoint.getPrice()))).toPlainString();
        m0().f63951k.setText(currencySymbol + plainString);
        m0().f63953m.setText(getString(R$string.payment_sheet_tips, currencySymbol + plainString));
    }

    /* access modifiers changed from: private */
    public static final void w0(com.google.android.material.bottomsheet.c cVar, DialogInterface dialogInterface) {
        View findViewById = cVar.findViewById(R$id.design_bottom_sheet);
        if (findViewById != null) {
            BottomSheetBehavior m02 = BottomSheetBehavior.m0(findViewById);
            m02.U0(3);
            m02.T0(true);
        }
    }

    /* access modifiers changed from: private */
    public static final void x0(PhoneBottomSheetFragment phoneBottomSheetFragment) {
        Context context;
        e eVar = phoneBottomSheetFragment.f60076b;
        if (eVar != null && (context = phoneBottomSheetFragment.getContext()) != null) {
            eVar.f63943c.requestFocus();
            InputMethodManager inputMethodManager = (InputMethodManager) androidx.core.content.b.getSystemService(context, InputMethodManager.class);
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(eVar.f63943c, 1);
            }
        }
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.f(onCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        com.google.android.material.bottomsheet.c cVar = (com.google.android.material.bottomsheet.c) onCreateDialog;
        Window window = cVar.getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        cVar.setOnShowListener(new p(cVar));
        return cVar;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.h(layoutInflater, "inflater");
        this.f60076b = e.c(layoutInflater, viewGroup, false);
        LinearLayoutCompat b11 = m0().getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        return b11;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.f60076b = null;
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        s0();
        v0();
        t0();
        n0();
        m0().f63943c.post(new n(this));
    }

    /* compiled from: source */
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PhoneBottomSheetFragment f60079a;

        public b(PhoneBottomSheetFragment phoneBottomSheetFragment) {
            this.f60079a = phoneBottomSheetFragment;
        }

        public void afterTextChanged(Editable editable) {
            PhoneBottomSheetFragment.k0(this.f60079a, false, 1, (Object) null);
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
