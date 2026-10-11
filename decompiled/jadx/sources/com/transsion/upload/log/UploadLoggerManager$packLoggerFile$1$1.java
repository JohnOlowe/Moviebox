package com.transsion.upload.log;

import com.transsion.upload.bean.UploadFileType;
import com.transsion.upload.bean.UploadTstTokenStorageType;
import cw.a;
import cw.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "result", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* compiled from: source */
final class UploadLoggerManager$packLoggerFile$1$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ String $destFileName;
    final /* synthetic */ String $sourcePath;
    final /* synthetic */ a $uploadCallback;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UploadLoggerManager$packLoggerFile$1$1(String str, a aVar, String str2) {
        super(1);
        this.$destFileName = str;
        this.$uploadCallback = aVar;
        this.$sourcePath = str2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return Unit.f74408a;
    }

    public final void invoke(boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("logger compress result=");
        sb2.append(z10);
        if (z10) {
            c cVar = c.f72861a;
            final String str = this.$destFileName;
            UploadFileType uploadFileType = UploadFileType.OBJECT_NAME_LOGGER;
            final a aVar = this.$uploadCallback;
            final String str2 = this.$sourcePath;
            cVar.f(str, uploadFileType, false, new a() {
                public void a(String str, long j11, long j12) {
                    Intrinsics.h(str, "localFilePath");
                    a aVar = aVar;
                    if (aVar != null) {
                        aVar.a(str, j11, j12);
                    }
                }

                public void b(String str, String str2, String str3) {
                    Intrinsics.h(str, "localFilePath");
                    Intrinsics.h(str2, "url");
                    Intrinsics.h(str3, "bucket");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("upload file success url=");
                    sb2.append(str2);
                    UploadLoggerManager uploadLoggerManager = UploadLoggerManager.f68772a;
                    String str4 = str2;
                    String str5 = str;
                    a aVar = aVar;
                    uploadLoggerManager.m(str2, str4, str5, aVar, str3, new UploadLoggerManager$packLoggerFile$1$1$1$onSuccess$1(aVar, str2));
                }

                public void c(String str, String str2, String str3, UploadTstTokenStorageType uploadTstTokenStorageType) {
                    a aVar = aVar;
                    if (aVar != null) {
                        aVar.c(str, str2, str3, uploadTstTokenStorageType);
                    }
                }
            });
            return;
        }
        a aVar2 = this.$uploadCallback;
        if (aVar2 != null) {
            a.C0798a.a(aVar2, this.$sourcePath, "压缩失败", "", (UploadTstTokenStorageType) null, 8, (Object) null);
        }
    }
}
