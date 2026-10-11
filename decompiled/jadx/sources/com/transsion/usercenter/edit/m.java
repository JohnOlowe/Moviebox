package com.transsion.usercenter.edit;

/* compiled from: source */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f68851a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ProfileEditCenterFragment f68852b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f68853c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f68854d;

    public /* synthetic */ m(String str, ProfileEditCenterFragment profileEditCenterFragment, String str2, String str3) {
        this.f68851a = str;
        this.f68852b = profileEditCenterFragment;
        this.f68853c = str2;
        this.f68854d = str3;
    }

    public final void run() {
        ProfileEditCenterFragment.onAvatarUrl$lambda$27(this.f68851a, this.f68852b, this.f68853c, this.f68854d);
    }
}
