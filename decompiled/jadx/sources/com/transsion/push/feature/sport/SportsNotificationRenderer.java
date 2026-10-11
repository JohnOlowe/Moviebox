package com.transsion.push.feature.sport;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.a0;
import com.transsion.lib.push.R$drawable;
import com.transsion.lib.push.R$id;
import com.transsion.lib.push.R$layout;
import com.transsion.lib.push.R$string;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.renderer.AbsNotificationRenderer;
import com.transsion.mpush.core.utils.c;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class SportsNotificationRenderer extends AbsNotificationRenderer {

    /* renamed from: e  reason: collision with root package name */
    public static final a f59704e = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final ServerMatchListItemData f59705a;

        /* renamed from: b  reason: collision with root package name */
        private final Bitmap f59706b;

        /* renamed from: c  reason: collision with root package name */
        private final Bitmap f59707c;

        public b(ServerMatchListItemData serverMatchListItemData, Bitmap bitmap, Bitmap bitmap2) {
            Intrinsics.h(serverMatchListItemData, "matchData");
            this.f59705a = serverMatchListItemData;
            this.f59706b = bitmap;
            this.f59707c = bitmap2;
        }

        public final ServerMatchListItemData a() {
            return this.f59705a;
        }

        public final Bitmap b() {
            return this.f59706b;
        }

        public final Bitmap c() {
            return this.f59707c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.c(this.f59705a, bVar.f59705a) && Intrinsics.c(this.f59706b, bVar.f59706b) && Intrinsics.c(this.f59707c, bVar.f59707c)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i11;
            int hashCode = this.f59705a.hashCode() * 31;
            Bitmap bitmap = this.f59706b;
            int i12 = 0;
            if (bitmap == null) {
                i11 = 0;
            } else {
                i11 = bitmap.hashCode();
            }
            int i13 = (hashCode + i11) * 31;
            Bitmap bitmap2 = this.f59707c;
            if (bitmap2 != null) {
                i12 = bitmap2.hashCode();
            }
            return i13 + i12;
        }

        public String toString() {
            ServerMatchListItemData serverMatchListItemData = this.f59705a;
            Bitmap bitmap = this.f59706b;
            Bitmap bitmap2 = this.f59707c;
            return "MatchPayload(matchData=" + serverMatchListItemData + ", team1Bitmap=" + bitmap + ", team2Bitmap=" + bitmap2 + ")";
        }
    }

    private final void H(Context context, RemoteViews remoteViews, RemoteViews remoteViews2, b bVar) {
        String str;
        String name;
        ServerMatchListItemData a11 = bVar.a();
        Bitmap b11 = bVar.b();
        Bitmap c11 = bVar.c();
        String string = context.getString(R$string.match_vs);
        Intrinsics.g(string, "getString(...)");
        TeamInfoMatch team1 = a11.getTeam1();
        String str2 = "";
        if (team1 == null || (str = team1.getName()) == null) {
            str = str2;
        }
        TeamInfoMatch team2 = a11.getTeam2();
        if (!(team2 == null || (name = team2.getName()) == null)) {
            str2 = name;
        }
        String str3 = context.getString(R$string.match_vs_notification1) + str + " " + string + " " + str2 + context.getString(R$string.match_vs_notification2);
        if (remoteViews != null) {
            remoteViews.setTextViewText(R$id.notification_title_tv, str3);
        }
        if (remoteViews2 != null) {
            remoteViews2.setTextViewText(R$id.notification_title_tv, str3);
        }
        if (remoteViews2 != null) {
            remoteViews2.setTextViewText(R$id.tv_team1_name, str);
            remoteViews2.setTextViewText(R$id.tv_team2_name, str2);
            remoteViews2.setTextViewText(R$id.match_round, a11.getMatchRound());
            remoteViews2.setTextViewText(R$id.btn_upcoming, I(a11.getStartTime()));
            if (b11 != null) {
                remoteViews2.setImageViewBitmap(R$id.iv_team1_logo, c.h(c.f56514a, b11, (Integer) null, (float) a0.a(1.0f), 0, 10, (Object) null));
            }
            if (c11 != null) {
                remoteViews2.setImageViewBitmap(R$id.iv_team2_logo, c.h(c.f56514a, c11, (Integer) null, (float) a0.a(1.0f), 0, 10, (Object) null));
            }
            remoteViews2.setInt(R$id.match_push_ly, "setBackgroundResource", R$drawable.push_layer_match_push_bg);
        }
    }

    private final String I(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        try {
            String format = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date(Long.parseLong(str)));
            Intrinsics.e(format);
            return format;
        } catch (Exception unused) {
            return "";
        }
    }

    public void D(NotificationCompat.m mVar, LocalPushMessage localPushMessage, Bitmap bitmap) {
        Intrinsics.h(mVar, "builder");
        Intrinsics.h(localPushMessage, "message");
        mVar.q(localPushMessage.getTitle()).p(localPushMessage.getDesc());
    }

    public final void J(Context context, LocalPushMessage localPushMessage, ServerMatchListItemData serverMatchListItemData) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        if (serverMatchListItemData == null) {
            super.show(context, localPushMessage);
        } else {
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SportsNotificationRenderer$show$1(serverMatchListItemData, this, context, localPushMessage, (Continuation<? super SportsNotificationRenderer$show$1>) null), 3, (Object) null);
        }
    }

    public void q(Context context, RemoteViews remoteViews, RemoteViews remoteViews2, LocalPushMessage localPushMessage, Bitmap bitmap, Object obj) {
        Intrinsics.h(context, "context");
        Intrinsics.h(localPushMessage, "message");
        if (obj instanceof b) {
            H(context, remoteViews, remoteViews2, (b) obj);
        }
    }

    /* access modifiers changed from: protected */
    public String t() {
        return "push_sdk_sports_channel";
    }

    /* access modifiers changed from: protected */
    public String u() {
        return "Sports Notification";
    }

    public Integer v(LocalPushMessage localPushMessage) {
        Intrinsics.h(localPushMessage, "message");
        return Integer.valueOf(R$layout.push_notification_normal_small_match);
    }

    public Integer w(LocalPushMessage localPushMessage) {
        Intrinsics.h(localPushMessage, "message");
        return Integer.valueOf(R$layout.push_notification_match_upcoming);
    }
}
