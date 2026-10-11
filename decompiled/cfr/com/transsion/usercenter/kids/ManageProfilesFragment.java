/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.u;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.therouter.TheRouter;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.baselib.kids.KidsProfile;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.usercenter.R$drawable;
import com.transsion.usercenter.edit.ProfileEditCenterActivity;
import com.transsion.usercenter.edit.ProfileEditCenterActivity$a;
import com.transsion.usercenter.kids.CreateKidsProfileDialog;
import com.transsion.usercenter.kids.CreateKidsProfileDialog$a;
import com.transsion.usercenter.kids.ManageProfilesFragment$a;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import ej.f;
import ej.f$a;
import ej.f$b;
import fw.j0;
import java.io.File;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import pw.t;
import pw.v;
import pw.w;

public final class ManageProfilesFragment
extends BaseFragment {
    public static final ManageProfilesFragment$a a;

    static {
        ManageProfilesFragment$a manageProfilesFragment$a;
        a = manageProfilesFragment$a = new ManageProfilesFragment$a(null);
    }

    public static /* synthetic */ void a0(ManageProfilesFragment manageProfilesFragment, View view) {
        ManageProfilesFragment.j0(manageProfilesFragment, view);
    }

    public static /* synthetic */ void b0(ManageProfilesFragment manageProfilesFragment, String string2, Bundle bundle) {
        ManageProfilesFragment.f0(manageProfilesFragment, string2, bundle);
    }

    public static /* synthetic */ void c0(ManageProfilesFragment manageProfilesFragment, View view) {
        ManageProfilesFragment.g0(manageProfilesFragment, view);
    }

    public static /* synthetic */ void d0(ManageProfilesFragment manageProfilesFragment, View view) {
        ManageProfilesFragment.i0(manageProfilesFragment, view);
    }

    private static final void f0(ManageProfilesFragment manageProfilesFragment, String string2, Bundle bundle) {
        String string3 = "<unused var>";
        Intrinsics.h(string2, string3);
        Intrinsics.h(bundle, string3);
        manageProfilesFragment.h0();
    }

    private static final void g0(ManageProfilesFragment object, View object2) {
        a$a.f(lg.a.a, "ManageProfilesFragment", "adult account edit.", false, 4, null);
        object2 = ProfileEditCenterActivity.b;
        object = ((Fragment)object).requireContext();
        Intrinsics.g(object, "requireContext(...)");
        ((ProfileEditCenterActivity$a)object2).a((Context)object, null);
    }

    private final void h0() {
        int n8;
        int n9;
        Object object = null;
        Object object2 = new Object[]{};
        Object object3 = ILoginApi.class;
        if ((object2 = (ILoginApi)TheRouter.d(object3, (Object[])object2)) != null) {
            n9 = object2.a();
        } else {
            n9 = 0;
            object3 = null;
        }
        int n10 = 0;
        Object object4 = null;
        if (object2 != null) {
            object2 = object2.i();
        } else {
            n8 = 0;
            object2 = null;
        }
        int n11 = 8;
        if (n9 != 0) {
            Object object5;
            object3 = (j0)this.getMViewBinding();
            if (object3 != null && (object3 = ((j0)object3).i) != null) {
                ((View)object3).setVisibility(0);
            }
            if ((object3 = (j0)this.getMViewBinding()) != null && (object3 = ((j0)object3).k) != null) {
                object5 = object2 != null ? ((UserInfo)object2).getNickname() : null;
                if (object5 == null) {
                    object5 = "";
                }
                ((TextView)object3).setText((CharSequence)object5);
            }
            if ((object3 = (j0)this.getMViewBinding()) != null && (object3 = ((j0)object3).c) != null) {
                object5 = f.a;
                Context context = this.requireContext();
                String string2 = "requireContext(...)";
                Intrinsics.g(context, string2);
                object5 = ((f$a)object5).m(context);
                if (object2 != null) {
                    object4 = ((UserInfo)object2).getAvatar();
                }
                object2 = ((f$b)object5).g((String)object4);
                n10 = R$drawable.ic_default_avatar;
                object2 = ((f$b)object2).i(n10);
                ((f$b)object2).d((ImageView)object3);
            }
            n8 = 72;
            this.k0(n8);
        } else {
            object2 = (j0)this.getMViewBinding();
            if (object2 != null && (object2 = ((j0)object2).i) != null) {
                ((View)object2).setVisibility(n11);
            }
            this.k0(0);
        }
        object2 = KidsAccountManager.a.f();
        if (object2 != null) {
            object3 = (j0)this.getMViewBinding();
            if (object3 != null && (object3 = ((j0)object3).j) != null) {
                ((View)object3).setVisibility(0);
            }
            if ((object3 = (j0)this.getMViewBinding()) != null && (object3 = ((j0)object3).h) != null) {
                ((View)object3).setVisibility(n11);
            }
            if ((object3 = (j0)this.getMViewBinding()) != null && (object3 = ((j0)object3).n) != null) {
                ((View)object3).setVisibility(0);
            }
            if ((object = ((KidsProfile)object2).getAvatarLocalPath()) != null && (n9 = object.length()) != 0) {
                object3 = (j0)this.getMViewBinding();
                if (object3 != null && (object3 = ((j0)object3).f) != null) {
                    object4 = Glide.with(this.requireContext());
                    File file = new File((String)object);
                    object = ((RequestManager)object4).load(file);
                    ((RequestBuilder)object).into((ImageView)object3);
                }
            } else {
                object = (j0)this.getMViewBinding();
                if (object != null && (object = ((j0)object).f) != null) {
                    n9 = R$drawable.ic_kids_avatar;
                    ((AppCompatImageView)object).setImageResource(n9);
                }
            }
            if ((object = (j0)this.getMViewBinding()) != null && (object = ((j0)object).l) != null) {
                object2 = ((KidsProfile)object2).getName();
                ((TextView)object).setText((CharSequence)object2);
            }
            if ((object = (j0)this.getMViewBinding()) != null && (object = ((j0)object).j) != null) {
                object2 = new v(this);
                ((View)object).setOnClickListener((View.OnClickListener)object2);
            }
        } else {
            object2 = (j0)this.getMViewBinding();
            if (object2 != null && (object2 = ((j0)object2).j) != null) {
                ((View)object2).setVisibility(n11);
            }
            if ((object2 = (j0)this.getMViewBinding()) != null && (object2 = ((j0)object2).h) != null) {
                ((View)object2).setVisibility(0);
            }
            if ((object = (j0)this.getMViewBinding()) != null && (object = ((j0)object).n) != null) {
                ((View)object).setVisibility(n11);
            }
            if ((object = (j0)this.getMViewBinding()) != null && (object = ((j0)object).b) != null) {
                object2 = new w(this);
                ((View)object).setOnClickListener((View.OnClickListener)object2);
            }
        }
    }

    private static final void i0(ManageProfilesFragment object, View object2) {
        Object object3 = lg.a.a;
        int n8 = 4;
        String string2 = "ManageProfilesFragment";
        String string3 = "kids account edit.";
        a$a.f((a$a)object3, string2, string3, false, n8, null);
        object2 = KidsAccountManager.a.f();
        if (object2 != null) {
            object3 = ProfileEditCenterActivity.b;
            object = ((Fragment)object).requireContext();
            string2 = "requireContext(...)";
            Intrinsics.g(object, string2);
            ((ProfileEditCenterActivity$a)object3).b((Context)object, (KidsProfile)object2);
        }
    }

    private static final void j0(ManageProfilesFragment y02, View view) {
        a$a.f(lg.a.a, "ManageProfilesFragment", "adult account create.", false, 4, null);
        y02 = y02.requireActivity();
        Intrinsics.g(y02, "requireActivity(...)");
        CreateKidsProfileDialog$a.b(CreateKidsProfileDialog.h, false, false, false, 6, null).X((Context)((Object)y02), "CreateKidsProfileDialog");
    }

    private final void k0(int n8) {
        boolean bl;
        float f9 = n8;
        float f10 = this.getResources().getDisplayMetrics().density;
        f9 *= f10;
        int n9 = 0x3F000000;
        f10 = 0.5f;
        n8 = (int)(f9 += f10);
        Object object = (j0)this.getMViewBinding();
        if (object != null) {
            object = ((j0)object).j;
        } else {
            n9 = 0;
            object = null;
            f10 = 0.0f;
        }
        Object object2 = (j0)this.getMViewBinding();
        if (object2 != null) {
            object2 = ((j0)object2).h;
        } else {
            bl = false;
            object2 = null;
        }
        int n10 = 2;
        Object object3 = new LinearLayout[n10];
        boolean bl2 = false;
        object3[0] = object;
        n9 = 1;
        f10 = Float.MIN_VALUE;
        object3[n9] = object2;
        object = ((Iterable)CollectionsKt.p((Object[])object3)).iterator();
        while (bl = object.hasNext()) {
            object2 = (LinearLayout)object.next();
            object3 = ((View)object2).getLayoutParams();
            bl2 = object3 instanceof LinearLayout.LayoutParams;
            if (bl2) {
                object3 = (LinearLayout.LayoutParams)object3;
            } else {
                n10 = 0;
                object3 = null;
            }
            if (object3 == null) continue;
            ((ViewGroup.MarginLayoutParams)object3).setMarginStart(n8);
            ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object3);
        }
    }

    public j0 e0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = j0.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        object = this.getParentFragmentManager();
        object2 = this.getViewLifecycleOwner();
        t t8 = new t(this);
        String string2 = "result_kids_created";
        ((FragmentManager)object).G1(string2, (u)object2, t8);
        object = (j0)this.getMViewBinding();
        if (object != null && (object = ((j0)object).i) != null) {
            object2 = new pw.u(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public void lazyLoadData() {
        this.h0();
    }

    public void onResume() {
        super.onResume();
        this.h0();
    }
}

