/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.sdk.component.uA.b;
import com.bytedance.sdk.openadsdk.common.a;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

public class f {
    private static void a(File file, boolean bl) {
        block4: {
            if (bl) {
                bl = file.exists();
                if (bl) break block4;
                try {
                    file.createNewFile();
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
    }

    public static String b(Context iterator) {
        boolean bl;
        int n8 = Process.myPid();
        if ((iterator = ((ActivityManager)((Context)((Object)iterator)).getSystemService("activity")).getRunningAppProcesses()) == null) {
            return null;
        }
        iterator = iterator.iterator();
        while (bl = iterator.hasNext()) {
            int n9;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo)iterator.next();
            if (runningAppProcessInfo == null || (n9 = runningAppProcessInfo.pid) != n8) continue;
            return runningAppProcessInfo.processName;
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(Context context) {
        Exception exception2;
        block5: {
            CharSequence charSequence;
            block3: {
                String string2;
                String string3;
                block4: {
                    if (context == null) return;
                    int n8 = Build.VERSION.SDK_INT;
                    int n9 = 28;
                    if (n8 < n9) {
                        return;
                    }
                    charSequence = "";
                    try {
                        string3 = f.b(context);
                        string2 = context.getPackageName();
                        boolean bl = TextUtils.equals(string2, string3);
                        if (bl) break block3;
                        n8 = TextUtils.isEmpty(string3) ? 1 : 0;
                        if (n8 == 0) break block4;
                        string3 = context.getPackageName();
                    }
                    catch (Exception exception2) {
                        break block5;
                    }
                }
                b.a(string3);
                charSequence = new StringBuilder();
                string2 = "_";
                ((StringBuilder)charSequence).append(string2);
                ((StringBuilder)charSequence).append(string3);
                charSequence = ((StringBuilder)charSequence).toString();
            }
            f.d(context, (String)charSequence);
            return;
        }
        exception2.printStackTrace();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void d(Context object, String object2) {
        Exception exception2;
        boolean bl;
        block5: {
            CharSequence charSequence = new StringBuilder();
            object = a.a((Context)object).getAbsolutePath();
            charSequence.append((String)object);
            charSequence.append("/app_webview");
            charSequence.append((String)object2);
            charSequence.append("/webview_data.lock");
            object = charSequence.toString();
            object2 = new File((String)object);
            bl = ((File)object2).exists();
            if (!bl) return;
            try {
                charSequence = "rw";
                object = new RandomAccessFile((File)object2, (String)charSequence);
                object = ((RandomAccessFile)object).getChannel();
                object = ((FileChannel)object).tryLock();
                if (object != null) {
                    ((FileLock)object).close();
                    return;
                }
            }
            catch (Exception exception2) {
                break block5;
            }
            bl = ((File)object2).delete();
            f.a((File)object2, bl);
            return;
        }
        exception2.printStackTrace();
        bl = ((File)object2).exists();
        if (bl) {
            bl = ((File)object2).delete();
        } else {
            bl = false;
            Object var0_2 = null;
        }
        f.a((File)object2, bl);
    }
}

