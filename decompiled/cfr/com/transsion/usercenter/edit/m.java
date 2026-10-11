/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.edit;

import com.transsion.usercenter.edit.ProfileEditCenterFragment;

public final class m
implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ ProfileEditCenterFragment b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ m(String string2, ProfileEditCenterFragment profileEditCenterFragment, String string3, String string4) {
        this.a = string2;
        this.b = profileEditCenterFragment;
        this.c = string3;
        this.d = string4;
    }

    public final void run() {
        String string2 = this.a;
        ProfileEditCenterFragment profileEditCenterFragment = this.b;
        String string3 = this.c;
        String string4 = this.d;
        ProfileEditCenterFragment.i0(string2, profileEditCenterFragment, string3, string4);
    }
}

