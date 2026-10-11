package com.transsion.usercenter.kids;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Glide;
import com.google.android.material.imageview.ShapeableImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.noober.background.view.BLLinearLayout;
import com.noober.background.view.BLView;
import com.therouter.TheRouter;
import com.tn.lib.widget.TnTextView;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.baselib.kids.KidsProfile;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.usercenter.R$drawable;
import com.transsion.usercenter.edit.ProfileEditCenterActivity;
import com.transsion.usercenter.kids.CreateKidsProfileDialog;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f;
import fw.j0;
import java.io.File;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import pw.t;
import pw.u;
import pw.v;
import pw.w;

@SourceDebugExtension
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004¨\u0006\u0018"}, d2 = {"Lcom/transsion/usercenter/kids/ManageProfilesFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lfw/j0;", "<init>", "()V", "", "h0", "", "dp", "k0", "(I)V", "Landroid/view/LayoutInflater;", "inflater", "e0", "(Landroid/view/LayoutInflater;)Lfw/j0;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "onResume", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ManageProfilesFragment extends BaseFragment<j0> {

    /* renamed from: a  reason: collision with root package name */
    public static final a f68892a = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ManageProfilesFragment a() {
            return new ManageProfilesFragment();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void f0(ManageProfilesFragment manageProfilesFragment, String str, Bundle bundle) {
        Intrinsics.h(str, "<unused var>");
        Intrinsics.h(bundle, "<unused var>");
        manageProfilesFragment.h0();
    }

    /* access modifiers changed from: private */
    public static final void g0(ManageProfilesFragment manageProfilesFragment, View view) {
        a.C0299a.f(lg.a.f27369a, "ManageProfilesFragment", "adult account edit.", false, 4, (Object) null);
        ProfileEditCenterActivity.a aVar = ProfileEditCenterActivity.f68823b;
        Context requireContext = manageProfilesFragment.requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        aVar.a(requireContext, (UserInfo) null);
    }

    private final void h0() {
        boolean z10;
        UserInfo userInfo;
        BLLinearLayout bLLinearLayout;
        BLView bLView;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        LinearLayout linearLayout3;
        TnTextView tnTextView;
        ShapeableImageView shapeableImageView;
        ShapeableImageView shapeableImageView2;
        BLView bLView2;
        LinearLayout linearLayout4;
        LinearLayout linearLayout5;
        LinearLayout linearLayout6;
        ShapeableImageView shapeableImageView3;
        TnTextView tnTextView2;
        String str;
        LinearLayout linearLayout7;
        ILoginApi iLoginApi = (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
        if (iLoginApi != null) {
            z10 = iLoginApi.a();
        } else {
            z10 = false;
        }
        String str2 = null;
        if (iLoginApi != null) {
            userInfo = iLoginApi.i();
        } else {
            userInfo = null;
        }
        if (z10) {
            j0 j0Var = (j0) getMViewBinding();
            if (!(j0Var == null || (linearLayout7 = j0Var.f73337i) == null)) {
                linearLayout7.setVisibility(0);
            }
            j0 j0Var2 = (j0) getMViewBinding();
            if (!(j0Var2 == null || (tnTextView2 = j0Var2.f73339k) == null)) {
                if (userInfo != null) {
                    str = userInfo.getNickname();
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                }
                tnTextView2.setText(str);
            }
            j0 j0Var3 = (j0) getMViewBinding();
            if (!(j0Var3 == null || (shapeableImageView3 = j0Var3.f73331c) == null)) {
                f.a aVar = f.f61182a;
                Context requireContext = requireContext();
                Intrinsics.g(requireContext, "requireContext(...)");
                f.b m11 = aVar.m(requireContext);
                if (userInfo != null) {
                    str2 = userInfo.getAvatar();
                }
                m11.g(str2).i(R$drawable.ic_default_avatar).d(shapeableImageView3);
            }
            k0(72);
        } else {
            j0 j0Var4 = (j0) getMViewBinding();
            if (!(j0Var4 == null || (linearLayout6 = j0Var4.f73337i) == null)) {
                linearLayout6.setVisibility(8);
            }
            k0(0);
        }
        KidsProfile f11 = KidsAccountManager.f52538a.f();
        if (f11 != null) {
            j0 j0Var5 = (j0) getMViewBinding();
            if (!(j0Var5 == null || (linearLayout5 = j0Var5.f73338j) == null)) {
                linearLayout5.setVisibility(0);
            }
            j0 j0Var6 = (j0) getMViewBinding();
            if (!(j0Var6 == null || (linearLayout4 = j0Var6.f73336h) == null)) {
                linearLayout4.setVisibility(8);
            }
            j0 j0Var7 = (j0) getMViewBinding();
            if (!(j0Var7 == null || (bLView2 = j0Var7.f73342n) == null)) {
                bLView2.setVisibility(0);
            }
            String avatarLocalPath = f11.getAvatarLocalPath();
            if (avatarLocalPath == null || avatarLocalPath.length() == 0) {
                j0 j0Var8 = (j0) getMViewBinding();
                if (!(j0Var8 == null || (shapeableImageView = j0Var8.f73334f) == null)) {
                    shapeableImageView.setImageResource(R$drawable.ic_kids_avatar);
                }
            } else {
                j0 j0Var9 = (j0) getMViewBinding();
                if (!(j0Var9 == null || (shapeableImageView2 = j0Var9.f73334f) == null)) {
                    Glide.with(requireContext()).load(new File(avatarLocalPath)).into((ImageView) shapeableImageView2);
                }
            }
            j0 j0Var10 = (j0) getMViewBinding();
            if (!(j0Var10 == null || (tnTextView = j0Var10.f73340l) == null)) {
                tnTextView.setText(f11.getName());
            }
            j0 j0Var11 = (j0) getMViewBinding();
            if (j0Var11 != null && (linearLayout3 = j0Var11.f73338j) != null) {
                linearLayout3.setOnClickListener(new v(this));
                return;
            }
            return;
        }
        j0 j0Var12 = (j0) getMViewBinding();
        if (!(j0Var12 == null || (linearLayout2 = j0Var12.f73338j) == null)) {
            linearLayout2.setVisibility(8);
        }
        j0 j0Var13 = (j0) getMViewBinding();
        if (!(j0Var13 == null || (linearLayout = j0Var13.f73336h) == null)) {
            linearLayout.setVisibility(0);
        }
        j0 j0Var14 = (j0) getMViewBinding();
        if (!(j0Var14 == null || (bLView = j0Var14.f73342n) == null)) {
            bLView.setVisibility(8);
        }
        j0 j0Var15 = (j0) getMViewBinding();
        if (j0Var15 != null && (bLLinearLayout = j0Var15.f73330b) != null) {
            bLLinearLayout.setOnClickListener(new w(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void i0(ManageProfilesFragment manageProfilesFragment, View view) {
        a.C0299a.f(lg.a.f27369a, "ManageProfilesFragment", "kids account edit.", false, 4, (Object) null);
        KidsProfile f11 = KidsAccountManager.f52538a.f();
        if (f11 != null) {
            ProfileEditCenterActivity.a aVar = ProfileEditCenterActivity.f68823b;
            Context requireContext = manageProfilesFragment.requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            aVar.b(requireContext, f11);
        }
    }

    /* access modifiers changed from: private */
    public static final void j0(ManageProfilesFragment manageProfilesFragment, View view) {
        a.C0299a.f(lg.a.f27369a, "ManageProfilesFragment", "adult account create.", false, 4, (Object) null);
        FragmentActivity requireActivity = manageProfilesFragment.requireActivity();
        Intrinsics.g(requireActivity, "requireActivity(...)");
        CreateKidsProfileDialog.a.b(CreateKidsProfileDialog.f68879h, false, false, false, 6, (Object) null).X(requireActivity, "CreateKidsProfileDialog");
    }

    private final void k0(int i11) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        LinearLayout.LayoutParams layoutParams;
        int i12 = (int) ((((float) i11) * getResources().getDisplayMetrics().density) + 0.5f);
        j0 j0Var = (j0) getMViewBinding();
        if (j0Var != null) {
            linearLayout = j0Var.f73338j;
        } else {
            linearLayout = null;
        }
        j0 j0Var2 = (j0) getMViewBinding();
        if (j0Var2 != null) {
            linearLayout2 = j0Var2.f73336h;
        } else {
            linearLayout2 = null;
        }
        for (LinearLayout linearLayout3 : CollectionsKt.p(linearLayout, linearLayout2)) {
            ViewGroup.LayoutParams layoutParams2 = linearLayout3.getLayoutParams();
            if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                layoutParams = (LinearLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                layoutParams.setMarginStart(i12);
                linearLayout3.setLayoutParams(layoutParams);
            }
        }
    }

    /* renamed from: e0 */
    public j0 getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        j0 c11 = j0.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(View view, Bundle bundle) {
        LinearLayout linearLayout;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        getParentFragmentManager().G1("result_kids_created", getViewLifecycleOwner(), new t(this));
        j0 j0Var = (j0) getMViewBinding();
        if (j0Var != null && (linearLayout = j0Var.f73337i) != null) {
            linearLayout.setOnClickListener(new u(this));
        }
    }

    public void lazyLoadData() {
        h0();
    }

    public void onResume() {
        super.onResume();
        h0();
    }
}
