package com.transsion.tinker.lib.custom.config;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import com.transsion.tinker.lib.custom.check.BffCheckUpdateData;
import com.transsion.tinker.lib.custom.check.BffPatchInfo;
import com.transsion.tinker.lib.custom.check.CheckUpdateResponse;
import java.util.List;
import ou.d;
import zg.c;

/* compiled from: source */
public abstract class PatchInfoLoader {

    /* compiled from: source */
    public enum LoadStatus {
        AVAILABLE,
        REVOKED_BY_SERVER,
        NETWORK_ERROR
    }

    /* compiled from: source */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final LoadStatus f67211a;

        /* renamed from: b  reason: collision with root package name */
        public final d f67212b;

        private a(LoadStatus loadStatus, d dVar) {
            this.f67211a = loadStatus;
            this.f67212b = dVar;
        }

        public static a a(d dVar) {
            return new a(LoadStatus.AVAILABLE, dVar);
        }

        public static a b() {
            return new a(LoadStatus.NETWORK_ERROR, (d) null);
        }

        public static a c() {
            return new a(LoadStatus.REVOKED_BY_SERVER, (d) null);
        }
    }

    private static d a(BffPatchInfo bffPatchInfo) {
        String str;
        String str2 = bffPatchInfo.bundleUrl;
        if (str2 == null || str2.trim().isEmpty()) {
            ShareTinkerLog.i("Tinker.PatchInfoLoader", "patchInfo.bundleUrl is empty, skip", new Object[0]);
            return null;
        } else if (!str2.toLowerCase().startsWith("https://")) {
            ShareTinkerLog.w("Tinker.PatchInfoLoader", "patchInfo.bundleUrl must be HTTPS, skip: %s", str2);
            return null;
        } else {
            String str3 = bffPatchInfo.tinkerId;
            if (str3 == null || str3.trim().isEmpty()) {
                ShareTinkerLog.w("Tinker.PatchInfoLoader", "patchInfo.tinkerId is empty, Tinker install will fail, skip", new Object[0]);
                return null;
            }
            String str4 = bffPatchInfo.f67210id;
            if (str4 == null || str4.trim().isEmpty()) {
                str = "hotfix_bff";
            } else {
                str = "hotfix_" + bffPatchInfo.f67210id.trim();
            }
            d.b x10 = new d.b(str2.trim(), str).y(str3.trim()).x(bffPatchInfo.patchSize);
            String str5 = bffPatchInfo.bundleMd5;
            if (str5 != null && !str5.trim().isEmpty()) {
                x10.u(bffPatchInfo.bundleMd5);
            }
            d q11 = x10.q();
            ShareTinkerLog.i("Tinker.PatchInfoLoader", "loaded pending patch: patchId=%s tinkerId=%s", q11.f(), q11.j());
            return q11;
        }
    }

    private static long b(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            if (Build.VERSION.SDK_INT >= 28) {
                return packageInfo.getLongVersionCode();
            }
            return (long) packageInfo.versionCode;
        } catch (Throwable th2) {
            ShareTinkerLog.e("Tinker.PatchInfoLoader", "getVersionCode failed: %s", th2.getMessage());
            return -1;
        }
    }

    private static boolean c(String str) {
        try {
            String F = ou.a.s().F();
            if (F != null) {
                if (!F.trim().isEmpty()) {
                    boolean equalsIgnoreCase = str.trim().equalsIgnoreCase(F.trim());
                    ShareTinkerLog.i("Tinker.PatchInfoLoader", "isAbiExactMatch: patch.abiFilter=%s local.ndkFilter=%s matched=%b", str, F, Boolean.valueOf(equalsIgnoreCase));
                    return equalsIgnoreCase;
                }
            }
            ShareTinkerLog.w("Tinker.PatchInfoLoader", "isAbiExactMatch: ndkFilter not set in HotfixConfig, treat as matched", new Object[0]);
            return true;
        } catch (Throwable th2) {
            ShareTinkerLog.w("Tinker.PatchInfoLoader", "isAbiExactMatch failed: %s, treat as matched", th2.getMessage());
            return true;
        }
    }

    public static a d(Context context) {
        boolean z10;
        String str;
        String t11 = ou.a.s().t();
        try {
            String u11 = ou.a.s().u();
            ShareTinkerLog.i("Tinker.PatchInfoLoader", "loadPatchInfo: appPath=%s channel=%s", t11, u11);
            CheckUpdateResponse checkUpdateResponse = (CheckUpdateResponse) ((pu.a) c.f2522e.a().h(pu.a.class)).a(t11, "", u11).execute().a();
            if (checkUpdateResponse != null && checkUpdateResponse.code == 0) {
                BffCheckUpdateData bffCheckUpdateData = checkUpdateResponse.data;
                if (bffCheckUpdateData != null) {
                    List<BffPatchInfo> list = bffCheckUpdateData.hotUpdates;
                    if (list != null) {
                        if (!list.isEmpty()) {
                            long b11 = b(context);
                            d dVar = null;
                            d dVar2 = null;
                            for (BffPatchInfo next : list) {
                                if (next != null) {
                                    if (next.targetVersionCode == b11) {
                                        String str2 = next.abiFilter;
                                        if (str2 == null) {
                                            str = "";
                                        } else {
                                            str = str2.trim();
                                        }
                                        if (!str.isEmpty()) {
                                            if (c(str) && (dVar2 = a(next)) != null) {
                                                break;
                                            }
                                        } else if (dVar == null) {
                                            dVar = a(next);
                                        }
                                    }
                                }
                            }
                            if (dVar2 != null) {
                                dVar = dVar2;
                            }
                            if (dVar != null) {
                                String f11 = dVar.f();
                                if (dVar2 != null) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                ShareTinkerLog.i("Tinker.PatchInfoLoader", "check-update: selected patch patchId=%s (exactMatch=%b)", f11, Boolean.valueOf(z10));
                                return a.a(dVar);
                            }
                            ShareTinkerLog.i("Tinker.PatchInfoLoader", "check-update: no patch matched versionCode=%d, server revoked patch", Long.valueOf(b11));
                            return a.c();
                        }
                    }
                    ShareTinkerLog.i("Tinker.PatchInfoLoader", "check-update: hotUpdates empty, server revoked patch", new Object[0]);
                    return a.c();
                }
            }
            ShareTinkerLog.i("Tinker.PatchInfoLoader", "check-update: no valid response, treat as network error", new Object[0]);
            return a.b();
        } catch (Exception e11) {
            ShareTinkerLog.e("Tinker.PatchInfoLoader", "loadPatchInfo failed: %s", e11.getMessage());
            return a.b();
        }
    }
}
