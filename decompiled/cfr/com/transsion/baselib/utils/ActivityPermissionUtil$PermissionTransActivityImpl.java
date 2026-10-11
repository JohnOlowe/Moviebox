/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.utils;

import ak.b;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Window;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.blankj.utilcode.util.UtilsTransActivity$TransActivityDelegate;
import com.transsion.baselib.utils.ActivityPermissionUtil;
import com.transsion.baselib.utils.ActivityPermissionUtil$PermissionTransActivityImpl$a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class ActivityPermissionUtil$PermissionTransActivityImpl
extends UtilsTransActivity$TransActivityDelegate {
    private static final String ACTION = "extra_action";
    private static final String ACTION_2 = "extra_action2";
    public static final ActivityPermissionUtil$PermissionTransActivityImpl$a Companion;
    private static final String REQUEST_CODE = "extra_request_code";
    private static final Lazy instance$delegate;

    static {
        Object object = new ActivityPermissionUtil$PermissionTransActivityImpl$a(null);
        Companion = object;
        object = new b();
        instance$delegate = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ ActivityPermissionUtil$PermissionTransActivityImpl a() {
        return ActivityPermissionUtil$PermissionTransActivityImpl.instance_delegate$lambda$0();
    }

    public static final /* synthetic */ Lazy access$getInstance$delegate$cp() {
        return instance$delegate;
    }

    private static final ActivityPermissionUtil$PermissionTransActivityImpl instance_delegate$lambda$0() {
        ActivityPermissionUtil$PermissionTransActivityImpl activityPermissionUtil$PermissionTransActivityImpl = new ActivityPermissionUtil$PermissionTransActivityImpl();
        return activityPermissionUtil$PermissionTransActivityImpl;
    }

    public void onActivityResult(UtilsTransActivity utilsTransActivity, int n8, int n9, Intent intent) {
        Intrinsics.h(utilsTransActivity, "activity");
        utilsTransActivity.finish();
    }

    public void onCreated(UtilsTransActivity utilsTransActivity, Bundle object) {
        int n8;
        object = "package:";
        Intrinsics.h(utilsTransActivity, "activity");
        Object object2 = utilsTransActivity.getWindow();
        int n9 = 262160;
        ((Window)object2).addFlags(n9);
        object2 = utilsTransActivity.getIntent().getStringExtra(ACTION);
        String string2 = utilsTransActivity.getIntent().getStringExtra(ACTION_2);
        Intent intent = utilsTransActivity.getIntent();
        Object object3 = REQUEST_CODE;
        int n10 = 10000;
        int n11 = intent.getIntExtra((String)object3, n10);
        if (object2 != null && (n8 = object2.length()) != 0) {
            block23: {
                n8 = utilsTransActivity.isFinishing() ? 1 : 0;
                if (n8 == 0 && (n8 = (int)(utilsTransActivity.isDestroyed() ? 1 : 0)) == 0) {
                    Object object4 = ((Context)utilsTransActivity).getPackageName();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append((String)object);
                    stringBuilder.append((String)object4);
                    object4 = stringBuilder.toString();
                    object4 = Uri.parse((String)object4);
                    object3 = new Intent((String)object2, (Uri)object4);
                    try {
                        utilsTransActivity.startActivityForResult((Intent)object3, n11);
                    }
                    catch (Throwable throwable) {
                        int n12;
                        if (string2 != null && (n12 = string2.length()) != 0) {
                            object3 = ((Context)utilsTransActivity).getPackageName();
                            object4 = new StringBuilder();
                            ((StringBuilder)object4).append((String)object);
                            ((StringBuilder)object4).append((String)object3);
                            object = ((StringBuilder)object4).toString();
                            object = Uri.parse((String)object);
                            object2 = new Intent(string2, (Uri)object);
                            try {
                                utilsTransActivity.startActivityForResult((Intent)object2, n11);
                            }
                            catch (Throwable throwable2) {
                                utilsTransActivity.finish();
                            }
                            break block23;
                        }
                        utilsTransActivity.finish();
                    }
                }
            }
            return;
        }
        utilsTransActivity.finish();
    }

    public void onDestroy(UtilsTransActivity object) {
        String string2 = "activity";
        Intrinsics.h(object, string2);
        object = ActivityPermissionUtil.b();
        if (object != null) {
            object.invoke();
        }
    }
}

