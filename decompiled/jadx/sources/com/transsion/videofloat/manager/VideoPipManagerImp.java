package com.transsion.videofloat.manager;

import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.app.RemoteAction;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.PowerManager;
import android.util.Rational;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import cf.f;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.cloud.tmc.integration.event.EventConstants;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.permissionx.guolindev.callback.PermissionDialogClickType;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.videofloat.R$mipmap;
import com.transsion.videofloat.R$string;
import com.transsion.videofloat.bean.FloatActionType;
import com.transsion.videofloat.dialog.VideoFloatPermissionDialog;
import com.transsion.web.api.WebConstants;
import hj.i;
import java.util.HashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import ox.e;

/* compiled from: source */
public final class VideoPipManagerImp implements e {

    /* renamed from: v  reason: collision with root package name */
    public static final a f70014v = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final String f70015b = VideoPipManagerImp.class.getSimpleName();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public FragmentActivity f70016c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public px.a f70017d;

    /* renamed from: e  reason: collision with root package name */
    private PowerManager.WakeLock f70018e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public g f70019f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public ORPlayerView f70020g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public ViewGroup f70021h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public ViewGroup f70022i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public ViewGroup f70023j;

    /* renamed from: k  reason: collision with root package name */
    private float f70024k = 16.0f;

    /* renamed from: l  reason: collision with root package name */
    private Rect f70025l;

    /* renamed from: m  reason: collision with root package name */
    private int f70026m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public boolean f70027n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f70028o;

    /* renamed from: p  reason: collision with root package name */
    private b f70029p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f70030q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f70031r;

    /* renamed from: s  reason: collision with root package name */
    private final VideoPipManagerImp$pipActionReceiver$1 f70032s = new VideoPipManagerImp$pipActionReceiver$1(this);

    /* renamed from: t  reason: collision with root package name */
    private boolean f70033t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f70034u = true;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    private final class b extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        private final Function1 f70035a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f70036b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ VideoPipManagerImp f70037c;

        public b(VideoPipManagerImp videoPipManagerImp, Function1 function1) {
            Intrinsics.h(function1, "callback");
            this.f70037c = videoPipManagerImp;
            this.f70035a = function1;
        }

