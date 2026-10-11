/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.view.Window;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.blankj.utilcode.util.UtilsTransActivity$TransActivityDelegate;
import com.transsnet.downloader.dialog.o;
import com.transsnet.downloader.dialog.p;
import com.transsnet.downloader.util.DocumentsUtils;
import com.transsnet.downloader.util.DocumentsUtils$DocumentsPermissionTransActivityImpl$a;
import com.transsnet.downloader.util.f;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class DocumentsUtils$DocumentsPermissionTransActivityImpl
extends UtilsTransActivity$TransActivityDelegate {
    public static final DocumentsUtils$DocumentsPermissionTransActivityImpl$a Companion;
    private static final String ROOT_PATH = "extra_root_path";
    private static final Lazy instance$delegate;
    private Uri uri;

    static {
        Object object = new DocumentsUtils$DocumentsPermissionTransActivityImpl$a(null);
        Companion = object;
        object = new f();
        instance$delegate = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ DocumentsUtils$DocumentsPermissionTransActivityImpl a() {
        return DocumentsUtils$DocumentsPermissionTransActivityImpl.instance_delegate$lambda$2();
    }

    public static final /* synthetic */ Lazy access$getInstance$delegate$cp() {
        return instance$delegate;
    }

    private static final DocumentsUtils$DocumentsPermissionTransActivityImpl instance_delegate$lambda$2() {
        DocumentsUtils$DocumentsPermissionTransActivityImpl documentsUtils$DocumentsPermissionTransActivityImpl = new DocumentsUtils$DocumentsPermissionTransActivityImpl();
        return documentsUtils$DocumentsPermissionTransActivityImpl;
    }

    public void onActivityResult(UtilsTransActivity utilsTransActivity, int n8, int n9, Intent intent) {
        Object object = "activity";
        Intrinsics.h(utilsTransActivity, (String)object);
        object = intent != null ? intent.getData() : null;
        this.uri = object;
        utilsTransActivity.finish();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onCreated(UtilsTransActivity utilsTransActivity, Bundle object) {
        block6: {
            block7: {
                Throwable throwable2;
                Object object2;
                block5: {
                    Intent intent;
                    block4: {
                        Intrinsics.h(utilsTransActivity, "activity");
                        object = utilsTransActivity.getWindow();
                        int n8 = 262160;
                        ((Window)object).addFlags(n8);
                        object = utilsTransActivity.getIntent();
                        object2 = ROOT_PATH;
                        object = ((Intent)object).getStringExtra((String)object2);
                        if (object == null || (n8 = object.length()) == 0) break block6;
                        try {
                            object2 = Result.Companion;
                            n8 = utilsTransActivity.isFinishing() ? 1 : 0;
                            if (n8 != 0) return;
                            n8 = utilsTransActivity.isDestroyed() ? 1 : 0;
                            if (n8 != 0) {
                                return;
                            }
                            n8 = Build.VERSION.SDK_INT;
                            int n9 = 24;
                            intent = null;
                            if (n8 < n9) break block4;
                            object2 = StorageManager.class;
                            object2 = utilsTransActivity.getSystemService(object2);
                            File file = new File((String)object);
                            if ((object = o.a((StorageManager)(object2 = (StorageManager)object2), file)) == null) break block4;
                            intent = p.a((StorageVolume)object, null);
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    if (intent == null) {
                        object = "android.intent.action.OPEN_DOCUMENT_TREE";
                        intent = new Intent((String)object);
                    }
                    int n10 = 10011;
                    utilsTransActivity.startActivityForResult(intent, n10);
                    object = Unit.a;
                    object = Result.constructor-impl(object);
                    break block7;
                }
                object2 = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable2));
            }
            object = Result.exceptionOrNull-impl(object);
            if (object == null) return;
            utilsTransActivity.finish();
            return;
        }
        utilsTransActivity.finish();
    }

    public void onDestroy(UtilsTransActivity object) {
        Object object2 = "activity";
        Intrinsics.h(object, (String)object2);
        object = DocumentsUtils.b();
        if (object != null) {
            object2 = this.uri;
            object.invoke(object2);
        }
    }
}

