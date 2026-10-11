package com.transsion.payment.lib;

import com.cloud.tmc.integration.permission.PermissionConstant;
import com.tn.tranpay.logger.LogLevel;
import com.tn.tranpay.logger.LoggerPlugin;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/transsion/payment/lib/PayLoggerPlugin;", "Lcom/tn/tranpay/logger/LoggerPlugin;", "<init>", "()V", "log", "", "level", "Lcom/tn/tranpay/logger/LogLevel;", "tag", "", "message", "LibPayment_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PayLoggerPlugin implements LoggerPlugin {

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f56656a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.tn.tranpay.logger.LogLevel[] r0 = com.tn.tranpay.logger.LogLevel.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tn.tranpay.logger.LogLevel r1 = com.tn.tranpay.logger.LogLevel.DEBUG     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tn.tranpay.logger.LogLevel r1 = com.tn.tranpay.logger.LogLevel.INFO     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tn.tranpay.logger.LogLevel r1 = com.tn.tranpay.logger.LogLevel.WARNING     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.tn.tranpay.logger.LogLevel r1 = com.tn.tranpay.logger.LogLevel.ERROR     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f56656a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.payment.lib.PayLoggerPlugin.a.<clinit>():void");
        }
    }

    public void log(LogLevel logLevel, String str, String str2) {
        Intrinsics.h(logLevel, PermissionConstant.level);
        Intrinsics.h(str, "tag");
        Intrinsics.h(str2, "message");
        int i11 = a.f56656a[logLevel.ordinal()];
        if (i11 == 1) {
            a.C0299a.f(lg.a.f27369a, str, str2, false, 4, (Object) null);
        } else if (i11 == 2) {
            d.f56668a.a(str2);
        } else if (i11 == 3) {
            d.f56668a.c(str2);
        } else if (i11 == 4) {
            d.f56668a.b(str2);
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }
}
