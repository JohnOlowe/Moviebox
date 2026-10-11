package com.transsion.videofloat.manager;

import com.permissionx.guolindev.callback.PermissionDialogClickType;
import com.transsion.baseui.dialog.BaseDialog;
import ze.a;

/* compiled from: source */
public final /* synthetic */ class x implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoPipManagerImp f70094a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f70095b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f70096c;

    public /* synthetic */ x(VideoPipManagerImp videoPipManagerImp, String str, String str2) {
        this.f70094a = videoPipManagerImp;
        this.f70095b = str;
        this.f70096c = str2;
    }

    public final void a(BaseDialog baseDialog, Boolean bool, PermissionDialogClickType permissionDialogClickType) {
        VideoPipManagerImp.Y(this.f70094a, this.f70095b, this.f70096c, baseDialog, bool, permissionDialogClickType);
    }
}
