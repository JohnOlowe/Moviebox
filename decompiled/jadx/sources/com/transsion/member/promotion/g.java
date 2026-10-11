package com.transsion.member.promotion;

import com.transsion.member.c0;
import java.util.Calendar;
import lg.a;

/* compiled from: source */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public static final g f55595a = new g();

    private g() {
    }

    private final long b(long j11) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j11);
        instance.set(11, 0);
        instance.set(12, 0);
        instance.set(13, 0);
        instance.set(14, 0);
        return instance.getTimeInMillis();
    }

    public static /* synthetic */ void e(g gVar, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = System.currentTimeMillis();
        }
        gVar.d(j11);
    }

    public final boolean a(long j11, int i11) {
        long j12 = j11;
        int i12 = i11;
        boolean z10 = false;
        if (i12 <= 0) {
            a.C0299a.f(a.f27369a, "premium_discount", "MemberPromotionDialogHelper --> canShow() --> 每日展示上限无效，maxShowCountPerDay = " + i12, false, 4, (Object) null);
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long c11 = c();
        if (c11 <= 0 || currentTimeMillis < c11 || currentTimeMillis - c11 >= j12) {
            long b11 = b(currentTimeMillis);
            c0 c0Var = c0.f1968a;
            long j13 = c0Var.b().getLong("kv_promotion_dialog_show_window_start_time", 0);
            if (j13 != b11) {
                a.C0299a.f(a.f27369a, "premium_discount", "MemberPromotionDialogHelper --> canShow() --> 当前自然日尚无展示记录，recordedDayStartTime = " + j13 + ", currentDayStartTime = " + b11, false, 4, (Object) null);
                return true;
            }
            int i13 = c0Var.b().getInt("kv_promotion_dialog_show_count_in_window", 0);
            if (i13 < i12) {
                z10 = true;
            }
            if (!z10) {
                a.C0299a.f(a.f27369a, "premium_discount", "MemberPromotionDialogHelper --> canShow() --> 已达到每日展示上限，showCount = " + i13 + ", maxShowCountPerDay = " + i12, false, 4, (Object) null);
            }
            return z10;
        }
        a.C0299a.f(a.f27369a, "premium_discount", "MemberPromotionDialogHelper --> canShow() --> 展示间隔未达到，lastShowTime = " + c11 + ", now = " + currentTimeMillis + ", showIntervalMillis = " + j12, false, 4, (Object) null);
        return false;
    }

    public final long c() {
        return c0.f1968a.b().getLong("kv_promotion_dialog_last_show_time", 0);
    }

    public final void d(long j11) {
        long b11 = b(j11);
        c0 c0Var = c0.f1968a;
        int i11 = 1;
        if (c0Var.b().getLong("kv_promotion_dialog_show_window_start_time", 0) == b11) {
            i11 = 1 + c0Var.b().getInt("kv_promotion_dialog_show_count_in_window", 0);
        } else {
            c0Var.b().putLong("kv_promotion_dialog_show_window_start_time", b11);
        }
        c0Var.b().putInt("kv_promotion_dialog_show_count_in_window", i11);
        c0Var.b().putLong("kv_promotion_dialog_last_show_time", j11);
    }
}
