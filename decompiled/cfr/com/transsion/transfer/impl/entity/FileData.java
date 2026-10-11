/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.transfer.impl.entity.FileData$a;
import com.transsion.transfer.impl.entity.FileData$b;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import jv.d;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class FileData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final FileData$a Companion;
    public static final int STATE_CONNECTING = 0;
    public static final int STATE_DISCONNECT = 5;
    public static final int STATE_FAIL = 3;
    public static final int STATE_FINISH = 4;
    public static final int STATE_NO_FILE = 6;
    public static final int STATE_SPACE_LIMIT = 7;
    public static final int STATE_TRANSFERRING = 2;
    private final String coverUrl;
    private DownloadBean downloadBean;
    private long downloadSize;
    private final String fileName;
    private String fileReceiveCachePath;
    private final String fileRemotePath;
    private long fileSize;
    private final String remoteUrl;
    private int state;

    static {
        Object object = new FileData$a(null);
        Companion = object;
        CREATOR = object = new FileData$b();
    }

    public FileData(String string2, String string3, long l8, String string4, String string5, String string6, int n8, long l9) {
        Intrinsics.h(string2, "fileRemotePath");
        Intrinsics.h(string3, "fileName");
        Intrinsics.h(string4, "coverUrl");
        Intrinsics.h(string5, "fileReceiveCachePath");
        Intrinsics.h(string6, "remoteUrl");
        this.fileRemotePath = string2;
        this.fileName = string3;
        this.fileSize = l8;
        this.coverUrl = string4;
        this.fileReceiveCachePath = string5;
        this.remoteUrl = string6;
        this.state = n8;
        this.downloadSize = l9;
    }

    public /* synthetic */ FileData(String string2, String string3, long l8, String string4, String string5, String string6, int n8, long l9, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        long l10;
        int n10;
        int n11 = n9;
        int n12 = n9 & 0x10;
        String string7 = "";
        String string8 = n12 != 0 ? string7 : string5;
        n12 = n11 & 0x20;
        String string9 = n12 != 0 ? string7 : string6;
        n12 = n11 & 0x40;
        if (n12 != 0) {
            n12 = 0;
            n10 = 0;
        } else {
            n10 = n8;
        }
        long l11 = (n11 &= 0x80) != 0 ? (l10 = 0L) : l9;
        this(string2, string3, l8, string4, string8, string9, n10, l11);
    }

    public static /* synthetic */ FileData copy$default(FileData fileData, String string2, String string3, long l8, String string4, String string5, String string6, int n8, long l9, int n9, Object object) {
        FileData fileData2 = fileData;
        int n10 = n9;
        int n11 = n9 & 1;
        String string7 = n11 != 0 ? fileData.fileRemotePath : string2;
        int n12 = n10 & 2;
        String string8 = n12 != 0 ? fileData2.fileName : string3;
        int n13 = n10 & 4;
        long l10 = n13 != 0 ? fileData2.fileSize : l8;
        int n14 = n10 & 8;
        String string9 = n14 != 0 ? fileData2.coverUrl : string4;
        int n15 = n10 & 0x10;
        String string10 = n15 != 0 ? fileData2.fileReceiveCachePath : string5;
        int n16 = n10 & 0x20;
        String string11 = n16 != 0 ? fileData2.remoteUrl : string6;
        int n17 = n10 & 0x40;
        n17 = n17 != 0 ? fileData2.state : n8;
        long l11 = (n10 &= 0x80) != 0 ? fileData2.downloadSize : l9;
        string2 = string7;
        string3 = string8;
        l8 = l10;
        string4 = string9;
        string5 = string10;
        string6 = string11;
        n8 = n17;
        l9 = l11;
        return fileData.copy(string7, string8, l10, string9, string10, string11, n17, l11);
    }

    public final void clearFile() {
        boolean bl;
        File file = this.getTempFile();
        File file2 = this.getTempBackFile();
        String string2 = this.fileReceiveCachePath;
        File file3 = new File(string2);
        boolean bl2 = file.exists();
        if (bl2) {
            file.delete();
        }
        if (bl = file2.exists()) {
            file2.delete();
        }
        if (bl = file3.exists()) {
            file3.delete();
        }
    }

    public final String component1() {
        return this.fileRemotePath;
    }

    public final String component2() {
        return this.fileName;
    }

    public final long component3() {
        return this.fileSize;
    }

    public final String component4() {
        return this.coverUrl;
    }

    public final String component5() {
        return this.fileReceiveCachePath;
    }

    public final String component6() {
        return this.remoteUrl;
    }

    public final int component7() {
        return this.state;
    }

    public final long component8() {
        return this.downloadSize;
    }

    public final FileData copy(String string2, String string3, long l8, String string4, String string5, String string6, int n8, long l9) {
        Intrinsics.h(string2, "fileRemotePath");
        Intrinsics.h(string3, "fileName");
        Intrinsics.h(string4, "coverUrl");
        Intrinsics.h(string5, "fileReceiveCachePath");
        Intrinsics.h(string6, "remoteUrl");
        FileData fileData = new FileData(string2, string3, l8, string4, string5, string6, n8, l9);
        return fileData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        Object object2;
        Class<FileData> clazz;
        boolean bl;
        if (this == object) {
            return true;
        }
        if (object != null && (bl = Intrinsics.c(clazz = FileData.class, object2 = object.getClass()))) {
            object = (FileData)object;
            object2 = this.fileRemotePath;
            object = ((FileData)object).fileRemotePath;
            return Intrinsics.c(object2, object);
        }
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void filePrepare() {
        Throwable throwable3222222;
        FileOutputStream fileOutputStream;
        block11: {
            long l8;
            Object object = this.getTempFile();
            File file = this.getTempBackFile();
            int n8 = ((File)object).exists();
            if (n8 == 0) return;
            n8 = file.exists();
            if (n8 == 0) return;
            long l9 = file.length();
            long l10 = l9 - (l8 = 0L);
            n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (n8 <= 0) return;
            int n9 = 1;
            fileOutputStream = new FileOutputStream((File)object, n9 != 0);
            object = new FileInputStream(file);
            n9 = 1024;
            {
                Throwable throwable22222222;
                block12: {
                    Object object2;
                    catch (Throwable throwable3222222) {
                        break block11;
                    }
                    try {
                        int n10;
                        int n11;
                        object2 = new byte[n9];
                        while ((n11 = ((FileInputStream)object).read((byte[])object2)) != (n10 = -1)) {
                            n10 = 0;
                            fileOutputStream.write((byte[])object2, 0, n11);
                        }
                    }
                    catch (Throwable throwable22222222) {
                        break block12;
                    }
                    object2 = Unit.a;
                    n9 = 0;
                    object2 = null;
                    {
                        CloseableKt.a((Closeable)object, null);
                    }
                    CloseableKt.a(fileOutputStream, null);
                    file.delete();
                    return;
                }
                try {
                    throw throwable22222222;
                }
                catch (Throwable throwable4) {}
                {
                    CloseableKt.a((Closeable)object, throwable22222222);
                    throw throwable4;
                }
            }
        }
        try {
            throw throwable3222222;
        }
        catch (Throwable throwable5) {
            CloseableKt.a(fileOutputStream, throwable3222222);
            throw throwable5;
        }
    }

    public final File getCoverFile() {
        String string2;
        Object object = this.fileReceiveCachePath;
        File file = new File((String)object);
        object = new File(file = file.getParentFile(), string2 = ".image");
        boolean bl = ((File)object).exists();
        if (!bl) {
            ((File)object).mkdirs();
        }
        string2 = d.b(this.fileName);
        file = new File((File)object, string2);
        return file;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final DownloadBean getDownloadBean() {
        return this.downloadBean;
    }

    public final long getDownloadSize() {
        return this.downloadSize;
    }

    public final long getDownloadedSize() {
        long l8;
        long l9;
        long l10;
        boolean bl;
        File file = this.getTempFile();
        File file2 = this.getTempBackFile();
        String string2 = this.fileReceiveCachePath;
        File file3 = new File(string2);
        boolean bl2 = file3.exists();
        if (bl2 && !(bl = (l10 = (l9 = file3.length()) - (l8 = this.fileSize)) == 0L ? 0 : (l10 < 0L ? -1 : 1))) {
            return l8;
        }
        bl = file.exists();
        long l11 = 0L;
        if (bl) {
            bl = file2.exists();
            if (bl) {
                l11 = file2.length();
            }
            long l12 = file.length();
            l11 += l12;
        }
        return l11;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getFileReceiveCachePath() {
        return this.fileReceiveCachePath;
    }

    public final String getFileRemotePath() {
        return this.fileRemotePath;
    }

    public final String getFileShowName() {
        Object object = this.downloadBean;
        if (object != null) {
            Intrinsics.e(object);
            object = ((DownloadBean)object).getTotalTitleName();
        } else {
            object = this.fileName;
        }
        return object;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    /*
     * Exception decompiling
     */
    public final File getFinalFile() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 15[TRYBLOCK] [16 : 278->281)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public final String getRemoteUrl() {
        return this.remoteUrl;
    }

    public final File getRootFile() {
        String string2 = this.fileReceiveCachePath;
        File file = new File(string2);
        return file.getParentFile();
    }

    public final int getState() {
        return this.state;
    }

    public final File getTempBackFile() {
        Object object = this.fileReceiveCachePath;
        File file = new File((String)object);
        file = file.getParentFile();
        String string2 = d.b(this.fileName);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(".backtemp");
        string2 = stringBuilder.toString();
        object = new File(file, string2);
        return object;
    }

    public final File getTempCoverFile() {
        String string2;
        Object object = this.fileReceiveCachePath;
        File file = new File((String)object);
        object = new File(file = file.getParentFile(), string2 = ".image");
        boolean bl = ((File)object).exists();
        if (!bl) {
            ((File)object).mkdirs();
        }
        string2 = d.b(this.fileName);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(".temp");
        string2 = stringBuilder.toString();
        file = new File((File)object, string2);
        return file;
    }

    public final File getTempFile() {
        Object object = this.fileReceiveCachePath;
        File file = new File((String)object);
        file = file.getParentFile();
        String string2 = d.b(this.fileName);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(".temp");
        string2 = stringBuilder.toString();
        object = new File(file, string2);
        return object;
    }

    public int hashCode() {
        return this.fileRemotePath.hashCode();
    }

    public final void setDownloadBean(DownloadBean downloadBean) {
        this.downloadBean = downloadBean;
    }

    public final void setDownloadSize(long l8) {
        this.downloadSize = l8;
    }

    public final void setFileReceiveCachePath(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.fileReceiveCachePath = string2;
    }

    public final void setFileSize(long l8) {
        this.fileSize = l8;
    }

    public final void setState(int n8) {
        this.state = n8;
    }

    public String toString() {
        String string2 = this.fileRemotePath;
        String string3 = this.fileName;
        long l8 = this.fileSize;
        String string4 = this.coverUrl;
        String string5 = this.fileReceiveCachePath;
        String string6 = this.remoteUrl;
        int n8 = this.state;
        long l9 = this.downloadSize;
        String string7 = this.getFileShowName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FileData(fileRemotePath='");
        stringBuilder.append(string2);
        stringBuilder.append("', fileName='");
        stringBuilder.append(string3);
        stringBuilder.append("', fileSize=");
        stringBuilder.append(l8);
        stringBuilder.append(", coverUrl='");
        stringBuilder.append(string4);
        stringBuilder.append("', fileReceiveCachePath='");
        stringBuilder.append(string5);
        stringBuilder.append("', remoteUrl='");
        stringBuilder.append(string6);
        stringBuilder.append("', state=");
        stringBuilder.append(n8);
        stringBuilder.append(", downloadSize=");
        stringBuilder.append(l9);
        stringBuilder.append(", fileShowName='");
        stringBuilder.append(string7);
        stringBuilder.append("')");
        return stringBuilder.toString();
    }

    public final boolean verifyFile() {
        long l8;
        long l9;
        long l10;
        boolean bl;
        String string2 = this.fileReceiveCachePath;
        File file = new File(string2);
        boolean bl2 = file.exists();
        if (bl2 && !(bl = (l10 = (l9 = file.length()) - (l8 = this.fileSize)) == 0L ? 0 : (l10 < 0L ? -1 : 1))) {
            bl = true;
        } else {
            bl = false;
            file = null;
        }
        return bl;
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.fileRemotePath;
        parcel.writeString(string2);
        string2 = this.fileName;
        parcel.writeString(string2);
        long l8 = this.fileSize;
        parcel.writeLong(l8);
        string2 = this.coverUrl;
        parcel.writeString(string2);
        string2 = this.fileReceiveCachePath;
        parcel.writeString(string2);
        string2 = this.remoteUrl;
        parcel.writeString(string2);
        n8 = this.state;
        parcel.writeInt(n8);
        l8 = this.downloadSize;
        parcel.writeLong(l8);
    }
}

