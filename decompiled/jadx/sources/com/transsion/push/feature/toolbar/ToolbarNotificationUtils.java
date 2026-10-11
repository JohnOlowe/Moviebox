package com.transsion.push.feature.toolbar;

import android.app.Application;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.media3.common.util.g0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baselib.report.l;
import com.transsion.baselib.report.launch.b;
import com.transsion.lib.push.R$drawable;
import com.transsion.lib.push.R$id;
import com.transsion.lib.push.R$layout;
import com.transsion.lib.push.R$mipmap;
import com.transsion.lib.push.R$string;
import com.transsion.mpush.core.config.PushMsgSource;
import com.transsion.mpush.core.config.PushMsgType;
import com.transsion.push.api.IPushProvider;
import ej.f;
import hj.i;
import java.util.Calendar;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import m.f;
import org.mvel2.ast.ASTNode;
import ye.c;

/* compiled from: source */
public final class ToolbarNotificationUtils {

    /* renamed from: a  reason: collision with root package name */
    public static final ToolbarNotificationUtils f59710a = new ToolbarNotificationUtils();

    /* renamed from: b  reason: collision with root package name */
    private static final int f59711b = 790343710;

    /* renamed from: c  reason: collision with root package name */
    private static final Map f59712c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    private static final NotificationManager f59713d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static ToolbarNoticeConfig f59714e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static boolean f59715f;

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f59716a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.transsion.push.feature.toolbar.NoticeIntentType[] r0 = com.transsion.push.feature.toolbar.NoticeIntentType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.push.feature.toolbar.NoticeIntentType r1 = com.transsion.push.feature.toolbar.NoticeIntentType.SEARCH     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.push.feature.toolbar.NoticeIntentType r1 = com.transsion.push.feature.toolbar.NoticeIntentType.TOP_10     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.push.feature.toolbar.NoticeIntentType r1 = com.transsion.push.feature.toolbar.NoticeIntentType.SETTING     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.transsion.push.feature.toolbar.NoticeIntentType r1 = com.transsion.push.feature.toolbar.NoticeIntentType.CONTENT     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f59716a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.push.feature.toolbar.ToolbarNotificationUtils.a.<clinit>():void");
        }
    }

    static {
        Object systemService = Utils.a().getSystemService("notification");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        f59713d = notificationManager;
        if (Build.VERSION.SDK_INT >= 26) {
            g0.a();
            notificationManager.createNotificationChannel(f.a("mbx_tool_notice", Utils.a().getString(R$string.tool_notice_name), 2));
        }
    }

    private ToolbarNotificationUtils() {
    }

    private final void A() {
        i.f61672a.D("toolbar_notice", new LinkedHashMap());
    }

    private final void B(RemoteViews remoteViews, Pair pair) {
        if (((ToolbarNoticeItem) pair.getFirst()).isDefault()) {
            a.C0299a.f(lg.a.f27369a, "ToolbarNo", "setButtonText 默认本地文案", false, 4, (Object) null);
            remoteViews.setTextViewText(R$id.notice_tv_left, Utils.a().getString(R$string.tool_notice_top_10));
            remoteViews.setTextViewText(R$id.notice_tv_right, Utils.a().getString(R$string.tool_notice_search));
            return;
        }
        a.C0299a.f(lg.a.f27369a, "ToolbarNo", "setButtonText 配置文案", false, 4, (Object) null);
        String text = ((ToolbarNoticeItem) pair.getFirst()).getText();
        if (text != null) {
            remoteViews.setTextViewText(R$id.notice_tv_left, text);
        }
        String text2 = ((ToolbarNoticeItem) pair.getSecond()).getText();
        if (text2 != null) {
            remoteViews.setTextViewText(R$id.notice_tv_right, text2);
        }
    }

    private final void C(RemoteViews remoteViews, Pair pair) {
        int i11 = R$id.notice_ll_left;
        String deeplink = ((ToolbarNoticeItem) pair.getFirst()).getDeeplink();
        if (deeplink == null) {
            deeplink = k(NoticeIntentType.TOP_10);
        }
        remoteViews.setOnClickPendingIntent(i11, m(deeplink, TtmlNode.LEFT));
        int i12 = R$id.notice_ll_right;
        String deeplink2 = ((ToolbarNoticeItem) pair.getSecond()).getDeeplink();
        if (deeplink2 == null) {
            deeplink2 = k(NoticeIntentType.SEARCH);
        }
        remoteViews.setOnClickPendingIntent(i12, m(deeplink2, TtmlNode.RIGHT));
        remoteViews.setOnClickPendingIntent(R$id.notice_v_setting, m(k(NoticeIntentType.SETTING), "setting"));
    }

    private final void D(RemoteViews remoteViews, Pair pair) {
        if (pair != null) {
            a.C0299a.f(lg.a.f27369a, "ToolbarNo", "setIconCover 配置图", false, 4, (Object) null);
            Bitmap bitmap = (Bitmap) pair.getFirst();
            if (bitmap != null) {
                remoteViews.setImageViewBitmap(R$id.notice_iv_left, bitmap);
            }
            Bitmap bitmap2 = (Bitmap) pair.getSecond();
            if (bitmap2 != null) {
                remoteViews.setImageViewBitmap(R$id.notice_iv_right, bitmap2);
                return;
            }
            return;
        }
        a.C0299a.f(lg.a.f27369a, "ToolbarNo", "setIconCover 默认本地图", false, 4, (Object) null);
        remoteViews.setImageViewResource(R$id.notice_iv_left, R$mipmap.ic_notification_top_10);
        remoteViews.setImageViewResource(R$id.notice_iv_right, R$mipmap.ic_notification_search);
    }

    private final void E() {
        Pair o11 = o();
        if (r()) {
            a.C0299a.f(lg.a.f27369a, "ToolbarNo", "showNotice, 本地默认数据", false, 4, (Object) null);
            try {
                Result.Companion companion = Result.Companion;
                f59713d.notify(f59711b, q(o11, (Pair) null).c());
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
            A();
            return;
        }
        a.C0299a.f(lg.a.f27369a, "ToolbarNo", "showNotice, 配置数据，加载图片", false, 4, (Object) null);
        u(o11, new b(o11));
    }

    /* access modifiers changed from: private */
    public static final Unit F(Pair pair, Bitmap bitmap, Bitmap bitmap2) {
        boolean z10;
        a.C0299a aVar = lg.a.f27369a;
        boolean z11 = false;
        if (bitmap != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (bitmap2 != null) {
            z11 = true;
        }
        a.C0299a.f(aVar, "ToolbarNo", "showNotice, 加载图片成功， " + z10 + ",  " + z11, false, 4, (Object) null);
        ToolbarNotificationUtils toolbarNotificationUtils = f59710a;
        try {
            Result.Companion companion = Result.Companion;
            f59713d.notify(f59711b, toolbarNotificationUtils.q(pair, new Pair(bitmap, bitmap2)).c());
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        f59710a.A();
        return Unit.f74408a;
    }

    private final void h(RemoteViews remoteViews, boolean z10) {
        int i11;
        int i12;
        Resources resources = Utils.a().getResources();
        if (z10) {
            i11 = R$color.white;
        } else {
            i11 = R$color.gray_light_70;
        }
        int color = resources.getColor(i11);
        remoteViews.setTextColor(R$id.notice_tv_left, color);
        remoteViews.setTextColor(R$id.notice_tv_right, color);
        if (z10) {
            i12 = R$drawable.shape_toolbar_btn_bg_dark;
        } else {
            i12 = R$drawable.shape_toolbar_btn_bg_light;
        }
        remoteViews.setInt(R$id.notice_ll_left, "setBackgroundResource", i12);
        remoteViews.setInt(R$id.notice_ll_right, "setBackgroundResource", i12);
        remoteViews.setInt(R$id.notice_iv_left, "setColorFilter", color);
        remoteViews.setInt(R$id.notice_iv_right, "setColorFilter", color);
    }

    private final boolean j(long j11, int i11) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j11);
        instance.set(11, 0);
        instance.set(12, 0);
        instance.set(13, 0);
        instance.set(14, 0);
        instance.add(5, i11);
        long timeInMillis = instance.getTimeInMillis();
        a.C0299a aVar = lg.a.f27369a;
        aVar.c("ToolbarNo", "isNeedShowNotice, currentTimeMillis:" + currentTimeMillis + ", daysAgo:" + timeInMillis, true);
        if (currentTimeMillis > timeInMillis) {
            return true;
        }
        return false;
    }

    private final int l() {
        if (Build.VERSION.SDK_INT >= 31) {
            return 67108864;
        }
        return ASTNode.NOJIT;
    }

    private final PendingIntent m(String str, String str2) {
        Intent intent;
        IPushProvider iPushProvider = (IPushProvider) TheRouter.d(IPushProvider.class, new Object[0]);
        if (iPushProvider != null) {
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            intent = iPushProvider.a(a11);
            if (intent != null) {
                int i11 = f59711b;
                intent.putExtra("notification_id", String.valueOf(i11));
                intent.putExtra("msg_source", PushMsgSource.SOURCE_PUSH);
                intent.putExtra("msg_type", PushMsgType.TOP10_PUSH.getType());
                intent.putExtra("msg_id", String.valueOf(i11));
                intent.putExtra("extra_toolbar_notice_name", str2);
                intent.addFlags(603979776);
                intent.setData(Uri.parse(str));
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.addFlags(ASTNode.DEOP);
                }
                PendingIntent activity = PendingIntent.getActivity(Utils.a(), 0, intent, l());
                Intrinsics.g(activity, "getActivity(...)");
                return activity;
            }
        }
        intent = null;
        PendingIntent activity2 = PendingIntent.getActivity(Utils.a(), 0, intent, l());
        Intrinsics.g(activity2, "getActivity(...)");
        return activity2;
    }

    private final int n() {
        if (Build.VERSION.SDK_INT < 31) {
            return R$layout.layout_ongoing_notification;
        }
        return R$layout.layout_ongoing_notification_expend_s;
    }

    private final Pair o() {
        if (r()) {
            ToolbarNoticeItem toolbarNoticeItem = new ToolbarNoticeItem((String) null, (String) null, k(NoticeIntentType.TOP_10), 3, (DefaultConstructorMarker) null);
            toolbarNoticeItem.setDefault(true);
            ToolbarNoticeItem toolbarNoticeItem2 = new ToolbarNoticeItem((String) null, (String) null, k(NoticeIntentType.SEARCH), 3, (DefaultConstructorMarker) null);
            toolbarNoticeItem2.setDefault(true);
            return new Pair(toolbarNoticeItem, toolbarNoticeItem2);
        }
        ToolbarNoticeConfig toolbarNoticeConfig = f59714e;
        Intrinsics.e(toolbarNoticeConfig);
        List<ToolbarNoticeItem> list = toolbarNoticeConfig.getList();
        Intrinsics.e(list);
        ToolbarNoticeConfig toolbarNoticeConfig2 = f59714e;
        Intrinsics.e(toolbarNoticeConfig2);
        List<ToolbarNoticeItem> list2 = toolbarNoticeConfig2.getList();
        Intrinsics.e(list2);
        return new Pair(list.get(0), list2.get(1));
    }

    private final int p() {
        if (Build.VERSION.SDK_INT < 31) {
            return R$layout.layout_ongoing_notification;
        }
        return R$layout.layout_ongoing_notification_s;
    }

    private final NotificationCompat.m q(Pair pair, Pair pair2) {
        boolean z10;
        if ((Utils.a().getResources().getConfiguration().uiMode & 48) == 32) {
            z10 = true;
        } else {
            z10 = false;
        }
        RemoteViews remoteViews = new RemoteViews(Utils.a().getPackageName(), p());
        ToolbarNotificationUtils toolbarNotificationUtils = f59710a;
        toolbarNotificationUtils.C(remoteViews, pair);
        toolbarNotificationUtils.D(remoteViews, pair2);
        toolbarNotificationUtils.B(remoteViews, pair);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            toolbarNotificationUtils.h(remoteViews, z10);
        }
        RemoteViews remoteViews2 = new RemoteViews(Utils.a().getPackageName(), n());
        toolbarNotificationUtils.C(remoteViews2, pair);
        toolbarNotificationUtils.D(remoteViews2, pair2);
        toolbarNotificationUtils.B(remoteViews2, pair);
        if (i11 >= 31) {
            toolbarNotificationUtils.h(remoteViews2, z10);
        }
        NotificationCompat.m r11 = new NotificationCompat.m(Utils.a(), "mbx_tool_notice").J(R$drawable.push_small_logo).s(remoteViews).o(m(k(NoticeIntentType.CONTENT), "content")).E(true).l(false).F(true).r(remoteViews2);
        Intrinsics.g(r11, "setCustomBigContentView(...)");
        return r11;
    }

    private final boolean r() {
        int i11;
        List<ToolbarNoticeItem> list;
        ToolbarNoticeConfig toolbarNoticeConfig = f59714e;
        if (toolbarNoticeConfig != null) {
            if (toolbarNoticeConfig == null || (list = toolbarNoticeConfig.getList()) == null) {
                i11 = 0;
            } else {
                i11 = list.size();
            }
            if (i11 < 2) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public final boolean s(int i11) {
        long j11;
        Long x10;
        if (!l.f1671a.q()) {
            a.C0299a.f(lg.a.f27369a, "ToolbarNo", "isNeedShowNotice,当前在前台，无需处理", false, 4, (Object) null);
            return false;
        }
        b bVar = b.f1681a;
        if (!bVar.b().getBoolean("k_is_show_ongoing_tool_notice", true)) {
            a.C0299a.f(lg.a.f27369a, "ToolbarNo", "isNeedShowNotice,设置页已主动关闭", false, 4, (Object) null);
            return false;
        }
        String string = bVar.b().getString("k_last_open_time", "");
        if (string == null || (x10 = StringsKt.x(string)) == null) {
            j11 = 0;
        } else {
            j11 = x10.longValue();
        }
        if (j11 > 0) {
            if (j(j11, i11)) {
                lg.a.f27369a.c("ToolbarNo", "isNeedShowNotice, true currentDayKey:" + System.currentTimeMillis() + ", appOpenTime:" + j11 + ", " + i11 + " ", true);
                return true;
            }
            lg.a.f27369a.c("ToolbarNo", "isNeedShowNotice, false currentDayKey:" + System.currentTimeMillis() + ", appOpenTime:" + j11 + ", " + i11 + " ", true);
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final Object t(String str, Continuation continuation) {
        return TimeoutKt.c(5000, new ToolbarNotificationUtils$loadImageAsBitmap$2(str, a0.a(20.0f), (Continuation<? super ToolbarNotificationUtils$loadImageAsBitmap$2>) null), continuation);
    }

    private final void u(Pair pair, Function2 function2) {
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new ToolbarNotificationUtils$loadImages$1(function2, pair, (Continuation<? super ToolbarNotificationUtils$loadImages$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void w(ToolbarNoticeConfig toolbarNoticeConfig) {
        Collection list;
        if (toolbarNoticeConfig != null && (list = toolbarNoticeConfig.getList()) != null && !list.isEmpty() && toolbarNoticeConfig.getList().size() >= 2) {
            int a11 = a0.a(20.0f);
            for (ToolbarNoticeItem cover : toolbarNoticeConfig.getList()) {
                String cover2 = cover.getCover();
                if (cover2 != null) {
                    Map map = f59712c;
                    if (!map.containsKey(cover2)) {
                        a.C0299a aVar = lg.a.f27369a;
                        a.C0299a.f(aVar, "ToolbarNo", "preloadImage, url :" + cover2, false, 4, (Object) null);
                        map.put(cover2, "");
                        f.a aVar2 = ej.f.f61182a;
                        aVar2.i(f.a.e(aVar2, cover2, a11, false, true, 4, (Object) null), cover2, a11, new a());
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit x(boolean z10) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.v(aVar, "ToolbarNo", "preloadImage, result:" + z10, false, 4, (Object) null);
        return Unit.f74408a;
    }

    private final void z(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("name", str);
        i.f61672a.p("toolbar_notice", linkedHashMap);
    }

    public final void G() {
        Object obj;
        c cVar = c.f50041a;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        if (!cVar.b(a11)) {
            a.C0299a.f(lg.a.f27369a, "ToolbarNo", "showToolbarNotification 没有通知权限", false, 4, (Object) null);
        } else if (!f59715f) {
            a.C0299a.f(lg.a.f27369a, "ToolbarNo", "showToolbarNotification，当前不需要展示通知", false, 4, (Object) null);
        } else {
            try {
                Result.Companion companion = Result.Companion;
                f59713d.cancel(f59711b);
                E();
                a.C0299a.f(lg.a.f27369a, "ToolbarNo", "showToolbarNotification", false, 4, (Object) null);
                obj = Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Throwable r02 = Result.m4exceptionOrNullimpl(obj);
            if (r02 != null) {
                a.C0299a aVar = lg.a.f27369a;
                a.C0299a.l(aVar, "ToolbarNo", "showToolbarNotification error:" + r02, false, 4, (Object) null);
            }
        }
    }

    public final void i() {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new ToolbarNotificationUtils$checkNotice$1((Continuation<? super ToolbarNotificationUtils$checkNotice$1>) null), 3, (Object) null);
    }

    public final String k(NoticeIntentType noticeIntentType) {
        Intrinsics.h(noticeIntentType, NativeComponentConstants.KEY_COMPONENT_TYPE);
        int i11 = a.f59716a[noticeIntentType.ordinal()];
        if (i11 == 1) {
            return "oneroom://com.community.oneroom?type=/search/activity/search_manager&channel=os_search&type=3";
        }
        if (i11 == 2) {
            return "oneroom://com.community.oneroom?type=/rank/all";
        }
        if (i11 == 3) {
            return "oneroom://com.community.oneroom?type=/profile/setting_notice";
        }
        if (i11 == 4) {
            return "oneroom://com.community.oneroom?type=/main/tab";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void v(Intent intent) {
        String stringExtra;
        String stringExtra2;
        if (intent != null && (stringExtra = intent.getStringExtra("notification_id")) != null && Intrinsics.c(stringExtra, String.valueOf(f59711b)) && (stringExtra2 = intent.getStringExtra("extra_toolbar_notice_name")) != null) {
            z(stringExtra2);
        }
    }

    public final void y() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            f59713d.cancel(f59711b);
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r02 = Result.m4exceptionOrNullimpl(obj);
        if (r02 != null) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "ToolbarNo", "removeOngoingToolNotification error:" + r02, false, 4, (Object) null);
        }
    }
}
