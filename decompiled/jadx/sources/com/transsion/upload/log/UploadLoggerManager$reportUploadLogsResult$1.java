package com.transsion.upload.log;

import com.google.gson.JsonObject;
import com.transsion.upload.bean.LoggerBean;
import com.transsion.upload.bean.UploadTstTokenStorageType;
import cw.a;
import cw.b;
import cw.c;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.transsion.upload.log.UploadLoggerManager$reportUploadLogsResult$1", f = "UploadLoggerManager.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class UploadLoggerManager$reportUploadLogsResult$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bucket;
    final /* synthetic */ Function1<String, Unit> $callback;
    final /* synthetic */ String $sourcePath;
    final /* synthetic */ a $uploadCallback;
    final /* synthetic */ String $url;
    final /* synthetic */ String $zipFileName;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UploadLoggerManager$reportUploadLogsResult$1(String str, String str2, a aVar, String str3, Function1<? super String, Unit> function1, String str4, Continuation<? super UploadLoggerManager$reportUploadLogsResult$1> continuation) {
        super(2, continuation);
        this.$url = str;
        this.$bucket = str2;
        this.$uploadCallback = aVar;
        this.$sourcePath = str3;
        this.$callback = function1;
        this.$zipFileName = str4;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadLoggerManager$reportUploadLogsResult$1(this.$url, this.$bucket, this.$uploadCallback, this.$sourcePath, this.$callback, this.$zipFileName, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            try {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("logsZipUrl", this.$url);
                jsonObject.addProperty("tempBucket", this.$bucket);
                String str = this.$url;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("reportUploadLogs url=");
                sb2.append(str);
                b c11 = c.f72861a.c();
                if (c11 != null) {
                    final a aVar = this.$uploadCallback;
                    final String str2 = this.$sourcePath;
                    final Function1<String, Unit> function1 = this.$callback;
                    final String str3 = this.$zipFileName;
                    c11.h(jsonObject, new Function1<LoggerBean, Unit>() {
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((LoggerBean) obj);
                            return Unit.f74408a;
                        }

                        public final void invoke(LoggerBean loggerBean) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("reportUploadLogsResult code=");
                            sb2.append(loggerBean);
                            if (loggerBean != null) {
                                String logId = loggerBean.getLogId();
                                if (logId != null) {
                                    Function1<String, Unit> function1 = function1;
                                    if (function1 != null) {
                                        function1.invoke(logId);
                                    }
                                } else {
                                    a aVar = aVar;
                                    if (aVar != null) {
                                        a.C0798a.a(aVar, "", "", "", (UploadTstTokenStorageType) null, 8, (Object) null);
                                    }
                                }
                                String str = str2;
                                if (str != null) {
                                    UploadLoggerManager.f68772a.c(str, str3);
                                    return;
                                }
                                return;
                            }
                            a aVar2 = aVar;
                            if (aVar2 != null) {
                                a.C0798a.a(aVar2, "", "", "", (UploadTstTokenStorageType) null, 8, (Object) null);
                            }
                        }
                    });
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                e11.toString();
                a aVar2 = this.$uploadCallback;
                if (aVar2 != null) {
                    e11.printStackTrace();
                    a.C0798a.a(aVar2, "", Unit.f74408a.toString(), "", (UploadTstTokenStorageType) null, 8, (Object) null);
                }
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UploadLoggerManager$reportUploadLogsResult$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
