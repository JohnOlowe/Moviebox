/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import android.content.Context;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.profile.ProfileFragment;
import com.transsion.usercenter.profile.bean.ProfileInfo;
import com.transsion.usercenter.profile.c0;
import com.transsion.usercenter.profile.dialog.BlockDialog;
import com.transsion.usercenter.profile.dialog.BlockDialog$a;
import com.transsion.usercenter.profile.report.ReportDialog;
import com.transsion.usercenter.profile.report.ReportDialog$a;
import com.transsion.usercenterapi.ReportType;
import com.transsnet.downloader.adapter.u0$b;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.Unit;

public final class ProfileFragment$d
implements u0$b {
    final /* synthetic */ ProfileFragment a;

    ProfileFragment$d(ProfileFragment profileFragment) {
        this.a = profileFragment;
    }

    public static /* synthetic */ Unit c(ProfileFragment profileFragment) {
        return ProfileFragment$d.d(profileFragment);
    }

    private static final Unit d(ProfileFragment profileFragment) {
        ProfileFragment.x0(profileFragment);
        return Unit.a;
    }

    public void a(int n8, int n9) {
    }

    public void b(int n8, int n9, int n10, boolean bl) {
        n8 = 1;
        if (n10 == n8) {
            Object object = BlockDialog.h;
            Object object2 = ReportType.USER.getValue();
            Object object3 = ProfileFragment.w0(this.a);
            if (object3 != null) {
                object3 = ((ProfileInfo)object3).getUserInfo();
            } else {
                n10 = 0;
                object3 = null;
            }
            object = ((BlockDialog$a)object).a((String)object2, bl, (UserInfo)object3);
            object2 = this.a.requireContext();
            object3 = this.a;
            c0 c02 = new c0((ProfileFragment)object3);
            object3 = "block";
            ((BlockDialog)object).A0((Context)object2, (String)object3, c02);
        } else {
            Object object = ReportDialog.h;
            Object object4 = ReportType.USER.getValue();
            Object object5 = ProfileFragment.w0(this.a);
            if (object5 == null || (object5 = ((ProfileInfo)object5).getUserInfo()) == null || (object5 = ((UserInfo)object5).getUserId()) == null) {
                object5 = "";
            }
            object = ((ReportDialog$a)object).a((String)object4, (String)object5);
            object4 = this.a.requireContext();
            object5 = "report";
            ((BaseDialog)object).k0((Context)object4, (String)object5);
        }
    }
}

