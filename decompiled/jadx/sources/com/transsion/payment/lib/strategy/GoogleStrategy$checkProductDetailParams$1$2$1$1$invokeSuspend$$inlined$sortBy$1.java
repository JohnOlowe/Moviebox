package com.transsion.payment.lib.strategy;

import com.transsion.payment.lib.bean.SkuBean;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class GoogleStrategy$checkProductDetailParams$1$2$1$1$invokeSuspend$$inlined$sortBy$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        Integer num;
        String coin = ((SkuBean) t11).getCoin();
        Integer num2 = null;
        if (coin != null) {
            num = Integer.valueOf(Integer.parseInt(coin));
        } else {
            num = null;
        }
        String coin2 = ((SkuBean) t12).getCoin();
        if (coin2 != null) {
            num2 = Integer.valueOf(Integer.parseInt(coin2));
        }
        return ComparisonsKt.d(num, num2);
    }
}
