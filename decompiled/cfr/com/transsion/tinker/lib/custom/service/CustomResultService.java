/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.tinker.lib.custom.service;

import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.tencent.tinker.lib.service.DefaultTinkerResultService;
import com.tencent.tinker.lib.service.PatchResult;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import com.transsion.tinker.lib.custom.api.PatchState;
import java.io.File;
import xu.b;
import yu.a;

public class CustomResultService
extends DefaultTinkerResultService {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(PatchResult serializable, String object, String string2) {
        Throwable throwable2;
        String string3;
        int n8;
        block7: {
            int n9;
            Intent intent;
            Object[] objectArray;
            block6: {
                n8 = 1;
                string3 = "Tinker.CustomResultService";
                try {
                    objectArray = "com.tencent.tinker.custom.action.PATCH_RESULT";
                    intent = new Intent((String)objectArray);
                    objectArray = ((Context)this).getPackageName();
                    intent.setPackage((String)objectArray);
                    objectArray = "patch_result";
                    intent.putExtra((String)objectArray, serializable);
                    if (serializable == null) break block6;
                    objectArray = "install_cost_ms";
                    long l8 = serializable.totalCostTime;
                    intent.putExtra((String)objectArray, l8);
                }
                catch (Throwable throwable2) {
                    break block7;
                }
            }
            if (object != null) {
                objectArray = "rollback_reason";
                intent.putExtra((String)objectArray, (String)object);
            }
            if (string2 != null) {
                object = "blacklist_reason";
                intent.putExtra((String)object, string2);
            }
            object = "sendPatchResultBroadcast: success=%s pkg=%s";
            if (serializable != null && (n9 = serializable.isSuccess) != 0) {
                n9 = n8;
            } else {
                n9 = 0;
                serializable = null;
            }
            serializable = Boolean.valueOf(n9 != 0);
            string2 = ((Context)this).getPackageName();
            int n10 = 2;
            objectArray = new Object[n10];
            objectArray[0] = serializable;
            objectArray[n8] = string2;
            ShareTinkerLog.i(string3, (String)object, objectArray);
            ((Context)this).sendBroadcast(intent);
            return;
        }
        String string4 = throwable2.getMessage();
        object = new Object[n8];
        object[0] = string4;
        string4 = "sendPatchResultBroadcast failed: %s";
        ShareTinkerLog.e(string3, string4, object);
    }

    /*
     * Loose catch block
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(PatchResult object) {
        int n8;
        block10: {
            void var3_12;
            String string2;
            block11: {
                boolean bl;
                block12: {
                    boolean bl2;
                    bl = false;
                    Object var3_3 = null;
                    Object object2 = "Tinker.CustomResultService";
                    if (object == null) {
                        Object[] objectArray = new Object[]{};
                        ShareTinkerLog.e((String)object2, "received null result", objectArray);
                        return;
                    }
                    String string3 = ((PatchResult)object).toString();
                    int n9 = 1;
                    Object object3 = new Object[n9];
                    object3[0] = string3;
                    ShareTinkerLog.i((String)object2, "onPatchResult: %s", (Object[])object3);
                    b b9 = a.f(((Context)this).getApplicationContext());
                    object3 = a.d(((Context)this).getApplicationContext());
                    if (object3 == null || (bl2 = ((String)object3).isEmpty())) {
                        object3 = ((PatchResult)object).patchVersion;
                    }
                    bl2 = ((PatchResult)object).isSuccess;
                    string2 = null;
                    if (bl2) {
                        Context context = ((Context)this).getApplicationContext();
                        PatchState patchState = PatchState.INSTALLED;
                        a.o(context, patchState, (String)object3, null);
                        a.h(((Context)this).getApplicationContext());
                        object3 = ((PatchResult)object).rawPatchFilePath;
                        File file = new File((String)object3);
                        this.d(file);
                        this.e((PatchResult)object, null, null);
                        n8 = this.c((PatchResult)object);
                        if (n8 == 0) {
                            object = "already on new patch version, no need restart";
                            Object[] objectArray = new Object[]{};
                            ShareTinkerLog.i((String)object2, (String)object, objectArray);
                            return;
                        }
                        long l8 = 300L;
                        Thread.sleep(l8);
                        break block10;
                    }
                    Context context = ((Context)this).getApplicationContext();
                    object2 = PatchState.NONE;
                    Object object4 = ((PatchResult)object).e;
                    String string4 = "install_fail";
                    object4 = object4 != null ? ((Throwable)object4).getMessage() : string4;
                    a.o(context, (PatchState)((Object)object2), (String)object3, (String)object4);
                    bl = b9.a;
                    if (!bl || !(bl = b9.d)) break block12;
                    xu.a.a(((Context)this).getApplicationContext(), (String)object3, string4, null);
                    PatchState patchState = a.e(((Context)this).getApplicationContext());
                    object2 = a.b(((Context)this).getApplicationContext());
                    PatchState patchState2 = PatchState.BLACKLISTED;
                    if (patchState == patchState2) {
                        String string5 = a.c(((Context)this).getApplicationContext());
                        break block11;
                    } else if (object2 != null && (bl = ((String)object2).equals(object3))) {
                        String string6 = string4;
                        string2 = string4;
                        break block11;
                    } else {
                        bl = false;
                        Object var3_10 = null;
                        string2 = string4;
                    }
                    break block11;
                }
                bl = false;
                Object var3_11 = null;
            }
            this.e((PatchResult)object, string2, (String)var3_12);
            return;
            catch (InterruptedException interruptedException) {}
        }
        n8 = Process.myPid();
        Process.killProcess(n8);
    }
}

