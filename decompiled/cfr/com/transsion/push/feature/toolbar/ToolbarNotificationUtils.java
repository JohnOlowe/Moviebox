/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.toolbar;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat$m;
import androidx.media3.common.util.g0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.report.l;
import com.transsion.lib.push.R$drawable;
import com.transsion.lib.push.R$id;
import com.transsion.lib.push.R$layout;
import com.transsion.lib.push.R$mipmap;
import com.transsion.lib.push.R$string;
import com.transsion.mpush.core.config.PushMsgType;
import com.transsion.push.api.IPushProvider;
import com.transsion.push.feature.toolbar.NoticeIntentType;
import com.transsion.push.feature.toolbar.ToolbarNoticeConfig;
import com.transsion.push.feature.toolbar.ToolbarNoticeItem;
import com.transsion.push.feature.toolbar.ToolbarNotificationUtils$a;
import com.transsion.push.feature.toolbar.ToolbarNotificationUtils$checkNotice$1;
import com.transsion.push.feature.toolbar.ToolbarNotificationUtils$loadImageAsBitmap$2;
import com.transsion.push.feature.toolbar.ToolbarNotificationUtils$loadImages$1;
import com.transsion.push.feature.toolbar.a;
import com.transsion.push.feature.toolbar.b;
import ej.f$a;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import m.f;
import ye.c;

public final class ToolbarNotificationUtils {
    public static final ToolbarNotificationUtils a;
    private static final int b;
    private static final Map c;
    private static final NotificationManager d;
    private static ToolbarNoticeConfig e;
    private static boolean f;

    static {
        int n8;
        Object object = new ToolbarNotificationUtils();
        a = object;
        b = n8 = 790343710;
        object = new LinkedHashMap();
        c = object;
        object = ((Context)Utils.a()).getSystemService("notification");
        Object object2 = "null cannot be cast to non-null type android.app.NotificationManager";
        Intrinsics.f(object, (String)object2);
        d = object = (NotificationManager)object;
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 26;
        if (n9 >= n10) {
            g0.a();
            object2 = Utils.a();
            n10 = R$string.tool_notice_name;
            object2 = ((Context)object2).getString(n10);
            n10 = 2;
            String string2 = "mbx_tool_notice";
            object2 = m.f.a(string2, (CharSequence)object2, n10);
            m.c.a((NotificationManager)object, (NotificationChannel)object2);
        }
    }

    private ToolbarNotificationUtils() {
    }

