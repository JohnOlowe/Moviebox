package com.transsion.mbwidget;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import org.mvel2.ast.ASTNode;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/transsion/mbwidget/HotSubjectWidgetProvider;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "Landroid/content/Context;", "context", "", "refreshId", "", "widgetId", "", "e", "(Landroid/content/Context;Ljava/lang/String;I)V", "Landroid/appwidget/AppWidgetManager;", "appWidgetManager", "", "appWidgetIds", "onUpdate", "(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V", "Landroid/content/Intent;", "intent", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "onDeleted", "(Landroid/content/Context;[I)V", "onDisabled", "(Landroid/content/Context;)V", "onEnabled", "a", "Companion", "DeskWidget_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class HotSubjectWidgetProvider extends AppWidgetProvider {

    /* renamed from: a  reason: collision with root package name */
    public static final Companion f55185a = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final List f55186b = CollectionsKt.o(Integer.valueOf(R$id.work_title1), Integer.valueOf(R$id.work_title2), Integer.valueOf(R$id.work_title3));
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final List f55187c = CollectionsKt.o(Integer.valueOf(R$id.work_img1), Integer.valueOf(R$id.work_img2), Integer.valueOf(R$id.work_img3));
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final List f55188d = CollectionsKt.o(Integer.valueOf(R$id.work_root1), Integer.valueOf(R$id.work_root2), Integer.valueOf(R$id.work_root3));
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static final List f55189e = CollectionsKt.o(Integer.valueOf(R$id.work_tag1), Integer.valueOf(R$id.work_tag2), Integer.valueOf(R$id.work_tag3));

    /* compiled from: source */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Removed duplicated region for block: B:35:0x00ae  */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x00fa A[Catch:{ all -> 0x0101 }] */
        /* JADX WARNING: Removed duplicated region for block: B:48:0x011a A[Catch:{ all -> 0x0101 }, RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:52:0x012a A[Catch:{ all -> 0x0101 }] */
        /* JADX WARNING: Removed duplicated region for block: B:64:0x0194 A[Catch:{ all -> 0x0101 }] */
        /* JADX WARNING: Removed duplicated region for block: B:68:0x01af  */
        /* JADX WARNING: Removed duplicated region for block: B:73:0x0200 A[SYNTHETIC, Splitter:B:73:0x0200] */
        /* JADX WARNING: Removed duplicated region for block: B:76:0x0225 A[Catch:{ all -> 0x0101 }, RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:77:0x0226 A[Catch:{ all -> 0x0101 }] */
        /* JADX WARNING: Removed duplicated region for block: B:82:0x0267  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0030  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object c(android.content.Context r19, android.widget.RemoteViews r20, int r21, java.lang.String r22, kotlin.coroutines.Continuation r23) {
            /*
                r18 = this;
                r0 = r19
                r1 = r20
                r2 = r23
                boolean r3 = r2 instanceof com.transsion.mbwidget.HotSubjectWidgetProvider$Companion$bindList$1
                if (r3 == 0) goto L_0x001b
                r3 = r2
                com.transsion.mbwidget.HotSubjectWidgetProvider$Companion$bindList$1 r3 = (com.transsion.mbwidget.HotSubjectWidgetProvider$Companion$bindList$1) r3
                int r4 = r3.label
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                r6 = r4 & r5
                if (r6 == 0) goto L_0x001b
                int r4 = r4 - r5
                r3.label = r4
                r4 = r18
                goto L_0x0022
            L_0x001b:
                com.transsion.mbwidget.HotSubjectWidgetProvider$Companion$bindList$1 r3 = new com.transsion.mbwidget.HotSubjectWidgetProvider$Companion$bindList$1
                r4 = r18
                r3.<init>(r4, r2)
            L_0x0022:
                java.lang.Object r2 = r3.result
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r6 = r3.label
                r7 = 4
                r8 = 3
                r9 = 2
                r10 = 1
                if (r6 == 0) goto L_0x00ae
                if (r6 == r10) goto L_0x0096
                if (r6 == r9) goto L_0x007a
                if (r6 == r8) goto L_0x0059
                if (r6 != r7) goto L_0x0051
                int r0 = r3.I$0
                java.lang.Object r1 = r3.L$2
                com.transsion.baselib.db.video.VideoDetailPlayBean r1 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r1
                java.lang.Object r5 = r3.L$1
                android.widget.RemoteViews r5 = (android.widget.RemoteViews) r5
                java.lang.Object r3 = r3.L$0
                android.content.Context r3 = (android.content.Context) r3
                kotlin.ResultKt.b(r2)     // Catch:{ all -> 0x004d }
                r6 = r1
                r1 = r5
                goto L_0x0227
            L_0x004d:
                r0 = move-exception
                r1 = r5
                goto L_0x0257
            L_0x0051:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L_0x0059:
                int r0 = r3.I$1
                int r1 = r3.I$0
                java.lang.Object r6 = r3.L$4
                com.transsion.moviedetailapi.bean.Subject r6 = (com.transsion.moviedetailapi.bean.Subject) r6
                java.lang.Object r11 = r3.L$3
                java.util.Iterator r11 = (java.util.Iterator) r11
                java.lang.Object r12 = r3.L$2
                com.transsion.baselib.db.video.VideoDetailPlayBean r12 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r12
                java.lang.Object r13 = r3.L$1
                android.widget.RemoteViews r13 = (android.widget.RemoteViews) r13
                java.lang.Object r14 = r3.L$0
                android.content.Context r14 = (android.content.Context) r14
                kotlin.ResultKt.b(r2)     // Catch:{ all -> 0x0076 }
                goto L_0x01b7
            L_0x0076:
                r0 = move-exception
                r1 = r13
                goto L_0x0257
            L_0x007a:
                int r0 = r3.I$0
                java.lang.Object r1 = r3.L$2
                com.transsion.baselib.db.video.VideoDetailPlayBean r1 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r1
                java.lang.Object r6 = r3.L$1
                android.widget.RemoteViews r6 = (android.widget.RemoteViews) r6
                java.lang.Object r11 = r3.L$0
                android.content.Context r11 = (android.content.Context) r11
                kotlin.ResultKt.b(r2)     // Catch:{ all -> 0x0092 }
                r17 = r6
                r6 = r1
                r1 = r17
                goto L_0x011b
            L_0x0092:
                r0 = move-exception
                r1 = r6
                goto L_0x0257
            L_0x0096:
                int r0 = r3.I$0
                java.lang.Object r1 = r3.L$2
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r6 = r3.L$1
                android.widget.RemoteViews r6 = (android.widget.RemoteViews) r6
                java.lang.Object r11 = r3.L$0
                android.content.Context r11 = (android.content.Context) r11
                kotlin.ResultKt.b(r2)     // Catch:{ all -> 0x0092 }
                r17 = r2
                r2 = r1
                r1 = r6
                r6 = r17
                goto L_0x00f6
            L_0x00ae:
                kotlin.ResultKt.b(r2)
                int r2 = com.transsion.mbwidget.R$id.bg_search
                com.transsion.mbwidget.data.WidgetDataManager r6 = com.transsion.mbwidget.data.WidgetDataManager.f55212a
                java.lang.Integer r11 = kotlin.coroutines.jvm.internal.Boxing.d(r21)
                android.app.PendingIntent r11 = r6.s(r0, r10, r11)
                r1.setOnClickPendingIntent(r2, r11)
                int r2 = com.transsion.mbwidget.R$id.ic_refresh
                java.lang.Integer r11 = kotlin.coroutines.jvm.internal.Boxing.d(r21)
                android.app.PendingIntent r11 = r6.q(r0, r10, r11)
                r1.setOnClickPendingIntent(r2, r11)
                int r2 = com.transsion.mbwidget.R$id.widget_root
                java.lang.Integer r11 = kotlin.coroutines.jvm.internal.Boxing.d(r21)
                android.app.PendingIntent r11 = r6.m(r0, r10, r11)
                r1.setOnClickPendingIntent(r2, r11)
                kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch:{ all -> 0x0101 }
                r3.L$0 = r0     // Catch:{ all -> 0x0101 }
                r3.L$1 = r1     // Catch:{ all -> 0x0101 }
                r2 = r22
                r3.L$2 = r2     // Catch:{ all -> 0x0101 }
                r11 = r21
                r3.I$0 = r11     // Catch:{ all -> 0x0101 }
                r3.label = r10     // Catch:{ all -> 0x0101 }
                java.lang.Object r6 = r6.p(r3)     // Catch:{ all -> 0x0101 }
                if (r6 != r5) goto L_0x00f1
                return r5
            L_0x00f1:
                r17 = r11
                r11 = r0
                r0 = r17
            L_0x00f6:
                com.transsion.baselib.db.video.VideoDetailPlayBean r6 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r6     // Catch:{ all -> 0x0101 }
                if (r6 != 0) goto L_0x0104
                com.transsion.mbwidget.data.WidgetDataManager r6 = com.transsion.mbwidget.data.WidgetDataManager.f55212a     // Catch:{ all -> 0x0101 }
                com.transsion.baselib.db.video.VideoDetailPlayBean r6 = r6.j()     // Catch:{ all -> 0x0101 }
                goto L_0x0104
            L_0x0101:
                r0 = move-exception
                goto L_0x0257
            L_0x0104:
                com.transsion.mbwidget.data.WidgetDataManager r12 = com.transsion.mbwidget.data.WidgetDataManager.f55212a     // Catch:{ all -> 0x0101 }
                java.lang.String r13 = r6.getSubjectId()     // Catch:{ all -> 0x0101 }
                r3.L$0 = r11     // Catch:{ all -> 0x0101 }
                r3.L$1 = r1     // Catch:{ all -> 0x0101 }
                r3.L$2 = r6     // Catch:{ all -> 0x0101 }
                r3.I$0 = r0     // Catch:{ all -> 0x0101 }
                r3.label = r9     // Catch:{ all -> 0x0101 }
                java.lang.Object r2 = r12.u(r13, r2, r3)     // Catch:{ all -> 0x0101 }
                if (r2 != r5) goto L_0x011b
                return r5
            L_0x011b:
                java.util.List r2 = (java.util.List) r2     // Catch:{ all -> 0x0101 }
                java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch:{ all -> 0x0101 }
                java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x0101 }
            L_0x0123:
                boolean r12 = r2.hasNext()     // Catch:{ all -> 0x0101 }
                r13 = 0
                if (r12 == 0) goto L_0x0200
                java.lang.Object r12 = r2.next()     // Catch:{ all -> 0x0101 }
                com.transsion.mbwidget.data.b r12 = (com.transsion.mbwidget.data.b) r12     // Catch:{ all -> 0x0101 }
                int r14 = r12.a()     // Catch:{ all -> 0x0101 }
                if (r14 <= r9) goto L_0x0138
                goto L_0x01fd
            L_0x0138:
                com.transsion.moviedetailapi.bean.Subject r14 = r12.b()     // Catch:{ all -> 0x0101 }
                int r12 = r12.a()     // Catch:{ all -> 0x0101 }
                java.util.List r15 = com.transsion.mbwidget.HotSubjectWidgetProvider.f55186b     // Catch:{ all -> 0x0101 }
                java.lang.Object r15 = r15.get(r12)     // Catch:{ all -> 0x0101 }
                java.lang.Number r15 = (java.lang.Number) r15     // Catch:{ all -> 0x0101 }
                int r15 = r15.intValue()     // Catch:{ all -> 0x0101 }
                java.lang.String r9 = r14.getTitle()     // Catch:{ all -> 0x0101 }
                r1.setTextViewText(r15, r9)     // Catch:{ all -> 0x0101 }
                java.util.List r9 = com.transsion.mbwidget.HotSubjectWidgetProvider.f55189e     // Catch:{ all -> 0x0101 }
                java.lang.Object r9 = r9.get(r12)     // Catch:{ all -> 0x0101 }
                java.lang.Number r9 = (java.lang.Number) r9     // Catch:{ all -> 0x0101 }
                int r9 = r9.intValue()     // Catch:{ all -> 0x0101 }
                java.lang.String r15 = r14.getCorner()     // Catch:{ all -> 0x0101 }
                r1.setTextViewText(r9, r15)     // Catch:{ all -> 0x0101 }
                java.util.List r9 = com.transsion.mbwidget.HotSubjectWidgetProvider.f55189e     // Catch:{ all -> 0x0101 }
                java.lang.Object r9 = r9.get(r12)     // Catch:{ all -> 0x0101 }
                java.lang.Number r9 = (java.lang.Number) r9     // Catch:{ all -> 0x0101 }
                int r9 = r9.intValue()     // Catch:{ all -> 0x0101 }
                java.lang.String r15 = r14.getCorner()     // Catch:{ all -> 0x0101 }
                if (r15 == 0) goto L_0x0187
                int r15 = r15.length()     // Catch:{ all -> 0x0101 }
                if (r15 != 0) goto L_0x0185
                goto L_0x0187
            L_0x0185:
                r15 = 0
                goto L_0x0189
            L_0x0187:
                r15 = 8
            L_0x0189:
                r1.setViewVisibility(r9, r15)     // Catch:{ all -> 0x0101 }
                com.transsion.mbwidget.HotSubjectWidgetProvider$Companion r9 = com.transsion.mbwidget.HotSubjectWidgetProvider.f55185a     // Catch:{ all -> 0x0101 }
                com.transsion.moviedetailapi.bean.Cover r15 = r14.getCover()     // Catch:{ all -> 0x0101 }
                if (r15 == 0) goto L_0x0198
                java.lang.String r13 = r15.getUrl()     // Catch:{ all -> 0x0101 }
            L_0x0198:
                r3.L$0 = r11     // Catch:{ all -> 0x0101 }
                r3.L$1 = r1     // Catch:{ all -> 0x0101 }
                r3.L$2 = r6     // Catch:{ all -> 0x0101 }
                r3.L$3 = r2     // Catch:{ all -> 0x0101 }
                r3.L$4 = r14     // Catch:{ all -> 0x0101 }
                r3.I$0 = r0     // Catch:{ all -> 0x0101 }
                r3.I$1 = r12     // Catch:{ all -> 0x0101 }
                r3.label = r8     // Catch:{ all -> 0x0101 }
                java.lang.Object r9 = r9.d(r13, r12, r3)     // Catch:{ all -> 0x0101 }
                if (r9 != r5) goto L_0x01af
                return r5
            L_0x01af:
                r13 = r1
                r1 = r0
                r0 = r12
                r12 = r6
                r6 = r14
                r14 = r11
                r11 = r2
                r2 = r9
            L_0x01b7:
                android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2     // Catch:{ all -> 0x0076 }
                java.util.List r9 = com.transsion.mbwidget.HotSubjectWidgetProvider.f55187c     // Catch:{ all -> 0x0076 }
                java.lang.Object r9 = r9.get(r0)     // Catch:{ all -> 0x0076 }
                java.lang.Number r9 = (java.lang.Number) r9     // Catch:{ all -> 0x0076 }
                int r9 = r9.intValue()     // Catch:{ all -> 0x0076 }
                r13.setImageViewBitmap(r9, r2)     // Catch:{ all -> 0x0076 }
                java.util.List r2 = com.transsion.mbwidget.HotSubjectWidgetProvider.f55188d     // Catch:{ all -> 0x0076 }
                java.lang.Object r0 = r2.get(r0)     // Catch:{ all -> 0x0076 }
                java.lang.Number r0 = (java.lang.Number) r0     // Catch:{ all -> 0x0076 }
                int r0 = r0.intValue()     // Catch:{ all -> 0x0076 }
                com.transsion.mbwidget.data.WidgetDataManager r2 = com.transsion.mbwidget.data.WidgetDataManager.f55212a     // Catch:{ all -> 0x0076 }
                java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.d(r1)     // Catch:{ all -> 0x0076 }
                java.lang.String r15 = r6.getSubjectId()     // Catch:{ all -> 0x0076 }
                android.app.PendingIntent r2 = r2.v(r14, r10, r9, r15)     // Catch:{ all -> 0x0076 }
                r13.setOnClickPendingIntent(r0, r2)     // Catch:{ all -> 0x0076 }
                com.transsion.mbwidget.utils.a r0 = com.transsion.mbwidget.utils.a.f55240a     // Catch:{ all -> 0x0076 }
                java.lang.String r2 = "subject"
                java.lang.String r9 = r6.getSubjectId()     // Catch:{ all -> 0x0076 }
                java.lang.String r6 = r6.getOps()     // Catch:{ all -> 0x0076 }
                r0.i(r2, r9, r6)     // Catch:{ all -> 0x0076 }
                r0 = r1
                r2 = r11
                r6 = r12
                r1 = r13
                r11 = r14
            L_0x01fd:
                r9 = 2
                goto L_0x0123
            L_0x0200:
                int r2 = com.transsion.mbwidget.R$id.work_title4     // Catch:{ all -> 0x0101 }
                java.lang.String r8 = r6.getTitle()     // Catch:{ all -> 0x0101 }
                r1.setTextViewText(r2, r8)     // Catch:{ all -> 0x0101 }
                com.transsion.mbwidget.HotSubjectWidgetProvider$Companion r2 = com.transsion.mbwidget.HotSubjectWidgetProvider.f55185a     // Catch:{ all -> 0x0101 }
                java.lang.String r8 = r6.getCoverUrl()     // Catch:{ all -> 0x0101 }
                r3.L$0 = r11     // Catch:{ all -> 0x0101 }
                r3.L$1 = r1     // Catch:{ all -> 0x0101 }
                r3.L$2 = r6     // Catch:{ all -> 0x0101 }
                r3.L$3 = r13     // Catch:{ all -> 0x0101 }
                r3.L$4 = r13     // Catch:{ all -> 0x0101 }
                r3.I$0 = r0     // Catch:{ all -> 0x0101 }
                r3.label = r7     // Catch:{ all -> 0x0101 }
                r7 = 11
                java.lang.Object r2 = r2.d(r8, r7, r3)     // Catch:{ all -> 0x0101 }
                if (r2 != r5) goto L_0x0226
                return r5
            L_0x0226:
                r3 = r11
            L_0x0227:
                android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2     // Catch:{ all -> 0x0101 }
                int r5 = com.transsion.mbwidget.R$id.work_img4     // Catch:{ all -> 0x0101 }
                r1.setImageViewBitmap(r5, r2)     // Catch:{ all -> 0x0101 }
                com.transsion.mbwidget.utils.a r11 = com.transsion.mbwidget.utils.a.f55240a     // Catch:{ all -> 0x0101 }
                java.lang.String r12 = "subject"
                java.lang.String r13 = r6.getSubjectId()     // Catch:{ all -> 0x0101 }
                r15 = 4
                r16 = 0
                r14 = 0
                com.transsion.mbwidget.utils.a.j(r11, r12, r13, r14, r15, r16)     // Catch:{ all -> 0x0101 }
                int r2 = com.transsion.mbwidget.R$id.work_root4     // Catch:{ all -> 0x0101 }
                com.transsion.mbwidget.data.WidgetDataManager r5 = com.transsion.mbwidget.data.WidgetDataManager.f55212a     // Catch:{ all -> 0x0101 }
                java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.d(r0)     // Catch:{ all -> 0x0101 }
                java.lang.String r6 = r6.getSubjectId()     // Catch:{ all -> 0x0101 }
                android.app.PendingIntent r0 = r5.v(r3, r10, r0, r6)     // Catch:{ all -> 0x0101 }
                r1.setOnClickPendingIntent(r2, r0)     // Catch:{ all -> 0x0101 }
                kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0101 }
                java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0101 }
                goto L_0x0261
            L_0x0257:
                kotlin.Result$Companion r2 = kotlin.Result.Companion
                java.lang.Object r0 = kotlin.ResultKt.a(r0)
                java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
            L_0x0261:
                java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
                if (r0 == 0) goto L_0x027f
                lg.a$a r2 = lg.a.f27369a
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r5 = "hot- error:"
                r3.append(r5)
                r3.append(r0)
                java.lang.String r0 = r3.toString()
                java.lang.String r3 = "DeskWidget_"
                r2.c(r3, r0, r10)
            L_0x027f:
                int r0 = com.transsion.mbwidget.R$id.widget_search_tv
                com.transsion.mbwidget.data.WidgetDataManager r2 = com.transsion.mbwidget.data.WidgetDataManager.f55212a
                java.lang.String r2 = r2.t()
                r1.setTextViewText(r0, r2)
                com.transsion.mbwidget.utils.a r0 = com.transsion.mbwidget.utils.a.f55240a
                r9 = 6
                r10 = 0
                java.lang.String r6 = "search"
                r7 = 0
                r8 = 0
                r5 = r0
                com.transsion.mbwidget.utils.a.j(r5, r6, r7, r8, r9, r10)
                java.lang.String r6 = "root"
                com.transsion.mbwidget.utils.a.j(r5, r6, r7, r8, r9, r10)
                kotlin.Unit r0 = kotlin.Unit.f74408a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbwidget.HotSubjectWidgetProvider.Companion.c(android.content.Context, android.widget.RemoteViews, int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x004f  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0058  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x00a1  */
        /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object d(java.lang.String r11, int r12, kotlin.coroutines.Continuation r13) {
            /*
                r10 = this;
                boolean r0 = r13 instanceof com.transsion.mbwidget.HotSubjectWidgetProvider$Companion$getCoverBitmap$1
                if (r0 == 0) goto L_0x0013
                r0 = r13
                com.transsion.mbwidget.HotSubjectWidgetProvider$Companion$getCoverBitmap$1 r0 = (com.transsion.mbwidget.HotSubjectWidgetProvider$Companion$getCoverBitmap$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.transsion.mbwidget.HotSubjectWidgetProvider$Companion$getCoverBitmap$1 r0 = new com.transsion.mbwidget.HotSubjectWidgetProvider$Companion$getCoverBitmap$1
                r0.<init>(r10, r13)
            L_0x0018:
                java.lang.Object r13 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r2 = r0.label
                r3 = 68
                r4 = 1
                if (r2 == 0) goto L_0x0035
                if (r2 != r4) goto L_0x002d
                int r12 = r0.I$0
                kotlin.ResultKt.b(r13)
                goto L_0x0049
            L_0x002d:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L_0x0035:
                kotlin.ResultKt.b(r13)
                com.transsion.mbwidget.data.WidgetDataManager r13 = com.transsion.mbwidget.data.WidgetDataManager.f55212a
                int r2 = dk.a.b(r3)
                r0.I$0 = r12
                r0.label = r4
                java.lang.Object r13 = r13.k(r11, r2, r0)
                if (r13 != r1) goto L_0x0049
                return r1
            L_0x0049:
                android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
                lg.a$a r11 = lg.a.f27369a
                if (r13 == 0) goto L_0x0058
                int r0 = r13.getByteCount()
                java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.d(r0)
                goto L_0x0059
            L_0x0058:
                r0 = 0
            L_0x0059:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "bindList, i:"
                r1.append(r2)
                r1.append(r12)
                java.lang.String r12 = ", bitmap:"
                r1.append(r12)
                r1.append(r0)
                java.lang.String r12 = r1.toString()
                java.lang.String r0 = "DeskWidget_"
                r11.c(r0, r12, r4)
                if (r13 == 0) goto L_0x007f
                int r11 = r13.getByteCount()
                if (r11 != 0) goto L_0x0085
            L_0x007f:
                com.transsion.mbwidget.utils.BitmapUtils r11 = com.transsion.mbwidget.utils.BitmapUtils.f55239a
                android.graphics.Bitmap r13 = r11.c()
            L_0x0085:
                android.app.Application r4 = com.blankj.utilcode.util.Utils.a()
                int r6 = dk.a.b(r3)
                r11 = 95
                int r7 = dk.a.b(r11)
                r11 = 5
                int r9 = dk.a.b(r11)
                r8 = 0
                r5 = r13
                android.graphics.Bitmap r11 = kg.a.a(r4, r5, r6, r7, r8, r9)
                if (r11 != 0) goto L_0x00a1
                goto L_0x00a2
            L_0x00a1:
                r13 = r11
            L_0x00a2:
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbwidget.HotSubjectWidgetProvider.Companion.d(java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public static /* synthetic */ void f(Companion companion, Context context, AppWidgetManager appWidgetManager, int i11, String str, int i12, Object obj) {
            if ((i12 & 8) != 0) {
                str = null;
            }
            companion.e(context, appWidgetManager, i11, str);
        }

        public final void e(Context context, AppWidgetManager appWidgetManager, int i11, String str) {
            Intrinsics.h(context, "context");
            Intrinsics.h(appWidgetManager, "appWidgetManager");
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new HotSubjectWidgetProvider$Companion$updateWidget$1(i11, str, context, appWidgetManager, (Continuation<? super HotSubjectWidgetProvider$Companion$updateWidget$1>) null), 3, (Object) null);
        }

        private Companion() {
        }
    }

    private final void e(Context context, String str, int i11) {
        AppWidgetManager instance = AppWidgetManager.getInstance(context);
        if (i11 == 0) {
            int[] appWidgetIds = instance.getAppWidgetIds(new ComponentName(context, HotSubjectWidgetProvider.class));
            Intrinsics.g(appWidgetIds, "getAppWidgetIds(...)");
            Integer W = ArraysKt.W(appWidgetIds);
            if (W != null) {
                i11 = W.intValue();
            } else {
                i11 = 0;
            }
        }
        Companion companion = f55185a;
        Intrinsics.e(instance);
        companion.e(context, instance, i11, str);
    }

    public void onDeleted(Context context, int[] iArr) {
        super.onDeleted(context, iArr);
        a.C0299a aVar = a.f27369a;
        aVar.c("DeskWidget_", "HotSubjectWidgetProvider_onDeleted: " + iArr, true);
    }

    public void onDisabled(Context context) {
        super.onDisabled(context);
        a.f27369a.c("DeskWidget_", "HotSubjectWidgetProvider-onDisabled: Hot", true);
        com.transsion.mbwidget.utils.a.l(com.transsion.mbwidget.utils.a.f55240a, "hot_desk_widget", false, (String) null, 4, (Object) null);
    }

    public void onEnabled(Context context) {
        super.onEnabled(context);
        a.f27369a.c("DeskWidget_", "HotSubjectWidgetProvider-onEnabled: Hot", true);
        com.transsion.mbwidget.utils.a.l(com.transsion.mbwidget.utils.a.f55240a, "hot_desk_widget", true, (String) null, 4, (Object) null);
    }

    public void onReceive(Context context, Intent intent) {
        Intrinsics.h(context, "context");
        Intrinsics.h(intent, "intent");
        super.onReceive(context, intent);
        a.C0299a aVar = a.f27369a;
        String action = intent.getAction();
        String stringExtra = intent.getStringExtra("key_module_name");
        aVar.c("DeskWidget_", "HotSubjectWidgetProvider onReceive:" + action + ", moduleName:" + stringExtra, true);
        String action2 = intent.getAction();
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        if (Intrinsics.c("com.transsion.mbwidget.hot.ACTION_CLICK", action2)) {
            e(context, intent.getStringExtra("key_subject_id_widget"), intExtra);
            com.transsion.mbwidget.utils.a.f55240a.h(intent);
            String stringExtra2 = intent.getStringExtra("key_deeplink_widget");
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setFlags(ASTNode.DEOP);
            intent2.setData(Uri.parse(stringExtra2));
            context.startActivity(intent2);
        }
    }

    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        Object obj;
        Intrinsics.h(context, "context");
        Intrinsics.h(appWidgetManager, "appWidgetManager");
        Intrinsics.h(iArr, "appWidgetIds");
        for (int i11 : iArr) {
            try {
                Result.Companion companion = Result.Companion;
                Companion.f(f55185a, context, appWidgetManager, i11, (String) null, 8, (Object) null);
                obj = Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Throwable r22 = Result.m4exceptionOrNullimpl(obj);
            if (r22 != null) {
                a.C0299a.l(a.f27369a, "DeskWidget_", "HotSubjectWidgetProvider,error:" + r22.getMessage(), false, 4, (Object) null);
            }
        }
    }
}
