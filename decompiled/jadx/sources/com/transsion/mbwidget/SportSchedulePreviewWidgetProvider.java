package com.transsion.mbwidget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.SizeF;
import android.widget.RemoteViews;
import com.transsion.mbwidget.data.SportWidgetDataManager;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import org.mvel2.ast.ASTNode;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/transsion/mbwidget/SportSchedulePreviewWidgetProvider;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/appwidget/AppWidgetManager;", "appWidgetManager", "", "appWidgetIds", "", "onUpdate", "(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V", "", "appWidgetId", "Landroid/os/Bundle;", "newOptions", "onAppWidgetOptionsChanged", "(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;ILandroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "onDisabled", "(Landroid/content/Context;)V", "onEnabled", "a", "Companion", "DeskWidget_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class SportSchedulePreviewWidgetProvider extends AppWidgetProvider {

    /* renamed from: a  reason: collision with root package name */
    public static final Companion f55191a = new Companion((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class Companion {

        /* compiled from: source */
        private static final class a {

            /* renamed from: a  reason: collision with root package name */
            private final String f55192a;

            /* renamed from: b  reason: collision with root package name */
            private final int f55193b;

            /* renamed from: c  reason: collision with root package name */
            private final int f55194c;

            public a(String str, int i11, int i12) {
                Intrinsics.h(str, "name");
                this.f55192a = str;
                this.f55193b = i11;
                this.f55194c = i12;
            }

            public final int a() {
                return this.f55194c;
            }

            public final String b() {
                return this.f55192a;
            }

            public final int c() {
                return this.f55193b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                if (Intrinsics.c(this.f55192a, aVar.f55192a) && this.f55193b == aVar.f55193b && this.f55194c == aVar.f55194c) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return (((this.f55192a.hashCode() * 31) + this.f55193b) * 31) + this.f55194c;
            }

            public String toString() {
                String str = this.f55192a;
                int i11 = this.f55193b;
                int i12 = this.f55194c;
                return "ReferenceSize(name=" + str + ", widthDp=" + i11 + ", heightDp=" + i12 + ")";
            }
        }

        /* compiled from: source */
        public /* synthetic */ class b {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f55195a;

            /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            static {
                /*
                    com.transsion.mbwidget.data.SportType[] r0 = com.transsion.mbwidget.data.SportType.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.transsion.mbwidget.data.SportType r1 = com.transsion.mbwidget.data.SportType.FOOTBALL     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.transsion.mbwidget.data.SportType r1 = com.transsion.mbwidget.data.SportType.BASKETBALL     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    com.transsion.mbwidget.data.SportType r1 = com.transsion.mbwidget.data.SportType.CRICKET     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    f55195a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbwidget.SportSchedulePreviewWidgetProvider.Companion.b.<clinit>():void");
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final void e(RemoteViews remoteViews, int i11, int i12) {
            if (Build.VERSION.SDK_INT >= 31) {
                float f11 = (float) i11;
                remoteViews.setViewLayoutWidth(R$id.widget_upcoming_container, f11, 1);
                float f12 = (float) i12;
                remoteViews.setViewLayoutHeight(R$id.widget_upcoming_container, f12, 1);
                remoteViews.setViewLayoutWidth(R$id.widget_default_container, f11, 1);
                remoteViews.setViewLayoutHeight(R$id.widget_default_container, f12, 1);
            }
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Removed duplicated region for block: B:15:0x0069  */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x0156 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:44:0x0157  */
        /* JADX WARNING: Removed duplicated region for block: B:49:0x016a  */
        /* JADX WARNING: Removed duplicated region for block: B:50:0x0179  */
        /* JADX WARNING: Removed duplicated region for block: B:9:0x0030  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object f(android.content.Context r21, android.widget.RemoteViews r22, int r23, com.transsion.mbwidget.data.SportMatch r24, kotlin.coroutines.Continuation r25) {
            /*
                r20 = this;
                r6 = r20
                r7 = r22
                r8 = r24
                r0 = r25
                boolean r1 = r0 instanceof com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$bindMatch$1
                if (r1 == 0) goto L_0x001c
                r1 = r0
                com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$bindMatch$1 r1 = (com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$bindMatch$1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L_0x001c
                int r2 = r2 - r3
                r1.label = r2
            L_0x001a:
                r9 = r1
                goto L_0x0022
            L_0x001c:
                com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$bindMatch$1 r1 = new com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$bindMatch$1
                r1.<init>(r6, r0)
                goto L_0x001a
            L_0x0022:
                java.lang.Object r0 = r9.result
                java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r1 = r9.label
                r11 = 28
                r12 = 2
                r13 = 1
                if (r1 == 0) goto L_0x0069
                if (r1 == r13) goto L_0x0052
                if (r1 != r12) goto L_0x004a
                int r1 = r9.I$0
                java.lang.Object r2 = r9.L$2
                com.transsion.mbwidget.data.SportMatch r2 = (com.transsion.mbwidget.data.SportMatch) r2
                java.lang.Object r3 = r9.L$1
                android.widget.RemoteViews r3 = (android.widget.RemoteViews) r3
                java.lang.Object r4 = r9.L$0
                android.content.Context r4 = (android.content.Context) r4
                kotlin.ResultKt.b(r0)
                r15 = r1
                r7 = r3
                r1 = r4
                goto L_0x0159
            L_0x004a:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L_0x0052:
                int r1 = r9.I$0
                java.lang.Object r2 = r9.L$2
                com.transsion.mbwidget.data.SportMatch r2 = (com.transsion.mbwidget.data.SportMatch) r2
                java.lang.Object r3 = r9.L$1
                android.widget.RemoteViews r3 = (android.widget.RemoteViews) r3
                java.lang.Object r4 = r9.L$0
                android.content.Context r4 = (android.content.Context) r4
                kotlin.ResultKt.b(r0)
                r15 = r1
                r8 = r2
                r7 = r3
                r14 = r4
                goto L_0x0138
            L_0x0069:
                kotlin.ResultKt.b(r0)
                if (r8 != 0) goto L_0x0074
                r20.p(r21, r22, r23)
                kotlin.Unit r0 = kotlin.Unit.f74408a
                return r0
            L_0x0074:
                lg.a$a r14 = lg.a.f27369a
                java.lang.String r0 = r24.getMatchId()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "The match data is "
                r1.append(r2)
                r1.append(r8)
                java.lang.String r2 = ", "
                r1.append(r2)
                r1.append(r0)
                java.lang.String r16 = r1.toString()
                r18 = 4
                r19 = 0
                java.lang.String r15 = "SportWidget_"
                r17 = 0
                lg.a.C0299a.f(r14, r15, r16, r17, r18, r19)
                com.transsion.mbwidget.data.SportWidgetDataManager r0 = com.transsion.mbwidget.data.SportWidgetDataManager.f55203a
                boolean r1 = r0.m(r8)
                boolean r0 = r0.l(r8)
                r2 = 0
                if (r1 != 0) goto L_0x00af
                if (r0 != 0) goto L_0x00af
                r0 = r13
                goto L_0x00b0
            L_0x00af:
                r0 = r2
            L_0x00b0:
                int r1 = com.transsion.mbwidget.R$id.widget_upcoming_container
                r7.setViewVisibility(r1, r2)
                int r1 = com.transsion.mbwidget.R$id.widget_default_container
                r3 = 8
                r7.setViewVisibility(r1, r3)
                int r1 = com.transsion.mbwidget.R$id.widget_upcoming_label
                if (r0 == 0) goto L_0x00c1
                goto L_0x00c2
            L_0x00c1:
                r2 = r3
            L_0x00c2:
                r7.setViewVisibility(r1, r2)
                com.transsion.mbwidget.data.SportType r0 = r24.getSportType()
                int[] r1 = com.transsion.mbwidget.SportSchedulePreviewWidgetProvider.Companion.b.f55195a
                int r0 = r0.ordinal()
                r0 = r1[r0]
                if (r0 == r13) goto L_0x00e5
                if (r0 == r12) goto L_0x00e2
                r1 = 3
                if (r0 != r1) goto L_0x00dc
                java.lang.String r0 = "cricket"
            L_0x00da:
                r5 = r0
                goto L_0x00e8
            L_0x00dc:
                kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
                r0.<init>()
                throw r0
            L_0x00e2:
                java.lang.String r0 = "basketball"
                goto L_0x00da
            L_0x00e5:
                java.lang.String r0 = "football"
                goto L_0x00da
            L_0x00e8:
                int r3 = com.transsion.mbwidget.R$id.widget_upcoming_container
                int r4 = com.transsion.mbwidget.R$id.widget_bg_layer2
                r0 = r20
                r1 = r21
                r2 = r22
                r0.n(r1, r2, r3, r4, r5)
                int r0 = com.transsion.mbwidget.R$id.widget_match_time
                long r1 = r24.getMatchTime()
                java.lang.String r1 = r6.g(r1)
                r7.setTextViewText(r0, r1)
                int r0 = com.transsion.mbwidget.R$id.widget_team1_name
                java.lang.String r1 = r24.getTeam1Name()
                r7.setTextViewText(r0, r1)
                int r0 = com.transsion.mbwidget.R$id.widget_team2_name
                java.lang.String r1 = r24.getTeam2Name()
                r7.setTextViewText(r0, r1)
                int r2 = com.transsion.mbwidget.R$id.widget_team1_logo
                java.lang.String r3 = r24.getTeam1Logo()
                int r4 = dk.a.b(r11)
                r14 = r21
                r9.L$0 = r14
                r9.L$1 = r7
                r9.L$2 = r8
                r15 = r23
                r9.I$0 = r15
                r9.label = r13
                r0 = r20
                r1 = r22
                r5 = r9
                java.lang.Object r0 = r0.m(r1, r2, r3, r4, r5)
                if (r0 != r10) goto L_0x0138
                return r10
            L_0x0138:
                int r2 = com.transsion.mbwidget.R$id.widget_team2_logo
                java.lang.String r3 = r8.getTeam2Logo()
                int r4 = dk.a.b(r11)
                r9.L$0 = r14
                r9.L$1 = r7
                r9.L$2 = r8
                r9.I$0 = r15
                r9.label = r12
                r0 = r20
                r1 = r7
                r5 = r9
                java.lang.Object r0 = r0.m(r1, r2, r3, r4, r5)
                if (r0 != r10) goto L_0x0157
                return r10
            L_0x0157:
                r2 = r8
                r1 = r14
            L_0x0159:
                java.lang.String r3 = r2.getDeeplink()
                java.lang.String r4 = r2.getMatchId()
                if (r3 == 0) goto L_0x0179
                int r0 = r3.length()
                if (r0 != 0) goto L_0x016a
                goto L_0x0179
            L_0x016a:
                java.lang.String r5 = "match"
                r0 = r20
                r2 = r15
                android.app.PendingIntent r0 = r0.j(r1, r2, r3, r4, r5)
                int r1 = com.transsion.mbwidget.R$id.widget_root
                r7.setOnClickPendingIntent(r1, r0)
                goto L_0x0182
            L_0x0179:
                int r0 = com.transsion.mbwidget.R$id.widget_root
                android.app.PendingIntent r1 = r6.i(r1, r15)
                r7.setOnClickPendingIntent(r0, r1)
            L_0x0182:
                kotlin.Unit r0 = kotlin.Unit.f74408a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbwidget.SportSchedulePreviewWidgetProvider.Companion.f(android.content.Context, android.widget.RemoteViews, int, com.transsion.mbwidget.data.SportMatch, kotlin.coroutines.Continuation):java.lang.Object");
        }

        private final String g(long j11) {
            long currentTimeMillis = System.currentTimeMillis();
            Date date = new Date(j11);
            Calendar instance = Calendar.getInstance();
            instance.setTime(date);
            int i11 = instance.get(6);
            instance.setTime(new Date(currentTimeMillis));
            if (i11 == instance.get(6)) {
                String format = new SimpleDateFormat("HH:mm", Locale.ENGLISH).format(date);
                Intrinsics.e(format);
                return format;
            }
            String format2 = new SimpleDateFormat("MM/dd HH:mm", Locale.ENGLISH).format(date);
            Intrinsics.e(format2);
            return format2;
        }

        private final Pair h(Bundle bundle) {
            int i11;
            int i12 = bundle.getInt("appWidgetMinWidth", 0);
            int i13 = bundle.getInt("appWidgetMinHeight", 0);
            int i14 = bundle.getInt("appWidgetMaxHeight", 0);
            if (i12 <= 0) {
                i12 = 138;
            }
            if (i13 > 0) {
                i11 = i13;
            } else {
                i11 = 145;
            }
            if (Build.VERSION.SDK_INT >= 31) {
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("appWidgetSizes");
                if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
                    Iterator it = parcelableArrayList.iterator();
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (!it.hasNext()) {
                            SizeF sizeF = (SizeF) next;
                            i12 = (int) sizeF.getWidth();
                            i14 = (int) sizeF.getHeight();
                        } else {
                            float f11 = (float) i12;
                            float abs = Math.abs(((SizeF) next).getWidth() - f11);
                            do {
                                Object next2 = it.next();
                                float abs2 = Math.abs(((SizeF) next2).getWidth() - f11);
                                if (Float.compare(abs, abs2) > 0) {
                                    next = next2;
                                    abs = abs2;
                                }
                            } while (it.hasNext());
                        }
                        SizeF sizeF2 = (SizeF) next;
                        i12 = (int) sizeF2.getWidth();
                        i14 = (int) sizeF2.getHeight();
                    } else {
                        throw new NoSuchElementException();
                    }
                } else if (i14 <= 0) {
                    i14 = i11;
                }
            } else {
                if (i14 > 0) {
                    i13 = i14;
                } else if (i13 <= 0) {
                    i13 = 145;
                }
                i14 = i13;
            }
            return TuplesKt.a(Integer.valueOf(i12), Integer.valueOf(i14));
        }

        private final PendingIntent i(Context context, int i11) {
            return j(context, i11, "", (String) null, "root");
        }

        private final PendingIntent j(Context context, int i11, String str, String str2, String str3) {
            int i12;
            Intent intent = new Intent(context, SportSchedulePreviewWidgetProvider.class);
            intent.setAction("com.transsion.mbwidget.sport.ACTION_CLICK");
            intent.putExtra("appWidgetId", i11);
            intent.putExtra("key_deeplink_widget", str);
            intent.putExtra("key_module_name", str3);
            if (!(str2 == null || str2.length() == 0)) {
                intent.putExtra("key_match_id_widget", str2);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                i12 = 201326592;
            } else {
                i12 = ASTNode.NOJIT;
            }
            PendingIntent broadcast = PendingIntent.getBroadcast(context, (int) System.currentTimeMillis(), intent, i12);
            Intrinsics.g(broadcast, "getBroadcast(...)");
            return broadcast;
        }

        private final int k(Context context, String str, String str2) {
            return context.getResources().getIdentifier(str, str2, context.getPackageName());
        }

        static /* synthetic */ int l(Companion companion, Context context, String str, String str2, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                str2 = "mipmap";
            }
            return companion.k(context, str, str2);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: java.lang.String} */
        /* access modifiers changed from: private */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x003f  */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x0066 A[Catch:{ Exception -> 0x0034 }] */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x006a A[Catch:{ Exception -> 0x0034 }] */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object m(android.widget.RemoteViews r8, int r9, java.lang.String r10, int r11, kotlin.coroutines.Continuation r12) {
            /*
                r7 = this;
                boolean r0 = r12 instanceof com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$loadTeamLogo$1
                if (r0 == 0) goto L_0x0013
                r0 = r12
                com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$loadTeamLogo$1 r0 = (com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$loadTeamLogo$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$loadTeamLogo$1 r0 = new com.transsion.mbwidget.SportSchedulePreviewWidgetProvider$Companion$loadTeamLogo$1
                r0.<init>(r7, r12)
            L_0x0018:
                java.lang.Object r12 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L_0x003f
                if (r2 != r3) goto L_0x0037
                int r9 = r0.I$0
                java.lang.Object r8 = r0.L$1
                r10 = r8
                java.lang.String r10 = (java.lang.String) r10
                java.lang.Object r8 = r0.L$0
                android.widget.RemoteViews r8 = (android.widget.RemoteViews) r8
                kotlin.ResultKt.b(r12)     // Catch:{ Exception -> 0x0034 }
                goto L_0x005c
            L_0x0034:
                r8 = move-exception
                r3 = r8
                goto L_0x0086
            L_0x0037:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L_0x003f:
                kotlin.ResultKt.b(r12)
                if (r10 == 0) goto L_0x00b1
                int r12 = r10.length()
                if (r12 != 0) goto L_0x004b
                goto L_0x00b1
            L_0x004b:
                com.transsion.mbwidget.data.WidgetDataManager r12 = com.transsion.mbwidget.data.WidgetDataManager.f55212a     // Catch:{ Exception -> 0x0034 }
                r0.L$0 = r8     // Catch:{ Exception -> 0x0034 }
                r0.L$1 = r10     // Catch:{ Exception -> 0x0034 }
                r0.I$0 = r9     // Catch:{ Exception -> 0x0034 }
                r0.label = r3     // Catch:{ Exception -> 0x0034 }
                java.lang.Object r12 = r12.k(r10, r11, r0)     // Catch:{ Exception -> 0x0034 }
                if (r12 != r1) goto L_0x005c
                return r1
            L_0x005c:
                android.graphics.Bitmap r12 = (android.graphics.Bitmap) r12     // Catch:{ Exception -> 0x0034 }
                if (r12 == 0) goto L_0x006a
                boolean r11 = r12.isRecycled()     // Catch:{ Exception -> 0x0034 }
                if (r11 != 0) goto L_0x006a
                r8.setImageViewBitmap(r9, r12)     // Catch:{ Exception -> 0x0034 }
                goto L_0x00ae
            L_0x006a:
                lg.a$a r0 = lg.a.f27369a     // Catch:{ Exception -> 0x0034 }
                java.lang.String r1 = "SportWidget_"
                java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0034 }
                r8.<init>()     // Catch:{ Exception -> 0x0034 }
                java.lang.String r9 = "Failed to load team logo: "
                r8.append(r9)     // Catch:{ Exception -> 0x0034 }
                r8.append(r10)     // Catch:{ Exception -> 0x0034 }
                java.lang.String r2 = r8.toString()     // Catch:{ Exception -> 0x0034 }
                r4 = 4
                r5 = 0
                r3 = 0
                lg.a.C0299a.l(r0, r1, r2, r3, r4, r5)     // Catch:{ Exception -> 0x0034 }
                goto L_0x00ae
            L_0x0086:
                lg.a$a r0 = lg.a.f27369a
                java.lang.String r8 = r3.getMessage()
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                r9.<init>()
                java.lang.String r11 = "Error loading team logo ("
                r9.append(r11)
                r9.append(r10)
                java.lang.String r10 = "): "
                r9.append(r10)
                r9.append(r8)
                java.lang.String r2 = r9.toString()
                r5 = 8
                r6 = 0
                java.lang.String r1 = "SportWidget_"
                r4 = 0
                lg.a.C0299a.k(r0, r1, r2, r3, r4, r5, r6)
            L_0x00ae:
                kotlin.Unit r8 = kotlin.Unit.f74408a
                return r8
            L_0x00b1:
                kotlin.Unit r8 = kotlin.Unit.f74408a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbwidget.SportSchedulePreviewWidgetProvider.Companion.m(android.widget.RemoteViews, int, java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
        }

        private final void n(Context context, RemoteViews remoteViews, int i11, int i12, String str) {
            try {
                int l11 = l(this, context, "bg_" + str + "_layer1", (String) null, 4, (Object) null);
                if (l11 != 0) {
                    remoteViews.setInt(i11, "setBackgroundResource", l11);
                }
                int l12 = l(this, context, "bg_" + str + "_layer2", (String) null, 4, (Object) null);
                if (l12 != 0) {
                    remoteViews.setImageViewResource(i12, l12);
                }
            } catch (Exception e11) {
                Exception exc = e11;
                a.C0299a aVar = lg.a.f27369a;
                String message = exc.getMessage();
                a.C0299a.k(aVar, "SportWidget_", "Error in dual layer rendering (" + str + "): " + message, exc, false, 8, (Object) null);
            }
        }

        private final a o(int i11, int i12) {
            List<a> o11 = CollectionsKt.o(new a("4x6", 138, 145), new a("4x7", 138, 139), new a("5x6", Sdk$SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 138), new a("5x9", 176, 174));
            a aVar = (a) CollectionsKt.i0(o11);
            int i13 = Integer.MAX_VALUE;
            int i14 = Integer.MAX_VALUE;
            for (a aVar2 : o11) {
                int abs = Math.abs(aVar2.c() - i11);
                int abs2 = Math.abs(aVar2.a() - i12);
                if (abs < i13 || (abs == i13 && abs2 < i14)) {
                    aVar = aVar2;
                    i13 = abs;
                    i14 = abs2;
                }
            }
            return aVar;
        }

        /* access modifiers changed from: private */
        public final void p(Context context, RemoteViews remoteViews, int i11) {
            remoteViews.setViewVisibility(R$id.widget_upcoming_container, 8);
            remoteViews.setViewVisibility(R$id.widget_default_container, 0);
            n(context, remoteViews, R$id.widget_default_container, R$id.widget_fallback_layer2, "default");
            PendingIntent i12 = i(context, i11);
            remoteViews.setOnClickPendingIntent(R$id.widget_watch_now_btn, i12);
            remoteViews.setOnClickPendingIntent(R$id.widget_root, i12);
        }

        public static /* synthetic */ void r(Companion companion, Context context, AppWidgetManager appWidgetManager, int i11, boolean z10, int i12, Object obj) {
            if ((i12 & 8) != 0) {
                z10 = true;
            }
            companion.q(context, appWidgetManager, i11, z10);
        }

        public final void q(Context context, AppWidgetManager appWidgetManager, int i11, boolean z10) {
            Intrinsics.h(context, "context");
            Intrinsics.h(appWidgetManager, "appWidgetManager");
            Bundle appWidgetOptions = appWidgetManager.getAppWidgetOptions(i11);
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "SportWidget_", "=== Widget Size Debug ===", false, 4, (Object) null);
            int i12 = appWidgetOptions.getInt("appWidgetMinWidth", 0);
            int i13 = appWidgetOptions.getInt("appWidgetMinHeight", 0);
            aVar.c("SportWidget_", "Raw size from system: " + i12 + "dp x " + i13 + "dp", true);
            a.C0299a.f(aVar, "SportWidget_", "Design table standard (4x6): 138dp x 145dp", false, 4, (Object) null);
            int i14 = appWidgetOptions.getInt("appWidgetMaxWidth", 0);
            int i15 = appWidgetOptions.getInt("appWidgetMaxHeight", 0);
            a.C0299a.f(aVar, "SportWidget_", "Max size from system: " + i14 + "dp x " + i15 + "dp", false, 4, (Object) null);
            if (Build.VERSION.SDK_INT >= 31) {
                ArrayList parcelableArrayList = appWidgetOptions.getParcelableArrayList("appWidgetSizes");
                a.C0299a.f(aVar, "SportWidget_", "SizeF options: " + parcelableArrayList, false, 4, (Object) null);
            }
            Intrinsics.e(appWidgetOptions);
            Pair h11 = h(appWidgetOptions);
            int intValue = ((Number) h11.component1()).intValue();
            int intValue2 = ((Number) h11.component2()).intValue();
            a o11 = o(intValue, intValue2);
            int min = Math.min(intValue, o11.c());
            int a11 = (int) (((float) o11.a()) * 0.75f);
            int m11 = RangesKt.m(intValue2, a11, o11.a());
            int i16 = min;
            a.C0299a.f(aVar, "SportWidget_", "Base size: " + intValue + "dp x " + intValue2 + "dp", false, 4, (Object) null);
            String b11 = o11.b();
            int c11 = o11.c();
            int a12 = o11.a();
            aVar.c("SportWidget_", "Reference size: " + b11 + " (" + c11 + "dp x " + a12 + "dp)", true);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Applied size: ");
            sb2.append(i16);
            sb2.append("dp x ");
            int i17 = m11;
            sb2.append(i17);
            sb2.append("dp (minContentHeight=");
            sb2.append(a11);
            sb2.append(")");
            aVar.c("SportWidget_", sb2.toString(), true);
            a.C0299a.f(aVar, "SportWidget_", "========================", false, 4, (Object) null);
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SportSchedulePreviewWidgetProvider$Companion$updateWidget$1(context, i16, i17, i11, z10, appWidgetManager, (Continuation<? super SportSchedulePreviewWidgetProvider$Companion$updateWidget$1>) null), 3, (Object) null);
        }

        private Companion() {
        }
    }

    public void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i11, Bundle bundle) {
        Intrinsics.h(context, "context");
        Intrinsics.h(appWidgetManager, "appWidgetManager");
        Intrinsics.h(bundle, "newOptions");
        super.onAppWidgetOptionsChanged(context, appWidgetManager, i11, bundle);
        a.C0299a aVar = a.f27369a;
        a.C0299a.f(aVar, "SportWidget_", "SportWidgetProvider onAppWidgetOptionsChanged: appWidgetId=" + i11, false, 4, (Object) null);
        Companion.r(f55191a, context, appWidgetManager, i11, false, 8, (Object) null);
    }

    public void onDisabled(Context context) {
        super.onDisabled(context);
        com.transsion.mbwidget.utils.a.l(com.transsion.mbwidget.utils.a.f55240a, "sport_desk_widget", false, (String) null, 4, (Object) null);
        SportWidgetDataManager.f55203a.o();
    }

    public void onEnabled(Context context) {
        super.onEnabled(context);
        com.transsion.mbwidget.utils.a.l(com.transsion.mbwidget.utils.a.f55240a, "sport_desk_widget", true, (String) null, 4, (Object) null);
    }

    public void onReceive(Context context, Intent intent) {
        Intrinsics.h(context, "context");
        Intrinsics.h(intent, "intent");
        super.onReceive(context, intent);
        if (Intrinsics.c("android.intent.action.LOCALE_CHANGED", intent.getAction())) {
            a.C0299a.f(a.f27369a, "SportWidget_", "Locale changed, refresh all sport widgets", false, 4, (Object) null);
            AppWidgetManager instance = AppWidgetManager.getInstance(context);
            int[] appWidgetIds = instance.getAppWidgetIds(new ComponentName(context, SportSchedulePreviewWidgetProvider.class));
            Intrinsics.e(appWidgetIds);
            for (int q11 : appWidgetIds) {
                Companion companion = f55191a;
                Intrinsics.e(instance);
                companion.q(context, instance, q11, false);
            }
        } else if (Intrinsics.c("com.transsion.mbwidget.sport.ACTION_CLICK", intent.getAction())) {
            com.transsion.mbwidget.utils.a.f55240a.f(intent);
            SportWidgetDataManager.f55203a.p();
            String stringExtra = intent.getStringExtra("key_deeplink_widget");
            a.C0299a.f(a.f27369a, "SportWidget_", "Sport widget clicked, deeplink: " + stringExtra, false, 4, (Object) null);
            if (stringExtra == null || stringExtra.length() == 0) {
                Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.addFlags(ASTNode.DEOP);
                    context.startActivity(launchIntentForPackage);
                    return;
                }
                return;
            }
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setFlags(ASTNode.DEOP);
            intent2.setData(Uri.parse(stringExtra));
            context.startActivity(intent2);
        }
    }

    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        Intrinsics.h(context, "context");
        Intrinsics.h(appWidgetManager, "appWidgetManager");
        Intrinsics.h(iArr, "appWidgetIds");
        int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, SportSchedulePreviewWidgetProvider.class));
        Intrinsics.e(appWidgetIds);
        if (appWidgetIds.length != 0) {
            Set P0 = ArraysKt.P0(iArr);
            if (P0.size() == 1) {
                SportWidgetDataManager.f55203a.e();
            }
            for (int i11 : appWidgetIds) {
                boolean contains = P0.contains(Integer.valueOf(i11));
                a.C0299a.f(a.f27369a, "SportWidget_", "SportWidgetProvider onUpdate: appWidgetId=" + i11 + " reportExposure=" + contains, false, 4, (Object) null);
                f55191a.q(context, appWidgetManager, i11, contains);
            }
        }
    }
}
