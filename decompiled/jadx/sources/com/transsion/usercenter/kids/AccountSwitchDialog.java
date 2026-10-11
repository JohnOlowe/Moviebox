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
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Glide;
import com.google.android.gms.common.Scopes;
import com.mbridge.msdk.MBridgeConstans;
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
import com.transsion.usercenter.kids.CreateKidsProfileDialog;
import com.transsion.usercenter.kids.PinInputDialog;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f;
import hj.i;
import java.io.File;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import pw.b;
import pw.c;
import pw.d;
import pw.e;
import pw.g;
import pw.h;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 12\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J!\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010!\u001a\u0004\u0018\u00010\u001c8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010-¨\u00062"}, d2 = {"Lcom/transsion/usercenter/kids/AccountSwitchDialog;", "Lcom/tn/lib/dialog/BaseDialog;", "<init>", "()V", "", "p0", "Landroid/view/View;", "view", "i0", "(Landroid/view/View;)V", "t0", "v0", "s0", "", "moduleName", "r0", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/transsnet/loginapi/ILoginApi;", "a", "Lkotlin/Lazy;", "getMLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "b", "Ljava/lang/String;", "pageName", "", "c", "Z", "recordDismissOnClose", "d", "isAdultSelected", "Landroid/widget/FrameLayout;", "e", "Landroid/widget/FrameLayout;", "ringAdult", "f", "ringKids", "g", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AccountSwitchDialog extends BaseDialog {

    /* renamed from: g  reason: collision with root package name */
    public static final a f68872g = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f68873a = LazyKt.b(new b());

    /* renamed from: b  reason: collision with root package name */
    private String f68874b = "";

    /* renamed from: c  reason: collision with root package name */
    private boolean f68875c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f68876d = true;

    /* renamed from: e  reason: collision with root package name */
    private FrameLayout f68877e;

    /* renamed from: f  reason: collision with root package name */
    private FrameLayout f68878f;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ AccountSwitchDialog b(a aVar, boolean z10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z10 = false;
            }
            return aVar.a(z10);
        }

        public final AccountSwitchDialog a(boolean z10) {
            AccountSwitchDialog accountSwitchDialog = new AccountSwitchDialog();
            Bundle bundle = new Bundle();
            bundle.putBoolean("arg_record_dismiss_on_close", z10);
            accountSwitchDialog.setArguments(bundle);
            return accountSwitchDialog;
        }

        private a() {
        }
    }

    public AccountSwitchDialog() {
        super(R$layout.dialog_account_switch);
    }

    private final ILoginApi getMLoginApi() {
        return (ILoginApi) this.f68873a.getValue();
    }

    private final void i0(View view) {
        UserInfo userInfo;
        boolean z10;
        String str;
        String str2;
        Object obj;
        Unit unit;
        String str3;
        View view2 = view;
        ImageView imageView = (ImageView) view2.findViewById(R$id.ivAdultAvatar);
        TnTextView tnTextView = (TnTextView) view2.findViewById(R$id.tvAdultName);
        ImageView imageView2 = (ImageView) view2.findViewById(R$id.ivAdultLoginArrow);
        LinearLayout linearLayout = (LinearLayout) view2.findViewById(R$id.layoutAdultAccount);
        LinearLayout linearLayout2 = (LinearLayout) view2.findViewById(R$id.layoutKidsAccount);
        ImageView imageView3 = (ImageView) view2.findViewById(R$id.ivKidsAvatar);
        TnTextView tnTextView2 = (TnTextView) view2.findViewById(R$id.tvKidsName);
        LinearLayout linearLayout3 = (LinearLayout) view2.findViewById(R$id.layoutAddKids);
        BLConstraintLayout bLConstraintLayout = (BLConstraintLayout) view2.findViewById(R$id.layoutAddBtn);
        View findViewById = view2.findViewById(R$id.tvManageProfiles);
        ILoginApi mLoginApi = getMLoginApi();
        if (mLoginApi != null) {
            userInfo = mLoginApi.i();
        } else {
            userInfo = null;
        }
        ILoginApi mLoginApi2 = getMLoginApi();
        if (mLoginApi2 != null) {
            z10 = mLoginApi2.a();
        } else {
            z10 = false;
        }
        if (userInfo != null) {
            str = userInfo.getNickname();
        } else {
            str = null;
        }
        if (userInfo != null) {
            str2 = userInfo.getAvatar();
        } else {
            str2 = null;
        }
        f.a aVar = f.f61182a;
        Context requireContext = requireContext();
        BLConstraintLayout bLConstraintLayout2 = bLConstraintLayout;
        Intrinsics.g(requireContext, "requireContext(...)");
        f.b i11 = aVar.m(requireContext).g(str2).i(R$drawable.ic_default_avatar);
        Intrinsics.e(imageView);
        i11.d(imageView);
        if (z10) {
            if (tnTextView != null) {
                if (str == null) {
                    str3 = "";
                } else {
                    str3 = str;
                }
                tnTextView.setText(str3);
            }
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            if (linearLayout != null) {
                linearLayout.setOnClickListener(new c(this));
            }
        } else {
            if (tnTextView != null) {
                tnTextView.setText(getString(R$string.profile_setting_log_in));
            }
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            imageView.setOnClickListener(new d(this));
            if (tnTextView != null) {
                tnTextView.setOnClickListener(new e(this));
            }
        }
        if (findViewById != null) {
            findViewById.setOnClickListener(new pw.f(this, str, str2));
        }
        this.f68876d = !o.f50104a.i();
        v0();
        KidsProfile f11 = KidsAccountManager.f52538a.f();
        if (f11 != null) {
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            String avatarLocalPath = f11.getAvatarLocalPath();
            if (avatarLocalPath == null || avatarLocalPath.length() == 0) {
                try {
                    Result.Companion companion = Result.Companion;
                    if (imageView3 != null) {
                        imageView3.setImageResource(R$drawable.ic_kids_avatar);
                        unit = Unit.f74408a;
                    } else {
                        unit = null;
                    }
                    obj = Result.m1constructorimpl(unit);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m1constructorimpl(ResultKt.a(th2));
                }
                Result.m0boximpl(obj);
            } else {
                Intrinsics.e(Glide.with(requireContext()).load(new File(avatarLocalPath)).into(imageView3));
            }
            if (tnTextView2 != null) {
                tnTextView2.setText(f11.getName());
            }
            linearLayout2.setOnClickListener(new g(this, f11));
            return;
        }
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(0);
        }
        if (bLConstraintLayout2 != null) {
            bLConstraintLayout2.setOnClickListener(new h(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void j0(AccountSwitchDialog accountSwitchDialog, View view) {
        accountSwitchDialog.t0();
    }

    /* access modifiers changed from: private */
    public static final void k0(AccountSwitchDialog accountSwitchDialog, View view) {
        accountSwitchDialog.t0();
    }

    /* access modifiers changed from: private */
    public static final void l0(AccountSwitchDialog accountSwitchDialog, View view) {
        Context requireContext = accountSwitchDialog.requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        accountSwitchDialog.dismissAllowingStateLoss();
        a.C0299a.f(lg.a.f27369a, "AccountSwitchDialog", "login adult account.", false, 4, (Object) null);
        ILoginApi iLoginApi = (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
        if (iLoginApi != null) {
            iLoginApi.j(requireContext);
        }
    }

    /* access modifiers changed from: private */
    public static final void m0(AccountSwitchDialog accountSwitchDialog, String str, String str2, View view) {
        a.C0299a.f(lg.a.f27369a, "AccountSwitchDialog", "enter manage profile.", false, 4, (Object) null);
        accountSwitchDialog.dismissAllowingStateLoss();
        accountSwitchDialog.r0("manage_profile");
        ManageProfilesActivity.f68891a.a(str, str2);
    }

    /* access modifiers changed from: private */
    public static final ILoginApi mLoginApi_delegate$lambda$0() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final void n0(AccountSwitchDialog accountSwitchDialog, KidsProfile kidsProfile, View view) {
        a.C0299a.f(lg.a.f27369a, "AccountSwitchDialog", "switch to kids.", false, 4, (Object) null);
        if (!o.f50104a.i()) {
            accountSwitchDialog.f68876d = false;
            accountSwitchDialog.v0();
            KidsAccountManager.f52538a.c(kidsProfile);
            accountSwitchDialog.dismissAllowingStateLoss();
            accountSwitchDialog.r0(Scopes.PROFILE);
            return;
        }
        accountSwitchDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void o0(AccountSwitchDialog accountSwitchDialog, View view) {
        a.C0299a.f(lg.a.f27369a, "AccountSwitchDialog", "start create kids account.", false, 4, (Object) null);
        FragmentActivity requireActivity = accountSwitchDialog.requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        accountSwitchDialog.dismissAllowingStateLoss();
        CreateKidsProfileDialog.a.b(CreateKidsProfileDialog.f68879h, false, false, false, 7, (Object) null).X(requireActivity, "CreateKidsProfileDialog");
    }

    private final void p0() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setGravity(80);
        }
    }

    /* access modifiers changed from: private */
    public static final void q0(AccountSwitchDialog accountSwitchDialog, View view) {
        if (accountSwitchDialog.f68875c) {
            KidsAccountManager.f52538a.l();
        }
        accountSwitchDialog.dismissAllowingStateLoss();
        accountSwitchDialog.r0("close");
    }

    private final void r0(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_name", "profile_select");
        hashMap.put("module_name", str);
        i.f61672a.p(this.f68874b, hashMap);
    }

    private final void s0() {
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_name", "profile_select");
        i.f61672a.s(this.f68874b, "dialog_show", hashMap);
    }

    private final void t0() {
        String kidsId;
        a.C0299a.f(lg.a.f27369a, "AccountSwitchDialog", "switch to adult.", false, 4, (Object) null);
        r0(Scopes.PROFILE);
        if (o.f50104a.i()) {
            this.f68876d = true;
            v0();
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.g(requireActivity, "requireActivity(...)");
            KidsAccountManager kidsAccountManager = KidsAccountManager.f52538a;
            KidsProfile f11 = kidsAccountManager.f();
            if (f11 != null && (kidsId = f11.getKidsId()) != null) {
                dismissAllowingStateLoss();
                if (kidsAccountManager.i()) {
                    PinInputDialog.a.d(PinInputDialog.f68901o, kidsId, false, new pw.i(), 2, (Object) null).X(requireActivity, "PinInputDialog");
                } else {
                    kidsAccountManager.d();
                }
            }
        } else {
            dismissAllowingStateLoss();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit u0() {
        KidsAccountManager.f52538a.d();
        return Unit.f74408a;
    }

    private final void v0() {
        FrameLayout frameLayout = this.f68877e;
        if (frameLayout != null) {
            frameLayout.setSelected(this.f68876d);
        }
        FrameLayout frameLayout2 = this.f68878f;
        if (frameLayout2 != null) {
            frameLayout2.setSelected(!this.f68876d);
        }
    }

    public void onAttach(Context context) {
        Intrinsics.h(context, "context");
        super.onAttach(context);
        String simpleName = requireActivity().getClass().getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        this.f68874b = simpleName;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a.C0299a.f(lg.a.f27369a, "AccountSwitchDialog", "dialog show.", false, 4, (Object) null);
        boolean z10 = false;
        setStyle(2, 0);
        Bundle arguments = getArguments();
        if (arguments != null) {
            z10 = arguments.getBoolean("arg_record_dismiss_on_close");
        }
        this.f68875c = z10;
        s0();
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
        this.f68877e = (FrameLayout) view.findViewById(R$id.ringAdult);
        this.f68878f = (FrameLayout) view.findViewById(R$id.ringKids);
        p0();
        i0(view);
        ImageView imageView = (ImageView) view.findViewById(R$id.ivClose);
        if (imageView != null) {
            imageView.setOnClickListener(new pw.a(this));
        }
    }
}
