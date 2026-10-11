/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.content.Intent;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.blankj.utilcode.util.UtilsTransActivity$TransActivityDelegate;
import com.transsnet.downloader.util.DocumentsUtils$DocumentsPermissionTransActivityImpl;
import com.transsnet.downloader.util.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class DocumentsUtils$DocumentsPermissionTransActivityImpl$a {
    private DocumentsUtils$DocumentsPermissionTransActivityImpl$a() {
    }

    public /* synthetic */ DocumentsUtils$DocumentsPermissionTransActivityImpl$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void a(String string2, Intent intent) {
        DocumentsUtils$DocumentsPermissionTransActivityImpl$a.d(string2, intent);
    }

    private static final void d(String string2, Intent intent) {
        intent.putExtra("extra_root_path", string2);
    }

    public final DocumentsUtils$DocumentsPermissionTransActivityImpl b() {
        return (DocumentsUtils$DocumentsPermissionTransActivityImpl)DocumentsUtils$DocumentsPermissionTransActivityImpl.access$getInstance$delegate$cp().getValue();
    }

    public final void c(String object) {
        Intrinsics.h(object, "rootPath");
        g g9 = new g((String)object);
        object = this.b();
        UtilsTransActivity.T(g9, (UtilsTransActivity$TransActivityDelegate)object);
    }
}

