package com.transsion.usercenter.edit;

import android.view.View;
import com.transsion.baselib.kids.KidsProfile;

/* compiled from: source */
public final /* synthetic */ class j implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProfileEditCenterFragment f68847a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ KidsProfile f68848b;

    public /* synthetic */ j(ProfileEditCenterFragment profileEditCenterFragment, KidsProfile kidsProfile) {
        this.f68847a = profileEditCenterFragment;
        this.f68848b = kidsProfile;
    }

    public final void onClick(View view) {
        ProfileEditCenterFragment.showDeleteProfileOption$lambda$26(this.f68847a, this.f68848b, view);
    }
}
