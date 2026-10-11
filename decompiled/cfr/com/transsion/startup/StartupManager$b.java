/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup;

import com.tencent.mmkv.MMKVLogLevel;
import com.tencent.mmkv.MMKVRecoverStrategic;
import com.tencent.mmkv.a;
import lg.a$a;

public final class StartupManager$b
implements a {
    StartupManager$b() {
    }

    public void a(MMKVLogLevel mMKVLogLevel, String string2, int n8, String string3, String string4) {
        Object object = MMKVLogLevel.LevelError;
        Object object2 = mMKVLogLevel;
        if (mMKVLogLevel == object) {
            object2 = lg.a.a;
            object = new StringBuilder();
            ((StringBuilder)object).append("Error: ");
            ((StringBuilder)object).append(string4);
            String string5 = ((StringBuilder)object).toString();
            int n9 = 4;
            String string6 = "MMKV_HANDLER";
            a$a.l((a$a)object2, string6, string5, false, n9, null);
        } else {
            a$a a$a = lg.a.a;
            object = new StringBuilder();
            object2 = "Debug: ";
            ((StringBuilder)object).append((String)object2);
            ((StringBuilder)object).append(string4);
            String string7 = ((StringBuilder)object).toString();
            int n10 = 4;
            String string8 = "MMKV_HANDLER";
            a$a.f(a$a, string8, string7, false, n10, null);
        }
    }

    public MMKVRecoverStrategic b(String string2) {
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CRC Check Fail for ID: ");
        stringBuilder.append(string2);
        stringBuilder.append(". Discarding...");
        String string3 = stringBuilder.toString();
        a$a.l(a$a, "MMKV_HANDLER", string3, false, 4, null);
        return MMKVRecoverStrategic.OnErrorDiscard;
    }

    public boolean c() {
        return false;
    }

    public MMKVRecoverStrategic d(String string2) {
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("File Length Error for ID: ");
        stringBuilder.append(string2);
        stringBuilder.append(". Discarding...");
        String string3 = stringBuilder.toString();
        a$a.l(a$a, "MMKV_HANDLER", string3, false, 4, null);
        return MMKVRecoverStrategic.OnErrorDiscard;
    }
}

