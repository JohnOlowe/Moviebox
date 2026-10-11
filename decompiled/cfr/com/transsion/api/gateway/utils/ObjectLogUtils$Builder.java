/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import com.transsion.api.gateway.utils.ObjectLogUtils;
import java.io.File;

public class ObjectLogUtils$Builder {
    private String defaultDir;
    private String dir;
    private int sConsoleFilter;
    private int sFileFilter;
    private String sGlobalTag;
    private boolean sLog2ConsoleSwitch;
    private boolean sLog2FileSwitch;
    private boolean sLogBorderSwitch;
    private boolean sLogHeadSwitch;
    private boolean sLogSwitch = false;
    private boolean sTagIsSpace;

    public ObjectLogUtils$Builder() {
        int n8;
        boolean bl;
        this.sLog2ConsoleSwitch = bl = true;
        this.sGlobalTag = null;
        this.sTagIsSpace = bl;
        this.sLogHeadSwitch = bl;
        this.sLog2FileSwitch = false;
        this.sLogBorderSwitch = bl;
        this.sConsoleFilter = n8 = 2;
        this.sFileFilter = n8;
    }

    public static /* synthetic */ int access$1000(ObjectLogUtils$Builder objectLogUtils$Builder) {
        return objectLogUtils$Builder.sFileFilter;
    }

    public static /* synthetic */ boolean access$1100(ObjectLogUtils$Builder objectLogUtils$Builder) {
        return objectLogUtils$Builder.sTagIsSpace;
    }

    public static /* synthetic */ boolean access$1200(ObjectLogUtils$Builder objectLogUtils$Builder) {
        return objectLogUtils$Builder.sLogHeadSwitch;
    }

    public static /* synthetic */ boolean access$1300(ObjectLogUtils$Builder objectLogUtils$Builder) {
        return objectLogUtils$Builder.sLogBorderSwitch;
    }

    public static /* synthetic */ String access$1400(ObjectLogUtils$Builder objectLogUtils$Builder) {
        return objectLogUtils$Builder.defaultDir;
    }

    public static /* synthetic */ String access$1402(ObjectLogUtils$Builder objectLogUtils$Builder, String string2) {
        objectLogUtils$Builder.defaultDir = string2;
        return string2;
    }

    public static /* synthetic */ String access$1500(ObjectLogUtils$Builder objectLogUtils$Builder) {
        return objectLogUtils$Builder.dir;
    }

    public static /* synthetic */ String access$500(ObjectLogUtils$Builder objectLogUtils$Builder) {
        return objectLogUtils$Builder.sGlobalTag;
    }

    public static /* synthetic */ boolean access$600(ObjectLogUtils$Builder objectLogUtils$Builder) {
        return objectLogUtils$Builder.sLogSwitch;
    }

    public static /* synthetic */ boolean access$700(ObjectLogUtils$Builder objectLogUtils$Builder) {
        return objectLogUtils$Builder.sLog2ConsoleSwitch;
    }

    public static /* synthetic */ boolean access$800(ObjectLogUtils$Builder objectLogUtils$Builder) {
        return objectLogUtils$Builder.sLog2FileSwitch;
    }

    public static /* synthetic */ int access$900(ObjectLogUtils$Builder objectLogUtils$Builder) {
        return objectLogUtils$Builder.sConsoleFilter;
    }

    public ObjectLogUtils create() {
        ObjectLogUtils objectLogUtils = new ObjectLogUtils(this, null);
        return objectLogUtils;
    }

    public ObjectLogUtils$Builder setBorderSwitch(boolean bl) {
        this.sLogBorderSwitch = bl;
        return this;
    }

    public ObjectLogUtils$Builder setConsoleFilter(int n8) {
        this.sConsoleFilter = n8;
        return this;
    }

    public ObjectLogUtils$Builder setConsoleSwitch(boolean bl) {
        this.sLog2ConsoleSwitch = bl;
        return this;
    }

