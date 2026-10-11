/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import com.tencent.mmkv.MMKV;
import com.transsion.member.c0;
import java.util.Calendar;
import lg.a;
import lg.a$a;

public final class g {
    public static final g a;

    static {
        g g9;
        a = g9 = new g();
    }

    private g() {
    }

    private final long b(long l8) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(l8);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static /* synthetic */ void e(g g9, long l8, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            l8 = System.currentTimeMillis();
        }
        g9.d(l8);
    }

    public final boolean a(long l8, int n8) {
        Object object;
        long l9;
        long l10;
        long l11;
        int n9 = n8;
        boolean bl = false;
        if (n8 <= 0) {
            a$a a$a = lg.a.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("MemberPromotionDialogHelper --> canShow() --> \u6bcf\u65e5\u5c55\u793a\u4e0a\u9650\u65e0\u6548\uff0cmaxShowCountPerDay = ");
            stringBuilder.append(n8);
            String string2 = stringBuilder.toString();
            a$a.f(a$a, "premium_discount", string2, false, 4, null);
            return false;
        }
        long l12 = System.currentTimeMillis();
        long l13 = this.c();
        long l14 = l13 - (l11 = 0L);
        long l15 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
        if (l15 > 0 && (l15 = l12 == l13 ? 0 : (l12 < l13 ? -1 : 1)) >= 0 && (l15 = (l10 = (l9 = l12 - l13) - l8) == 0L ? 0 : (l10 < 0L ? -1 : 1)) < 0) {
            a$a a$a = lg.a.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("MemberPromotionDialogHelper --> canShow() --> \u5c55\u793a\u95f4\u9694\u672a\u8fbe\u5230\uff0clastShowTime = ");
            stringBuilder.append(l13);
            stringBuilder.append(", now = ");
            stringBuilder.append(l12);
            stringBuilder.append(", showIntervalMillis = ");
            stringBuilder.append(l8);
            String string3 = stringBuilder.toString();
            a$a.f(a$a, "premium_discount", string3, false, 4, null);
            return false;
        }
        g g9 = this;
        l12 = this.b(l12);
        Object object2 = c0.a;
        Object object3 = ((c0)object2).b();
        String string4 = "kv_promotion_dialog_show_window_start_time";
        l13 = ((MMKV)object3).getLong(string4, l11);
        long l16 = l13 == l12 ? 0 : (l13 < l12 ? -1 : 1);
        boolean bl2 = true;
        if (l16 != false) {
            a$a a$a = lg.a.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("MemberPromotionDialogHelper --> canShow() --> \u5f53\u524d\u81ea\u7136\u65e5\u5c1a\u65e0\u5c55\u793a\u8bb0\u5f55\uff0crecordedDayStartTime = ");
            ((StringBuilder)object2).append(l13);
            ((StringBuilder)object2).append(", currentDayStartTime = ");
            ((StringBuilder)object2).append(l12);
            String string5 = ((StringBuilder)object2).toString();
            a$a.f(a$a, "premium_discount", string5, false, 4, null);
            return bl2;
        }
        int n10 = ((MMKV)(object2 = ((c0)object2).b())).getInt((String)(object = "kv_promotion_dialog_show_count_in_window"), 0);
        if (n10 < n9) {
            bl = bl2;
        }
        if (!bl) {
            object = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("MemberPromotionDialogHelper --> canShow() --> \u5df2\u8fbe\u5230\u6bcf\u65e5\u5c55\u793a\u4e0a\u9650\uff0cshowCount = ");
            charSequence.append(n10);
            object2 = ", maxShowCountPerDay = ";
            charSequence.append((String)object2);
            charSequence.append(n9);
            object3 = charSequence.toString();
            l16 = 4;
            bl2 = false;
            charSequence = "premium_discount";
            string4 = null;
            a$a.f((a$a)object, (String)charSequence, (String)object3, false, (int)l16, null);
        }
        return bl;
    }

    public final long c() {
        return c0.a.b().getLong("kv_promotion_dialog_last_show_time", 0L);
    }

    public final void d(long l8) {
        long l9 = this.b(l8);
        c0 c02 = c0.a;
        MMKV mMKV = c02.b();
        long l10 = 0L;
        String string2 = "kv_promotion_dialog_show_window_start_time";
        long l11 = mMKV.getLong(string2, l10);
        long l12 = l11 == l9 ? 0 : (l11 < l9 ? -1 : 1);
        int n8 = 1;
        String string3 = "kv_promotion_dialog_show_count_in_window";
        if (l12 == false) {
            MMKV mMKV2 = c02.b();
            int n9 = mMKV2.getInt(string3, 0);
            n8 += n9;
        } else {
            mMKV = c02.b();
            mMKV.putLong(string2, l9);
        }
        c02.b().putInt(string3, n8);
        c02.b().putLong("kv_promotion_dialog_last_show_time", l8);
    }
}

