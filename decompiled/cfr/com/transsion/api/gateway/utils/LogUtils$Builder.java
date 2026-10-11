/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import com.transsion.api.gateway.utils.LogUtils;
import java.io.File;

public class LogUtils$Builder {
    public LogUtils$Builder setBorderSwitch(boolean bl) {
        LogUtils.access$902(bl);
        return this;
    }

    public LogUtils$Builder setConsoleFilter(int n8) {
        LogUtils.access$1002(n8);
        return this;
    }

    public LogUtils$Builder setConsoleSwitch(boolean bl) {
        LogUtils.access$102(bl);
        return this;
    }

    public LogUtils$Builder setDir(File object) {
        if (object == null) {
            object = null;
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            object = ((File)object).getAbsolutePath();
            stringBuilder.append((String)object);
            object = LogUtils.access$800();
            stringBuilder.append((String)object);
            object = stringBuilder.toString();
        }
        LogUtils.access$702((String)object);
        return this;
    }

    public LogUtils$Builder setDir(String string2) {
        boolean bl = LogUtils.access$200(string2);
        if (bl) {
            string2 = null;
            LogUtils.access$702(null);
        } else {
            CharSequence charSequence = LogUtils.access$800();
            bl = string2.endsWith((String)charSequence);
            if (!bl) {
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append(string2);
                string2 = LogUtils.access$800();
                ((StringBuilder)charSequence).append(string2);
                string2 = ((StringBuilder)charSequence).toString();
            }
            LogUtils.access$702(string2);
        }
        return this;
    }

    public LogUtils$Builder setFileFilter(int n8) {
        LogUtils.access$1102(n8);
        return this;
    }

    public LogUtils$Builder setGlobalTag(String string2) {
        boolean bl = LogUtils.access$200(string2);
        if (bl) {
            string2 = "";
            LogUtils.access$302(string2);
            boolean bl2 = true;
            LogUtils.access$402(bl2);
        } else {
            LogUtils.access$302(string2);
            boolean bl3 = false;
            string2 = null;
            LogUtils.access$402(false);
        }
        return this;
    }

    public LogUtils$Builder setLog2FileSwitch(boolean bl) {
        LogUtils.access$602(bl);
        return this;
    }

    public LogUtils$Builder setLogHeadSwitch(boolean bl) {
        LogUtils.access$502(bl);
        return this;
    }

    public LogUtils$Builder setLogSwitch(boolean bl) {
        LogUtils.access$002(bl);
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("switch: ");
        boolean c9 = LogUtils.access$000();
        stringBuilder.append(c9);
        Object object = LogUtils.access$1200();
        stringBuilder.append((String)object);
        stringBuilder.append("console: ");
        boolean bl = LogUtils.access$100();
        stringBuilder.append(bl);
        object = LogUtils.access$1200();
        stringBuilder.append((String)object);
        object = "tag: ";
        stringBuilder.append((String)object);
        boolean bl2 = LogUtils.access$400();
        object = bl2 ? "null" : LogUtils.access$300();
        stringBuilder.append((String)object);
        object = LogUtils.access$1200();
        stringBuilder.append((String)object);
        stringBuilder.append("head: ");
        boolean bl3 = LogUtils.access$500();
        stringBuilder.append(bl3);
        object = LogUtils.access$1200();
        stringBuilder.append((String)object);
        stringBuilder.append("file: ");
        boolean bl4 = LogUtils.access$600();
        stringBuilder.append(bl4);
        object = LogUtils.access$1200();
        stringBuilder.append((String)object);
        stringBuilder.append("dir: ");
        object = LogUtils.access$700();
        object = object == null ? LogUtils.access$1300() : LogUtils.access$700();
        stringBuilder.append((String)object);
        object = LogUtils.access$1200();
        stringBuilder.append((String)object);
        stringBuilder.append("border: ");
        boolean bl5 = LogUtils.access$900();
        stringBuilder.append(bl5);
        object = LogUtils.access$1200();
        stringBuilder.append((String)object);
        stringBuilder.append("consoleFilter: ");
        object = LogUtils.access$1400();
        int n8 = LogUtils.access$1000() + -2;
        Object object2 = object[n8];
        stringBuilder.append((char)object2);
        object = LogUtils.access$1200();
        stringBuilder.append((String)object);
        stringBuilder.append("fileFilter: ");
        object = LogUtils.access$1400();
        n8 = LogUtils.access$1100() + -2;
        Object object3 = object[n8];
        stringBuilder.append((char)object3);
        return stringBuilder.toString();
    }
}

