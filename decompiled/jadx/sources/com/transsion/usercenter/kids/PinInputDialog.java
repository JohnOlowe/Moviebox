package com.transsion.usercenter.kids;

import android.app.Dialog;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.KeyboardUtils;
import com.cloud.hisavana.sdk.common.constant.TaErrorCode;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.dialog.BaseDialog;
import com.tn.lib.widget.TnTextView;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.baseui.util.m;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import hj.i;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg.a;
import pw.b0;
import pw.c0;
import pw.d0;
import pw.e0;
import pw.f0;
import pw.g0;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\n\u0018\u0000 R2\u00020\u0001:\u0002S)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u0003J!\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b!\u0010\"J)\u0010'\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010*R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u0002028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u0016\u0010:\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010*R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010?R\u0018\u0010E\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001c\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0J8\u0002X\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001c\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0J8\u0002X\u0004¢\u0006\u0006\n\u0004\bN\u0010LR\u001c\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0J8\u0002X\u0004¢\u0006\u0006\n\u0004\bP\u0010L¨\u0006T"}, d2 = {"Lcom/transsion/usercenter/kids/PinInputDialog;", "Lcom/tn/lib/dialog/BaseDialog;", "<init>", "()V", "", "q0", "A0", "o0", "", "filledCount", "z0", "(I)V", "", "pin", "n0", "(Ljava/lang/String;)V", "k0", "m0", "r0", "y0", "l0", "x0", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "a", "Ljava/lang/String;", "pageName", "Lcom/transsion/usercenter/kids/PinInputDialog$PinMode;", "b", "Lcom/transsion/usercenter/kids/PinInputDialog$PinMode;", "mode", "c", "kidsId", "", "d", "Z", "showForgetPin", "e", "isReset", "f", "I", "setStep", "g", "firstPin", "Lcom/tn/lib/widget/TnTextView;", "h", "Lcom/tn/lib/widget/TnTextView;", "tvTitle", "i", "tvDesc", "j", "Landroid/view/View;", "tvForgetPin", "Landroid/widget/EditText;", "k", "Landroid/widget/EditText;", "etHiddenPin", "", "l", "[Landroid/view/View;", "pinBoxes", "m", "pinDots", "n", "pinCursors", "o", "PinMode", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class PinInputDialog extends BaseDialog {

    /* renamed from: o  reason: collision with root package name */
    public static final a f68901o = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public static Function1 f68902p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public static Function0 f68903q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public static Function0 f68904r;

    /* renamed from: a  reason: collision with root package name */
    private String f68905a = "";

    /* renamed from: b  reason: collision with root package name */
    private PinMode f68906b = PinMode.SET;

    /* renamed from: c  reason: collision with root package name */
    private String f68907c = "";

    /* renamed from: d  reason: collision with root package name */
    private boolean f68908d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f68909e;

    /* renamed from: f  reason: collision with root package name */
    private int f68910f = 1;

    /* renamed from: g  reason: collision with root package name */
    private String f68911g = "";

    /* renamed from: h  reason: collision with root package name */
    private TnTextView f68912h;

    /* renamed from: i  reason: collision with root package name */
    private TnTextView f68913i;

    /* renamed from: j  reason: collision with root package name */
    private View f68914j;

    /* renamed from: k  reason: collision with root package name */
    private EditText f68915k;

    /* renamed from: l  reason: collision with root package name */
    private final View[] f68916l = new View[4];

    /* renamed from: m  reason: collision with root package name */
    private final View[] f68917m = new View[4];

    /* renamed from: n  reason: collision with root package name */
    private final View[] f68918n = new View[4];

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/transsion/usercenter/kids/PinInputDialog$PinMode;", "", "<init>", "(Ljava/lang/String;I)V", "SET", "VERIFY", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public enum PinMode {
        SET,
        VERIFY;

        static {
            PinMode[] $values;
            $ENTRIES = EnumEntriesKt.a($values);
        }

        public static EnumEntries<PinMode> getEntries() {
            return $ENTRIES;
        }
    }

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ PinInputDialog b(a aVar, boolean z10, Function1 function1, Function0 function0, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z10 = false;
            }
            if ((i11 & 4) != 0) {
                function0 = null;
            }
            return aVar.a(z10, function1, function0);
        }

        public static /* synthetic */ PinInputDialog d(a aVar, String str, boolean z10, Function0 function0, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                z10 = false;
            }
            return aVar.c(str, z10, function0);
        }

        public final PinInputDialog a(boolean z10, Function1 function1, Function0 function0) {
            Intrinsics.h(function1, "onPinSet");
            PinInputDialog.f68902p = function1;
            PinInputDialog.f68903q = null;
            PinInputDialog.f68904r = function0;
            PinInputDialog pinInputDialog = new PinInputDialog();
            Bundle bundle = new Bundle();
            bundle.putString("arg_mode", "SET");
            bundle.putBoolean("arg_is_reset", z10);
            pinInputDialog.setArguments(bundle);
            return pinInputDialog;
        }

        public final PinInputDialog c(String str, boolean z10, Function0 function0) {
            Intrinsics.h(str, "kidsId");
            Intrinsics.h(function0, "onVerified");
            PinInputDialog.f68903q = function0;
            PinInputDialog.f68902p = null;
            PinInputDialog.f68904r = null;
            PinInputDialog pinInputDialog = new PinInputDialog();
            Bundle bundle = new Bundle();
            bundle.putString("arg_mode", "VERIFY");
            bundle.putString("arg_kids_id", str);
            bundle.putBoolean("arg_show_forget_pin", z10);
            pinInputDialog.setArguments(bundle);
            return pinInputDialog;
        }

        private a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f68919a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.transsion.usercenter.kids.PinInputDialog$PinMode[] r0 = com.transsion.usercenter.kids.PinInputDialog.PinMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.usercenter.kids.PinInputDialog$PinMode r1 = com.transsion.usercenter.kids.PinInputDialog.PinMode.VERIFY     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.usercenter.kids.PinInputDialog$PinMode r1 = com.transsion.usercenter.kids.PinInputDialog.PinMode.SET     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f68919a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.kids.PinInputDialog.b.<clinit>():void");
        }
    }

    public PinInputDialog() {
        super(R$layout.dialog_pin_input);
    }

    private final void A0() {
        if (this.f68906b == PinMode.VERIFY) {
            TnTextView tnTextView = this.f68912h;
            if (tnTextView != null) {
                tnTextView.setText(R$string.kids_pin_verify_title);
            }
            if (this.f68908d) {
                TnTextView tnTextView2 = this.f68913i;
                if (tnTextView2 != null) {
                    tnTextView2.setText(R$string.kids_pin_delete_verify_desc);
                    return;
                }
                return;
            }
            TnTextView tnTextView3 = this.f68913i;
            if (tnTextView3 != null) {
                tnTextView3.setVisibility(8);
                return;
            }
            return;
        }
        int i11 = this.f68910f;
        if (i11 == 1 && this.f68909e) {
            TnTextView tnTextView4 = this.f68912h;
            if (tnTextView4 != null) {
                tnTextView4.setText(R$string.kids_pin_reset_title);
            }
            TnTextView tnTextView5 = this.f68913i;
            if (tnTextView5 != null) {
                tnTextView5.setVisibility(4);
            }
        } else if (i11 == 1) {
            TnTextView tnTextView6 = this.f68912h;
            if (tnTextView6 != null) {
                tnTextView6.setText(R$string.kids_pin_set_title);
            }
            TnTextView tnTextView7 = this.f68913i;
            if (tnTextView7 != null) {
                tnTextView7.setText(R$string.kids_pin_set_desc);
            }
        } else {
            TnTextView tnTextView8 = this.f68912h;
            if (tnTextView8 != null) {
                tnTextView8.setText(R$string.kids_pin_confirm_title);
            }
            TnTextView tnTextView9 = this.f68913i;
            if (tnTextView9 != null) {
                tnTextView9.setVisibility(0);
            }
            TnTextView tnTextView10 = this.f68913i;
            if (tnTextView10 != null) {
                tnTextView10.setText(R$string.kids_pin_confirm_desc);
            }
        }
    }

    private final void k0() {
        EditText editText = this.f68915k;
        if (editText != null) {
            editText.setText("");
        }
    }

    private final void l0() {
        EditText editText = this.f68915k;
        if (editText != null) {
            KeyboardUtils.e(editText);
        }
        dismissAllowingStateLoss();
    }

    private final void m0() {
        Object systemService = requireContext().getSystemService("keyguard");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        KeyguardManager keyguardManager = (KeyguardManager) systemService;
        a.C0299a aVar = lg.a.f27369a;
        boolean isDeviceSecure = keyguardManager.isDeviceSecure();
        a.C0299a.f(aVar, "PinInputDialog", "start handleForgetPin, is device secure " + isDeviceSecure, false, 4, (Object) null);
        if (keyguardManager.isDeviceSecure()) {
            startActivityForResult(keyguardManager.createConfirmDeviceCredentialIntent(getString(R$string.kids_parent_verify_title), getString(R$string.kids_parent_verify_desc)), TaErrorCode.CODE_UNINIT);
            return;
        }
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        String str = this.f68907c;
        l0();
        ParentVerificationDialog.f68893g.a(str).X(requireActivity, "ParentVerificationDialog");
    }

    /* access modifiers changed from: private */
    public final void n0(String str) {
        int i11 = b.f68919a[this.f68906b.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            } else if (this.f68910f == 1) {
                this.f68911g = str;
                this.f68910f = 2;
                k0();
                A0();
            } else if (Intrinsics.c(str, this.f68911g)) {
                a.C0299a.f(lg.a.f27369a, "PinInputDialog", "PIN set success.", false, 4, (Object) null);
                String string = getString(R$string.kids_pin_saved);
                Intrinsics.g(string, "getString(...)");
                f68904r = null;
                l0();
                Function1 function1 = f68902p;
                if (function1 != null) {
                    function1.invoke(str);
                }
                f68902p = null;
                m.b(string);
            } else {
                a.C0299a.f(lg.a.f27369a, "PinInputDialog", "PIN set not match.", false, 4, (Object) null);
                String string2 = getString(R$string.kids_pin_no_match);
                Intrinsics.g(string2, "getString(...)");
                m.b(string2);
                k0();
            }
        } else if (KidsAccountManager.f52538a.q(str)) {
            a.C0299a.f(lg.a.f27369a, "PinInputDialog", "PIN verify success.", false, 4, (Object) null);
            l0();
            Function0 function0 = f68903q;
            if (function0 != null) {
                function0.invoke();
            }
            f68903q = null;
        } else {
            a.C0299a.f(lg.a.f27369a, "PinInputDialog", "PIN verify failed.", false, 4, (Object) null);
            String string3 = getString(R$string.kids_pin_incorrect);
            Intrinsics.g(string3, "getString(...)");
            m.b(string3);
            k0();
        }
    }

    private final void o0() {
        EditText editText = this.f68915k;
        if (editText != null) {
            editText.addTextChangedListener(new c(this));
        }
        EditText editText2 = this.f68915k;
        if (editText2 != null) {
            editText2.setOnFocusChangeListener(new g0(this));
        }
        z0(0);
    }

    /* access modifiers changed from: private */
    public static final void p0(PinInputDialog pinInputDialog, View view, boolean z10) {
        int i11;
        Editable text;
        EditText editText = pinInputDialog.f68915k;
        if (editText == null || (text = editText.getText()) == null) {
            i11 = 0;
        } else {
            i11 = text.length();
        }
        pinInputDialog.z0(i11);
    }

    private final void q0() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setGravity(80);
            window.setSoftInputMode(20);
        }
    }

    private final void r0() {
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        l0();
        a.b(f68901o, true, new f0(), (Function0) null, 4, (Object) null).X(requireActivity, "PinInputDialog");
    }

    /* access modifiers changed from: private */
    public static final Unit s0(String str) {
        Intrinsics.h(str, "pin");
        KidsAccountManager.f52538a.p(str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void t0(PinInputDialog pinInputDialog, View view) {
        pinInputDialog.m0();
    }

    /* access modifiers changed from: private */
    public static final void u0(PinInputDialog pinInputDialog, View view) {
        a.C0299a.f(lg.a.f27369a, "PinInputDialog", "close click.", false, 4, (Object) null);
        Function0 function0 = f68904r;
        f68904r = null;
        pinInputDialog.l0();
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* access modifiers changed from: private */
    public static final void v0(PinInputDialog pinInputDialog, View view) {
        pinInputDialog.y0();
    }

    /* access modifiers changed from: private */
    public static final void w0(PinInputDialog pinInputDialog) {
        pinInputDialog.y0();
    }

    private final void x0() {
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_name", "pin_set");
        i.f61672a.s(this.f68905a, "dialog_show", hashMap);
    }

    private final void y0() {
        EditText editText = this.f68915k;
        if (editText != null) {
            editText.setFocusableInTouchMode(true);
        }
        EditText editText2 = this.f68915k;
        if (editText2 != null) {
            editText2.requestFocus();
        }
        EditText editText3 = this.f68915k;
        if (editText3 != null) {
            KeyboardUtils.i(editText3);
        }
    }

    /* access modifiers changed from: private */
    public final void z0(int i11) {
        boolean z10;
        String str;
        TnTextView tnTextView;
        boolean z11;
        String str2;
        Editable text;
        EditText editText = this.f68915k;
        if (editText == null || !editText.hasFocus()) {
            z10 = false;
        } else {
            z10 = true;
        }
        EditText editText2 = this.f68915k;
        if (editText2 == null || (text = editText2.getText()) == null) {
            str = null;
        } else {
            str = text.toString();
        }
        if (str == null) {
            str = "";
        }
        View[] viewArr = this.f68917m;
        int length = viewArr.length;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            View view = viewArr[i12];
            int i14 = i13 + 1;
            if (view instanceof TnTextView) {
                tnTextView = (TnTextView) view;
            } else {
                tnTextView = null;
            }
            if (i13 < i11) {
                if (tnTextView != null) {
                    tnTextView.setVisibility(0);
                }
                if (tnTextView != null) {
                    Character v12 = StringsKt.v1(str, i13);
                    if (v12 != null) {
                        str2 = v12.toString();
                    } else {
                        str2 = null;
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    tnTextView.setText(str2);
                }
            } else {
                if (tnTextView != null) {
                    tnTextView.setVisibility(8);
                }
                if (tnTextView != null) {
                    tnTextView.setText("");
                }
            }
            if (i13 != i11 || !z10) {
                z11 = false;
            } else {
                z11 = true;
            }
            View view2 = this.f68916l[i13];
            if (view2 != null) {
                view2.setSelected(z11);
            }
            View view3 = this.f68918n[i13];
            if (z11) {
                if (view3 != null) {
                    view3.setVisibility(0);
                }
            } else if (view3 != null) {
                view3.setVisibility(8);
            }
            i12++;
            i13 = i14;
        }
    }

    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 9001 && i12 == -1) {
            a.C0299a.f(lg.a.f27369a, "PinInputDialog", "device secure verified success.", false, 4, (Object) null);
            r0();
        }
    }

    public void onAttach(Context context) {
        Intrinsics.h(context, "context");
        super.onAttach(context);
        String simpleName = requireActivity().getClass().getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        this.f68905a = simpleName;
    }

    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        boolean z10;
        super.onCreate(bundle);
        boolean z11 = false;
        setStyle(2, 0);
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("arg_mode")) == null) {
            str = "SET";
        }
        this.f68906b = PinMode.valueOf(str);
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (str2 = arguments2.getString("arg_kids_id")) == null) {
            str2 = "";
        }
        this.f68907c = str2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            z10 = arguments3.getBoolean("arg_show_forget_pin", false);
        } else {
            z10 = false;
        }
        this.f68908d = z10;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            z11 = arguments4.getBoolean("arg_is_reset", false);
        }
        this.f68909e = z11;
        a.C0299a.f(lg.a.f27369a, "PinInputDialog", "dialog show, mode " + this.f68906b, false, 4, (Object) null);
        x0();
    }

    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(17170445);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        this.f68912h = (TnTextView) view.findViewById(R$id.tvTitle);
        this.f68913i = (TnTextView) view.findViewById(R$id.tvDesc);
        this.f68914j = view.findViewById(R$id.tvForgetPin);
        this.f68915k = (EditText) view.findViewById(R$id.etHiddenPin);
        this.f68916l[0] = view.findViewById(R$id.pinBox0);
        this.f68916l[1] = view.findViewById(R$id.pinBox1);
        this.f68916l[2] = view.findViewById(R$id.pinBox2);
        this.f68916l[3] = view.findViewById(R$id.pinBox3);
        this.f68918n[0] = view.findViewById(R$id.pinCursor0);
        this.f68918n[1] = view.findViewById(R$id.pinCursor1);
        this.f68918n[2] = view.findViewById(R$id.pinCursor2);
        this.f68918n[3] = view.findViewById(R$id.pinCursor3);
        this.f68917m[0] = view.findViewById(R$id.pinDot0);
        this.f68917m[1] = view.findViewById(R$id.pinDot1);
        this.f68917m[2] = view.findViewById(R$id.pinDot2);
        this.f68917m[3] = view.findViewById(R$id.pinDot3);
        q0();
        A0();
        o0();
        if (this.f68906b == PinMode.VERIFY) {
            View view2 = this.f68914j;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = this.f68914j;
            if (view3 != null) {
                view3.setOnClickListener(new b0(this));
            }
        }
        ImageView imageView = (ImageView) view.findViewById(R$id.ivClose);
        if (imageView != null) {
            imageView.setOnClickListener(new c0(this));
        }
        View findViewById = view.findViewById(R$id.layoutPinBoxes);
        if (findViewById != null) {
            findViewById.setOnClickListener(new d0(this));
        }
        EditText editText = this.f68915k;
        if (editText != null) {
            editText.postDelayed(new e0(this), 200);
        }
    }

    /* compiled from: source */
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PinInputDialog f68920a;

        c(PinInputDialog pinInputDialog) {
            this.f68920a = pinInputDialog;
        }

        public void afterTextChanged(Editable editable) {
            int i11;
            if (editable != null) {
                i11 = editable.length();
            } else {
                i11 = 0;
            }
            this.f68920a.z0(i11);
            if (i11 == 4) {
                this.f68920a.n0(String.valueOf(editable));
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
