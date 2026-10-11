package com.transsion.ad.web.cct;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.browser.customtabs.d;
import com.transsion.ad.MBAd;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class CustomTabsHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final Companion f51816a = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static String f51817b;

    /* compiled from: source */
    public static final class Companion {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/transsion/ad/web/cct/CustomTabsHelper$Companion$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "PRIORITY_CHROME", "DEFAULT_BROWSER", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        /* compiled from: source */
        public enum Mode {
            PRIORITY_CHROME,
            DEFAULT_BROWSER;

            static {
                Mode[] $values;
                $ENTRIES = EnumEntriesKt.a($values);
            }

            public static EnumEntries<Mode> getEntries() {
                return $ENTRIES;
            }
        }

        /* compiled from: source */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f51818a;

            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            static {
                /*
                    com.transsion.ad.web.cct.CustomTabsHelper$Companion$Mode[] r0 = com.transsion.ad.web.cct.CustomTabsHelper.Companion.Mode.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.transsion.ad.web.cct.CustomTabsHelper$Companion$Mode r1 = com.transsion.ad.web.cct.CustomTabsHelper.Companion.Mode.PRIORITY_CHROME     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.transsion.ad.web.cct.CustomTabsHelper$Companion$Mode r1 = com.transsion.ad.web.cct.CustomTabsHelper.Companion.Mode.DEFAULT_BROWSER     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    f51818a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.web.cct.CustomTabsHelper.Companion.a.<clinit>():void");
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String a() {
            String simpleName = CustomTabsHelper.class.getSimpleName();
            Intrinsics.g(simpleName, "getSimpleName(...)");
            return simpleName;
        }

        private final boolean d(Context context, Intent intent) {
            try {
                List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 64);
                Intrinsics.g(queryIntentActivities, "queryIntentActivities(...)");
                if (queryIntentActivities.isEmpty()) {
                    return false;
                }
                for (ResolveInfo next : queryIntentActivities) {
                    IntentFilter intentFilter = next.filter;
                    if (intentFilter != null) {
                        if (intentFilter.countDataAuthorities() == 0) {
                            continue;
                        } else if (intentFilter.countDataPaths() != 0) {
                            if (next.activityInfo != null) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            } catch (RuntimeException unused) {
            }
        }

        public static /* synthetic */ void f(Companion companion, Activity activity, d dVar, Uri uri, xi.a aVar, Mode mode, int i11, Object obj) {
            if ((i11 & 16) != 0) {
                mode = Mode.PRIORITY_CHROME;
            }
            companion.e(activity, dVar, uri, aVar, mode);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: java.lang.String} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String b(android.content.Context r11) {
            /*
                r10 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.h(r11, r0)
                java.lang.String r0 = com.transsion.ad.web.cct.CustomTabsHelper.f51817b
                if (r0 == 0) goto L_0x0010
                java.lang.String r11 = com.transsion.ad.web.cct.CustomTabsHelper.f51817b
                return r11
            L_0x0010:
                android.content.pm.PackageManager r0 = r11.getPackageManager()
                android.content.Intent r1 = new android.content.Intent
                java.lang.String r2 = "http://www.example.com"
                android.net.Uri r2 = android.net.Uri.parse(r2)
                java.lang.String r3 = "android.intent.action.VIEW"
                r1.<init>(r3, r2)
                r2 = 0
                android.content.pm.ResolveInfo r3 = r0.resolveActivity(r1, r2)
                r4 = 0
                if (r3 == 0) goto L_0x002e
                android.content.pm.ActivityInfo r3 = r3.activityInfo
                java.lang.String r3 = r3.packageName
                goto L_0x002f
            L_0x002e:
                r3 = r4
            L_0x002f:
                java.util.List r5 = r0.queryIntentActivities(r1, r2)
                java.lang.String r6 = "queryIntentActivities(...)"
                kotlin.jvm.internal.Intrinsics.g(r5, r6)
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                java.util.Iterator r5 = r5.iterator()
            L_0x0041:
                boolean r7 = r5.hasNext()
                if (r7 == 0) goto L_0x006c
                java.lang.Object r7 = r5.next()
                android.content.pm.ResolveInfo r7 = (android.content.pm.ResolveInfo) r7
                android.content.Intent r8 = new android.content.Intent
                r8.<init>()
                java.lang.String r9 = "android.support.customtabs.action.CustomTabsService"
                r8.setAction(r9)
                android.content.pm.ActivityInfo r9 = r7.activityInfo
                java.lang.String r9 = r9.packageName
                r8.setPackage(r9)
                android.content.pm.ResolveInfo r8 = r0.resolveService(r8, r2)
                if (r8 == 0) goto L_0x0041
                android.content.pm.ActivityInfo r7 = r7.activityInfo
                java.lang.String r7 = r7.packageName
                r6.add(r7)
                goto L_0x0041
            L_0x006c:
                boolean r0 = r6.isEmpty()
                if (r0 == 0) goto L_0x0073
                goto L_0x008e
            L_0x0073:
                boolean r0 = android.text.TextUtils.isEmpty(r3)
                if (r0 != 0) goto L_0x0087
                boolean r11 = r10.d(r11, r1)
                if (r11 != 0) goto L_0x0087
                boolean r11 = r6.contains(r3)
                if (r11 == 0) goto L_0x0087
                r4 = r3
                goto L_0x008e
            L_0x0087:
                java.lang.Object r11 = r6.get(r2)
                r4 = r11
                java.lang.String r4 = (java.lang.String) r4
            L_0x008e:
                com.transsion.ad.web.cct.CustomTabsHelper.f51817b = r4
                java.lang.String r11 = com.transsion.ad.web.cct.CustomTabsHelper.f51817b
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.web.cct.CustomTabsHelper.Companion.b(android.content.Context):java.lang.String");
        }

        public final String c(Context context) {
            Intrinsics.h(context, "context");
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
            intent.setPackage("com.android.chrome");
            if (packageManager.resolveService(intent, 0) != null) {
                return "com.android.chrome";
            }
            for (String str : CollectionsKt.o("com.chrome.beta", "com.chrome.dev", "com.chrome.canary")) {
                intent.setPackage(str);
                if (packageManager.resolveService(intent, 0) != null) {
                    return str;
                }
            }
            return b(context);
        }

        public final void e(Activity activity, d dVar, Uri uri, xi.a aVar, Mode mode) {
            String str;
            Intrinsics.h(activity, "activity");
            Intrinsics.h(dVar, "customTabsIntent");
            Intrinsics.h(uri, "uri");
            Intrinsics.h(mode, "mode");
            int i11 = a.f51818a[mode.ordinal()];
            if (i11 == 1) {
                str = c(activity);
            } else if (i11 == 2) {
                str = b(activity);
            } else {
                throw new NoWhenBranchMatchedException();
            }
            if (str == null) {
                if (MBAd.f51109a.g()) {
                    oi.a aVar2 = oi.a.f62864a;
                    String a11 = a();
                    oi.a.e(aVar2, a11 + " --> openCustomTab() --> uri = " + uri + " --> packageName == null --> 降级处理", 0, false, 6, (Object) null);
                }
                if (aVar != null) {
                    aVar.a(activity, uri);
                    return;
                }
                return;
            }
            if (MBAd.f51109a.g()) {
                oi.a aVar3 = oi.a.f62864a;
                String a12 = a();
                oi.a.e(aVar3, a12 + " --> openCustomTab() --> uri = " + uri + " --> 通过CCT打开", 0, false, 6, (Object) null);
            }
            dVar.f3824a.setPackage(str);
            dVar.a(activity, uri);
        }

        private Companion() {
        }
    }
}
