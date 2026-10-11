/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.web.cct;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.browser.customtabs.d;
import com.transsion.ad.MBAd;
import com.transsion.ad.web.cct.CustomTabsHelper;
import com.transsion.ad.web.cct.CustomTabsHelper$Companion$Mode;
import com.transsion.ad.web.cct.CustomTabsHelper$Companion$a;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oi.a;

public final class CustomTabsHelper$Companion {
    private CustomTabsHelper$Companion() {
    }

    public /* synthetic */ CustomTabsHelper$Companion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final String a() {
        String string2 = CustomTabsHelper.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean d(Context object, Intent object2) {
        boolean bl;
        int n8;
        block13: {
            object = ((Context)object).getPackageManager();
            n8 = 64;
            object = ((PackageManager)object).queryIntentActivities((Intent)object2, n8);
            object2 = "queryIntentActivities(...)";
            Intrinsics.g(object, (String)object2);
            bl = object.isEmpty();
            if (!bl) break block13;
            return false;
        }
        try {
            object = object.iterator();
        }
        catch (RuntimeException runtimeException) {}
        while (true) {
            bl = object.hasNext();
            if (!bl) return false;
            break;
        }
        {
            object2 = object.next();
            object2 = (ResolveInfo)object2;
            IntentFilter intentFilter = ((ResolveInfo)object2).filter;
            if (intentFilter == null) continue;
            int n9 = intentFilter.countDataAuthorities();
            if (n9 == 0) continue;
            n8 = intentFilter.countDataPaths();
            if (n8 == 0) continue;
            object2 = ((ResolveInfo)object2).activityInfo;
            if (object2 != null) return true;
            continue;
        }
        return false;
    }

    public static /* synthetic */ void f(CustomTabsHelper$Companion customTabsHelper$Companion, Activity activity, d d9, Uri uri, xi.a a9, CustomTabsHelper$Companion$Mode customTabsHelper$Companion$Mode, int n8, Object object) {
        if ((n8 &= 0x10) != 0) {
            customTabsHelper$Companion$Mode = CustomTabsHelper$Companion$Mode.PRIORITY_CHROME;
        }
        customTabsHelper$Companion.e(activity, d9, uri, a9, customTabsHelper$Companion$Mode);
    }

    public final String b(Context context) {
        boolean bl;
        Intrinsics.h(context, "context");
        Object object = CustomTabsHelper.a();
        if (object != null) {
            return CustomTabsHelper.a();
        }
        object = context.getPackageManager();
        Uri uri = Uri.parse("http://www.example.com");
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        uri = null;
        Object object2 = ((PackageManager)object).resolveActivity(intent, 0);
        Object object3 = null;
        object2 = object2 != null ? ((ResolveInfo)object2).activityInfo.packageName : null;
        Object object4 = ((PackageManager)object).queryIntentActivities(intent, 0);
        Intrinsics.g(object4, "queryIntentActivities(...)");
        ArrayList<Object> arrayList = new ArrayList<Object>();
        object4 = object4.iterator();
        while (bl = object4.hasNext()) {
            Object object5 = (ResolveInfo)object4.next();
            Parcelable parcelable = new Intent();
            parcelable.setAction("android.support.customtabs.action.CustomTabsService");
            String string2 = ((ResolveInfo)object5).activityInfo.packageName;
            parcelable.setPackage(string2);
            if ((parcelable = ((PackageManager)object).resolveService((Intent)parcelable, 0)) == null) continue;
            object5 = ((ResolveInfo)object5).activityInfo.packageName;
            arrayList.add(object5);
        }
        boolean bl2 = arrayList.isEmpty();
        if (!bl2) {
            boolean bl3;
            bl2 = TextUtils.isEmpty((CharSequence)object2);
            if (!bl2 && !(bl3 = this.d(context, intent)) && (bl3 = arrayList.contains(object2))) {
                object3 = object2;
            } else {
                context = arrayList.get(0);
                object3 = context;
                object3 = (String)((Object)context);
            }
        }
        CustomTabsHelper.b(object3);
        return CustomTabsHelper.a();
    }

    public final String c(Context context) {
        boolean bl;
        Intrinsics.h(context, "context");
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        Object object = "com.android.chrome";
        intent.setPackage((String)object);
        Object object2 = packageManager.resolveService(intent, 0);
        if (object2 != null) {
            return object;
        }
        object2 = "com.chrome.canary";
        Object object3 = "com.chrome.beta";
        object = CollectionsKt.o(object3, "com.chrome.dev", object2).iterator();
        while (bl = object.hasNext()) {
            object2 = (String)object.next();
            intent.setPackage((String)object2);
            object3 = packageManager.resolveService(intent, 0);
            if (object3 == null) continue;
            return object2;
        }
        return this.b(context);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void e(Activity object, d object2, Uri uri, xi.a object3, CustomTabsHelper$Companion$Mode object4) {
        Intrinsics.h(object, "activity");
        Intrinsics.h(object2, "customTabsIntent");
        Intrinsics.h(uri, "uri");
        Intrinsics.h(object4, "mode");
        int[] nArray = CustomTabsHelper$Companion$a.a;
        int n8 = ((Enum)object4).ordinal();
        n8 = nArray[n8];
        int n9 = 1;
        if (n8 != n9) {
            n9 = 2;
            if (n8 != n9) {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            object4 = this.b((Context)object);
        } else {
            object4 = this.c((Context)object);
        }
        String string2 = " --> openCustomTab() --> uri = ";
        if (object4 == null) {
            object2 = MBAd.a;
            boolean bl = ((MBAd)object2).g();
            if (bl) {
                a a9 = a.a;
                object2 = this.a();
                object4 = new StringBuilder();
                ((StringBuilder)object4).append((String)object2);
                ((StringBuilder)object4).append(string2);
                ((StringBuilder)object4).append(uri);
                object2 = " --> packageName == null --> \u964d\u7ea7\u5904\u7406";
                ((StringBuilder)object4).append((String)object2);
                String string3 = ((StringBuilder)object4).toString();
                int n10 = 6;
                a.e(a9, string3, 0, false, n10, null);
            }
            if (object3 == null) return;
            object3.a((Activity)object, uri);
            return;
        }
        object3 = MBAd.a;
        boolean bl = ((MBAd)object3).g();
        if (bl) {
            a a10 = a.a;
            object3 = this.a();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object3);
            stringBuilder.append(string2);
            stringBuilder.append(uri);
            object3 = " --> \u901a\u8fc7CCT\u6253\u5f00";
            stringBuilder.append((String)object3);
            String string4 = stringBuilder.toString();
            int n11 = 6;
            a.e(a10, string4, 0, false, n11, null);
        }
        object3 = ((d)object2).a;
        ((Intent)object3).setPackage((String)object4);
        ((d)object2).a((Context)object, uri);
    }
}

