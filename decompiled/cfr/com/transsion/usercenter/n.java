/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter;

import android.view.View;
import com.transsion.usercenter.ProfileEditGenderDialog;

public final class n
implements View.OnClickListener {
    public final /* synthetic */ ProfileEditGenderDialog a;

    public /* synthetic */ n(ProfileEditGenderDialog profileEditGenderDialog) {
        this.a = profileEditGenderDialog;
    }

    public final void onClick(View view) {
        ProfileEditGenderDialog.X(this.a, view);
    }
}

