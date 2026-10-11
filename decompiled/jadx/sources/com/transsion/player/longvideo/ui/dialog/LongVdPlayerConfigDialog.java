package com.transsion.player.longvideo.ui.dialog;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.player.longvideo.R$id;
import com.transsion.player.longvideo.R$layout;
import com.transsion.player.longvideo.constants.LongVodPlayerConfigType;
import com.transsion.player.longvideo.member.LongVodResolutionMemberView;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsnet.downloader.R$style;
import go.b;
import hj.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H@¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JC\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b!\u0010\"R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u001e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u00102\u001a\u00020-8BX\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001a\u00107\u001a\b\u0012\u0004\u0012\u000204038\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u00109\u001a\b\u0012\u0004\u0012\u00020\u00040\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u0010,R0\u0010?\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020;0:j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020;`<8\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020C8BX\u0002¢\u0006\f\n\u0004\bD\u0010/\u001a\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lcom/transsion/player/longvideo/ui/dialog/LongVdPlayerConfigDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Lgo/b;", "config", "Lgo/a;", "longVdPlayerBean", "", "A0", "(Lgo/b;Lgo/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "F0", "(Lgo/b;)V", "", "dialogName", "x0", "(Ljava/lang/String;)V", "pageName", "Lcom/transsion/player/longvideo/constants/LongVodPlayerConfigType;", "configType", "", "dataList", "Lcom/transsion/player/longvideo/ui/LongVodPlayerView;", "longVodPlayerView", "G0", "(Ljava/lang/String;Lcom/transsion/player/longvideo/constants/LongVodPlayerConfigType;Ljava/util/List;Lgo/a;Lcom/transsion/player/longvideo/ui/LongVodPlayerView;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "c", "Lcom/transsion/player/longvideo/ui/LongVodPlayerView;", "d", "Lgo/a;", "e", "Ljava/lang/String;", "f", "Lcom/transsion/player/longvideo/constants/LongVodPlayerConfigType;", "g", "Ljava/util/List;", "Lcom/transsion/player/longvideo/ui/dialog/a;", "h", "Lkotlin/Lazy;", "y0", "()Lcom/transsion/player/longvideo/ui/dialog/a;", "configViewModel", "", "", "i", "[Ljava/lang/Float;", "speedConfigs", "j", "configs", "Ljava/util/HashMap;", "Lcom/transsion/player/longvideo/member/LongVodResolutionMemberView;", "Lkotlin/collections/HashMap;", "k", "Ljava/util/HashMap;", "itemViewMap", "l", "Lgo/b;", "curConfig", "Lcom/transsion/baselib/db/video/PlaybackRecordDao;", "m", "z0", "()Lcom/transsion/baselib/db/video/PlaybackRecordDao;", "playbackRecordDao", "LongVideo_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class LongVdPlayerConfigDialog extends BaseDialog {
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public LongVodPlayerView f57206c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public go.a f57207d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f57208e;

    /* renamed from: f  reason: collision with root package name */
    private LongVodPlayerConfigType f57209f = LongVodPlayerConfigType.BITRATE;

    /* renamed from: g  reason: collision with root package name */
    private List f57210g;

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f57211h = FragmentViewModelLazyKt.a(this, Reflection.b(a.class), new LongVdPlayerConfigDialog$special$$inlined$activityViewModels$default$1(this), new LongVdPlayerConfigDialog$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: i  reason: collision with root package name */
    private final Float[] f57212i = {Float.valueOf(0.5f), Float.valueOf(0.75f), Float.valueOf(1.0f), Float.valueOf(1.25f), Float.valueOf(1.5f), Float.valueOf(1.75f), Float.valueOf(2.0f)};

    /* renamed from: j  reason: collision with root package name */
    private List f57213j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    private final HashMap f57214k = new HashMap();

    /* renamed from: l  reason: collision with root package name */
    private b f57215l;

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f57216m = LazyKt.b(new e());

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f57217a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.transsion.player.longvideo.constants.LongVodPlayerConfigType[] r0 = com.transsion.player.longvideo.constants.LongVodPlayerConfigType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.player.longvideo.constants.LongVodPlayerConfigType r1 = com.transsion.player.longvideo.constants.LongVodPlayerConfigType.SPEED     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.transsion.player.longvideo.constants.LongVodPlayerConfigType r1 = com.transsion.player.longvideo.constants.LongVodPlayerConfigType.BITRATE     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f57217a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog.a.<clinit>():void");
        }
    }

    public LongVdPlayerConfigDialog() {
        super(R$layout.long_vod_dialog_player_config);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v7, resolved type: go.a} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object A0(go.b r13, go.a r14, kotlin.coroutines.Continuation r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog$isIntercept$1
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog$isIntercept$1 r0 = (com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog$isIntercept$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog$isIntercept$1 r0 = new com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog$isIntercept$1
            r0.<init>(r12, r15)
        L_0x0018:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            r5 = 0
            if (r2 == 0) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            java.lang.Object r13 = r0.L$1
            r14 = r13
            go.a r14 = (go.a) r14
            java.lang.Object r13 = r0.L$0
            go.b r13 = (go.b) r13
            kotlin.ResultKt.b(r15)
            goto L_0x0079
        L_0x0034:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x003c:
            kotlin.ResultKt.b(r15)
            com.transsion.player.longvideo.constants.LongVodPlayerConfigType r15 = r12.f57209f
            com.transsion.player.longvideo.constants.LongVodPlayerConfigType r2 = com.transsion.player.longvideo.constants.LongVodPlayerConfigType.BITRATE
            if (r15 == r2) goto L_0x004a
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
            return r13
        L_0x004a:
            java.lang.Class<com.transsion.memberapi.IPremiumApi> r15 = com.transsion.memberapi.IPremiumApi.class
            java.lang.Object[] r2 = new java.lang.Object[r5]
            java.lang.Object r15 = com.therouter.TheRouter.d(r15, r2)
            com.transsion.memberapi.IPremiumApi r15 = (com.transsion.memberapi.IPremiumApi) r15
            if (r15 == 0) goto L_0x005b
            boolean r15 = r15.c()
            goto L_0x005c
        L_0x005b:
            r15 = r5
        L_0x005c:
            if (r15 == 0) goto L_0x0063
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
            return r13
        L_0x0063:
            kotlinx.coroutines.i0 r15 = kotlinx.coroutines.y0.b()
            com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog$isIntercept$isUnlocked$1 r2 = new com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog$isIntercept$isUnlocked$1
            r2.<init>(r12, r14, r4)
            r0.L$0 = r13
            r0.L$1 = r14
            r0.label = r3
            java.lang.Object r15 = kotlinx.coroutines.i.g(r15, r2, r0)
            if (r15 != r1) goto L_0x0079
            return r1
        L_0x0079:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L_0x0092
            lg.a$a r6 = lg.a.f27369a
            r10 = 4
            r11 = 0
            java.lang.String r7 = "premium_p"
            java.lang.String r8 = "LongVdPlayerConfigDialog --> isIntercept() --> 当前已经解锁，不拦截"
            r9 = 0
            lg.a.C0299a.f(r6, r7, r8, r9, r10, r11)
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
            return r13
        L_0x0092:
            com.transsion.player.longvideo.intercept.h0 r15 = com.transsion.player.longvideo.intercept.h0.f57028a
            if (r14 == 0) goto L_0x009b
            com.transsion.moviedetailapi.bean.Subject r0 = r14.m()
            goto L_0x009c
        L_0x009b:
            r0 = r4
        L_0x009c:
            java.lang.String r13 = r13.d()
            boolean r13 = r15.e(r0, r13)
            if (r14 == 0) goto L_0x00aa
            com.transsion.moviedetailapi.bean.Subject r4 = r14.m()
        L_0x00aa:
            if (r14 == 0) goto L_0x00b1
            int r14 = r14.e()
            goto L_0x00b2
        L_0x00b1:
            r14 = r5
        L_0x00b2:
            boolean r14 = r15.c(r4, r14)
            if (r14 == 0) goto L_0x00c9
            lg.a$a r6 = lg.a.f27369a
            r10 = 4
            r11 = 0
            java.lang.String r7 = "premium_p"
            java.lang.String r8 = "LongVdPlayerConfigDialog --> isIntercept() --> 当前是免费剧集不拦截"
            r9 = 0
            lg.a.C0299a.f(r6, r7, r8, r9, r10, r11)
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
            return r13
        L_0x00c9:
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.Boxing.a(r13)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog.A0(go.b, go.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public static final Comparable B0(b bVar) {
        Intrinsics.h(bVar, "it");
        return Integer.valueOf(bVar.d().length());
    }

    /* access modifiers changed from: private */
    public static final Comparable C0(b bVar) {
        Intrinsics.h(bVar, "it");
        return bVar.d();
    }

    /* access modifiers changed from: private */
    public static final void D0(LongVdPlayerConfigDialog longVdPlayerConfigDialog, b bVar, View view) {
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        FragmentActivity activity = longVdPlayerConfigDialog.getActivity();
        if (activity instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) activity;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null && (a11 = v.a(appCompatActivity)) != null) {
            t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new LongVdPlayerConfigDialog$onViewCreated$1$1$1(bVar, longVdPlayerConfigDialog, (Continuation<? super LongVdPlayerConfigDialog$onViewCreated$1$1$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final PlaybackRecordDao E0() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).v1();
    }

    /* access modifiers changed from: private */
    public final void F0(b bVar) {
        if (!bVar.e()) {
            LongVodResolutionMemberView longVodResolutionMemberView = (LongVodResolutionMemberView) this.f57214k.get(this.f57215l);
            if (longVodResolutionMemberView != null) {
                longVodResolutionMemberView.setTextColor(-1);
            }
            LongVodResolutionMemberView longVodResolutionMemberView2 = (LongVodResolutionMemberView) this.f57214k.get(bVar);
            if (longVodResolutionMemberView2 != null) {
                longVodResolutionMemberView2.setGradientColorsV2(bVar, this.f57207d);
            }
            this.f57215l = bVar;
            y0().c(bVar);
            dismiss();
        }
    }

    private final void x0(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_name", str);
        String str2 = this.f57208e;
        if (str2 != null) {
            i.f61672a.r(str2, hashMap);
        }
    }

    private final a y0() {
        return (a) this.f57211h.getValue();
    }

    /* access modifiers changed from: private */
    public final PlaybackRecordDao z0() {
        return (PlaybackRecordDao) this.f57216m.getValue();
    }

    public final void G0(String str, LongVodPlayerConfigType longVodPlayerConfigType, List list, go.a aVar, LongVodPlayerView longVodPlayerView) {
        Intrinsics.h(longVodPlayerConfigType, "configType");
        Intrinsics.h(longVodPlayerView, "longVodPlayerView");
        this.f57208e = str;
        this.f57209f = longVodPlayerConfigType;
        this.f57210g = list;
        this.f57207d = aVar;
        this.f57206c = longVodPlayerView;
    }

    public void onCreate(Bundle bundle) {
        boolean z10;
        super.onCreate(bundle);
        setStyle(0, R$style.DownloadBottomDialogTheme);
        int i11 = a.f57217a[this.f57209f.ordinal()];
        if (i11 == 1) {
            x0("dialog_stream_speed");
            float a11 = com.transsion.player.longvideo.helper.v.f56919a.a();
            this.f57213j.clear();
            for (Float floatValue : this.f57212i) {
                float floatValue2 = floatValue.floatValue();
                if (a11 == floatValue2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                b bVar = new b(z10, String.valueOf(floatValue2), LongVodPlayerConfigType.SPEED);
                this.f57213j.add(bVar);
                if (bVar.e()) {
                    this.f57215l = bVar;
                }
            }
        } else if (i11 == 2) {
            x0("dialog_stream_resolution");
            List<b> list = this.f57210g;
            if (list != null) {
                for (b bVar2 : list) {
                    this.f57213j.add(bVar2);
                    if (bVar2.e()) {
                        this.f57215l = bVar2;
                    }
                }
                CollectionsKt.A(this.f57213j, ComparisonsKt.b(new c(), new d()));
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        int i11;
        int i12;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.ll_root);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, com.blankj.utilcode.util.i.e(48.0f));
        for (b bVar : this.f57213j) {
            Context context = view.getContext();
            Intrinsics.g(context, "getContext(...)");
            LongVodResolutionMemberView longVodResolutionMemberView = new LongVodResolutionMemberView(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
            longVodResolutionMemberView.setConfig(bVar, this.f57207d);
            longVodResolutionMemberView.setOnClickListener(new b(this, bVar));
            linearLayout.addView(longVodResolutionMemberView, layoutParams);
            this.f57214k.put(bVar, longVodResolutionMemberView);
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            if (c.f()) {
                i11 = com.tn.lib.widget.R$style.ActionSheetDialogLeft;
            } else {
                i11 = com.tn.lib.widget.R$style.ActionSheetDialogRight;
            }
            window.setWindowAnimations(i11);
            if (c.f()) {
                i12 = GravityCompat.START;
            } else {
                i12 = GravityCompat.END;
            }
            window.setGravity(i12);
            window.setDimAmount(0.0f);
            window.setBackgroundDrawable((Drawable) null);
            window.setLayout(a0.a(140.0f), -1);
            ImmersionBar with = ImmersionBar.with((DialogFragment) this);
            with.hideBar(BarHide.FLAG_HIDE_BAR);
            with.init();
        }
    }
}
