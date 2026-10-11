/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.helper;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

public final class b {
    public static final b a;

    static {
        b b9;
        a = b9 = new b();
    }

    private b() {
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(Activity activity, int n8) {
        Exception exception2222;
        Intrinsics.h(activity, "activity");
        Object object = ((Context)activity).getPackageName();
        Intrinsics.g(object, "getPackageName(...)");
        Object object2 = new Intent("com.android.setting.ACTION_GET_PERMISSION_DETAILS");
        String string2 = "packagename";
        ((Intent)object2).putExtra(string2, (String)object);
        int n9 = 0x10000000;
        ((Intent)object2).addFlags(n9);
        if (n8 > 0) {
            try {
                activity.startActivityForResult((Intent)object2, n8);
                return;
            }
            catch (Exception exception2222) {
            }
        }
        activity.startActivity((Intent)object2);
        return;
        catch (ActivityNotFoundException activityNotFoundException) {
            try {
                CharSequence charSequence = "android.settings.APPLICATION_DETAILS_SETTINGS";
                object2 = new Intent((String)charSequence);
                charSequence = new StringBuilder();
                String string3 = "package:";
                ((StringBuilder)charSequence).append(string3);
                ((StringBuilder)charSequence).append((String)object);
                object = ((StringBuilder)charSequence).toString();
                object = Uri.parse((String)object);
                ((Intent)object2).setData((Uri)object);
                ((Intent)object2).addFlags(n9);
                if (n8 > 0) {
                    activity.startActivityForResult((Intent)object2, n8);
                    return;
                }
                activity.startActivity((Intent)object2);
                return;
            }
            catch (ActivityNotFoundException activityNotFoundException2) {
                Exception exception32222;
                block10: {
                    try {
                        object2 = "android.settings.MANAGE_APPLICATIONS_SETTINGS";
                        object = new Intent((String)object2);
                        ((Intent)object).addFlags(n9);
                        if (n8 > 0) {
                            activity.startActivityForResult((Intent)object, n8);
                            return;
                        }
                    }
                    catch (Exception exception32222) {
                        break block10;
                    }
                    activity.startActivity((Intent)object);
                    return;
                }
                exception32222.printStackTrace();
                return;
            }
        }
        exception2222.printStackTrace();
    }
}

