package com.transsion.upload.log;

import com.transsion.upload.bean.LoggerSwitchBean;
import cw.a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "data", "Lcom/transsion/upload/bean/LoggerSwitchBean;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* compiled from: source */
final class UploadLoggerManager$requestConfig$1$1$1 extends Lambda implements Function1<LoggerSwitchBean, Unit> {
    public static final UploadLoggerManager$requestConfig$1$1$1 INSTANCE = new UploadLoggerManager$requestConfig$1$1$1();

    UploadLoggerManager$requestConfig$1$1$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((LoggerSwitchBean) obj);
        return Unit.f74408a;
    }

    public final void invoke(LoggerSwitchBean loggerSwitchBean) {
        Boolean retrieve = loggerSwitchBean != null ? loggerSwitchBean.getRetrieve() : null;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("retrieve=");
        sb2.append(retrieve);
        if (loggerSwitchBean != null ? Intrinsics.c(loggerSwitchBean.getRetrieve(), Boolean.TRUE) : false) {
            UploadLoggerManager.l(UploadLoggerManager.f68772a, (a) null, 1, (Object) null);
        }
    }
}
