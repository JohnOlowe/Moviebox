package com.transsion.upload.log;

import cw.a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "logId", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* compiled from: source */
final class UploadLoggerManager$packLoggerFile$1$1$1$onSuccess$1 extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ a $uploadCallback;
    final /* synthetic */ String $url;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UploadLoggerManager$packLoggerFile$1$1$1$onSuccess$1(a aVar, String str) {
        super(1);
        this.$uploadCallback = aVar;
        this.$url = str;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.f74408a;
    }

    public final void invoke(String str) {
        Intrinsics.h(str, "logId");
        a aVar = this.$uploadCallback;
        if (aVar != null) {
            aVar.b(str, this.$url, "");
        }
    }
}
