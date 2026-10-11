/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import com.permissionx.guolindev.callback.PermissionDialogClickType;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.videofloat.manager.VideoPipManagerImp;
import ze.a;

public final class x
implements a {
    public final /* synthetic */ VideoPipManagerImp a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ x(VideoPipManagerImp videoPipManagerImp, String string2, String string3) {
        this.a = videoPipManagerImp;
        this.b = string2;
        this.c = string3;
    }

    public final void a(BaseDialog baseDialog, Boolean bl, PermissionDialogClickType permissionDialogClickType) {
        VideoPipManagerImp videoPipManagerImp = this.a;
        String string2 = this.b;
        String string3 = this.c;
        VideoPipManagerImp.o(videoPipManagerImp, string2, string3, baseDialog, bl, permissionDialogClickType);
    }
}