        public void onReceive(Context context, Intent intent) {
            Intrinsics.h(context, "context");
            Intrinsics.h(intent, "intent");
            String action = intent.getAction();
            if (action != null) {
                int hashCode = action.hashCode();
                if (hashCode != -2128145023) {
                    if (hashCode == 823795052 && action.equals("android.intent.action.USER_PRESENT")) {
                        this.f70036b = false;
                        this.f70035a.invoke(Boolean.FALSE);
                        a.C0299a.f(lg.a.f27369a, "CommonInfo", "User present", false, 4, (Object) null);
                    }
                } else if (action.equals("android.intent.action.SCREEN_OFF")) {
                    this.f70036b = true;
                    this.f70035a.invoke(Boolean.TRUE);
                    a.C0299a.f(lg.a.f27369a, "CommonInfo", "Screen off", false, 4, (Object) null);
                }
            }
        }
    }

    /* compiled from: source */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f70038a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.transsion.videofloat.bean.FloatActionType[] r0 = com.transsion.videofloat.bean.FloatActionType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.videofloat.bean.FloatActionType r1 = com.transsion.videofloat.bean.FloatActionType.ICON     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.videofloat.bean.FloatActionType r1 = com.transsion.videofloat.bean.FloatActionType.BACK     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.transsion.videofloat.bean.FloatActionType r1 = com.transsion.videofloat.bean.FloatActionType.HOME     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f70038a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.videofloat.manager.VideoPipManagerImp.c.<clinit>():void");
        }
    }

    private final RemoteAction D(Context context, int i11, int i12, int i13, int i14) {
        n.a();
        return m.a(Icon.createWithResource(context, i11), Utils.a().getString(i12), Utils.a().getString(i12), PendingIntent.getBroadcast(context, i13, new Intent("pip_action_control").putExtra("control_type", i14), 67108864));
    }

    /* access modifiers changed from: private */
    public static final Unit E(VideoPipManagerImp videoPipManagerImp, FragmentActivity fragmentActivity, px.a aVar, FloatActionType floatActionType, boolean z10) {
        if (z10) {
            videoPipManagerImp.F(fragmentActivity, aVar, floatActionType);
        }
        return Unit.f74408a;
    }

    /* JADX WARNING: type inference failed for: r6v14, types: [android.view.ViewParent] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x017f  */
    /* JADX WARNING: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void F(androidx.fragment.app.FragmentActivity r10, px.a r11, com.transsion.videofloat.bean.FloatActionType r12) {
        /*
            r9 = this;
            r0 = 0
            r9.f70031r = r0
            boolean r1 = r9.f70027n
            java.lang.String r2 = "VideoFloat-pip"
            r3 = 1
            if (r1 == 0) goto L_0x0029
            boolean r1 = r10.isInPictureInPictureMode()
            if (r1 == 0) goto L_0x0029
            lg.a$a r10 = lg.a.f27369a
            java.lang.String r11 = r9.f70015b
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r11)
            java.lang.String r11 = " enterPip--- 已经进入，无需重复调用}"
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            r10.u(r2, r11, r3)
            return
        L_0x0029:
            com.transsion.videofloat.bean.FloatActionType r1 = com.transsion.videofloat.bean.FloatActionType.ICON
            r4 = 0
            if (r12 == r1) goto L_0x0086
            androidx.fragment.app.FragmentActivity r1 = r9.f70016c
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r10, r1)
            if (r1 != 0) goto L_0x0086
            java.lang.Class r1 = r10.getClass()
            java.lang.String r1 = r1.getSimpleName()
            androidx.fragment.app.FragmentActivity r5 = r9.f70016c
            if (r5 == 0) goto L_0x004b
            java.lang.Class r5 = r5.getClass()
            java.lang.String r5 = r5.getSimpleName()
            goto L_0x004c
        L_0x004b:
            r5 = r4
        L_0x004c:
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r5)
            if (r1 == 0) goto L_0x0086
            lg.a$a r0 = lg.a.f27369a
            java.lang.String r1 = r9.f70015b
            androidx.fragment.app.FragmentActivity r4 = r9.f70016c
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r1)
            java.lang.String r1 = " 不是相同页面, pip activity:"
            r5.append(r1)
            r5.append(r4)
            java.lang.String r1 = ", cur activity:"
            r5.append(r1)
            r5.append(r10)
            java.lang.String r1 = r5.toString()
            r0.u(r2, r1, r3)
            com.transsion.videofloat.bean.FloatActionType r0 = com.transsion.videofloat.bean.FloatActionType.BACK
            if (r12 != r0) goto L_0x0085
            com.transsion.player.orplayer.g r11 = r11.f()
            r11.release()
            r10.finish()
        L_0x0085:
            return
        L_0x0086:
            com.transsion.videofloat.bean.FloatActionType r1 = com.transsion.videofloat.bean.FloatActionType.HOME
            if (r12 == r1) goto L_0x00bd
            androidx.fragment.app.FragmentActivity r5 = r9.f70016c
            if (r5 == 0) goto L_0x00bd
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r10, r5)
            if (r5 != 0) goto L_0x00bd
            lg.a$a r5 = lg.a.f27369a
            java.lang.String r6 = r9.f70015b
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r6)
            java.lang.String r6 = " 主动进入的，不是同一个activity，需要关闭上一个pip"
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r5.u(r2, r6, r3)
            r9.f70027n = r0
            ox.e.b.b(r9, r4, r3, r4)
            com.transsion.player.orplayer.g r5 = r9.f70019f
            if (r5 == 0) goto L_0x00b8
            r5.release()
        L_0x00b8:
            r9.f70019f = r4
            r9.G()
        L_0x00bd:
            r9.f70019f = r4
            r9.f70020g = r4
            r9.f70021h = r4
            r9.f70016c = r10
            r9.f70017d = r11
            r9.N()
            lg.a$a r5 = lg.a.f27369a
            java.lang.String r6 = r9.f70015b
            com.transsion.player.orplayer.g r7 = r11.f()
            boolean r7 = r7.isPlaying()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r6)
            java.lang.String r6 = " enterPip---, isPlaying:"
            r8.append(r6)
            r8.append(r7)
            java.lang.String r6 = r8.toString()
            r5.u(r2, r6, r3)
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch:{ all -> 0x0117 }
            com.transsion.player.orplayer.g r6 = r11.f()     // Catch:{ all -> 0x0117 }
            r9.f70019f = r6     // Catch:{ all -> 0x0117 }
            com.transsion.player.ui.ORPlayerView r6 = r11.l()     // Catch:{ all -> 0x0117 }
            r9.f70020g = r6     // Catch:{ all -> 0x0117 }
            java.lang.String r6 = "1------enterPictureInPictureMode ----"
            r5.c(r2, r6, r3)     // Catch:{ all -> 0x0117 }
            android.view.ViewGroup r6 = r11.u()     // Catch:{ all -> 0x0117 }
            r9.f70021h = r6     // Catch:{ all -> 0x0117 }
            boolean r6 = r9.f70028o     // Catch:{ all -> 0x0117 }
            if (r6 != 0) goto L_0x0135
            r9.f70028o = r3     // Catch:{ all -> 0x0117 }
            android.view.ViewGroup r6 = r11.u()     // Catch:{ all -> 0x0117 }
            if (r6 == 0) goto L_0x0119
            android.view.ViewParent r6 = r6.getParent()     // Catch:{ all -> 0x0117 }
            goto L_0x011a
        L_0x0117:
            r10 = move-exception
            goto L_0x016f
        L_0x0119:
            r6 = r4
        L_0x011a:
            boolean r7 = r6 instanceof android.view.ViewGroup     // Catch:{ all -> 0x0117 }
            if (r7 == 0) goto L_0x0121
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6     // Catch:{ all -> 0x0117 }
            goto L_0x0122
        L_0x0121:
            r6 = r4
        L_0x0122:
            r9.f70022i = r6     // Catch:{ all -> 0x0117 }
            com.transsion.player.ui.ORPlayerView r6 = r11.l()     // Catch:{ all -> 0x0117 }
            android.view.ViewParent r6 = r6.getParent()     // Catch:{ all -> 0x0117 }
            boolean r7 = r6 instanceof android.view.ViewGroup     // Catch:{ all -> 0x0117 }
            if (r7 == 0) goto L_0x0133
            r4 = r6
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4     // Catch:{ all -> 0x0117 }
        L_0x0133:
            r9.f70023j = r4     // Catch:{ all -> 0x0117 }
        L_0x0135:
            int r4 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x0117 }
            r6 = 31
            if (r4 < r6) goto L_0x0144
            if (r12 == r1) goto L_0x013e
            goto L_0x0144
        L_0x013e:
            java.lang.String r10 = " >=android12 ---2 wait auto into"
            r5.i(r2, r10, r3)     // Catch:{ all -> 0x0117 }
            goto L_0x0168
        L_0x0144:
            com.transsion.videofloat.bean.FloatPlayType r12 = r11.i()     // Catch:{ all -> 0x0117 }
            com.transsion.videofloat.bean.FloatPlayType r1 = com.transsion.videofloat.bean.FloatPlayType.SHORT_TV     // Catch:{ all -> 0x0117 }
            if (r12 != r1) goto L_0x014d
            r0 = r3
        L_0x014d:
            com.transsion.player.orplayer.g r11 = r11.f()     // Catch:{ all -> 0x0117 }
            boolean r11 = r11.isPlaying()     // Catch:{ all -> 0x0117 }
            android.view.ViewGroup r12 = r9.f70023j     // Catch:{ all -> 0x0117 }
            android.app.PictureInPictureParams r11 = r9.a(r10, r0, r11, r12)     // Catch:{ all -> 0x0117 }
            if (r11 == 0) goto L_0x0160
            boolean unused = r10.enterPictureInPictureMode(r11)     // Catch:{ all -> 0x0117 }
        L_0x0160:
            java.lang.String r11 = "enterPipNext ----"
            r5.i(r2, r11, r3)     // Catch:{ all -> 0x0117 }
            r9.K(r10)     // Catch:{ all -> 0x0117 }
        L_0x0168:
            kotlin.Unit r10 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0117 }
            java.lang.Object r10 = kotlin.Result.m1constructorimpl(r10)     // Catch:{ all -> 0x0117 }
            goto L_0x0179
        L_0x016f:
            kotlin.Result$Companion r11 = kotlin.Result.Companion
            java.lang.Object r10 = kotlin.ResultKt.a(r10)
            java.lang.Object r10 = kotlin.Result.m1constructorimpl(r10)
        L_0x0179:
            java.lang.Throwable r10 = kotlin.Result.m4exceptionOrNullimpl(r10)
            if (r10 == 0) goto L_0x01a2
            lg.a$a r11 = lg.a.f27369a
            java.lang.String r12 = r9.f70015b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r12)
            java.lang.String r12 = " error:"
            r0.append(r12)
            r0.append(r10)
            java.lang.String r10 = "}"
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            r11.i(r2, r10, r3)
            r9.L()
        L_0x01a2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videofloat.manager.VideoPipManagerImp.F(androidx.fragment.app.FragmentActivity, px.a, com.transsion.videofloat.bean.FloatActionType):void");
    }

    /* access modifiers changed from: private */
    public final void G() {
        FragmentActivity fragmentActivity = this.f70016c;
        if (fragmentActivity instanceof c) {
            Intrinsics.f(fragmentActivity, "null cannot be cast to non-null type com.transsion.videofloat.manager.IVideoPipView");
            ((c) fragmentActivity).j();
        }
        PowerManager.WakeLock wakeLock = this.f70018e;
        if (wakeLock != null) {
            wakeLock.release();
        }
        this.f70018e = null;
        FragmentActivity fragmentActivity2 = this.f70016c;
        if (fragmentActivity2 != null) {
            fragmentActivity2.finish();
        }
        this.f70016c = null;
        this.f70028o = false;
    }

    /* access modifiers changed from: private */
    public final void H(boolean z10) {
        long j11;
        long j12;
        long j13;
        lg.a.f27369a.u("VideoFloat-pip", this.f70015b + " -- forward :" + z10, true);
        long j14 = 0;
        if (z10) {
            g gVar = this.f70019f;
            if (gVar != null) {
                j13 = gVar.getCurrentPosition();
            } else {
                j13 = 0;
            }
            long j15 = j13 + ((long) 10000);
            g gVar2 = this.f70019f;
            if (gVar2 != null) {
                j14 = gVar2.getDuration();
            }
            j11 = RangesKt.j(j15, j14);
        } else {
            g gVar3 = this.f70019f;
            if (gVar3 != null) {
                j12 = gVar3.getCurrentPosition();
            } else {
                j12 = 0;
            }
            j11 = RangesKt.g(0, j12 - ((long) 10000));
        }
        g gVar4 = this.f70019f;
        if (gVar4 != null) {
            gVar4.seekTo(j11);
        }
    }

    private final List I(FragmentActivity fragmentActivity, boolean z10) {
        RemoteAction remoteAction;
        RemoteAction[] remoteActionArr = new RemoteAction[3];
        remoteActionArr[0] = D(fragmentActivity, R$mipmap.video_float_ic_backward, R$string.video_pip_action_rewind, 13, 3);
        if (z10) {
            remoteAction = D(fragmentActivity, R$mipmap.video_float_ic_pause, R$string.video_pip_action_play, 11, 1);
        } else {
            remoteAction = D(fragmentActivity, R$mipmap.video_float_ic_play, R$string.video_pip_action_pause, 11, 1);
        }
        remoteActionArr[1] = remoteAction;
        remoteActionArr[2] = D(fragmentActivity, R$mipmap.video_float_ic_forward, R$string.video_pip_action_fast_forword, 12, 2);
        return CollectionsKt.o(remoteActionArr);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0043, code lost:
        if (((double) r2.k(r3).totalMem) > (((double) 1073741824) * ((double) r0))) goto L_0x0045;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean J() {
        /*
            r9 = this;
            boolean r0 = r9.f70033t
            if (r0 != 0) goto L_0x0048
            sm.f$a r0 = sm.f.f2508c
            sm.f r0 = r0.a()
            r1 = 2
            r2 = 0
            java.lang.String r3 = "sa_pip_enable_memory"
            r4 = 0
            com.transsion.mb.config.manager.ConfigBean r0 = sm.f.d(r0, r3, r4, r1, r2)
            if (r0 == 0) goto L_0x0026
            java.lang.String r0 = r0.getValue()
            if (r0 == 0) goto L_0x0026
            java.lang.Integer r0 = kotlin.text.StringsKt.v(r0)
            if (r0 == 0) goto L_0x0026
            int r0 = r0.intValue()
            goto L_0x0027
        L_0x0026:
            r0 = 4
        L_0x0027:
            r1 = 1
            if (r0 <= 0) goto L_0x0045
            ih.b r2 = ih.b.f2362a
            android.app.Application r3 = com.blankj.utilcode.util.Utils.a()
            java.lang.String r5 = "getApp(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r5)
            android.app.ActivityManager$MemoryInfo r2 = r2.k(r3)
            long r2 = r2.totalMem
            double r2 = (double) r2
            r5 = 1073741824(0x40000000, float:2.0)
            double r5 = (double) r5
            double r7 = (double) r0
            double r5 = r5 * r7
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x0046
        L_0x0045:
            r4 = r1
        L_0x0046:
            r9.f70034u = r4
        L_0x0048:
            boolean r0 = r9.f70034u
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videofloat.manager.VideoPipManagerImp.J():boolean");
    }

    private final void K(FragmentActivity fragmentActivity) {
        View childAt;
        SimpleSubtitleView simpleSubtitleView;
        Unit unit;
        this.f70031r = false;
        if (!this.f70027n) {
            g gVar = this.f70019f;
            if (gVar != null) {
                gVar.play();
            }
            this.f70027n = true;
            FrameLayout frameLayout = (FrameLayout) fragmentActivity.findViewById(16908290);
            R();
            if (this.f70020g == null) {
                lg.a.f27369a.i("VideoFloat-pip", "onEnterPip playerView is null", true);
                return;
            }
            Q(fragmentActivity);
            try {
                Result.Companion companion = Result.Companion;
                lg.a.f27369a.c("VideoFloat-pip", "onEnterPip childCount：" + frameLayout.getChildCount(), true);
                View childAt2 = frameLayout.getChildAt(0);
                if (childAt2 != null) {
                    jg.c.g(childAt2);
                    unit = Unit.f74408a;
                } else {
                    unit = null;
                }
                Result.m1constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
            frameLayout.addView(this.f70020g, new FrameLayout.LayoutParams(-1, -1));
            ViewGroup viewGroup = this.f70021h;
            if (viewGroup != null) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                this.f70026m = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                int childCount = viewGroup.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    ViewGroup viewGroup2 = this.f70021h;
                    if (!(viewGroup2 == null || (childAt = viewGroup2.getChildAt(i11)) == null)) {
                        if (childAt instanceof SimpleSubtitleView) {
                            simpleSubtitleView = (SimpleSubtitleView) childAt;
                        } else {
                            simpleSubtitleView = null;
                        }
                        if (simpleSubtitleView != null) {
                            this.f70024k = (float) a0.c(simpleSubtitleView.getTextSize());
                            this.f70025l = new Rect(simpleSubtitleView.getPaddingLeft(), simpleSubtitleView.getPaddingTop(), simpleSubtitleView.getPaddingRight(), simpleSubtitleView.getPaddingBottom());
                            ViewGroup.LayoutParams layoutParams2 = simpleSubtitleView.getLayoutParams();
                            layoutParams2.width = -1;
                            simpleSubtitleView.setLayoutParams(layoutParams2);
                            if (i11 == 1) {
                                simpleSubtitleView.setTextSize(0.0f);
                                simpleSubtitleView.setPadding(0, 0, 0, 0);
                            } else {
                                simpleSubtitleView.setTextSize(12.0f);
                                int a11 = a0.a(6.0f);
                                simpleSubtitleView.setPadding(a11, 0, a11, a11);
                            }
                        }
                    }
                }
            }
            ViewGroup viewGroup3 = this.f70021h;
            if (viewGroup3 != null) {
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
                layoutParams3.gravity = 81;
                frameLayout.addView(viewGroup3, layoutParams3);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:0x0107  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0110  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void L() {
        /*
            r10 = this;
            r0 = 1
            r1 = 0
            r10.f70027n = r1
            r10.f70028o = r1
            android.view.ViewGroup r2 = r10.f70021h
            r3 = 0
            if (r2 == 0) goto L_0x003c
            int r2 = r2.getChildCount()
            r4 = r1
        L_0x0010:
            if (r4 >= r2) goto L_0x003c
            android.view.ViewGroup r5 = r10.f70021h
            if (r5 == 0) goto L_0x003a
            android.view.View r5 = r5.getChildAt(r4)
            if (r5 == 0) goto L_0x003a
            boolean r6 = r5 instanceof com.avery.subtitle.widget.SimpleSubtitleView
            if (r6 == 0) goto L_0x0023
            com.avery.subtitle.widget.SimpleSubtitleView r5 = (com.avery.subtitle.widget.SimpleSubtitleView) r5
            goto L_0x0024
        L_0x0023:
            r5 = r3
        L_0x0024:
            if (r5 == 0) goto L_0x003a
            float r6 = r10.f70024k
            r5.setTextSize(r6)
            android.graphics.Rect r6 = r10.f70025l
            if (r6 == 0) goto L_0x003a
            int r7 = r6.left
            int r8 = r6.top
            int r9 = r6.right
            int r6 = r6.bottom
            r5.setPadding(r7, r8, r9, r6)
        L_0x003a:
            int r4 = r4 + r0
            goto L_0x0010
        L_0x003c:
            r10.R()
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch:{ all -> 0x004f }
            androidx.fragment.app.FragmentActivity r2 = r10.f70016c     // Catch:{ all -> 0x004f }
            if (r2 == 0) goto L_0x0051
            r4 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r2 = r2.findViewById(r4)     // Catch:{ all -> 0x004f }
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2     // Catch:{ all -> 0x004f }
            goto L_0x0052
        L_0x004f:
            r1 = move-exception
            goto L_0x0065
        L_0x0051:
            r2 = r3
        L_0x0052:
            if (r2 == 0) goto L_0x0060
            android.view.View r1 = r2.getChildAt(r1)     // Catch:{ all -> 0x004f }
            if (r1 == 0) goto L_0x0060
            jg.c.k(r1)     // Catch:{ all -> 0x004f }
            kotlin.Unit r1 = kotlin.Unit.f74408a     // Catch:{ all -> 0x004f }
            goto L_0x0061
        L_0x0060:
            r1 = r3
        L_0x0061:
            kotlin.Result.m1constructorimpl(r1)     // Catch:{ all -> 0x004f }
            goto L_0x006e
        L_0x0065:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.ResultKt.a(r1)
            kotlin.Result.m1constructorimpl(r1)
        L_0x006e:
            ox.e.b.b(r10, r3, r0, r3)
            androidx.fragment.app.FragmentActivity r1 = r10.f70016c
            java.lang.String r2 = "VideoFloat-pip"
            if (r1 == 0) goto L_0x00b3
            kotlin.jvm.internal.Intrinsics.e(r1)
            androidx.lifecycle.Lifecycle r1 = r1.getLifecycle()
            androidx.lifecycle.Lifecycle$State r1 = r1.b()
            androidx.lifecycle.Lifecycle$State r4 = androidx.lifecycle.Lifecycle.State.STARTED
            int r1 = r1.compareTo(r4)
            if (r1 >= 0) goto L_0x00b3
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r4 = r10.f70015b
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            java.lang.String r4 = ", 用户主动关闭pip----关闭页面，释放播放器"
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r1.p(r2, r4, r0)
            com.transsion.player.orplayer.g r1 = r10.f70019f
            if (r1 == 0) goto L_0x00ad
            r1.release()
        L_0x00ad:
            r10.f70019f = r3
            r10.G()
            goto L_0x00e2
        L_0x00b3:
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r4 = r10.f70015b
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            java.lang.String r4 = ", 退出画中画返回页面"
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r1.p(r2, r4, r0)
            px.a r1 = r10.f70017d
            if (r1 == 0) goto L_0x00e2
            java.lang.String r4 = r1.r()
            java.lang.String r5 = r1.e()
            java.lang.String r1 = r1.h()
            r10.S(r4, r5, r1)
        L_0x00e2:
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r4 = r10.f70015b
            android.view.ViewGroup r5 = r10.f70023j
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r4)
            java.lang.String r4 = ", onExitPip----"
            r6.append(r4)
            r6.append(r5)
            java.lang.String r4 = r6.toString()
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r1.p(r2, r4, r0)
            android.view.ViewGroup r0 = r10.f70023j
            if (r0 == 0) goto L_0x010c
            com.transsion.player.ui.ORPlayerView r1 = r10.f70020g
            r0.addView(r1)
        L_0x010c:
            android.view.ViewGroup r0 = r10.f70021h
            if (r0 == 0) goto L_0x0127
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            r1 = -2
            r0.<init>(r1, r1)
            r1 = 81
            r0.gravity = r1
            int r1 = r10.f70026m
            r0.bottomMargin = r1
            android.view.ViewGroup r1 = r10.f70022i
            if (r1 == 0) goto L_0x0127
            android.view.ViewGroup r2 = r10.f70021h
            r1.addView(r2, r0)
        L_0x0127:
            r10.f70016c = r3
            r10.f70019f = r3
            r10.f70020g = r3
            r10.f70021h = r3
            r10.f70022i = r3
            r10.f70023j = r3
            r10.f70017d = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videofloat.manager.VideoPipManagerImp.L():void");
    }

    /* access modifiers changed from: private */
    public final void M() {
        Boolean bool;
        g gVar;
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f70015b;
        g gVar2 = this.f70019f;
        if (gVar2 != null) {
            bool = Boolean.valueOf(gVar2.isPlaying());
        } else {
            bool = null;
        }
        aVar.u("VideoFloat-pip", str + " --onPlayOrPauseClick isPlaying:" + bool, true);
        g gVar3 = this.f70019f;
        if (gVar3 == null || !gVar3.isPlaying()) {
            g gVar4 = this.f70019f;
            if (!(gVar4 == null || !gVar4.isComplete() || (gVar = this.f70019f) == null)) {
                gVar.seekTo(0);
            }
            this.f70030q = false;
            g gVar5 = this.f70019f;
            if (gVar5 != null) {
                gVar5.play();
                return;
            }
            return;
        }
        this.f70030q = true;
        g gVar6 = this.f70019f;
        if (gVar6 != null) {
            gVar6.pause();
        }
    }

    private final void N() {
        Intent intent;
        try {
            Result.Companion companion = Result.Companion;
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f70015b;
            a.C0299a.f(aVar, "VideoFloat-pip", str + " start--registerReceiver", false, 4, (Object) null);
            if (Build.VERSION.SDK_INT >= 33) {
                intent = Utils.a().registerReceiver(this.f70032s, new IntentFilter("pip_action_control"), 2);
            } else {
                intent = Utils.a().registerReceiver(this.f70032s, new IntentFilter("pip_action_control"));
            }
            Result.m1constructorimpl(intent);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        O();
    }

    private final void O() {
        Intent intent;
        this.f70029p = new b(this, new z(this));
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        try {
            Result.Companion companion = Result.Companion;
            if (Build.VERSION.SDK_INT >= 33) {
                intent = Utils.a().registerReceiver(this.f70029p, intentFilter, 2);
            } else {
                intent = Utils.a().registerReceiver(this.f70029p, intentFilter);
            }
            Result.m1constructorimpl(intent);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit P(VideoPipManagerImp videoPipManagerImp, boolean z10) {
        g gVar;
        if (z10) {
            g gVar2 = videoPipManagerImp.f70019f;
            if (gVar2 != null) {
                gVar2.pause();
            }
        } else if (!videoPipManagerImp.f70030q && (gVar = videoPipManagerImp.f70019f) != null) {
            gVar.play();
        }
        return Unit.f74408a;
    }

    private final void Q(FragmentActivity fragmentActivity) {
        try {
            Result.Companion companion = Result.Companion;
            List<Fragment> y02 = fragmentActivity.getSupportFragmentManager().y0();
            Intrinsics.g(y02, "getFragments(...)");
            for (Fragment fragment : y02) {
                if (fragment instanceof DialogFragment) {
                    ((DialogFragment) fragment).dismissAllowingStateLoss();
                }
            }
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    private final void R() {
        ViewParent viewParent;
        ViewGroup viewGroup;
        ViewParent viewParent2;
        ORPlayerView oRPlayerView = this.f70020g;
        ViewGroup viewGroup2 = null;
        if (oRPlayerView != null) {
            viewParent = oRPlayerView.getParent();
        } else {
            viewParent = null;
        }
        if (viewParent instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewParent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.removeView(this.f70020g);
        }
        ViewGroup viewGroup3 = this.f70021h;
        if (viewGroup3 != null) {
            viewParent2 = viewGroup3.getParent();
        } else {
            viewParent2 = null;
        }
        if (viewParent2 instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) viewParent2;
        }
        if (viewGroup2 != null) {
            viewGroup2.removeView(this.f70021h);
        }
    }

    private final void S(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        hashMap.put("subject_id", str);
        hashMap.put(EventConstants.KEY_ACTION, "float_back_page");
        hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "pip_float_back");
        if (str2 == null) {
            str2 = "";
        }
        hashMap.put("ops", str2);
        i.f61672a.p(str3, hashMap);
    }

    private final void T(boolean z10, String str, String str2, String str3) {
        String str4;
        HashMap hashMap = new HashMap();
        hashMap.put("subject_id", str);
        if (z10) {
            str4 = "allow";
        } else {
            str4 = "cancel";
        }
        hashMap.put(EventConstants.KEY_ACTION, str4);
        hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "pip_permission_dialog");
        hashMap.put(WebConstants.PAGE_FROM, str3);
        if (str2 == null) {
            str2 = "";
        }
        hashMap.put("ops", str2);
        i.f61672a.p("pip_permission_dialog_pip", hashMap);
    }

    private final void U(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        hashMap.put("subject_id", str);
        hashMap.put(WebConstants.PAGE_FROM, str3);
        hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, "pip_permission_dialog");
        if (str2 == null) {
            str2 = "";
        }
        hashMap.put("ops", str2);
        i.f61672a.s("pip_permission_dialog_pip", "dialog_show", hashMap);
    }

    private final void V(boolean z10) {
        HashMap hashMap = new HashMap();
        hashMap.put("has_permission", String.valueOf(z10));
        i.f61672a.s("pip_opt", "app_perf", hashMap);
    }

    private final void W(FragmentActivity fragmentActivity, boolean z10, String str, String str2, Function1 function1) {
        ye.c.f50041a.e(fragmentActivity).b("android.permission.PICTURE_IN_PICTURE").b().c(new w(z10, this, str2, str)).d(new x(this, str2, str)).a(new y(this, function1));
    }

    /* access modifiers changed from: private */
    public static final void X(boolean z10, VideoPipManagerImp videoPipManagerImp, String str, String str2, f fVar, List list, boolean z11, boolean z12) {
        String str3;
        Intrinsics.h(fVar, "scope");
        Intrinsics.h(list, "deniedList");
        if (!z11) {
            a.C0299a.f(lg.a.f27369a, "VideoFloat-pip", "pip 请求权限之后，", false, 4, (Object) null);
            return;
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "VideoFloat", "pip 请求权限前，提示弹窗，isFullLand：" + z10, false, 4, (Object) null);
        if (z10) {
            fVar.d(new VideoFloatPermissionDialog(true, list));
        } else {
            fVar.e(list, new bf.a((String) null, Utils.a().getString(R$string.video_float_tips_pip), Utils.a().getString(R$string.video_float_enable), Integer.valueOf(R$mipmap.video_float_ic_permission_img), Integer.valueOf(R$color.white_20), 1, (DefaultConstructorMarker) null));
        }
        px.a aVar2 = videoPipManagerImp.f70017d;
        if (aVar2 != null) {
            str3 = aVar2.e();
        } else {
            str3 = null;
        }
        videoPipManagerImp.U(str, str3, str2);
    }

    /* access modifiers changed from: private */
    public static final void Y(VideoPipManagerImp videoPipManagerImp, String str, String str2, BaseDialog baseDialog, Boolean bool, PermissionDialogClickType permissionDialogClickType) {
        boolean z10;
        String str3;
        if (permissionDialogClickType == PermissionDialogClickType.POSITIVE) {
            z10 = true;
        } else {
            z10 = false;
        }
        px.a aVar = videoPipManagerImp.f70017d;
        if (aVar != null) {
            str3 = aVar.e();
        } else {
            str3 = null;
        }
        videoPipManagerImp.T(z10, str, str3, str2);
    }

    /* access modifiers changed from: private */
    public static final void Z(VideoPipManagerImp videoPipManagerImp, Function1 function1, boolean z10, List list, List list2) {
        Intrinsics.h(list, "grantedList");
        Intrinsics.h(list2, "deniedList");
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "VideoFloat-pip", "pip 请求权限结果:" + z10, false, 4, (Object) null);
        videoPipManagerImp.V(z10);
        if (z10) {
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
        } else if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    public PictureInPictureParams a(FragmentActivity fragmentActivity, boolean z10, boolean z11, ViewGroup viewGroup) {
        int i11;
        FragmentActivity fragmentActivity2 = fragmentActivity;
        boolean z12 = z11;
        ViewGroup viewGroup2 = viewGroup;
        Intrinsics.h(fragmentActivity2, "activity");
        if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            return null;
        }
        if (!this.f70031r || z12) {
            a.C0299a.f(lg.a.f27369a, "VideoFloat-pip", this.f70015b + " updatePictureInPictureParams AutoEnterEnabled:" + z12 + "}", false, 4, (Object) null);
            int i12 = 16;
            if (z10) {
                i11 = 9;
            } else {
                i11 = 16;
            }
            if (!z10) {
                i12 = 9;
            }
            Rational rational = new Rational(i11, i12);
            PictureInPictureParams.Builder a11 = l.a();
            PictureInPictureParams.Builder unused = a11.setAspectRatio(rational);
            PictureInPictureParams.Builder unused2 = a11.setActions(I(fragmentActivity2, z12));
            if (viewGroup2 != null) {
                Rect rect = new Rect();
                viewGroup2.getGlobalVisibleRect(rect);
                PictureInPictureParams.Builder unused3 = a11.setSourceRectHint(rect);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                PictureInPictureParams.Builder unused4 = a11.setAutoEnterEnabled(z12);
            }
            PictureInPictureParams a12 = a11.build();
            try {
                fragmentActivity2.setPictureInPictureParams(a12);
            } catch (Throwable unused5) {
            }
            return a12;
        }
        a.C0299a.f(lg.a.f27369a, "VideoFloat-pip", this.f70015b + " updatePictureInPictureParams isEntering return", false, 4, (Object) null);
        return null;
    }

    public boolean b(String str) {
        Intrinsics.h(str, "tag");
        px.a aVar = this.f70017d;
        if (aVar == null) {
            return false;
        }
        String r11 = aVar.r();
        int q11 = aVar.q();
        int c11 = aVar.c();
        return Intrinsics.c(str, r11 + q11 + c11);
    }

    public boolean c() {
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        boolean hasSystemFeature = Utils.a().getPackageManager().hasSystemFeature("android.software.picture_in_picture");
        boolean J = J();
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f70015b;
        aVar.u("VideoFloat-pip", str + " --hasPipFeature:" + hasSystemFeature + ", isMemoryEnable:" + J + " ", true);
        if (!hasSystemFeature || !J) {
            return false;
        }
        return true;
    }

    public void d(boolean z10) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m1constructorimpl(k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new VideoPipManagerImp$closePip$1$1(this, z10, (Continuation<? super VideoPipManagerImp$closePip$1$1>) null), 3, (Object) null));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r82 = Result.m4exceptionOrNullimpl(obj);
        if (r82 != null) {
            a.C0299a aVar = lg.a.f27369a;
            aVar.i("VideoFloat-pip", "closePip error:" + r82, true);
        }
    }

    public void e() {
        boolean z10;
        if (Build.VERSION.SDK_INT >= 26) {
            z10 = Utils.a().getPackageManager().hasSystemFeature("android.software.picture_in_picture");
        } else {
            z10 = true;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("pip_opt", String.valueOf(z10));
        hashMap.put("pip_enable", String.valueOf(c()));
        i.f61672a.s("pip", "app_perf", hashMap);
    }

    public boolean f(g gVar) {
        boolean z10;
        a.C0299a.v(lg.a.f27369a, "VideoFloat-pip", "2-isEnterPip：" + this.f70027n + ", " + this.f70019f + ", " + gVar + " ", false, 4, (Object) null);
        if (!this.f70027n) {
            return false;
        }
        g gVar2 = this.f70019f;
        if (gVar2 == null) {
            z10 = false;
        } else {
            z10 = Intrinsics.c(gVar2, gVar);
        }
        if (z10) {
            return true;
        }
        return false;
    }

    public boolean g() {
        if (Build.VERSION.SDK_INT >= 26) {
            return Utils.a().getPackageManager().hasSystemFeature("android.software.picture_in_picture");
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r0v13, types: [android.view.ViewParent] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void h(androidx.fragment.app.FragmentActivity r7, px.a r8) {
        /*
            r6 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.h(r7, r0)
            java.lang.String r0 = "bean"
            kotlin.jvm.internal.Intrinsics.h(r8, r0)
            r6.f70016c = r7
            r6.f70017d = r8
            r6.N()
            lg.a$a r7 = lg.a.f27369a
            java.lang.String r0 = r6.f70015b
            com.transsion.player.orplayer.g r1 = r8.f()
            boolean r1 = r1.isPlaying()
            boolean r2 = r6.f70028o
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = ">=android12  "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = " =====updateData---, isPlaying:"
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = ", isSetData:"
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = r3.toString()
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.String r1 = "VideoFloat-pip"
            r2 = 1
            r7.p(r1, r0, r2)
            android.view.ViewGroup r0 = r8.u()
            r6.f70021h = r0
            boolean r0 = r6.f70028o
            if (r0 != 0) goto L_0x009a
            r6.f70028o = r2
            android.view.ViewGroup r0 = r8.u()
            r3 = 0
            if (r0 == 0) goto L_0x0062
            android.view.ViewParent r0 = r0.getParent()
            goto L_0x0063
        L_0x0062:
            r0 = r3
        L_0x0063:
            boolean r5 = r0 instanceof android.view.ViewGroup
            if (r5 == 0) goto L_0x006a
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L_0x006b
        L_0x006a:
            r0 = r3
        L_0x006b:
            r6.f70022i = r0
            com.transsion.player.ui.ORPlayerView r0 = r8.l()
            android.view.ViewParent r0 = r0.getParent()
            boolean r5 = r0 instanceof android.view.ViewGroup
            if (r5 == 0) goto L_0x007c
            r3 = r0
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
        L_0x007c:
            r6.f70023j = r3
            java.lang.String r0 = r6.f70015b
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            r5.append(r0)
            java.lang.String r0 = " =====updateData---, playerOriginalContainer:"
            r5.append(r0)
            r5.append(r3)
            java.lang.String r0 = r5.toString()
            r7.c(r1, r0, r2)
        L_0x009a:
            com.transsion.player.orplayer.g r7 = r8.f()
            r6.f70019f = r7
            com.transsion.player.ui.ORPlayerView r7 = r8.l()
            r6.f70020g = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videofloat.manager.VideoPipManagerImp.h(androidx.fragment.app.FragmentActivity, px.a):void");
    }

    public void i(FragmentActivity fragmentActivity) {
        FragmentActivity fragmentActivity2;
        if (fragmentActivity == null || (fragmentActivity2 = this.f70016c) == null || Intrinsics.c(fragmentActivity, fragmentActivity2)) {
            try {
                Result.Companion companion = Result.Companion;
                a.C0299a aVar = lg.a.f27369a;
                String str = this.f70015b;
                a.C0299a.r(aVar, "VideoFloat-pip", new String[]{str + " --unregisterReceiver"}, false, 4, (Object) null);
                Utils.a().unregisterReceiver(this.f70032s);
                Utils.a().unregisterReceiver(this.f70029p);
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    public boolean isPlaying() {
        g gVar;
        if (this.f70027n && (gVar = this.f70019f) != null) {
            return gVar.isPlaying();
        }
        return false;
    }

    public boolean j() {
        return this.f70027n;
    }

    public void k(FragmentActivity fragmentActivity, px.a aVar, FloatActionType floatActionType, boolean z10) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(aVar, "bean");
        Intrinsics.h(floatActionType, "actionType");
        this.f70031r = true;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 26) {
            if (i11 >= 31 && floatActionType == FloatActionType.HOME) {
                this.f70031r = false;
                lg.a.f27369a.p("VideoFloat-pip", new String[]{">=android12，触发home键，使用自动模式，不使用home键监听"}, true);
            } else if (!ye.c.f50041a.c(fragmentActivity)) {
                lg.a.f27369a.c("VideoFloat-pip", "画中画 没权限", true);
                int i12 = c.f70038a[floatActionType.ordinal()];
                if (i12 == 1) {
                    W(fragmentActivity, z10, aVar.h(), aVar.r(), new v(this, fragmentActivity, aVar, floatActionType));
                } else if (i12 == 2) {
                    fragmentActivity.finish();
                } else if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                this.f70031r = false;
            } else {
                F(fragmentActivity, aVar, floatActionType);
            }
        }
    }

    public void onPipModeChanged(boolean z10) {
        Boolean bool;
        PowerManager.WakeLock wakeLock;
        FragmentActivity fragmentActivity = this.f70016c;
        Object obj = null;
        if (fragmentActivity == null || fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            a.C0299a aVar = lg.a.f27369a;
            if (fragmentActivity != null) {
                bool = Boolean.valueOf(fragmentActivity.isFinishing());
            } else {
                bool = null;
            }
            if (fragmentActivity != null) {
                obj = Boolean.valueOf(fragmentActivity.isDestroyed());
            }
            a.C0299a.l(aVar, "CommonInfo", "onPipModeChanged, activity:" + fragmentActivity + " isFinishing:" + bool + ", " + obj, false, 4, (Object) null);
            return;
        }
        lg.a.f27369a.p("VideoFloat-pip", new String[]{"onPipModeChanged " + this.f70015b + ", activity:" + fragmentActivity.getClass().getSimpleName() + " onPictureInPictureModeChanged 2， isInPipMode:" + z10}, true);
        if (z10) {
            K(fragmentActivity);
            try {
                Result.Companion companion = Result.Companion;
                PowerManager powerManager = (PowerManager) fragmentActivity.getSystemService("power");
                if (powerManager != null) {
                    wakeLock = powerManager.newWakeLock(26, "MB::PlayerPip");
                } else {
                    wakeLock = null;
                }
                this.f70018e = wakeLock;
                if (wakeLock != null) {
                    wakeLock.acquire();
                    obj = Unit.f74408a;
                }
                Result.m1constructorimpl(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            ORPlayerView oRPlayerView = this.f70020g;
            if (oRPlayerView != null) {
                oRPlayerView.getKeepScreenOn();
            }
            L();
            try {
                Result.Companion companion3 = Result.Companion;
                PowerManager.WakeLock wakeLock2 = this.f70018e;
                if (wakeLock2 != null) {
                    wakeLock2.release();
                }
                this.f70018e = null;
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th3));
            }
        }
    }
}
