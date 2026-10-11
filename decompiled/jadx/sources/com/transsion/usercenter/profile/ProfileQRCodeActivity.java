package com.transsion.usercenter.profile;

import ak.k;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.google.zxing.BarcodeFormat;
import com.gyf.immersionbar.ImmersionBar;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.utils.ActivityPermissionUtil;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.usercenter.profile.dialog.ProfileCameraPermissionDialog;
import com.transsion.web.api.WebPageIdentity;
import f.i;
import fw.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import xe.c;

@SourceDebugExtension
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\u001aJ\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010\u0004R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\r0(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/transsion/usercenter/profile/ProfileQRCodeActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lfw/m;", "<init>", "()V", "", "K0", "R0", "", "openSetting", "T0", "(Z)V", "P0", "", "scannedText", "O0", "(Ljava/lang/String;)V", "url", "N0", "(Ljava/lang/String;)Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "q0", "()Z", "onPause", "onDestroy", "L0", "()Lfw/m;", "i0", "()Ljava/lang/String;", "setImmersionStatusBar", "o0", "p0", "n0", "s0", "t0", "retryLoadData", "Landroidx/activity/result/b;", "i", "Landroidx/activity/result/b;", "requestCameraPermissionLauncher", "Lxe/a;", "j", "Lxe/a;", "callback", "k", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ProfileQRCodeActivity extends BaseNewActivity<m> {

    /* renamed from: k  reason: collision with root package name */
    public static final a f69197k = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    private final androidx.activity.result.b f69198i = registerForActivityResult(new i(), new g0(this));

    /* renamed from: j  reason: collision with root package name */
    private final xe.a f69199j = new b(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements xe.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ProfileQRCodeActivity f69200a;

        b(ProfileQRCodeActivity profileQRCodeActivity) {
            this.f69200a = profileQRCodeActivity;
        }

        public void a(List list) {
            Intrinsics.h(list, "resultPoints");
        }

        public void b(c cVar) {
            Intrinsics.h(cVar, "result");
            if (cVar.e() != null) {
                ((m) this.f69200a.getMViewBinding()).f73397e.pause();
                String e11 = cVar.e();
                ProfileQRCodeActivity profileQRCodeActivity = this.f69200a;
                Intrinsics.e(e11);
                profileQRCodeActivity.O0(e11);
            }
        }
    }

    private final void K0() {
        if (androidx.core.content.b.checkSelfPermission(this, "android.permission.CAMERA") != 0) {
            R0();
        }
    }

    /* access modifiers changed from: private */
    public static final void M0(ProfileQRCodeActivity profileQRCodeActivity, View view) {
        profileQRCodeActivity.finish();
    }

    private final boolean N0(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("oneroom://com.community.oneroom");
        arrayList.add("oneroom://com.community.moviebox");
        arrayList.add("https://v.aoneroom.com");
        arrayList.add("https://h5.aoneroom.com");
        arrayList.add("https://m.mvbrowse.com");
        if (arrayList.isEmpty()) {
            return false;
        }
        for (String W : arrayList) {
            if (StringsKt.W(str, W, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final void O0(String str) {
        if (N0(str)) {
            k.h(str, (String) null, 1, (Object) null);
        } else {
            String str2 = UrlUtils.QUESTION_MARK;
            if (StringsKt.c0(str, str2, false, 2, (Object) null)) {
                str2 = UrlUtils.AND_MARK;
            }
            Navigator.x(TheRouter.c(WebPageIdentity.WEB_VIEW).K("url", str + str2 + "web_unlock_key=web_unlock_value"), this, (bg.c) null, 2, (Object) null);
        }
        finish();
    }

    private final void P0() {
        ActivityPermissionUtil.f52583a.c("android.settings.APPLICATION_DETAILS_SETTINGS", 1023, new i0(this));
    }

    /* access modifiers changed from: private */
    public static final Unit Q0(ProfileQRCodeActivity profileQRCodeActivity) {
        if (androidx.core.content.b.checkSelfPermission(profileQRCodeActivity, "android.permission.CAMERA") == 0) {
            return Unit.f74408a;
        }
        profileQRCodeActivity.T0(true);
        return Unit.f74408a;
    }

    private final void R0() {
        this.f69198i.a("android.permission.CAMERA");
    }

    /* access modifiers changed from: private */
    public static final void S0(ProfileQRCodeActivity profileQRCodeActivity, boolean z10) {
        if (z10) {
            ((m) profileQRCodeActivity.getMViewBinding()).f73397e.resume();
        } else if (profileQRCodeActivity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
            profileQRCodeActivity.T0(false);
        } else {
            profileQRCodeActivity.T0(true);
        }
    }

    private final void T0(boolean z10) {
        ProfileCameraPermissionDialog profileCameraPermissionDialog = new ProfileCameraPermissionDialog();
        profileCameraPermissionDialog.u0(new h0(z10, this));
        profileCameraPermissionDialog.k0(this, "ProfileCameraPermissionDialog");
    }

    /* access modifiers changed from: private */
    public static final Unit U0(boolean z10, ProfileQRCodeActivity profileQRCodeActivity, boolean z11) {
        if (!z11) {
            profileQRCodeActivity.finish();
        } else if (z10) {
            profileQRCodeActivity.P0();
        } else {
            profileQRCodeActivity.R0();
        }
        return Unit.f74408a;
    }

    /* renamed from: L0 */
    public m getViewBinding() {
        m c11 = m.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String i0() {
        return "";
    }

    public void n0() {
        ((m) getMViewBinding()).f73394b.setOnClickListener(new f0(this));
    }

    public void o0() {
        ((m) getMViewBinding()).f73397e.setDecoderFactory(new xe.k(CollectionsKt.o(BarcodeFormat.QR_CODE, BarcodeFormat.CODE_39)));
        ((m) getMViewBinding()).f73397e.initializeFromIntent(getIntent());
        ((m) getMViewBinding()).f73397e.decodeContinuous(this.f69199j);
        ImageView imageView = ((m) getMViewBinding()).f73396d;
        Intrinsics.g(imageView, "vStatusSpace");
        jg.c.e(imageView);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(128);
        ImmersionBar.with((Activity) this).transparentBar().init();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
    }

    public void onPause() {
        super.onPause();
        ((m) getMViewBinding()).f73397e.pause();
    }

    public void onResume() {
        super.onResume();
        ((m) getMViewBinding()).f73397e.resume();
    }

    public boolean q0() {
        return false;
    }

    public boolean setImmersionStatusBar() {
        return false;
    }

    public void t0() {
        super.t0();
        K0();
    }

    public void p0() {
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}
