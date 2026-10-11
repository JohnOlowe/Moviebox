package com.transsion.commercialization.task.wheel;

import androidx.core.app.NotificationCompat;
import com.transsion.bean.lottery.LotteryDrawResultEntity;
import com.transsion.bean.lottery.LotteryUserActivityInfoPriceItemsBean;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public interface e {
    void a();

    void b(LotteryUserActivityInfoPriceItemsBean lotteryUserActivityInfoPriceItemsBean);

    void c(LotteryDrawResultEntity.LotteryResultBean lotteryResultBean);

    void d();

    void e();

    void f(String str);

    /* compiled from: source */
    public static final class a {
        public static void a(e eVar, String str) {
            Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        }

        public static void e(e eVar, LotteryUserActivityInfoPriceItemsBean lotteryUserActivityInfoPriceItemsBean) {
            Intrinsics.h(lotteryUserActivityInfoPriceItemsBean, "target");
        }

        public static void b(e eVar) {
        }

        public static void c(e eVar) {
        }

        public static void d(e eVar) {
        }
    }
}
