/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import ak.k;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.b;
import com.google.zxing.BarcodeFormat;
import com.gyf.immersionbar.ImmersionBar;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.utils.ActivityPermissionUtil;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.usercenter.profile.ProfileQRCodeActivity$a;
import com.transsion.usercenter.profile.ProfileQRCodeActivity$b;
import com.transsion.usercenter.profile.dialog.ProfileCameraPermissionDialog;
import com.transsion.usercenter.profile.f0;
import com.transsion.usercenter.profile.g0;
import com.transsion.usercenter.profile.h0;
import com.transsion.usercenter.profile.i0;
import f.i;
import fw.m;
import java.util.ArrayList;
import java.util.Collection;
import jg.c;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import xe.a;

public final class ProfileQRCodeActivity
extends BaseNewActivity {
    public static final ProfileQRCodeActivity$a k;
    private final androidx.activity.result.b i;
    private final a j;

    static {
        ProfileQRCodeActivity$a profileQRCodeActivity$a;
        k = profileQRCodeActivity$a = new ProfileQRCodeActivity$a(null);
    }

    public ProfileQRCodeActivity() {
        Object object = new i();
        g0 g02 = new g0(this);
        this.i = object = this.registerForActivityResult((f.a)object, g02);
        this.j = object = new ProfileQRCodeActivity$b(this);
    }

    public static /* synthetic */ void F0(ProfileQRCodeActivity profileQRCodeActivity, View view) {
        ProfileQRCodeActivity.M0(profileQRCodeActivity, view);
    }

    public static /* synthetic */ Unit G0(ProfileQRCodeActivity profileQRCodeActivity) {
        return ProfileQRCodeActivity.Q0(profileQRCodeActivity);
    }

    public static /* synthetic */ void H0(ProfileQRCodeActivity profileQRCodeActivity, boolean bl) {
        ProfileQRCodeActivity.S0(profileQRCodeActivity, bl);
    }

    public static /* synthetic */ Unit I0(boolean bl, ProfileQRCodeActivity profileQRCodeActivity, boolean bl2) {
        return ProfileQRCodeActivity.U0(bl, profileQRCodeActivity, bl2);
    }

    public static final /* synthetic */ void J0(ProfileQRCodeActivity profileQRCodeActivity, String string2) {
        profileQRCodeActivity.O0(string2);
    }

    private final void K0() {
        String string2 = "android.permission.CAMERA";
        int n8 = b.checkSelfPermission(this, string2);
        if (n8 == 0) {
            return;
        }
        this.R0();
    }

    private static final void M0(ProfileQRCodeActivity profileQRCodeActivity, View view) {
        profileQRCodeActivity.finish();
    }

    private final boolean N0(String string2) {
        Object object = new ArrayList();
        object.add("oneroom://com.community.oneroom");
        object.add("oneroom://com.community.moviebox");
        object.add("https://v.aoneroom.com");
        object.add("https://h5.aoneroom.com");
        String string3 = "https://m.mvbrowse.com";
        object.add(string3);
        boolean bl = object.isEmpty();
        boolean bl2 = false;
        if (!bl) {
            object = object.iterator();
            while (bl = object.hasNext()) {
                int n8;
                string3 = (String)object.next();
                bl = StringsKt.W(string2, string3, false, n8 = 2, null);
                if (!bl) continue;
                bl2 = true;
                break;
            }
        }
        return bl2;
    }

    private final void O0(String object) {
        int n8 = this.N0((String)object) ? 1 : 0;
        if (n8 != 0) {
            n8 = 1;
            ak.k.h((String)object, null, n8, null);
        } else {
            Object object2 = null;
            String string2 = "?";
            int n9 = 2;
            n8 = StringsKt.c0((CharSequence)object, string2, false, n9, null) ? 1 : 0;
            if (n8 != 0) {
                string2 = "&";
            }
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append("web_unlock_key=web_unlock_value");
            object = ((StringBuilder)object2).toString();
            object2 = TheRouter.c("/web/web");
            string2 = "url";
            object = ((Navigator)object2).K(string2, (String)object);
            Navigator.x((Navigator)object, this, null, n9, null);
        }
        this.finish();
    }

    private final void P0() {
        ActivityPermissionUtil activityPermissionUtil = ActivityPermissionUtil.a;
        i0 i02 = new i0(this);
        activityPermissionUtil.c("android.settings.APPLICATION_DETAILS_SETTINGS", 1023, i02);
    }

    private static final Unit Q0(ProfileQRCodeActivity profileQRCodeActivity) {
        String string2 = "android.permission.CAMERA";
        int n8 = b.checkSelfPermission(profileQRCodeActivity, string2);
        if (n8 == 0) {
            return Unit.a;
        }
        profileQRCodeActivity.T0(true);
        return Unit.a;
    }

    private final void R0() {
        this.i.a("android.permission.CAMERA");
    }

    private static final void S0(ProfileQRCodeActivity callback, boolean bl) {
        if (bl) {
            callback = ((m)((BaseCommonActivity)callback).getMViewBinding()).e;
            ((DecoratedBarcodeView)callback).resume();
        } else {
            String string2 = "android.permission.CAMERA";
            bl = ((Activity)callback).shouldShowRequestPermissionRationale(string2);
            if (bl) {
                bl = false;
                string2 = null;
                super.T0(false);
            } else {
                bl = true;
                super.T0(bl);
            }
        }
    }

    private final void T0(boolean bl) {
        ProfileCameraPermissionDialog profileCameraPermissionDialog = new ProfileCameraPermissionDialog();
        h0 h02 = new h0(bl, this);
        profileCameraPermissionDialog.u0(h02);
        profileCameraPermissionDialog.k0(this, "ProfileCameraPermissionDialog");
    }

    private static final Unit U0(boolean bl, ProfileQRCodeActivity profileQRCodeActivity, boolean bl2) {
        if (bl2) {
            if (bl) {
                profileQRCodeActivity.P0();
            } else {
                profileQRCodeActivity.R0();
            }
        } else {
            profileQRCodeActivity.finish();
        }
        return Unit.a;
    }

    public m L0() {
        m m8 = m.c(this.getLayoutInflater());
        Intrinsics.g(m8, "inflate(...)");
        return m8;
    }

    public String i0() {
        return "";
    }

    public void n0() {
        AppCompatImageView appCompatImageView = ((m)this.getMViewBinding()).b;
        f0 f02 = new f0(this);
        appCompatImageView.setOnClickListener(f02);
    }

    public void o0() {
        Object object = new BarcodeFormat[2];
        Object object2 = BarcodeFormat.QR_CODE;
        object[0] = object2;
        object2 = BarcodeFormat.CODE_39;
        object[1] = object2;
        object = CollectionsKt.o((Object[])object);
        object2 = ((m)this.getMViewBinding()).e;
        xe.k k8 = new xe.k((Collection)object);
        ((DecoratedBarcodeView)object2).setDecoderFactory(k8);
        object = ((m)this.getMViewBinding()).e;
        object2 = this.getIntent();
        ((DecoratedBarcodeView)object).initializeFromIntent((Intent)object2);
        object = ((m)this.getMViewBinding()).e;
        object2 = this.j;
        ((DecoratedBarcodeView)object).decodeContinuous((a)object2);
        object = ((m)this.getMViewBinding()).d;
        Intrinsics.g(object, "vStatusSpace");
        c.e((View)object);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.getWindow().addFlags(128);
        ImmersionBar.with(this).transparentBar().init();
    }

    protected void onDestroy() {
        super.onDestroy();
    }

    public void onPause() {
        super.onPause();
        ((m)this.getMViewBinding()).e.pause();
    }

    public void onResume() {
        super.onResume();
        ((m)this.getMViewBinding()).e.resume();
    }

    public void p0() {
    }

    public boolean q0() {
        return false;
    }

    public void retryLoadData() {
    }

    public void s0() {
    }

    public boolean setImmersionStatusBar() {
        return false;
    }

    public void t0() {
        super.t0();
        this.K0();
    }
}

