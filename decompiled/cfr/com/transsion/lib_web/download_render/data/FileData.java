/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.data;

import com.transsion.lib_web.download_render.data.FileOperateStatus;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class FileData {
    private String fileCopyOriginLocalPath;
    private String fileLocalPath;
    private String fileName;
    private FileOperateStatus fileOperateStatus;
    private String fileUrl;
    private Boolean isStatic;
    private String md5;
    private String mimeType;
    private Long size;

    public FileData() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public FileData(String string2, String string3, String string4, Boolean bl, String string5, Long l8, FileOperateStatus fileOperateStatus, String string6, String string7) {
        Intrinsics.h((Object)fileOperateStatus, "fileOperateStatus");
        this.fileName = string2;
        this.fileUrl = string3;
        this.md5 = string4;
        this.isStatic = bl;
        this.mimeType = string5;
        this.size = l8;
        this.fileOperateStatus = fileOperateStatus;
        this.fileLocalPath = string6;
        this.fileCopyOriginLocalPath = string7;
    }

    public /* synthetic */ FileData(String object, String string2, String string3, Boolean object2, String object3, Long object4, FileOperateStatus object5, String object6, String string4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        String string5;
        Long l8;
        String string6;
        String string7;
        String string8;
        String string9;
        int n9 = n8;
        int n10 = n8 & 1;
        String string10 = null;
        if (n10 != 0) {
            n10 = 0;
            string9 = null;
        } else {
            string9 = object;
        }
        int n11 = n9 & 2;
        if (n11 != 0) {
            n11 = 0;
            string8 = null;
        } else {
            string8 = string2;
        }
        int n12 = n9 & 4;
        if (n12 != 0) {
            n12 = 0;
            string7 = null;
        } else {
            string7 = string3;
        }
        int n13 = n9 & 8;
        Object object7 = n13 != 0 ? Boolean.FALSE : object2;
        int n14 = n9 & 0x10;
        if (n14 != 0) {
            n14 = 0;
            string6 = null;
        } else {
            string6 = object3;
        }
        int n15 = n9 & 0x20;
        if (n15 != 0) {
            n15 = 0;
            l8 = null;
        } else {
            l8 = object4;
        }
        int n16 = n9 & 0x40;
        FileOperateStatus fileOperateStatus = n16 != 0 ? FileOperateStatus.NONE : object5;
        int n17 = n9 & 0x80;
        if (n17 != 0) {
            n17 = 0;
            string5 = null;
        } else {
            string5 = object6;
        }
        if ((n9 &= 0x100) == 0) {
            string10 = string4;
        }
        object = this;
        string2 = string9;
        string3 = string8;
        object2 = string7;
        object3 = object7;
        object4 = string6;
        object5 = l8;
        object6 = fileOperateStatus;
        string4 = string5;
        this(string9, string8, string7, (Boolean)object7, string6, l8, fileOperateStatus, string5, string10);
    }

    public static /* synthetic */ FileData copy$default(FileData fileData, String string2, String string3, String string4, Boolean bl, String string5, Long l8, FileOperateStatus fileOperateStatus, String string6, String string7, int n8, Object object) {
        FileData fileData2 = fileData;
        int n9 = n8;
        int n10 = n8 & 1;
        String string8 = n10 != 0 ? fileData.fileName : string2;
        int n11 = n9 & 2;
        String string9 = n11 != 0 ? fileData2.fileUrl : string3;
        int n12 = n9 & 4;
        String string10 = n12 != 0 ? fileData2.md5 : string4;
        int n13 = n9 & 8;
        Boolean bl2 = n13 != 0 ? fileData2.isStatic : bl;
        int n14 = n9 & 0x10;
        String string11 = n14 != 0 ? fileData2.mimeType : string5;
        int n15 = n9 & 0x20;
        Long l9 = n15 != 0 ? fileData2.size : l8;
        int n16 = n9 & 0x40;
        FileOperateStatus fileOperateStatus2 = n16 != 0 ? fileData2.fileOperateStatus : fileOperateStatus;
        int n17 = n9 & 0x80;
        String string12 = n17 != 0 ? fileData2.fileLocalPath : string6;
        String string13 = (n9 &= 0x100) != 0 ? fileData2.fileCopyOriginLocalPath : string7;
        string2 = string8;
        string3 = string9;
        string4 = string10;
        bl = bl2;
        string5 = string11;
        l8 = l9;
        fileOperateStatus = fileOperateStatus2;
        string6 = string12;
        string7 = string13;
        return fileData.copy(string8, string9, string10, bl2, string11, l9, fileOperateStatus2, string12, string13);
    }

    public final String component1() {
        return this.fileName;
    }

    public final String component2() {
        return this.fileUrl;
    }

    public final String component3() {
        return this.md5;
    }

    public final Boolean component4() {
        return this.isStatic;
    }

    public final String component5() {
        return this.mimeType;
    }

    public final Long component6() {
        return this.size;
    }

    public final FileOperateStatus component7$lib_web_release() {
        return this.fileOperateStatus;
    }

    public final String component8$lib_web_release() {
        return this.fileLocalPath;
    }

    public final String component9$lib_web_release() {
        return this.fileCopyOriginLocalPath;
    }

    public final FileData copy(String string2, String string3, String string4, Boolean bl, String string5, Long l8, FileOperateStatus fileOperateStatus, String string6, String string7) {
        Intrinsics.h((Object)fileOperateStatus, "fileOperateStatus");
        FileData fileData = new FileData(string2, string3, string4, bl, string5, l8, fileOperateStatus, string6, string7);
        return fileData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof FileData;
        if (!bl2) {
            return false;
        }
        object = (FileData)object;
        Object object2 = this.fileName;
        Object object3 = ((FileData)object).fileName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.fileUrl;
        object3 = ((FileData)object).fileUrl;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.md5;
        object3 = ((FileData)object).md5;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.isStatic;
        object3 = ((FileData)object).isStatic;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.mimeType;
        object3 = ((FileData)object).mimeType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.size;
        object3 = ((FileData)object).size;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.fileOperateStatus;
        object3 = ((FileData)object).fileOperateStatus;
        if (object2 != object3) {
            return false;
        }
        object2 = this.fileLocalPath;
        object3 = ((FileData)object).fileLocalPath;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.fileCopyOriginLocalPath;
        object = ((FileData)object).fileCopyOriginLocalPath;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getFileCopyOriginLocalPath$lib_web_release() {
        return this.fileCopyOriginLocalPath;
    }

    public final String getFileLocalPath$lib_web_release() {
        return this.fileLocalPath;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final FileOperateStatus getFileOperateStatus$lib_web_release() {
        return this.fileOperateStatus;
    }

    public final String getFileUrl() {
        return this.fileUrl;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final Long getSize() {
        return this.size;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.fileName;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.fileUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.md5;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.isStatic;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.mimeType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.size;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = ((Object)((Object)this.fileOperateStatus)).hashCode();
        n9 = (n9 + n8) * 31;
        object = this.fileLocalPath;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.fileCopyOriginLocalPath;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final Boolean isStatic() {
        return this.isStatic;
    }

    public final void setFileCopyOriginLocalPath$lib_web_release(String string2) {
        this.fileCopyOriginLocalPath = string2;
    }

    public final void setFileLocalPath$lib_web_release(String string2) {
        this.fileLocalPath = string2;
    }

    public final void setFileName(String string2) {
        this.fileName = string2;
    }

    public final void setFileOperateStatus$lib_web_release(FileOperateStatus fileOperateStatus) {
        Intrinsics.h((Object)fileOperateStatus, "<set-?>");
        this.fileOperateStatus = fileOperateStatus;
    }

    public final void setFileUrl(String string2) {
        this.fileUrl = string2;
    }

    public final void setMd5(String string2) {
        this.md5 = string2;
    }

    public final void setMimeType(String string2) {
        this.mimeType = string2;
    }

    public final void setSize(Long l8) {
        this.size = l8;
    }

    public final void setStatic(Boolean bl) {
        this.isStatic = bl;
    }

    public String toString() {
        String string2 = this.fileName;
        String string3 = this.fileUrl;
        String string4 = this.md5;
        Boolean bl = this.isStatic;
        String string5 = this.mimeType;
        Long l8 = this.size;
        FileOperateStatus fileOperateStatus = this.fileOperateStatus;
        String string6 = this.fileLocalPath;
        String string7 = this.fileCopyOriginLocalPath;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FileData(fileName=");
        stringBuilder.append(string2);
        stringBuilder.append(", fileUrl=");
        stringBuilder.append(string3);
        stringBuilder.append(", md5=");
        stringBuilder.append(string4);
        stringBuilder.append(", isStatic=");
        stringBuilder.append(bl);
        stringBuilder.append(", mimeType=");
        stringBuilder.append(string5);
        stringBuilder.append(", size=");
        stringBuilder.append(l8);
        stringBuilder.append(", fileOperateStatus=");
        stringBuilder.append((Object)fileOperateStatus);
        stringBuilder.append(", fileLocalPath=");
        stringBuilder.append(string6);
        stringBuilder.append(", fileCopyOriginLocalPath=");
        stringBuilder.append(string7);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

