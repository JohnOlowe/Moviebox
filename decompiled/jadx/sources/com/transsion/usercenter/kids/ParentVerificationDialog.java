package com.transsion.usercenter.kids;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.KeyboardUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.dialog.BaseDialog;
import com.tn.lib.widget.TnTextView;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.baseui.util.m;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.kids.PinInputDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import lg.a;
import pw.a0;
import pw.x;
import pw.y;
import pw.z;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 +2\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J!\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lcom/transsion/usercenter/kids/ParentVerificationDialog;", "Lcom/tn/lib/dialog/BaseDialog;", "<init>", "()V", "", "h0", "f0", "g0", "", "input", "m0", "(Ljava/lang/String;)V", "l0", "e0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "a", "Ljava/lang/String;", "kidsId", "", "b", "I", "multiplier1", "c", "multiplier2", "Lcom/tn/lib/widget/TnTextView;", "d", "Lcom/tn/lib/widget/TnTextView;", "tvMathProblem", "Landroid/widget/EditText;", "e", "Landroid/widget/EditText;", "etAnswer", "f", "Landroid/view/View;", "btnVerify", "g", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class ParentVerificationDialog extends BaseDialog {

    /* renamed from: g  reason: collision with root package name */
    public static final a f68893g = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private String f68894a = "";

    /* renamed from: b  reason: collision with root package name */
    private int f68895b;

    /* renamed from: c  reason: collision with root package name */
    private int f68896c;

    /* renamed from: d  reason: collision with root package name */
    private TnTextView f68897d;

    /* renamed from: e  reason: collision with root package name */
    private EditText f68898e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public View f68899f;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ParentVerificationDialog a(String str) {
            Intrinsics.h(str, "kidsId");
            ParentVerificationDialog parentVerificationDialog = new ParentVerificationDialog();
            Bundle bundle = new Bundle();
            bundle.putString("arg_kids_id", str);
            parentVerificationDialog.setArguments(bundle);
            return parentVerificationDialog;
        }

        private a() {
        }
    }

    public ParentVerificationDialog() {
        super(R$layout.dialog_parent_verification);
    }

    private final void e0() {
        EditText editText = this.f68898e;
        if (editText != null) {
            KeyboardUtils.e(editText);
        }
        dismissAllowingStateLoss();
    }

    private final void f0() {
        IntRange intRange = new IntRange(10, 20);
        Random.Default defaultR = Random.Default;
        this.f68895b = RangesKt.q(intRange, defaultR);
        int q11 = RangesKt.q(new IntRange(2, 5), defaultR);
        this.f68896c = q11;
        TnTextView tnTextView = this.f68897d;
        if (tnTextView != null) {
            int i11 = this.f68895b;
            tnTextView.setText(i11 + " × " + q11 + " = ?");
        }
        EditText editText = this.f68898e;
        if (editText != null) {
            editText.setText("");
        }
        View view = this.f68899f;
        if (view != null) {
            view.setAlpha(0.5f);
        }
    }

    private final void g0() {
        EditText editText = this.f68898e;
        if (editText != null) {
            editText.addTextChangedListener(new b(this));
        }
    }

    private final void h0() {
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

    /* access modifiers changed from: private */
    public static final void i0(ParentVerificationDialog parentVerificationDialog, View view) {
        parentVerificationDialog.e0();
    }

    /* access modifiers changed from: private */
    public static final void j0(ParentVerificationDialog parentVerificationDialog, View view) {
        String str;
        Editable text;
        String obj;
        EditText editText = parentVerificationDialog.f68898e;
        if (editText == null || (text = editText.getText()) == null || (obj = text.toString()) == null) {
            str = null;
        } else {
            str = StringsKt.n1(obj).toString();
        }
        if (str == null) {
            str = "";
        }
        parentVerificationDialog.m0(str);
    }

    /* access modifiers changed from: private */
    public static final void k0(ParentVerificationDialog parentVerificationDialog) {
        parentVerificationDialog.l0();
    }

    private final void l0() {
        EditText editText = this.f68898e;
        if (editText != null) {
            editText.requestFocus();
        }
        EditText editText2 = this.f68898e;
        if (editText2 != null) {
            KeyboardUtils.i(editText2);
        }
    }

    private final void m0(String str) {
        boolean z10;
        Integer v11 = StringsKt.v(str);
        a.C0299a aVar = lg.a.f27369a;
        int i11 = this.f68895b * this.f68896c;
        if (v11 != null && v11.intValue() == i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        a.C0299a.f(aVar, "ParentVerificationDialog", "multiplication problem verified result " + z10 + ".", false, 4, (Object) null);
        int i12 = this.f68895b * this.f68896c;
        if (v11 != null && v11.intValue() == i12) {
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.g(requireActivity, "requireActivity(...)");
            e0();
            PinInputDialog.a.b(PinInputDialog.f68901o, true, new a0(), (Function0) null, 4, (Object) null).X(requireActivity, "PinInputDialog");
            return;
        }
        String string = getString(R$string.kids_verify_wrong_answer);
        Intrinsics.g(string, "getString(...)");
        m.b(string);
        f0();
        l0();
    }

    /* access modifiers changed from: private */
    public static final Unit n0(String str) {
        Intrinsics.h(str, "pin");
        KidsAccountManager.f52538a.p(str);
        return Unit.f74408a;
    }

    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        setStyle(2, 0);
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("arg_kids_id")) == null) {
            str = "";
        }
        this.f68894a = str;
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
        this.f68897d = (TnTextView) view.findViewById(R$id.tvMathProblem);
        this.f68898e = (EditText) view.findViewById(R$id.etAnswer);
        this.f68899f = view.findViewById(R$id.btnVerify);
        h0();
        f0();
        g0();
        View findViewById = view.findViewById(R$id.ivClose);
        if (findViewById != null) {
            findViewById.setOnClickListener(new x(this));
        }
        View view2 = this.f68899f;
        if (view2 != null) {
            view2.setOnClickListener(new y(this));
        }
        EditText editText = this.f68898e;
        if (editText != null) {
            editText.post(new z(this));
        }
    }

    /* compiled from: source */
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ParentVerificationDialog f68900a;

        b(ParentVerificationDialog parentVerificationDialog) {
            this.f68900a = parentVerificationDialog;
        }

        public void afterTextChanged(Editable editable) {
            float f11;
            View d02 = this.f68900a.f68899f;
            if (d02 != null) {
                if (editable == null || editable.length() == 0) {
                    f11 = 0.5f;
                } else {
                    f11 = 1.0f;
                }
                d02.setAlpha(f11);
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
