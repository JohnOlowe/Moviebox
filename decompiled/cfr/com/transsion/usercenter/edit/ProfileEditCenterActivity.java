/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.edit;

import ak.x;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.kids.KidsProfile;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.edit.ProfileEditCenterActivity$a;
import com.transsion.usercenter.edit.ProfileEditCenterFragment;
import com.transsion.usercenter.edit.ProfileEditCenterFragment$a;
import com.transsion.usercenter.edit.c;
import com.transsion.usercenter.edit.d;
import com.transsnet.loginapi.bean.UserInfo;
import fw.k;
import kotlin.jvm.internal.Intrinsics;

public final class ProfileEditCenterActivity
extends BaseActivity {
    public static final ProfileEditCenterActivity$a b;
    private ProfileEditCenterFragment a;

    static {
        ProfileEditCenterActivity$a profileEditCenterActivity$a;
        b = profileEditCenterActivity$a = new ProfileEditCenterActivity$a(null);
    }

    public static /* synthetic */ void e0(ProfileEditCenterActivity profileEditCenterActivity, View view) {
        ProfileEditCenterActivity.h0(profileEditCenterActivity, view);
    }

    public static /* synthetic */ void f0(ProfileEditCenterActivity profileEditCenterActivity, View view) {
        ProfileEditCenterActivity.i0(profileEditCenterActivity, view);
    }

    private static final void h0(ProfileEditCenterActivity e9, View view) {
        e9 = ((ProfileEditCenterActivity)e9).a;
        if (e9 == null) {
            Intrinsics.z("profileEditFragment");
            e9 = null;
        }
        ((ProfileEditCenterFragment)e9).checkBack();
    }

    private static final void i0(ProfileEditCenterActivity e9, View view) {
        e9 = ((ProfileEditCenterActivity)e9).a;
        if (e9 == null) {
            Intrinsics.z("profileEditFragment");
            e9 = null;
        }
        ((ProfileEditCenterFragment)e9).confirmSubmit();
    }

    private final void initData() {
        int n8;
        boolean bl;
        Object object = this.getIntent().getSerializableExtra("user");
        int n9 = 0;
        Object object2 = null;
        if (object != null && (bl = object instanceof UserInfo)) {
            object = (UserInfo)object;
        } else {
            n8 = 0;
            object = null;
        }
        Object object3 = (KidsProfile)this.getIntent().getParcelableExtra("kidsProfile");
        Object object4 = this.getSupportFragmentManager();
        Intrinsics.g(object4, "getSupportFragmentManager(...)");
        object4 = ((FragmentManager)object4).p();
        Intrinsics.g(object4, "beginTransaction(...)");
        Object object5 = ProfileEditCenterFragment.Companion;
        object = ((ProfileEditCenterFragment$a)object5).a((UserInfo)object, (KidsProfile)object3);
        this.a = object;
        object3 = "profileEditFragment";
        if (object == null) {
            Intrinsics.z((String)object3);
        }
        n8 = R$id.fl_content;
        object5 = this.a;
        if (object5 == null) {
            Intrinsics.z((String)object3);
        } else {
            object2 = object5;
        }
        ((w)object4).b(n8, (Fragment)object2);
        ((w)object4).j();
        object = ((k)this.getMViewBinding()).d;
        object2 = new c(this);
        ((TitleLayout)object).setLeftOnclick((View.OnClickListener)object2);
        n9 = com.transsion.publish.R$string.profile_empty_done;
        object2 = this.getString(n9);
        object3 = "getString(...)";
        Intrinsics.g(object2, (String)object3);
        object4 = ((View)object).getContext();
        int n10 = R$color.main;
        int n11 = androidx.core.content.b.getColor((Context)object4, n10);
        object5 = new d(this);
        ((TitleLayout)object).setRightView((String)object2, n11, (View.OnClickListener)object5);
        n9 = R$string.profile_edit_profile;
        object2 = this.getString(n9);
        Intrinsics.g(object2, (String)object3);
        ((TitleLayout)object).setTitleText((String)object2);
        object = ((k)this.getMViewBinding()).c;
        Intrinsics.g(object, "loadView");
        jg.c.g((View)object);
    }

    private final void initView() {
    }

    public k g0() {
        k k8 = k.c(this.getLayoutInflater());
        Intrinsics.g(k8, "inflate(...)");
        return k8;
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    protected void onActivityResult(int n8, int n9, Intent intent) {
        super.onActivityResult(n8, n9, intent);
    }

    public void onBackPressed() {
        ProfileEditCenterFragment profileEditCenterFragment = this.a;
        if (profileEditCenterFragment == null) {
            Intrinsics.z("profileEditFragment");
            profileEditCenterFragment = null;
        }
        profileEditCenterFragment.checkEditSubmit(true);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.initView();
        this.initData();
    }
}

