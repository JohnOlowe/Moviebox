/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import com.permissionx.guolindev.callback.PermissionDialogClickType;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.videofloat.manager.i;
import ze.a;

public final class f
implements a {
    public final /* synthetic */ i a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ f(i i8, String string2, String string3, String string4, String string5) {
        this.a = i8;
        this.b = string2;
        this.c = string3;
        this.d = string4;
        this.e = string5;
    }

    public final void a(BaseDialog baseDialog, Boolean bl, PermissionDialogClickType permissionDialogClickType) {
        i i8 = this.a;
        String string2 = this.b;
        String string3 = this.c;
        String string4 = this.d;
        String string5 = this.e;
        i.a(i8, string2, string3, string4, string5, baseDialog, bl, permissionDialogClickType);
    }
}

