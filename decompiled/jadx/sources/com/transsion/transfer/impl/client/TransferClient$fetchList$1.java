package com.transsion.transfer.impl.client;

import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.k;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.transfer.impl.entity.TransferResponse;
import com.transsion.transfer.impl.server.service.b;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import mv.a;

/* compiled from: source */
public final class TransferClient$fetchList$1 extends AsyncHttpClient.j {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Function2 f67829a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ TransferClient f67830b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ String f67831c;

    TransferClient$fetchList$1(Function2 function2, TransferClient transferClient, String str) {
        this.f67829a = function2;
        this.f67830b = transferClient;
        this.f67831c = str;
    }

    /* renamed from: d */
    public void c(Exception exc, k kVar, String str) {
        Object obj;
        TransferClient.f67800t.j();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("fetchList onCompleted: result:");
        sb2.append(str);
        sb2.append(" and e:");
        sb2.append(exc);
        if (exc != null) {
            this.f67829a.invoke((Object) null, exc);
            return;
        }
        TransferClient transferClient = this.f67830b;
        Function2 function2 = this.f67829a;
        String str2 = this.f67831c;
        try {
            Result.Companion companion = Result.Companion;
            TransferResponse transferResponse = (TransferResponse) transferClient.f0().fromJson(str, new TransferClient$fetchList$1$onCompleted$1$data$1().getType());
            if (transferResponse.getCode() == 0) {
                for (FileData fileData : (Iterable) transferResponse.getData()) {
                    b.f67938c.a();
                    String fileRemotePath = fileData.getFileRemotePath();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("fetchList#onCompleted: ");
                    sb3.append(fileRemotePath);
                    if (fileData.getFileReceiveCachePath().length() != 0) {
                        if (!new File(fileData.getFileReceiveCachePath()).isDirectory()) {
                        }
                    }
                    String absolutePath = new File(str2, fileData.getFileName()).getAbsolutePath();
                    Intrinsics.g(absolutePath, "getAbsolutePath(...)");
                    fileData.setFileReceiveCachePath(absolutePath);
                }
                a.f76015a.a((List) transferResponse.getData());
                function2.invoke(transferResponse.getData(), (Object) null);
            } else {
                function2.invoke((Object) null, (Object) null);
            }
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Result.m0boximpl(obj);
    }
}
