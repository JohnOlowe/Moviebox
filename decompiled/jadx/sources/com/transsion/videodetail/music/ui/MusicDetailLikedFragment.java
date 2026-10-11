package com.transsion.videodetail.music.ui;

import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import ao.e;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.f;
import com.transsion.videodetail.music.bean.MusicLikedUITypeEnum;
import com.transsion.videodetail.music.widget.MusicLikedListEmptyView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kx.a;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0016\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001e\u001a\u00020\b2\u000e\u0010\u0019\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\"\u0010!J\u0019\u0010#\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b#\u0010!J\u0019\u0010$\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b$\u0010!J\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\u0003J\u0015\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*JM\u0010/\u001a\u00020\b2>\b\u0002\u0010.\u001a8\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(\u0012\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\b\u0018\u00010+¢\u0006\u0004\b/\u00100JQ\u00103\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000628\u00102\u001a4\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\b\u0018\u00010+¢\u0006\u0004\b3\u00104RH\u00107\u001a4\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\b\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109RL\u0010<\u001a8\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(\u0012\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\b\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u00106R\u0018\u0010?\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lcom/transsion/videodetail/music/ui/MusicDetailLikedFragment;", "Lcom/transsion/videodetail/music/ui/BaseMusicLikedFragment;", "<init>", "()V", "Lao/e;", "mediaSource", "", "from", "", "M0", "(Lao/e;Ljava/lang/String;)V", "Lcom/transsion/videodetail/music/bean/MusicLikedUITypeEnum;", "x0", "()Lcom/transsion/videodetail/music/bean/MusicLikedUITypeEnum;", "initViewData", "loadDefaultData", "getPageName", "()Ljava/lang/String;", "subjectId", "path", "", "fromItemClick", "G0", "(Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "adapter", "Landroid/view/View;", "view", "", "position", "F0", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;Landroid/view/View;I)V", "onVideoPause", "(Lao/e;)V", "onVideoStart", "onCompletion", "H0", "E0", "showEmpty", "Lcom/transsion/player/orplayer/f;", "listener", "P0", "(Lcom/transsion/player/orplayer/f;)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "onItemCLick", "N0", "(Lkotlin/jvm/functions/Function2;)V", "total", "onPlayInfoCallback", "O0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "d", "Lkotlin/jvm/functions/Function2;", "mOnPlayInfoCallback", "e", "Lcom/transsion/player/orplayer/f;", "mPlayerListener", "f", "mOnItemCLick", "g", "Ljava/lang/String;", "mSubjectId", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MusicDetailLikedFragment extends BaseMusicLikedFragment {

    /* renamed from: d  reason: collision with root package name */
    private Function2 f69876d;

    /* renamed from: e  reason: collision with root package name */
    private f f69877e;

    /* renamed from: f  reason: collision with root package name */
    private Function2 f69878f;

    /* renamed from: g  reason: collision with root package name */
    private String f69879g;

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0082, code lost:
        if (r0 == null) goto L_0x0084;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002a, code lost:
        if (r4 == null) goto L_0x002c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void M0(ao.e r4, java.lang.String r5) {
        /*
            r3 = this;
            com.transsion.videodetail.music.adapter.a r4 = r3.t0()
            r0 = 0
            if (r4 == 0) goto L_0x002c
            java.util.List r4 = r4.getData()
            if (r4 == 0) goto L_0x002c
            kotlin.jvm.functions.Function2 r1 = r3.f69876d
            if (r1 == 0) goto L_0x0029
            int r2 = r3.p0()
            int r2 = r2 + 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r4 = r4.size()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r1.invoke(r2, r4)
            kotlin.Unit r4 = kotlin.Unit.f74408a
            goto L_0x002a
        L_0x0029:
            r4 = r0
        L_0x002a:
            if (r4 != 0) goto L_0x0049
        L_0x002c:
            kx.a r4 = kx.a.f75619a
            java.lang.String r1 = r3.getClassTag()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r1 = " --> onDataSet() --> 这个时候列表还没有数据展示 --> from = "
            r2.append(r1)
            r2.append(r5)
            java.lang.String r1 = r2.toString()
            r4.c(r1)
        L_0x0049:
            java.lang.String r4 = r3.f69879g
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L_0x00a2
            java.lang.String r4 = "onMusicChange()"
            boolean r4 = android.text.TextUtils.equals(r5, r4)
            if (r4 != 0) goto L_0x00a2
            com.transsion.videodetail.music.adapter.a r4 = r3.t0()
            if (r4 == 0) goto L_0x0084
            java.util.List r4 = r4.getData()
            if (r4 == 0) goto L_0x0084
            java.lang.String r5 = r3.f69879g
            int r5 = r3.q0(r5)
            kotlin.jvm.functions.Function2 r1 = r3.f69876d
            if (r1 == 0) goto L_0x0082
            int r5 = r5 + 1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            int r4 = r4.size()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r1.invoke(r5, r4)
            kotlin.Unit r0 = kotlin.Unit.f74408a
        L_0x0082:
            if (r0 != 0) goto L_0x009e
        L_0x0084:
            kx.a r4 = kx.a.f75619a
            java.lang.String r5 = r3.getClassTag()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r5 = " --> onDataSet() --> 这个时候列表还没有数据展示"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.c(r5)
        L_0x009e:
            java.lang.String r4 = ""
            r3.f69879g = r4
        L_0x00a2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.music.ui.MusicDetailLikedFragment.M0(ao.e, java.lang.String):void");
    }

    public void E0() {
        M0(s0(), "onDataSet()");
    }

    public void F0(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        a aVar = a.f75619a;
        String classTag = getClassTag();
        aVar.b(classTag + " --> onItemChildClick() --> position = " + i11 + " --> 内部处理排序");
    }

    public void G0(String str, String str2, boolean z10) {
        String str3;
        MediaItem i11;
        e s02 = s0();
        if (s02 == null || (i11 = s02.i()) == null) {
            str3 = null;
        } else {
            str3 = i11.getSubjectId();
        }
        if (TextUtils.equals(str3, str)) {
            a aVar = a.f75619a;
            String classTag = getClassTag();
            aVar.b(classTag + " --> onItemChildClick() --> subjectId = " + str + " --> path = " + str2 + " --> 当前正在播放");
            return;
        }
        K0(getPageName(), z10);
        a aVar2 = a.f75619a;
        String classTag2 = getClassTag();
        aVar2.b(classTag2 + " --> onItemChildClick() --> subjectId = " + str + " --> path = " + str2 + " --> 当前页面刷新");
        Function2 function2 = this.f69878f;
        if (function2 != null) {
            function2.invoke(str, str2);
        }
    }

    public void H0(e eVar) {
        M0(eVar, "onMusicChange()");
    }

    public final void N0(Function2 function2) {
        this.f69878f = function2;
    }

    public final void O0(String str, Function2 function2) {
        this.f69879g = str;
        this.f69876d = function2;
    }

    public final void P0(f fVar) {
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f69877e = fVar;
    }

    public String getPageName() {
        return "music_detail_liked_fragment";
    }

    public void initViewData() {
        MusicLikedListEmptyView musicLikedListEmptyView;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        super.initViewData();
        jx.e eVar = (jx.e) getMViewBinding();
        if (!(eVar == null || (appCompatTextView2 = eVar.f74283g) == null)) {
            appCompatTextView2.setVisibility(8);
        }
        jx.e eVar2 = (jx.e) getMViewBinding();
        if (!(eVar2 == null || (appCompatTextView = eVar2.f74282f) == null)) {
            appCompatTextView.setVisibility(8);
        }
        jx.e eVar3 = (jx.e) getMViewBinding();
        if (eVar3 != null && (musicLikedListEmptyView = eVar3.f74278b) != null) {
            musicLikedListEmptyView.setMusicLikedUIType(MusicLikedUITypeEnum.MUSIC_DETAIL);
        }
    }

    public void loadDefaultData() {
        super.loadDefaultData();
    }

    public void onCompletion(e eVar) {
        super.onCompletion(eVar);
        f fVar = this.f69877e;
        if (fVar != null) {
            fVar.onCompletion(eVar);
        }
    }

    public void onVideoPause(e eVar) {
        super.onVideoPause(eVar);
        f fVar = this.f69877e;
        if (fVar != null) {
            fVar.onVideoPause(eVar);
        }
    }

    public void onVideoStart(e eVar) {
        super.onVideoStart(eVar);
        f fVar = this.f69877e;
        if (fVar != null) {
            fVar.onVideoStart(eVar);
        }
    }

    public void showEmpty() {
        super.showEmpty();
        Function2 function2 = this.f69876d;
        if (function2 != null) {
            function2.invoke(0, 0);
        }
    }

    public MusicLikedUITypeEnum x0() {
        return MusicLikedUITypeEnum.MUSIC_DETAIL;
    }
}
