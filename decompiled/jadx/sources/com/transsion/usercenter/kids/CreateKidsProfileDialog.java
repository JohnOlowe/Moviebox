package com.transsion.usercenter.kids;

import ak.o;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.KeyboardUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.noober.background.view.BLTextView;
import com.tn.lib.dialog.BaseDialog;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.baselib.kids.KidsProfile;
import com.transsion.usercenter.R$drawable;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.kids.AccountSwitchDialog;
import com.transsion.usercenter.kids.PinInputDialog;
import hj.i;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg.a;
import pw.j;
import pw.k;
import pw.l;
import pw.m;
import pw.n;
import pw.p;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 32\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J!\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010&\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010!R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00064"}, d2 = {"Lcom/transsion/usercenter/kids/CreateKidsProfileDialog;", "Lcom/tn/lib/dialog/BaseDialog;", "<init>", "()V", "", "n0", "initView", "", "enabled", "r0", "(Z)V", "", "moduleName", "p0", "(Ljava/lang/String;)V", "q0", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "a", "Ljava/lang/String;", "pageName", "b", "Z", "showSwitchOnDone", "c", "recordDismissOnClose", "d", "autoShowSoftInput", "Landroid/widget/EditText;", "e", "Landroid/widget/EditText;", "etProfileName", "Landroid/widget/ImageView;", "f", "Landroid/widget/ImageView;", "ivClose", "Lcom/noober/background/view/BLTextView;", "g", "Lcom/noober/background/view/BLTextView;", "tvCreate", "h", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class CreateKidsProfileDialog extends BaseDialog {

    /* renamed from: h  reason: collision with root package name */
    public static final a f68879h = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private String f68880a = "";

    /* renamed from: b  reason: collision with root package name */
    private boolean f68881b = true;

    /* renamed from: c  reason: collision with root package name */
    private boolean f68882c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f68883d = true;

    /* renamed from: e  reason: collision with root package name */
    private EditText f68884e;

    /* renamed from: f  reason: collision with root package name */
    private ImageView f68885f;

    /* renamed from: g  reason: collision with root package name */
    private BLTextView f68886g;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ CreateKidsProfileDialog b(a aVar, boolean z10, boolean z11, boolean z12, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z10 = true;
            }
            if ((i11 & 2) != 0) {
                z11 = false;
            }
            if ((i11 & 4) != 0) {
                z12 = true;
            }
            return aVar.a(z10, z11, z12);
        }

        public final CreateKidsProfileDialog a(boolean z10, boolean z11, boolean z12) {
            CreateKidsProfileDialog createKidsProfileDialog = new CreateKidsProfileDialog();
            Bundle bundle = new Bundle();
            bundle.putBoolean("arg_show_switch_on_done", z10);
            bundle.putBoolean("arg_record_dismiss_on_close", z11);
            bundle.putBoolean("arg_auto_show_soft_input", z12);
            createKidsProfileDialog.setArguments(bundle);
            return createKidsProfileDialog;
        }

        private a() {
        }
    }

    public CreateKidsProfileDialog() {
        super(R$layout.dialog_create_kids_profile);
    }

    /* access modifiers changed from: private */
    public static final void h0(CreateKidsProfileDialog createKidsProfileDialog, View view) {
        Editable text;
        String obj;
        String obj2;
        Function0 oVar;
        EditText editText = createKidsProfileDialog.f68884e;
        if (editText != null && (text = editText.getText()) != null && (obj = text.toString()) != null && (obj2 = StringsKt.n1(obj).toString()) != null && obj2.length() != 0) {
            createKidsProfileDialog.p0("create");
            String c11 = o.f50104a.c();
            KidsProfile kidsProfile = new KidsProfile(c11, obj2, R$drawable.ic_kids_avatar, (Integer) null, (String) null, (String) null, (String) null, (List) null, (Integer) null, 504, (DefaultConstructorMarker) null);
            KidsAccountManager.f52538a.m(kidsProfile, true);
            FragmentActivity requireActivity = createKidsProfileDialog.requireActivity();
            Intrinsics.g(requireActivity, "requireActivity(...)");
            FragmentManager parentFragmentManager = createKidsProfileDialog.getParentFragmentManager();
            Intrinsics.g(parentFragmentManager, "getParentFragmentManager(...)");
            EditText editText2 = createKidsProfileDialog.f68884e;
            if (editText2 != null) {
                KeyboardUtils.e(editText2);
            }
            createKidsProfileDialog.dismissAllowingStateLoss();
            if (createKidsProfileDialog.f68881b) {
                oVar = new n(c11, requireActivity);
            } else {
                oVar = new pw.o(c11, parentFragmentManager);
            }
            Function0 function0 = oVar;
            PinInputDialog.a.b(PinInputDialog.f68901o, false, new p(kidsProfile, function0), function0, 1, (Object) null).X(requireActivity, "PinInputDialog");
        }
    }

    /* access modifiers changed from: private */
    public static final Unit i0(String str, FragmentActivity fragmentActivity) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "CreateKidsProfileDialog", "kids account created, kidsId " + str + ", prepare AccountSwitchDialog.", false, 4, (Object) null);
        AccountSwitchDialog.a.b(AccountSwitchDialog.f68872g, false, 1, (Object) null).X(fragmentActivity, "AccountSwitchDialog");
        return Unit.f74408a;
    }

    private final void initView() {
        r0(false);
        EditText editText = this.f68884e;
        if (editText != null) {
            editText.addTextChangedListener(new b(this));
        }
        EditText editText2 = this.f68884e;
        if (editText2 != null) {
            editText2.setOnFocusChangeListener(new k());
        }
        ImageView imageView = this.f68885f;
        if (imageView != null) {
            imageView.setOnClickListener(new l(this));
        }
        BLTextView bLTextView = this.f68886g;
        if (bLTextView != null) {
            bLTextView.setOnClickListener(new m(this));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit j0(String str, FragmentManager fragmentManager) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "CreateKidsProfileDialog", "kids account created, kidsId " + str + ", back to ManageProfilesFragment.", false, 4, (Object) null);
        fragmentManager.F1("result_kids_created", Bundle.EMPTY);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit k0(KidsProfile kidsProfile, Function0 function0, String str) {
        Intrinsics.h(str, "pin");
        KidsAccountManager.f52538a.m(KidsProfile.copy$default(kidsProfile, (String) null, (String) null, 0, (Integer) null, (String) null, str, (String) null, (List) null, (Integer) null, 479, (Object) null), true);
        function0.invoke();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void l0(View view, boolean z10) {
        if (z10) {
            KeyboardUtils.i(view);
        }
    }

    /* access modifiers changed from: private */
    public static final void m0(CreateKidsProfileDialog createKidsProfileDialog, View view) {
        if (createKidsProfileDialog.f68882c) {
            KidsAccountManager.f52538a.k();
        }
        EditText editText = createKidsProfileDialog.f68884e;
        if (editText != null) {
            KeyboardUtils.e(editText);
        }
        createKidsProfileDialog.dismissAllowingStateLoss();
        createKidsProfileDialog.p0("close");
    }

    private final void n0() {
        Window window;
        int i11;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setGravity(80);
            if (this.f68883d) {
                i11 = 20;
            } else {
                i11 = 18;
            }
            window.setSoftInputMode(i11);
        }
    }

    /* access modifiers changed from: private */
    public static final void o0(CreateKidsProfileDialog createKidsProfileDialog) {
        if (createKidsProfileDialog.isAdded() && !createKidsProfileDialog.isStateSaved()) {
            EditText editText = createKidsProfileDialog.f68884e;
            if (editText != null) {
                editText.requestFocus();
            }
            EditText editText2 = createKidsProfileDialog.f68884e;
            if (editText2 != null) {
                KeyboardUtils.i(editText2);
            }
        }
    }

    private final void p0(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_name", "study_profile_create");
        hashMap.put("module_name", str);
        i.f61672a.p(this.f68880a, hashMap);
    }

    private final void q0() {
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_name", "study_profile_create");
        i.f61672a.s(this.f68880a, "dialog_show", hashMap);
    }

    /* access modifiers changed from: private */
    public final void r0(boolean z10) {
        float f11;
        BLTextView bLTextView = this.f68886g;
        if (bLTextView != null) {
            bLTextView.setEnabled(z10);
        }
        BLTextView bLTextView2 = this.f68886g;
        if (bLTextView2 != null) {
            if (z10) {
                f11 = 1.0f;
            } else {
                f11 = 0.35f;
            }
            bLTextView2.setAlpha(f11);
        }
    }

    public void onAttach(Context context) {
        Intrinsics.h(context, "context");
        super.onAttach(context);
        String simpleName = requireActivity().getClass().getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        this.f68880a = simpleName;
    }

    public void onCreate(Bundle bundle) {
        boolean z10;
        super.onCreate(bundle);
        boolean z11 = false;
        setStyle(2, 0);
        Bundle arguments = getArguments();
        boolean z12 = true;
        if (arguments != null) {
            z10 = arguments.getBoolean("arg_show_switch_on_done", true);
        } else {
            z10 = true;
        }
        this.f68881b = z10;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            z11 = arguments2.getBoolean("arg_record_dismiss_on_close", false);
        }
        this.f68882c = z11;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            z12 = arguments3.getBoolean("arg_auto_show_soft_input", true);
        }
        this.f68883d = z12;
        q0();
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
        this.f68884e = (EditText) view.findViewById(R$id.etProfileName);
        this.f68885f = (ImageView) view.findViewById(R$id.ivClose);
        this.f68886g = (BLTextView) view.findViewById(R$id.tvCreate);
        n0();
        initView();
        if (this.f68883d) {
            view.postDelayed(new j(this), 200);
        }
    }

    /* compiled from: source */
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CreateKidsProfileDialog f68887a;

        b(CreateKidsProfileDialog createKidsProfileDialog) {
            this.f68887a = createKidsProfileDialog;
        }

        public void afterTextChanged(Editable editable) {
            boolean z10;
            CreateKidsProfileDialog createKidsProfileDialog = this.f68887a;
            if (editable == null || editable.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            createKidsProfileDialog.r0(!z10);
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
