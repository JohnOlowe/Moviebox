/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.sport;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat$m;
import com.blankj.utilcode.util.a0;
import com.transsion.lib.push.R$drawable;
import com.transsion.lib.push.R$id;
import com.transsion.lib.push.R$layout;
import com.transsion.lib.push.R$string;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.renderer.AbsNotificationRenderer;
import com.transsion.mpush.core.utils.c;
import com.transsion.push.feature.sport.ServerMatchListItemData;
import com.transsion.push.feature.sport.SportsNotificationRenderer$a;
import com.transsion.push.feature.sport.SportsNotificationRenderer$b;
import com.transsion.push.feature.sport.SportsNotificationRenderer$show$1;
import com.transsion.push.feature.sport.TeamInfoMatch;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class SportsNotificationRenderer
extends AbsNotificationRenderer {
    public static final SportsNotificationRenderer$a e;

    static {
        SportsNotificationRenderer$a sportsNotificationRenderer$a;
        e = sportsNotificationRenderer$a = new SportsNotificationRenderer$a(null);
    }

    private final void H(Context object, RemoteViews object2, RemoteViews remoteViews, SportsNotificationRenderer$b object3) {
        int n8;
        Object object4;
        ServerMatchListItemData serverMatchListItemData = ((SportsNotificationRenderer$b)object3).a();
        Bitmap bitmap2 = ((SportsNotificationRenderer$b)object3).b();
        object3 = ((SportsNotificationRenderer$b)object3).c();
        int n9 = R$string.match_vs;
        Object object5 = ((Context)object).getString(n9);
        Intrinsics.g(object5, "getString(...)");
        Object object6 = serverMatchListItemData.getTeam1();
        Object object7 = "";
        if (object6 == null || (object6 = ((TeamInfoMatch)object6).getName()) == null) {
            object6 = object7;
        }
        if ((object4 = serverMatchListItemData.getTeam2()) != null && (object4 = ((TeamInfoMatch)object4).getName()) != null) {
            object7 = object4;
        }
        int n10 = R$string.match_vs_notification1;
        object4 = ((Context)object).getString(n10);
        int n11 = R$string.match_vs_notification2;
        object = ((Context)object).getString(n11);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object4);
        stringBuilder.append((String)object6);
        object4 = " ";
        stringBuilder.append((String)object4);
        stringBuilder.append((String)object5);
        stringBuilder.append((String)object4);
        stringBuilder.append((String)object7);
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        if (object2 != null) {
            n9 = R$id.notification_title_tv;
            ((RemoteViews)object2).setTextViewText(n9, (CharSequence)object);
        }
        if (remoteViews != null) {
            n8 = R$id.notification_title_tv;
            remoteViews.setTextViewText(n8, (CharSequence)object);
        }
        if (remoteViews != null) {
            float f9;
            int n12 = R$id.tv_team1_name;
            remoteViews.setTextViewText(n12, (CharSequence)object6);
            n12 = R$id.tv_team2_name;
            remoteViews.setTextViewText(n12, (CharSequence)object7);
            n12 = R$id.match_round;
            object2 = serverMatchListItemData.getMatchRound();
            remoteViews.setTextViewText(n12, (CharSequence)object2);
            object = serverMatchListItemData.getStartTime();
            object = this.I((String)object);
            n8 = R$id.btn_upcoming;
            remoteViews.setTextViewText(n8, (CharSequence)object);
            n12 = 1065353216;
            float f10 = 1.0f;
            if (bitmap2 != null) {
                object5 = c.a;
                n8 = a0.a(f10);
                float f11 = n8;
                n11 = 10;
                f9 = 1.4E-44f;
                object6 = null;
                n10 = 0;
                object4 = null;
                object2 = c.h((c)object5, bitmap2, null, f11, 0, n11, null);
                int n13 = R$id.iv_team1_logo;
                remoteViews.setImageViewBitmap(n13, (Bitmap)object2);
            }
            if (object3 != null) {
                object6 = c.a;
                n12 = a0.a(f10);
                f9 = n12;
                int n14 = 10;
                n10 = 0;
                object4 = null;
                object7 = object3;
                object = c.h((c)object6, (Bitmap)object3, null, f9, 0, n14, null);
                n8 = R$id.iv_team2_logo;
                remoteViews.setImageViewBitmap(n8, (Bitmap)object);
            }
            n12 = R$id.match_push_ly;
            object2 = "setBackgroundResource";
            int n15 = R$drawable.push_layer_match_push_bg;
            remoteViews.setInt(n12, (String)object2, n15);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final String I(String object) {
        String string2 = "";
        if (object == null) return string2;
        int n8 = object.length();
        if (n8 == 0) {
            return string2;
        }
        try {
            long l8 = Long.parseLong((String)object);
            Object object2 = "HH:mm";
            Locale locale = Locale.getDefault();
            object = new SimpleDateFormat((String)object2, locale);
            object2 = new Date(l8);
            object = ((DateFormat)object).format((Date)object2);
            Intrinsics.e(object);
            return object;
        }
        catch (Exception exception) {
            return string2;
        }
    }

    public void D(NotificationCompat$m notificationCompat$m, LocalPushMessage object, Bitmap object2) {
        Intrinsics.h(notificationCompat$m, "builder");
        Intrinsics.h(object, "message");
        object2 = ((LocalPushMessage)object).getTitle();
        notificationCompat$m = notificationCompat$m.q((CharSequence)object2);
        object = ((LocalPushMessage)object).getDesc();
        notificationCompat$m.p((CharSequence)object);
    }

    public final void J(Context context, LocalPushMessage localPushMessage, ServerMatchListItemData serverMatchListItemData) {
        Intrinsics.h(context, "context");
        Object object = "message";
        Intrinsics.h(localPushMessage, (String)object);
        if (serverMatchListItemData == null) {
            super.show(context, localPushMessage);
            return;
        }
        n0 n02 = o0.a(y0.b());
        object = new SportsNotificationRenderer$show$1(serverMatchListItemData, this, context, localPushMessage, null);
        i.d(n02, null, null, (Function2)object, 3, null);
    }

    public void q(Context context, RemoteViews remoteViews, RemoteViews remoteViews2, LocalPushMessage localPushMessage, Bitmap object, Object object2) {
        Intrinsics.h(context, "context");
        object = "message";
        Intrinsics.h(localPushMessage, (String)object);
        boolean bl = object2 instanceof SportsNotificationRenderer$b;
        if (bl) {
            object2 = (SportsNotificationRenderer$b)object2;
            this.H(context, remoteViews, remoteViews2, (SportsNotificationRenderer$b)object2);
        }
    }

    protected String t() {
        return "push_sdk_sports_channel";
    }

    protected String u() {
        return "Sports Notification";
    }

    public Integer v(LocalPushMessage localPushMessage) {
        Intrinsics.h(localPushMessage, "message");
        return R$layout.push_notification_normal_small_match;
    }

    public Integer w(LocalPushMessage localPushMessage) {
        Intrinsics.h(localPushMessage, "message");
        return R$layout.push_notification_match_upcoming;
    }
}

