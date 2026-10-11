/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see;

import ak.x;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.profile.see.ProfileSeeActivity$a;
import com.transsion.usercenter.profile.see.ProfileSeeListFragment;
import com.transsion.usercenter.profile.see.ProfileSeeListFragment$a;
import com.transsion.usercenter.profile.see.a;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import fw.b1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import nh.m;

public final class ProfileSeeActivity
extends BaseNewActivity {
    public static final ProfileSeeActivity$a m;
    public String i;
    private int j;
    private final Lazy k;
    private ProfileSeeListFragment l;

    static {
        ProfileSeeActivity$a profileSeeActivity$a;
        m = profileSeeActivity$a = new ProfileSeeActivity$a(null);
    }

    public ProfileSeeActivity() {
        Object object = new a();
        this.k = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ ILoginApi F0() {
        return ProfileSeeActivity.J0();
    }

    private final ILoginApi G0() {
        return (ILoginApi)this.k.getValue();
    }

    /*
     * Enabled aggressive block sorting
     */
    private final String H0() {
        int n8;
        String string2 = this.i;
        if (string2 != null && (n8 = string2.length()) != 0) {
            string2 = this.i;
            Object object = this.G0();
            object = object != null && (object = object.i()) != null ? ((UserInfo)object).getUserId() : null;
            n8 = Intrinsics.c(string2, object) ? 1 : 0;
            if (n8 == 0) {
                n8 = R$string.profile_list;
                string2 = this.getString(n8);
                Intrinsics.e(string2);
                return string2;
            }
        }
        n8 = R$string.profile_your_list;
        string2 = this.getString(n8);
        Intrinsics.e(string2);
        return string2;
    }

    private static final ILoginApi J0() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    public b1 I0() {
        b1 b12 = b1.c(this.getLayoutInflater());
        Intrinsics.g(b12, "inflate(...)");
        return b12;
    }

    public final void K0(int n8) {
        int n9 = this.j;
        if (n9 < 0) {
            n8 = 0;
        }
        this.j = n8;
    }

    public String getPageName() {
        return "movie_audio_archies";
    }

    public String i0() {
        return this.H0();
    }

    public boolean isChangeStatusBar() {
        return true;
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
    }

    public void o0() {
    }

    public void onBackPressed() {
        Intent intent = new Intent();
        int n8 = this.j;
        intent.putExtra("want2SeeCount", n8);
        this.setResult(-1, intent);
        super.onBackPressed();
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    public void p0() {
    }

    public void retryLoadData() {
        this.z0();
        Object object = nh.m.a;
        boolean bl = ((m)object).e();
        if (bl) {
            this.x0();
            object = this.l;
            if (object == null) {
                this.s0();
            }
        } else {
            this.B0();
        }
    }

    public void s0() {
        Object object = this.getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        Object object2 = ProfileSeeListFragment.f;
        String string2 = this.i;
        String string3 = this.H0();
        object2 = ((ProfileSeeListFragment$a)object2).a(1, string2, string3);
        int n8 = R$id.flContent;
        ((w)object).s(n8, (Fragment)object2);
        this.l = object2;
        ((w)object).j();
    }
}

