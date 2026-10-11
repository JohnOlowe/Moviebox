package com.transsion.tinker.lib.custom.service;

import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.tencent.tinker.lib.service.DefaultTinkerResultService;
import com.tencent.tinker.lib.service.PatchResult;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import com.transsion.tinker.lib.custom.api.PatchState;
import java.io.File;
import ou.c;
import xu.b;
import yu.a;

/* compiled from: source */
public class CustomResultService extends DefaultTinkerResultService {
    private void e(PatchResult patchResult, String str, String str2) {
        boolean z10;
        try {
            Intent intent = new Intent("com.tencent.tinker.custom.action.PATCH_RESULT");
            intent.setPackage(getPackageName());
            intent.putExtra("patch_result", patchResult);
            if (patchResult != null) {
                intent.putExtra("install_cost_ms", patchResult.totalCostTime);
            }
            if (str != null) {
                intent.putExtra("rollback_reason", str);
            }
            if (str2 != null) {
                intent.putExtra("blacklist_reason", str2);
            }
            if (patchResult == null || !patchResult.isSuccess) {
                z10 = false;
            } else {
                z10 = true;
            }
            ShareTinkerLog.i("Tinker.CustomResultService", "sendPatchResultBroadcast: success=%s pkg=%s", Boolean.valueOf(z10), getPackageName());
            sendBroadcast(intent);
        } catch (Throwable th2) {
            ShareTinkerLog.e("Tinker.CustomResultService", "sendPatchResultBroadcast failed: %s", th2.getMessage());
        }
    }

    public void a(PatchResult patchResult) {
        String str;
        String str2;
        if (patchResult == null) {
            ShareTinkerLog.e("Tinker.CustomResultService", "received null result", new Object[0]);
            return;
        }
        ShareTinkerLog.i("Tinker.CustomResultService", "onPatchResult: %s", patchResult.toString());
        b f11 = a.f(getApplicationContext());
        String d11 = a.d(getApplicationContext());
        if (d11 == null || d11.isEmpty()) {
            d11 = patchResult.patchVersion;
        }
        String str3 = null;
        if (patchResult.isSuccess) {
            a.o(getApplicationContext(), PatchState.INSTALLED, d11, (String) null);
            a.h(getApplicationContext());
            d(new File(patchResult.rawPatchFilePath));
            e(patchResult, (String) null, (String) null);
            if (c(patchResult)) {
                try {
                    Thread.sleep(300);
                } catch (InterruptedException unused) {
                }
                Process.killProcess(Process.myPid());
                return;
            }
            ShareTinkerLog.i("Tinker.CustomResultService", "already on new patch version, no need restart", new Object[0]);
            return;
        }
        Context applicationContext = getApplicationContext();
        PatchState patchState = PatchState.NONE;
        Throwable th2 = patchResult.f48508e;
        if (th2 != null) {
            str = th2.getMessage();
        } else {
            str = "install_fail";
        }
        a.o(applicationContext, patchState, d11, str);
        if (!f11.f77512a || !f11.f77515d) {
            str2 = null;
        } else {
            xu.a.a(getApplicationContext(), d11, "install_fail", (c) null);
            PatchState e11 = a.e(getApplicationContext());
            String b11 = a.b(getApplicationContext());
            if (e11 == PatchState.BLACKLISTED) {
                str2 = a.c(getApplicationContext());
            } else if (b11 == null || !b11.equals(d11)) {
                str2 = null;
                str3 = "install_fail";
            } else {
                str2 = "install_fail";
                str3 = str2;
            }
        }
        e(patchResult, str3, str2);
    }
}
