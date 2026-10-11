package com.transsion.transfer.impl.entity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.transfer.impl.TaskState;
import java.io.File;
import jv.d;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Keep
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u000b\b\b\u0018\u0000 S2\u00020\u0001:\u0001TBO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0014J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0014J\r\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0014J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000f¢\u0006\u0004\b\u001e\u0010\u0011J\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u001f\u0010\u0014J\u001a\u0010\"\u001a\u00020\u00192\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0002H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010+\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\n¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\n¢\u0006\u0004\b-\u0010%J\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010'J\u0010\u0010/\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b/\u0010'J\u0010\u00100\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b0\u0010\u001dJ\u0010\u00101\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b1\u0010'J\u0010\u00102\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b2\u0010'J\u0010\u00103\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b3\u0010'J\u0010\u00104\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b4\u0010%J\u0010\u00105\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b5\u0010\u001dJ`\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b6\u00107R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00108\u001a\u0004\b9\u0010'R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00108\u001a\u0004\b:\u0010'R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010;\u001a\u0004\b<\u0010\u001d\"\u0004\b=\u0010>R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u00108\u001a\u0004\b?\u0010'R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u00108\u001a\u0004\b@\u0010'\"\u0004\bA\u0010BR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u00108\u001a\u0004\bC\u0010'R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010D\u001a\u0004\bE\u0010%\"\u0004\bF\u0010GR\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010;\u001a\u0004\bH\u0010\u001d\"\u0004\bI\u0010>R$\u0010K\u001a\u0004\u0018\u00010J8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0011\u0010R\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bQ\u0010'¨\u0006U"}, d2 = {"Lcom/transsion/transfer/impl/entity/FileData;", "Landroid/os/Parcelable;", "", "fileRemotePath", "fileName", "", "fileSize", "coverUrl", "fileReceiveCachePath", "remoteUrl", "", "state", "downloadSize", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IJ)V", "", "filePrepare", "()V", "Ljava/io/File;", "getTempCoverFile", "()Ljava/io/File;", "getCoverFile", "getTempFile", "getTempBackFile", "getFinalFile", "", "verifyFile", "()Z", "getDownloadedSize", "()J", "clearFile", "getRootFile", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IJ)Lcom/transsion/transfer/impl/entity/FileData;", "Ljava/lang/String;", "getFileRemotePath", "getFileName", "J", "getFileSize", "setFileSize", "(J)V", "getCoverUrl", "getFileReceiveCachePath", "setFileReceiveCachePath", "(Ljava/lang/String;)V", "getRemoteUrl", "I", "getState", "setState", "(I)V", "getDownloadSize", "setDownloadSize", "Lcom/transsion/baselib/db/download/DownloadBean;", "downloadBean", "Lcom/transsion/baselib/db/download/DownloadBean;", "getDownloadBean", "()Lcom/transsion/baselib/db/download/DownloadBean;", "setDownloadBean", "(Lcom/transsion/baselib/db/download/DownloadBean;)V", "getFileShowName", "fileShowName", "Companion", "a", "Transfer_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class FileData implements Parcelable {
    public static final Parcelable.Creator<FileData> CREATOR = new b();
    public static final a Companion = new a((DefaultConstructorMarker) null);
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

    /* compiled from: source */
    public static final class a {

        /* renamed from: com.transsion.transfer.impl.entity.FileData$a$a  reason: collision with other inner class name */
        /* compiled from: source */
        public /* synthetic */ class C0763a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f67885a;

            /* JADX WARNING: Can't wrap try/catch for region: R(19:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|19) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
            /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0046 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
            static {
                /*
                    com.transsion.transfer.impl.TaskState[] r0 = com.transsion.transfer.impl.TaskState.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.transsion.transfer.impl.TaskState r1 = com.transsion.transfer.impl.TaskState.CONNECTING     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.transsion.transfer.impl.TaskState r1 = com.transsion.transfer.impl.TaskState.TRANSFERRING     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    com.transsion.transfer.impl.TaskState r1 = com.transsion.transfer.impl.TaskState.ERROR     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    com.transsion.transfer.impl.TaskState r1 = com.transsion.transfer.impl.TaskState.FINISH     // Catch:{ NoSuchFieldError -> 0x002b }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                    r2 = 4
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
                L_0x002b:
                    com.transsion.transfer.impl.TaskState r1 = com.transsion.transfer.impl.TaskState.CANCEL     // Catch:{ NoSuchFieldError -> 0x0034 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                    r2 = 5
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
                L_0x0034:
                    com.transsion.transfer.impl.TaskState r1 = com.transsion.transfer.impl.TaskState.DISCONNECT     // Catch:{ NoSuchFieldError -> 0x003d }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                    r2 = 6
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
                L_0x003d:
                    com.transsion.transfer.impl.TaskState r1 = com.transsion.transfer.impl.TaskState.NO_FILE     // Catch:{ NoSuchFieldError -> 0x0046 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                    r2 = 7
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
                L_0x0046:
                    com.transsion.transfer.impl.TaskState r1 = com.transsion.transfer.impl.TaskState.SPACE_LIMIT     // Catch:{ NoSuchFieldError -> 0x0050 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                    r2 = 8
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0050 }
                L_0x0050:
                    f67885a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.impl.entity.FileData.a.C0763a.<clinit>():void");
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(TaskState taskState) {
            Intrinsics.h(taskState, "state");
            switch (C0763a.f67885a[taskState.ordinal()]) {
                case 1:
                    return 0;
                case 2:
                    return 2;
                case 3:
                case 5:
                    return 3;
                case 4:
                    return 4;
                case 6:
                    return 5;
                case 7:
                    return 6;
                case 8:
                    return 7;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public final TaskState b(int i11) {
            if (i11 == 0) {
                return TaskState.CONNECTING;
            }
            switch (i11) {
                case 2:
                    return TaskState.TRANSFERRING;
                case 3:
                    return TaskState.ERROR;
                case 4:
                    return TaskState.FINISH;
                case 5:
                    return TaskState.DISCONNECT;
                case 6:
                    return TaskState.NO_FILE;
                case 7:
                    return TaskState.SPACE_LIMIT;
                default:
                    return TaskState.CANCEL;
            }
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements Parcelable.Creator {
        /* renamed from: a */
        public final FileData createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new FileData(parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readLong());
        }

        /* renamed from: b */
        public final FileData[] newArray(int i11) {
            return new FileData[i11];
        }
    }

    public FileData(String str, String str2, long j11, String str3, String str4, String str5, int i11, long j12) {
        Intrinsics.h(str, "fileRemotePath");
        Intrinsics.h(str2, "fileName");
        Intrinsics.h(str3, "coverUrl");
        Intrinsics.h(str4, "fileReceiveCachePath");
        Intrinsics.h(str5, "remoteUrl");
        this.fileRemotePath = str;
        this.fileName = str2;
        this.fileSize = j11;
        this.coverUrl = str3;
        this.fileReceiveCachePath = str4;
        this.remoteUrl = str5;
        this.state = i11;
        this.downloadSize = j12;
    }

    public static /* synthetic */ FileData copy$default(FileData fileData, String str, String str2, long j11, String str3, String str4, String str5, int i11, long j12, int i12, Object obj) {
        String str6;
        String str7;
        long j13;
        String str8;
        String str9;
        String str10;
        int i13;
        long j14;
        FileData fileData2 = fileData;
        int i14 = i12;
        if ((i14 & 1) != 0) {
            str6 = fileData2.fileRemotePath;
        } else {
            str6 = str;
        }
        if ((i14 & 2) != 0) {
            str7 = fileData2.fileName;
        } else {
            str7 = str2;
        }
        if ((i14 & 4) != 0) {
            j13 = fileData2.fileSize;
        } else {
            j13 = j11;
        }
        if ((i14 & 8) != 0) {
            str8 = fileData2.coverUrl;
        } else {
            str8 = str3;
        }
        if ((i14 & 16) != 0) {
            str9 = fileData2.fileReceiveCachePath;
        } else {
            str9 = str4;
        }
        if ((i14 & 32) != 0) {
            str10 = fileData2.remoteUrl;
        } else {
            str10 = str5;
        }
        if ((i14 & 64) != 0) {
            i13 = fileData2.state;
        } else {
            i13 = i11;
        }
        if ((i14 & 128) != 0) {
            j14 = fileData2.downloadSize;
        } else {
            j14 = j12;
        }
        return fileData.copy(str6, str7, j13, str8, str9, str10, i13, j14);
    }

    public final void clearFile() {
        File tempFile = getTempFile();
        File tempBackFile = getTempBackFile();
        File file = new File(this.fileReceiveCachePath);
        if (tempFile.exists()) {
            tempFile.delete();
        }
        if (tempBackFile.exists()) {
            tempBackFile.delete();
        }
        if (file.exists()) {
            file.delete();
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

    public final FileData copy(String str, String str2, long j11, String str3, String str4, String str5, int i11, long j12) {
        Intrinsics.h(str, "fileRemotePath");
        Intrinsics.h(str2, "fileName");
        String str6 = str3;
        Intrinsics.h(str6, "coverUrl");
        String str7 = str4;
        Intrinsics.h(str7, "fileReceiveCachePath");
        String str8 = str5;
        Intrinsics.h(str8, "remoteUrl");
        return new FileData(str, str2, j11, str6, str7, str8, i11, j12);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!Intrinsics.c(FileData.class, obj.getClass())) {
            return false;
        }
        return Intrinsics.c(this.fileRemotePath, ((FileData) obj).fileRemotePath);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0051, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0052, code lost:
        kotlin.io.CloseableKt.a(r2, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0055, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void filePrepare() {
        /*
            r6 = this;
            java.io.File r0 = r6.getTempFile()
            java.io.File r1 = r6.getTempBackFile()
            boolean r2 = r0.exists()
            if (r2 == 0) goto L_0x0056
            boolean r2 = r1.exists()
            if (r2 == 0) goto L_0x0056
            long r2 = r1.length()
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x0056
            java.io.FileOutputStream r2 = new java.io.FileOutputStream
            r3 = 1
            r2.<init>(r0, r3)
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch:{ all -> 0x0048 }
            r0.<init>(r1)     // Catch:{ all -> 0x0048 }
            r3 = 1024(0x400, float:1.435E-42)
            byte[] r3 = new byte[r3]     // Catch:{ all -> 0x0039 }
        L_0x002d:
            int r4 = r0.read(r3)     // Catch:{ all -> 0x0039 }
            r5 = -1
            if (r4 == r5) goto L_0x003b
            r5 = 0
            r2.write(r3, r5, r4)     // Catch:{ all -> 0x0039 }
            goto L_0x002d
        L_0x0039:
            r1 = move-exception
            goto L_0x004a
        L_0x003b:
            kotlin.Unit r3 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0039 }
            r3 = 0
            kotlin.io.CloseableKt.a(r0, r3)     // Catch:{ all -> 0x0048 }
            kotlin.io.CloseableKt.a(r2, r3)
            r1.delete()
            goto L_0x0056
        L_0x0048:
            r0 = move-exception
            goto L_0x0050
        L_0x004a:
            throw r1     // Catch:{ all -> 0x004b }
        L_0x004b:
            r3 = move-exception
            kotlin.io.CloseableKt.a(r0, r1)     // Catch:{ all -> 0x0048 }
            throw r3     // Catch:{ all -> 0x0048 }
        L_0x0050:
            throw r0     // Catch:{ all -> 0x0051 }
        L_0x0051:
            r1 = move-exception
            kotlin.io.CloseableKt.a(r2, r0)
            throw r1
        L_0x0056:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.impl.entity.FileData.filePrepare():void");
    }

    public final File getCoverFile() {
        File file = new File(new File(this.fileReceiveCachePath).getParentFile(), ".image");
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, d.b(this.fileName));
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
        File tempFile = getTempFile();
        File tempBackFile = getTempBackFile();
        File file = new File(this.fileReceiveCachePath);
        if (file.exists()) {
            long length = file.length();
            long j11 = this.fileSize;
            if (length == j11) {
                return j11;
            }
        }
        long j12 = 0;
        if (!tempFile.exists()) {
            return 0;
        }
        if (tempBackFile.exists()) {
            j12 = tempBackFile.length();
        }
        return j12 + tempFile.length();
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
        DownloadBean downloadBean2 = this.downloadBean;
        if (downloadBean2 == null) {
            return this.fileName;
        }
        Intrinsics.e(downloadBean2);
        return downloadBean2.getTotalTitleName();
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x008f, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0090, code lost:
        kotlin.io.CloseableKt.a(r4, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0093, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.File getFinalFile() {
        /*
            r10 = this;
            r0 = 0
            java.io.File r1 = r10.getTempFile()
            java.io.File r2 = r10.getTempBackFile()
            java.io.File r3 = new java.io.File
            java.lang.String r4 = r10.fileReceiveCachePath
            r3.<init>(r4)
            boolean r4 = r3.exists()
            if (r4 == 0) goto L_0x0021
            long r4 = r3.length()
            long r6 = r10.fileSize
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L_0x0021
            return r3
        L_0x0021:
            boolean r4 = r1.exists()
            if (r4 == 0) goto L_0x0094
            boolean r4 = r2.exists()
            if (r4 == 0) goto L_0x0094
            java.io.FileOutputStream r4 = new java.io.FileOutputStream
            r4.<init>(r3)
            r5 = 2
            java.io.File[] r5 = new java.io.File[r5]     // Catch:{ all -> 0x0080 }
            r5[r0] = r1     // Catch:{ all -> 0x0080 }
            r1 = 1
            r5[r1] = r2     // Catch:{ all -> 0x0080 }
            java.util.List r1 = kotlin.collections.CollectionsKt.o(r5)     // Catch:{ all -> 0x0080 }
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch:{ all -> 0x0080 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x0080 }
        L_0x0044:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x0080 }
            r5 = 0
            if (r2 == 0) goto L_0x0088
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x0080 }
            java.io.File r2 = (java.io.File) r2     // Catch:{ all -> 0x0080 }
            boolean r6 = r2.exists()     // Catch:{ all -> 0x0080 }
            if (r6 == 0) goto L_0x0044
            long r6 = r2.length()     // Catch:{ all -> 0x0080 }
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L_0x0044
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch:{ all -> 0x0080 }
            r6.<init>(r2)     // Catch:{ all -> 0x0080 }
            r7 = 1024(0x400, float:1.435E-42)
            byte[] r7 = new byte[r7]     // Catch:{ all -> 0x0075 }
        L_0x006a:
            int r8 = r6.read(r7)     // Catch:{ all -> 0x0075 }
            r9 = -1
            if (r8 == r9) goto L_0x0077
            r4.write(r7, r0, r8)     // Catch:{ all -> 0x0075 }
            goto L_0x006a
        L_0x0075:
            r0 = move-exception
            goto L_0x0082
        L_0x0077:
            kotlin.Unit r7 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0075 }
            kotlin.io.CloseableKt.a(r6, r5)     // Catch:{ all -> 0x0080 }
            r2.delete()     // Catch:{ all -> 0x0080 }
            goto L_0x0044
        L_0x0080:
            r0 = move-exception
            goto L_0x008e
        L_0x0082:
            throw r0     // Catch:{ all -> 0x0083 }
        L_0x0083:
            r1 = move-exception
            kotlin.io.CloseableKt.a(r6, r0)     // Catch:{ all -> 0x0080 }
            throw r1     // Catch:{ all -> 0x0080 }
        L_0x0088:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0080 }
            kotlin.io.CloseableKt.a(r4, r5)
            goto L_0x00a3
        L_0x008e:
            throw r0     // Catch:{ all -> 0x008f }
        L_0x008f:
            r1 = move-exception
            kotlin.io.CloseableKt.a(r4, r0)
            throw r1
        L_0x0094:
            boolean r0 = r1.exists()
            if (r0 == 0) goto L_0x00a3
            boolean r0 = r2.exists()
            if (r0 != 0) goto L_0x00a3
            r1.renameTo(r3)
        L_0x00a3:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.impl.entity.FileData.getFinalFile():java.io.File");
    }

    public final String getRemoteUrl() {
        return this.remoteUrl;
    }

    public final File getRootFile() {
        return new File(this.fileReceiveCachePath).getParentFile();
    }

    public final int getState() {
        return this.state;
    }

    public final File getTempBackFile() {
        File parentFile = new File(this.fileReceiveCachePath).getParentFile();
        String b11 = d.b(this.fileName);
        return new File(parentFile, b11 + ".backtemp");
    }

    public final File getTempCoverFile() {
        File file = new File(new File(this.fileReceiveCachePath).getParentFile(), ".image");
        if (!file.exists()) {
            file.mkdirs();
        }
        String b11 = d.b(this.fileName);
        return new File(file, b11 + ".temp");
    }

    public final File getTempFile() {
        File parentFile = new File(this.fileReceiveCachePath).getParentFile();
        String b11 = d.b(this.fileName);
        return new File(parentFile, b11 + ".temp");
    }

    public int hashCode() {
        return this.fileRemotePath.hashCode();
    }

    public final void setDownloadBean(DownloadBean downloadBean2) {
        this.downloadBean = downloadBean2;
    }

    public final void setDownloadSize(long j11) {
        this.downloadSize = j11;
    }

    public final void setFileReceiveCachePath(String str) {
        Intrinsics.h(str, "<set-?>");
        this.fileReceiveCachePath = str;
    }

    public final void setFileSize(long j11) {
        this.fileSize = j11;
    }

    public final void setState(int i11) {
        this.state = i11;
    }

    public String toString() {
        String str = this.fileRemotePath;
        String str2 = this.fileName;
        long j11 = this.fileSize;
        String str3 = this.coverUrl;
        String str4 = this.fileReceiveCachePath;
        String str5 = this.remoteUrl;
        int i11 = this.state;
        long j12 = this.downloadSize;
        String fileShowName = getFileShowName();
        return "FileData(fileRemotePath='" + str + "', fileName='" + str2 + "', fileSize=" + j11 + ", coverUrl='" + str3 + "', fileReceiveCachePath='" + str4 + "', remoteUrl='" + str5 + "', state=" + i11 + ", downloadSize=" + j12 + ", fileShowName='" + fileShowName + "')";
    }

    public final boolean verifyFile() {
        File file = new File(this.fileReceiveCachePath);
        if (!file.exists() || file.length() != this.fileSize) {
            return false;
        }
        return true;
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.fileRemotePath);
        parcel.writeString(this.fileName);
        parcel.writeLong(this.fileSize);
        parcel.writeString(this.coverUrl);
        parcel.writeString(this.fileReceiveCachePath);
        parcel.writeString(this.remoteUrl);
        parcel.writeInt(this.state);
        parcel.writeLong(this.downloadSize);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ FileData(java.lang.String r15, java.lang.String r16, long r17, java.lang.String r19, java.lang.String r20, java.lang.String r21, int r22, long r23, int r25, kotlin.jvm.internal.DefaultConstructorMarker r26) {
        /*
            r14 = this;
            r0 = r25
            r1 = r0 & 16
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r9 = r2
            goto L_0x000c
        L_0x000a:
            r9 = r20
        L_0x000c:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0012
            r10 = r2
            goto L_0x0014
        L_0x0012:
            r10 = r21
        L_0x0014:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x001b
            r1 = 0
            r11 = r1
            goto L_0x001d
        L_0x001b:
            r11 = r22
        L_0x001d:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L_0x0025
            r0 = 0
            r12 = r0
            goto L_0x0027
        L_0x0025:
            r12 = r23
        L_0x0027:
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r8 = r19
            r3.<init>(r4, r5, r6, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.impl.entity.FileData.<init>(java.lang.String, java.lang.String, long, java.lang.String, java.lang.String, java.lang.String, int, long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