    public ObjectLogUtils$Builder setDir(File object) {
        if (object == null) {
            object = null;
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            object = ((File)object).getAbsolutePath();
            stringBuilder.append((String)object);
            object = ObjectLogUtils.access$100();
            stringBuilder.append((String)object);
            object = stringBuilder.toString();
        }
        this.dir = object;
        return this;
    }

    public ObjectLogUtils$Builder setDir(String string2) {
        boolean bl = ObjectLogUtils.access$000(string2);
        if (bl) {
            string2 = null;
            this.dir = null;
        } else {
            CharSequence charSequence = ObjectLogUtils.access$100();
            bl = string2.endsWith((String)charSequence);
            if (!bl) {
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append(string2);
                string2 = ObjectLogUtils.access$100();
                ((StringBuilder)charSequence).append(string2);
                string2 = ((StringBuilder)charSequence).toString();
            }
            this.dir = string2;
        }
        return this;
    }

    public ObjectLogUtils$Builder setFileFilter(int n8) {
        this.sFileFilter = n8;
        return this;
    }

    public ObjectLogUtils$Builder setGlobalTag(String string2) {
        boolean bl = ObjectLogUtils.access$000(string2);
        if (bl) {
            boolean bl2;
            this.sGlobalTag = string2 = "";
            this.sTagIsSpace = bl2 = true;
        } else {
            this.sGlobalTag = string2;
            boolean bl3 = false;
            string2 = null;
            this.sTagIsSpace = false;
        }
        return this;
    }

    public ObjectLogUtils$Builder setLog2FileSwitch(boolean bl) {
        this.sLog2FileSwitch = bl;
        return this;
    }

    public ObjectLogUtils$Builder setLogHeadSwitch(boolean bl) {
        this.sLogHeadSwitch = bl;
        return this;
    }

    public ObjectLogUtils$Builder setLogSwitch(boolean bl) {
        this.sLogSwitch = bl;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("switch: ");
        boolean c9 = this.sLogSwitch;
        stringBuilder.append(c9);
        Object object = ObjectLogUtils.access$200();
        stringBuilder.append((String)object);
        stringBuilder.append("console: ");
        boolean bl = this.sLog2ConsoleSwitch;
        stringBuilder.append(bl);
        object = ObjectLogUtils.access$200();
        stringBuilder.append((String)object);
        object = "tag: ";
        stringBuilder.append((String)object);
        boolean bl2 = this.sTagIsSpace;
        object = bl2 ? "null" : this.sGlobalTag;
        stringBuilder.append((String)object);
        object = ObjectLogUtils.access$200();
        stringBuilder.append((String)object);
        stringBuilder.append("head: ");
        boolean bl3 = this.sLogHeadSwitch;
        stringBuilder.append(bl3);
        object = ObjectLogUtils.access$200();
        stringBuilder.append((String)object);
        stringBuilder.append("file: ");
        boolean bl4 = this.sLog2FileSwitch;
        stringBuilder.append(bl4);
        object = ObjectLogUtils.access$200();
        stringBuilder.append((String)object);
        stringBuilder.append("dir: ");
        object = this.dir;
        if (object == null) {
            object = this.defaultDir;
        }
        stringBuilder.append((String)object);
        object = ObjectLogUtils.access$200();
        stringBuilder.append((String)object);
        stringBuilder.append("border: ");
        boolean bl5 = this.sLogBorderSwitch;
        stringBuilder.append(bl5);
        object = ObjectLogUtils.access$200();
        stringBuilder.append((String)object);
        stringBuilder.append("consoleFilter: ");
        object = ObjectLogUtils.access$300();
        int n8 = this.sConsoleFilter + -2;
        Object object2 = object[n8];
        stringBuilder.append((char)object2);
        object = ObjectLogUtils.access$200();
        stringBuilder.append((String)object);
        stringBuilder.append("fileFilter: ");
        object = ObjectLogUtils.access$300();
        n8 = this.sFileFilter + -2;
        Object object3 = object[n8];
        stringBuilder.append((char)object3);
        return stringBuilder.toString();
    }
}