    private final void A() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        hj.i.a.D("toolbar_notice", linkedHashMap);
    }

    private final void B(RemoteViews remoteViews, Pair object) {
        Object object2 = (ToolbarNoticeItem)((Pair)object).getFirst();
        boolean n8 = ((ToolbarNoticeItem)object2).isDefault();
        if (n8) {
            a$a a$a = lg.a.a;
            int n12 = 4;
            String string4 = "ToolbarNo";
            String string5 = "setButtonText \u9ed8\u8ba4\u672c\u5730\u6587\u6848";
            a$a.f(a$a, string4, string5, false, n12, null);
            int n9 = R$id.notice_tv_left;
            object2 = Utils.a();
            int n13 = R$string.tool_notice_top_10;
            object2 = ((Context)object2).getString(n13);
            remoteViews.setTextViewText(n9, (CharSequence)object2);
            n9 = R$id.notice_tv_right;
            object2 = Utils.a();
            n13 = R$string.tool_notice_search;
            object2 = ((Context)object2).getString(n13);
            remoteViews.setTextViewText(n9, (CharSequence)object2);
        } else {
            a$a a$a = lg.a.a;
            int n10 = 4;
            String string2 = "ToolbarNo";
            String string3 = "setButtonText \u914d\u7f6e\u6587\u6848";
            a$a.f(a$a, string2, string3, false, n10, null);
            object2 = ((ToolbarNoticeItem)((Pair)object).getFirst()).getText();
            if (object2 != null) {
                int n11 = R$id.notice_tv_left;
                remoteViews.setTextViewText(n11, (CharSequence)object2);
            }
            if ((object = ((ToolbarNoticeItem)((Pair)object).getSecond()).getText()) != null) {
                int n12 = R$id.notice_tv_right;
                remoteViews.setTextViewText(n12, (CharSequence)object);
            }
        }
    }

    private final void C(RemoteViews remoteViews, Pair object) {
        int n8 = R$id.notice_ll_left;
        Object object2 = ((ToolbarNoticeItem)((Pair)object).getFirst()).getDeeplink();
        if (object2 == null) {
            object2 = NoticeIntentType.TOP_10;
            object2 = this.k((NoticeIntentType)((Object)object2));
        }
        String string2 = "left";
        object2 = this.m((String)object2, string2);
        remoteViews.setOnClickPendingIntent(n8, (PendingIntent)object2);
        n8 = R$id.notice_ll_right;
        object = ((ToolbarNoticeItem)((Pair)object).getSecond()).getDeeplink();
        if (object == null) {
            object = NoticeIntentType.SEARCH;
            object = this.k((NoticeIntentType)((Object)object));
        }
        object = this.m((String)object, "right");
        remoteViews.setOnClickPendingIntent(n8, (PendingIntent)object);
        int n9 = R$id.notice_v_setting;
        Object object3 = NoticeIntentType.SETTING;
        object3 = this.k((NoticeIntentType)((Object)object3));
        object3 = this.m((String)object3, "setting");
        remoteViews.setOnClickPendingIntent(n9, (PendingIntent)object3);
    }

    private final void D(RemoteViews remoteViews, Pair object) {
        if (object != null) {
            Object object2 = lg.a.a;
            int n8 = 4;
            boolean bl = false;
            String string2 = "ToolbarNo";
            String string3 = "setIconCover \u914d\u7f6e\u56fe";
            Object var8_12 = null;
            a$a.f((a$a)object2, string2, string3, false, n8, null);
            object2 = (Bitmap)((Pair)object).getFirst();
            if (object2 != null) {
                int n9 = R$id.notice_iv_left;
                remoteViews.setImageViewBitmap(n9, (Bitmap)object2);
            }
            if ((object = (Bitmap)((Pair)object).getSecond()) != null) {
                int n10 = R$id.notice_iv_right;
                remoteViews.setImageViewBitmap(n10, (Bitmap)object);
            }
        } else {
            a$a a$a = lg.a.a;
            int n11 = 4;
            String string4 = "ToolbarNo";
            String string5 = "setIconCover \u9ed8\u8ba4\u672c\u5730\u56fe";
            boolean bl = false;
            a$a.f(a$a, string4, string5, false, n11, null);
            int n12 = R$id.notice_iv_left;
            int n13 = R$mipmap.ic_notification_top_10;
            remoteViews.setImageViewResource(n12, n13);
            n12 = R$id.notice_iv_right;
            n13 = R$mipmap.ic_notification_search;
            remoteViews.setImageViewResource(n12, n13);
        }
    }

    private final void E() {
        Object object = this.o();
        boolean bl = this.r();
        if (bl) {
            a$a a$a = lg.a.a;
            int n8 = 4;
            String string2 = "ToolbarNo";
            String string3 = "showNotice, \u672c\u5730\u9ed8\u8ba4\u6570\u636e";
            boolean bl2 = false;
            a$a.f(a$a, string2, string3, false, n8, null);
            Object object2 = Result.Companion;
            object2 = d;
            int n9 = b;
            string2 = null;
            object = this.q((Pair)object, null);
            object = ((NotificationCompat$m)object).c();
            ((NotificationManager)object2).notify(n9, (Notification)object);
            object = Unit.a;
            try {
                Result.constructor-impl(object);
            }
            catch (Throwable throwable) {
                object2 = Result.Companion;
                Object object3 = ResultKt.a(throwable);
                Result.constructor-impl(object3);
            }
            this.A();
        } else {
            Object object4 = lg.a.a;
            int n10 = 4;
            boolean bl3 = false;
            String string4 = "ToolbarNo";
            String string5 = "showNotice, \u914d\u7f6e\u6570\u636e\uff0c\u52a0\u8f7d\u56fe\u7247";
            Object var6_12 = null;
            a$a.f((a$a)object4, string4, string5, false, n10, null);
            object4 = new b((Pair)object);
            this.u((Pair)object, (Function2)object4);
        }
    }

    private static final Unit F(Pair object, Bitmap object2, Bitmap bitmap2) {
        Pair pair;
        int n8;
        Object object3 = lg.a.a;
        int n9 = 0;
        Object object4 = null;
        int n10 = 1;
        if (object2 != null) {
            n8 = n10;
        } else {
            n8 = 0;
            pair = null;
        }
        if (bitmap2 != null) {
            n9 = n10;
        }
        CharSequence charSequence = new StringBuilder();
        String string2 = "showNotice, \u52a0\u8f7d\u56fe\u7247\u6210\u529f\uff0c ";
        charSequence.append(string2);
        charSequence.append(n8 != 0);
        charSequence.append(",  ");
        charSequence.append(n9 != 0);
        charSequence = charSequence.toString();
        int n11 = 4;
        object4 = "ToolbarNo";
        n8 = 0;
        pair = null;
        a$a.f((a$a)object3, (String)object4, (String)charSequence, false, n11, null);
        object3 = a;
        object4 = Result.Companion;
        object4 = d;
        n10 = b;
        pair = new Pair(object2, bitmap2);
        object = super.q((Pair)object, pair);
        object = ((NotificationCompat$m)object).c();
        ((NotificationManager)object4).notify(n10, (Notification)object);
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            Object object5 = ResultKt.a(throwable);
            Result.constructor-impl(object5);
        }
        a.A();
        return Unit.a;
    }

    public static /* synthetic */ Unit a(boolean bl) {
        return ToolbarNotificationUtils.x(bl);
    }

    public static /* synthetic */ Unit b(Pair pair, Bitmap bitmap2, Bitmap bitmap3) {
        return ToolbarNotificationUtils.F(pair, bitmap2, bitmap3);
    }

    public static final /* synthetic */ boolean c(ToolbarNotificationUtils toolbarNotificationUtils, int n8) {
        return toolbarNotificationUtils.s(n8);
    }

    public static final /* synthetic */ Object d(ToolbarNotificationUtils toolbarNotificationUtils, String string2, Continuation continuation) {
        return toolbarNotificationUtils.t(string2, continuation);
    }

    public static final /* synthetic */ void e(ToolbarNotificationUtils toolbarNotificationUtils, ToolbarNoticeConfig toolbarNoticeConfig) {
        toolbarNotificationUtils.w(toolbarNoticeConfig);
    }

    public static final /* synthetic */ void f(boolean bl) {
        f = bl;
    }

    public static final /* synthetic */ void g(ToolbarNoticeConfig toolbarNoticeConfig) {
        e = toolbarNoticeConfig;
    }

    /*
     * WARNING - void declaration
     */
    private final void h(RemoteViews remoteViews, boolean bl) {
        void var2_5;
        Resources resources = ((Context)Utils.a()).getResources();
        int n8 = bl ? R$color.white : R$color.gray_light_70;
        int n9 = resources.getColor(n8);
        n8 = R$id.notice_tv_left;
        remoteViews.setTextColor(n8, n9);
        n8 = R$id.notice_tv_right;
        remoteViews.setTextColor(n8, n9);
        if (bl) {
            int n10 = R$drawable.shape_toolbar_btn_bg_dark;
        } else {
            int n11 = R$drawable.shape_toolbar_btn_bg_light;
        }
        n8 = R$id.notice_ll_left;
        String string2 = "setBackgroundResource";
        remoteViews.setInt(n8, string2, (int)var2_5);
        n8 = R$id.notice_ll_right;
        remoteViews.setInt(n8, string2, (int)var2_5);
        int n12 = R$id.notice_iv_left;
        String string3 = "setColorFilter";
        remoteViews.setInt(n12, string3, n9);
        int n13 = R$id.notice_iv_right;
        remoteViews.setInt(n13, string3, n9);
    }

    private final boolean j(long l8, int n8) {
        long l9 = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(l8);
        boolean bl = false;
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.add(5, n8);
        long l10 = calendar.getTimeInMillis();
        a$a a$a = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("isNeedShowNotice, currentTimeMillis:");
        charSequence.append(l9);
        charSequence.append(", daysAgo:");
        charSequence.append(l10);
        charSequence = charSequence.toString();
        String string2 = "ToolbarNo";
        boolean bl2 = true;
        a$a.c(string2, (String)charSequence, bl2);
        long l11 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
        if (l11 > 0) {
            bl = bl2;
        }
        return bl;
    }

    private final int l() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        n8 = n8 >= n9 ? 0x4000000 : 0x8000000;
        return n8;
    }

    /*
     * Unable to fully structure code
     */
    private final PendingIntent m(String var1_1, String var2_2) {
        var3_3 = new Object[]{};
        var4_4 = IPushProvider.class;
        if ((var3_3 = (IPushProvider)TheRouter.d(var4_4, (Object[])var3_3)) == null) ** GOTO lbl-1000
        var4_4 = Utils.a();
        var5_5 = "getApp(...)";
        Intrinsics.g(var4_4, var5_5);
        var3_3 = var3_3.a((Context)var4_4);
        if (var3_3 != null) {
            var6_6 = ToolbarNotificationUtils.b;
            var5_5 = String.valueOf(var6_6);
            var3_3.putExtra("notification_id", var5_5);
            var3_3.putExtra("msg_source", "push");
            var5_5 = PushMsgType.TOP10_PUSH.getType();
            var7_7 = "msg_type";
            var3_3.putExtra(var7_7, var5_5);
            var5_5 = "msg_id";
            var4_4 = String.valueOf(var6_6);
            var3_3.putExtra(var5_5, (String)var4_4);
            var4_4 = "extra_toolbar_notice_name";
            var3_3.putExtra((String)var4_4, var2_2);
            var3_3.addFlags(0x24000000);
            var1_1 = Uri.parse((String)var1_1);
            var3_3.setData((Uri)var1_1);
            var8_8 = Build.VERSION.SDK_INT;
            var9_9 = 24;
            if (var8_8 >= var9_9) {
                var8_8 = 0x10000000;
                var3_3.addFlags(var8_8);
            }
        } else lbl-1000:
        // 2 sources

        {
            var3_3 = null;
        }
        var1_1 = Utils.a();
        var9_9 = this.l();
        var1_1 = PendingIntent.getActivity((Context)var1_1, 0, (Intent)var3_3, var9_9);
        Intrinsics.g(var1_1, "getActivity(...)");
        return var1_1;
    }

    private final int n() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        n8 = n8 < n9 ? R$layout.layout_ongoing_notification : R$layout.layout_ongoing_notification_expend_s;
        return n8;
    }

    private final Pair o() {
        Object object;
        boolean bl = this.r();
        boolean bl2 = true;
        if (bl) {
            ToolbarNoticeItem toolbarNoticeItem;
            Object object2 = NoticeIntentType.TOP_10;
            String string2 = this.k((NoticeIntentType)((Object)object2));
            int n8 = 3;
            object2 = toolbarNoticeItem;
            toolbarNoticeItem = new ToolbarNoticeItem(null, null, string2, n8, null);
            toolbarNoticeItem.setDefault(bl2);
            NoticeIntentType noticeIntentType = NoticeIntentType.SEARCH;
            String string3 = this.k(noticeIntentType);
            int n9 = 3;
            object2 = new ToolbarNoticeItem(null, null, string3, n9, null);
            ((ToolbarNoticeItem)object2).setDefault(bl2);
            object = new Pair(toolbarNoticeItem, object2);
        } else {
            Object object3 = e;
            Intrinsics.e(object3);
            object3 = ((ToolbarNoticeConfig)object3).getList();
            Intrinsics.e(object3);
            object3 = (ToolbarNoticeItem)object3.get(0);
            Object object4 = e;
            Intrinsics.e(object4);
            object4 = ((ToolbarNoticeConfig)object4).getList();
            Intrinsics.e(object4);
            object = (ToolbarNoticeItem)object4.get(bl2 ? 1 : 0);
            object = object4 = new Pair(object3, object);
        }
        return object;
    }

    private final int p() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 31;
        n8 = n8 < n9 ? R$layout.layout_ongoing_notification : R$layout.layout_ongoing_notification_s;
        return n8;
    }

    /*
     * WARNING - void declaration
     */
    private final NotificationCompat$m q(Pair object, Pair object2) {
        void var4_7;
        Configuration configuration = ((Context)Utils.a()).getResources().getConfiguration();
        int bl = configuration.uiMode & 0x30;
        int n8 = 32;
        boolean bl2 = true;
        if (bl == n8) {
            boolean bl3 = bl2;
        } else {
            boolean bl4 = false;
            configuration = null;
        }
        Object object3 = ((Context)Utils.a()).getPackageName();
        int n9 = this.p();
        RemoteViews remoteViews = new RemoteViews((String)object3, n9);
        object3 = a;
        super.C(remoteViews, (Pair)object);
        super.D(remoteViews, (Pair)object2);
        super.B(remoteViews, (Pair)object);
        n9 = Build.VERSION.SDK_INT;
        int n10 = 31;
        if (n9 >= n10) {
            super.h(remoteViews, (boolean)var4_7);
        }
        String string2 = ((Context)Utils.a()).getPackageName();
        int n11 = this.n();
        RemoteViews remoteViews2 = new RemoteViews(string2, n11);
        super.C(remoteViews2, (Pair)object);
        super.D(remoteViews2, (Pair)object2);
        super.B(remoteViews2, (Pair)object);
        if (n9 >= n10) {
            super.h(remoteViews2, (boolean)var4_7);
        }
        object2 = Utils.a();
        object = new NotificationCompat$m((Context)object2, "mbx_tool_notice");
        int n12 = R$drawable.push_small_logo;
        object = ((NotificationCompat$m)object).J(n12).s(remoteViews);
        object2 = NoticeIntentType.CONTENT;
        object2 = this.k((NoticeIntentType)((Object)object2));
        object2 = this.m((String)object2, "content");
        object = ((NotificationCompat$m)object).o((PendingIntent)object2).E(bl2).l(false).F(bl2).r(remoteViews2);
        Intrinsics.g(object, "setCustomBigContentView(...)");
        return object;
    }

    private final boolean r() {
        boolean bl;
        block6: {
            block5: {
                int n8;
                Object object = e;
                if (object == null) break block5;
                bl = false;
                if (object != null && (object = ((ToolbarNoticeConfig)object).getList()) != null) {
                    n8 = object.size();
                } else {
                    n8 = 0;
                    object = null;
                }
                int n9 = 2;
                if (n8 >= n9) break block6;
            }
            bl = true;
        }
        return bl;
    }

    private final boolean s(int n8) {
        long l8;
        boolean bl;
        String string2;
        Object object = l.a;
        boolean n9 = ((l)object).q();
        StringBuilder stringBuilder = null;
        if (!n9) {
            a$a.f(lg.a.a, "ToolbarNo", "isNeedShowNotice,\u5f53\u524d\u5728\u524d\u53f0\uff0c\u65e0\u9700\u5904\u7406", false, 4, null);
            return false;
        }
        object = com.transsion.baselib.report.launch.b.a;
        Object object2 = ((com.transsion.baselib.report.launch.b)object).b();
        boolean bl2 = ((MMKV)object2).getBoolean(string2 = "k_is_show_ongoing_tool_notice", bl = true);
        if (!bl2) {
            a$a.f(lg.a.a, "ToolbarNo", "isNeedShowNotice,\u8bbe\u7f6e\u9875\u5df2\u4e3b\u52a8\u5173\u95ed", false, 4, null);
            return false;
        }
        object = ((com.transsion.baselib.report.launch.b)object).b();
        object2 = "k_last_open_time";
        string2 = "";
        long l9 = (object = ((MMKV)object).getString((String)object2, string2)) != null && (object = StringsKt.x((String)object)) != null ? (Long)object : l8;
        long l10 = l9 - (l8 = 0L);
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            boolean bl3 = this.j(l9, n8);
            object2 = " ";
            string2 = ", ";
            String string3 = ", appOpenTime:";
            String string4 = "ToolbarNo";
            if (bl3) {
                object = lg.a.a;
                long l12 = System.currentTimeMillis();
                stringBuilder = new StringBuilder();
                stringBuilder.append("isNeedShowNotice, true currentDayKey:");
                stringBuilder.append(l12);
                stringBuilder.append(string3);
                stringBuilder.append(l9);
                stringBuilder.append(string2);
                stringBuilder.append(n8);
                stringBuilder.append((String)object2);
                String string5 = stringBuilder.toString();
                ((a$a)object).c(string4, string5, bl);
                return bl;
            }
            object = lg.a.a;
            long l13 = System.currentTimeMillis();
            StringBuilder stringBuilder2 = new StringBuilder();
            String string6 = "isNeedShowNotice, false currentDayKey:";
            stringBuilder2.append(string6);
            stringBuilder2.append(l13);
            stringBuilder2.append(string3);
            stringBuilder2.append(l9);
            stringBuilder2.append(string2);
            stringBuilder2.append(n8);
            stringBuilder2.append((String)object2);
            String string7 = stringBuilder2.toString();
            ((a$a)object).c(string4, string7, bl);
        }
        return false;
    }

    private final Object t(String string2, Continuation continuation) {
        int n8 = a0.a(20.0f);
        ToolbarNotificationUtils$loadImageAsBitmap$2 toolbarNotificationUtils$loadImageAsBitmap$2 = new ToolbarNotificationUtils$loadImageAsBitmap$2(string2, n8, null);
        return TimeoutKt.c(5000L, toolbarNotificationUtils$loadImageAsBitmap$2, continuation);
    }

    private final void u(Pair pair, Function2 function2) {
        n0 n02 = o0.a(y0.c());
        ToolbarNotificationUtils$loadImages$1 toolbarNotificationUtils$loadImages$1 = new ToolbarNotificationUtils$loadImages$1(function2, pair, null);
        i.d(n02, null, null, toolbarNotificationUtils$loadImages$1, 3, null);
    }

    private final void w(ToolbarNoticeConfig toolbarNoticeConfig) {
        int n8;
        int n9;
        if (toolbarNoticeConfig == null) {
            return;
        }
        Collection collection = toolbarNoticeConfig.getList();
        if (collection != null && (n9 = collection.isEmpty()) == 0 && (n9 = (collection = toolbarNoticeConfig.getList()).size()) >= (n8 = 2)) {
            float f9 = 20.0f;
            n9 = a0.a(f9);
            Object object = toolbarNoticeConfig.getList();
            Iterator iterator = object.iterator();
            while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                boolean bl;
                object = (ToolbarNoticeItem)iterator.next();
                String string2 = ((ToolbarNoticeItem)object).getCover();
                if (string2 == null || (bl = (object = c).containsKey(string2))) continue;
                Object object2 = lg.a.a;
                Object object3 = new StringBuilder();
                String string3 = "preloadImage, url :";
                ((StringBuilder)object3).append(string3);
                ((StringBuilder)object3).append(string2);
                String string4 = ((StringBuilder)object3).toString();
                int n10 = 4;
                String string5 = "ToolbarNo";
                a$a.f((a$a)object2, string5, string4, false, n10, null);
                object.put(string2, "");
                object2 = ej.f.a;
                int n11 = 4;
                boolean bl2 = true;
                object = object2;
                object3 = string2;
                object = f$a.e((f$a)object2, string2, n9, false, bl2, n11, null);
                object3 = new a();
                ((f$a)object2).i((String)object, string2, n9, (Function1)object3);
            }
        }
    }

    private static final Unit x(boolean bl) {
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("preloadImage, result:");
        stringBuilder.append(bl);
        String string2 = stringBuilder.toString();
        a$a.v(a$a, "ToolbarNo", string2, false, 4, null);
        return Unit.a;
    }

    private final void z(String string2) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("name", string2);
        hj.i.a.p("toolbar_notice", linkedHashMap);
    }

    public final void G() {
        Object object = ye.c.a;
        Object object2 = Utils.a();
        Object object3 = "getApp(...)";
        Intrinsics.g(object2, (String)object3);
        boolean bl = ((c)object).b((Context)object2);
        if (!bl) {
            a$a.f(lg.a.a, "ToolbarNo", "showToolbarNotification \u6ca1\u6709\u901a\u77e5\u6743\u9650", false, 4, null);
            return;
        }
        bl = f;
        if (!bl) {
            a$a.f(lg.a.a, "ToolbarNo", "showToolbarNotification\uff0c\u5f53\u524d\u4e0d\u9700\u8981\u5c55\u793a\u901a\u77e5", false, 4, null);
            return;
        }
        object = Result.Companion;
        object = d;
        int n8 = b;
        ((NotificationManager)object).cancel(n8);
        this.E();
        object3 = lg.a.a;
        String string2 = "ToolbarNo";
        String string3 = "showToolbarNotification";
        int n9 = 4;
        int n10 = 0;
        a$a.f((a$a)object3, string2, string3, false, n9, null);
        object = Unit.a;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            object2 = lg.a.a;
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("showToolbarNotification error:");
            ((StringBuilder)object3).append(object);
            string2 = ((StringBuilder)object3).toString();
            n10 = 4;
            n9 = 0;
            object3 = "ToolbarNo";
            string3 = null;
            a$a.l((a$a)object2, (String)object3, string2, false, n10, null);
        }
    }

    public final void i() {
        n0 n02 = o0.a(y0.b());
        ToolbarNotificationUtils$checkNotice$1 toolbarNotificationUtils$checkNotice$1 = new ToolbarNotificationUtils$checkNotice$1(null);
        i.d(n02, null, null, toolbarNotificationUtils$checkNotice$1, 3, null);
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final String k(NoticeIntentType object) {
        void var1_7;
        Intrinsics.h(object, "type");
        int[] nArray = ToolbarNotificationUtils$a.a;
        int n8 = ((Enum)object).ordinal();
        n8 = nArray[n8];
        int n9 = 1;
        if (n8 == n9) return var1_7;
        n9 = 2;
        if (n8 == n9) return var1_7;
        n9 = 3;
        if (n8 == n9) return var1_7;
        n9 = 4;
        if (n8 == n9) {
            return var1_7;
        }
        NoWhenBranchMatchedException noWhenBranchMatchedException = new NoWhenBranchMatchedException();
        throw noWhenBranchMatchedException;
    }

    public final void v(Intent object) {
        String string2;
        if (object != null && (string2 = ((Intent)object).getStringExtra("notification_id")) != null) {
            int n8 = b;
            String string3 = String.valueOf(n8);
            boolean bl = Intrinsics.c(string2, string3);
            if (!bl) {
                return;
            }
            string2 = "extra_toolbar_notice_name";
            if ((object = ((Intent)object).getStringExtra(string2)) == null) {
                return;
            }
            this.z((String)object);
        }
    }

    public final void y() {
        Object object;
        Object object2 = Result.Companion;
        object2 = d;
        int n8 = b;
        ((NotificationManager)object2).cancel(n8);
        object2 = Unit.a;
        try {
            object2 = Result.constructor-impl(object2);
        }
        catch (Throwable throwable) {
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable));
        }
        object2 = Result.exceptionOrNull-impl(object2);
        if (object2 != null) {
            object = lg.a.a;
            CharSequence charSequence = new StringBuilder();
            charSequence.append("removeOngoingToolNotification error:");
            charSequence.append(object2);
            String string2 = charSequence.toString();
            int n9 = 4;
            charSequence = "ToolbarNo";
            a$a.f((a$a)object, (String)charSequence, string2, false, n9, null);
        }
    }
}

