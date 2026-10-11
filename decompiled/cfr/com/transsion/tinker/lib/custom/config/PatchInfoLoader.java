/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.tinker.lib.custom.config;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import com.transsion.tinker.lib.custom.check.BffCheckUpdateData;
import com.transsion.tinker.lib.custom.check.BffPatchInfo;
import com.transsion.tinker.lib.custom.check.CheckUpdateResponse;
import com.transsion.tinker.lib.custom.config.PatchInfoLoader$a;
import d7.a;
import ou.d;
import ou.d$b;
import retrofit2.j0;
import zg.c;
import zg.c$a;

public abstract class PatchInfoLoader {
    private static d a(BffPatchInfo object) {
        Object object2;
        boolean bl;
        int n8 = 1;
        Object object3 = ((BffPatchInfo)object).bundleUrl;
        boolean bl2 = false;
        CharSequence charSequence = null;
        String string2 = "Tinker.PatchInfoLoader";
        if (object3 != null && !(bl = (object2 = ((String)object3).trim()).isEmpty())) {
            boolean bl3;
            Object object4;
            object2 = ((String)object3).toLowerCase();
            bl = object2.startsWith((String)(object4 = "https://"));
            if (!bl) {
                Object[] objectArray = new Object[n8];
                objectArray[0] = object3;
                ShareTinkerLog.w(string2, "patchInfo.bundleUrl must be HTTPS, skip: %s", objectArray);
                return null;
            }
            object2 = ((BffPatchInfo)object).tinkerId;
            if (object2 != null && !(bl3 = ((String)(object4 = object2.trim())).isEmpty())) {
                charSequence = ((BffPatchInfo)object).id;
                if (charSequence != null && !(bl2 = ((String)(charSequence = ((String)charSequence).trim())).isEmpty())) {
                    charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append("hotfix_");
                    object4 = ((BffPatchInfo)object).id.trim();
                    ((StringBuilder)charSequence).append((String)object4);
                    charSequence = ((StringBuilder)charSequence).toString();
                } else {
                    charSequence = "hotfix_bff";
                }
                object3 = ((String)object3).trim();
                object4 = new d$b((String)object3, (String)charSequence);
                object3 = object2.trim();
                object3 = ((d$b)object4).y((String)object3);
                long l8 = ((BffPatchInfo)object).patchSize;
                object3 = ((d$b)object3).x(l8);
                charSequence = ((BffPatchInfo)object).bundleMd5;
                if (charSequence != null && !(bl2 = ((String)(charSequence = ((String)charSequence).trim())).isEmpty())) {
                    object = ((BffPatchInfo)object).bundleMd5;
                    ((d$b)object3).u((String)object);
                }
                object = ((d$b)object3).q();
                object3 = ((d)object).f();
                charSequence = ((d)object).j();
                object2 = new Object[2];
                object2[0] = object3;
                object2[n8] = charSequence;
                ShareTinkerLog.i(string2, "loaded pending patch: patchId=%s tinkerId=%s", object2);
                return object;
            }
            Object[] objectArray = new Object[]{};
            ShareTinkerLog.w(string2, "patchInfo.tinkerId is empty, Tinker install will fail, skip", objectArray);
            return null;
        }
        Object[] objectArray = new Object[]{};
        ShareTinkerLog.i(string2, "patchInfo.bundleUrl is empty, skip", objectArray);
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static long b(Context object) {
        try {
            PackageManager packageManager = ((Context)object).getPackageManager();
            object = ((Context)object).getPackageName();
            object = packageManager.getPackageInfo((String)object, 0);
            int n8 = Build.VERSION.SDK_INT;
            int n9 = 28;
            if (n8 < n9) return ((PackageInfo)object).versionCode;
            return a.a((PackageInfo)object);
        }
        catch (Throwable throwable) {}
        String string2 = throwable.getMessage();
        Object[] objectArray = new Object[]{string2};
        ShareTinkerLog.e("Tinker.PatchInfoLoader", "getVersionCode failed: %s", objectArray);
        return -1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean c(String string2) {
        Throwable throwable2;
        String string3;
        int n8;
        block3: {
            Object[] objectArray;
            n8 = 1;
            string3 = "Tinker.PatchInfoLoader";
            try {
                String string4;
                boolean bl;
                objectArray = ou.a.s();
                objectArray = objectArray.F();
                if (objectArray != null && !(bl = (string4 = objectArray.trim()).isEmpty())) {
                    string4 = string2.trim();
                    String string5 = objectArray.trim();
                    bl = string4.equalsIgnoreCase(string5);
                    string5 = "isAbiExactMatch: patch.abiFilter=%s local.ndkFilter=%s matched=%b";
                    Boolean bl2 = bl;
                    int n9 = 3;
                    Object[] objectArray2 = new Object[n9];
                    objectArray2[0] = string2;
                    objectArray2[n8] = objectArray;
                    int n10 = 2;
                    objectArray2[n10] = bl2;
                    ShareTinkerLog.i(string3, string5, objectArray2);
                    return bl;
                }
            }
            catch (Throwable throwable2) {
                break block3;
            }
            string2 = "isAbiExactMatch: ndkFilter not set in HotfixConfig, treat as matched";
            objectArray = new Object[]{};
            ShareTinkerLog.w(string3, string2, objectArray);
            return n8 != 0;
        }
        String string6 = throwable2.getMessage();
        Object[] objectArray = new Object[n8];
        objectArray[0] = string6;
        ShareTinkerLog.w(string3, "isAbiExactMatch failed: %s, treat as matched", objectArray);
        return n8 != 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static PatchInfoLoader$a d(Context object) {
        boolean bl;
        long l8;
        int n8;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        String string2;
        Object[] objectArray;
        int n9;
        int n10;
        block10: {
            Exception exception2;
            block11: {
                block8: {
                    block9: {
                        n10 = 2;
                        n9 = 1;
                        objectArray = "";
                        string2 = "Tinker.PatchInfoLoader";
                        object5 = ou.a.s().t();
                        try {
                            object4 = c.e;
                            object4 = ((c$a)object4).a();
                            Object object6 = pu.a.class;
                            object4 = ((c)object4).h((Class)object6);
                            object4 = (pu.a)object4;
                            object6 = ou.a.s();
                            object6 = ((ou.a)object6).u();
                            object3 = "loadPatchInfo: appPath=%s channel=%s";
                            object2 = new Object[n10];
                            object2[0] = object5;
                            object2[n9] = object6;
                            ShareTinkerLog.i(string2, (String)object3, object2);
                            object5 = object4.a((String)object5, (String)objectArray, (String)object6);
                            object5 = object5.execute();
                            object5 = ((j0)object5).a();
                            object5 = (CheckUpdateResponse)object5;
                            if (object5 == null || (n8 = ((CheckUpdateResponse)object5).code) != 0 || (object5 = ((CheckUpdateResponse)object5).data) == null) break block8;
                            object5 = ((BffCheckUpdateData)object5).hotUpdates;
                            if (object5 == null || (n8 = (int)(object5.isEmpty() ? 1 : 0)) != 0) break block9;
                            l8 = PatchInfoLoader.b((Context)object);
                            object = object5.iterator();
                            object5 = null;
                            object3 = null;
                            break block10;
                        }
                        catch (Exception exception2) {
                            break block11;
                        }
                    }
                    object = "check-update: hotUpdates empty, server revoked patch";
                    Object[] objectArray2 = new Object[]{};
                    ShareTinkerLog.i(string2, (String)object, objectArray2);
                    return PatchInfoLoader$a.c();
                }
                object = "check-update: no valid response, treat as network error";
                Object[] objectArray3 = new Object[]{};
                ShareTinkerLog.i(string2, (String)object, objectArray3);
                return PatchInfoLoader$a.b();
            }
            String string3 = exception2.getMessage();
            Object[] objectArray4 = new Object[n9];
            objectArray4[0] = string3;
            ShareTinkerLog.e(string2, "loadPatchInfo failed: %s", objectArray4);
            return PatchInfoLoader$a.b();
        }
        while (bl = object.hasNext()) {
            long l9;
            long l10;
            long l11;
            object2 = object.next();
            if ((object2 = (BffPatchInfo)object2) == null || (l11 = (l10 = (l9 = object2.targetVersionCode) - l8) == 0L ? 0 : (l10 < 0L ? -1 : 1)) != false) continue;
            Object object7 = object2.abiFilter;
            object7 = object7 == null ? objectArray : ((String)object7).trim();
            boolean bl2 = ((String)object7).isEmpty();
            if (bl2) {
                if (object5 != null) continue;
                object5 = PatchInfoLoader.a((BffPatchInfo)object2);
                continue;
            }
            l11 = (long)PatchInfoLoader.c((String)object7);
            if (l11 == false || (object3 = PatchInfoLoader.a((BffPatchInfo)object2)) == null) continue;
        }
        if (object3 != null) {
            object5 = object3;
        }
        if (object5 == null) {
            object = "check-update: no patch matched versionCode=%d, server revoked patch";
            Long l12 = l8;
            objectArray = new Object[n9];
            objectArray[0] = l12;
            ShareTinkerLog.i(string2, (String)object, objectArray);
            return PatchInfoLoader$a.c();
        }
        object = "check-update: selected patch patchId=%s (exactMatch=%b)";
        objectArray = ((d)object5).f();
        if (object3 != null) {
            n8 = n9;
        } else {
            n8 = 0;
            object4 = null;
        }
        object4 = n8 != 0;
        Object[] objectArray5 = new Object[n10];
        objectArray5[0] = objectArray;
        objectArray5[n9] = object4;
        ShareTinkerLog.i(string2, (String)object, objectArray5);
        return PatchInfoLoader$a.a((d)object5);
    }
}

