package com.transsnet.downloader.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import bg.c;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.noober.background.view.BLConstraintLayout;
import com.noober.background.view.BLTextView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.tn.lib.widget.R$string;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.moviedetailapi.bean.DownloadResolutionItem;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.adapter.r;
import java.util.Collection;
import java.util.List;
import jn.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import nh.m;
import py.y0;
import uh.b;
import zm.a;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ'\u0010\u0017\u001a\u00020\f2\u000e\u0010\u0015\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00142\u0006\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u0012J\u0015\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b \u0010\u0012J#\u0010%\u001a\u00020\f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010$\u001a\u00020\t¢\u0006\u0004\b%\u0010&J#\u0010)\u001a\u00020\f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020'0!2\u0006\u0010(\u001a\u00020\t¢\u0006\u0004\b)\u0010&J'\u0010,\u001a\u00020\f2\u0018\u0010+\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\f0*¢\u0006\u0004\b,\u0010-J'\u0010.\u001a\u00020\f2\u0018\u0010+\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\f0*¢\u0006\u0004\b.\u0010-J\u001b\u00100\u001a\u00020\f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0/¢\u0006\u0004\b0\u00101J\u001b\u00102\u001a\u00020\f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0/¢\u0006\u0004\b2\u00101J\u0017\u00105\u001a\u00020\f2\b\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b5\u00106R\u0014\u00109\u001a\u0002038\u0002XD¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR*\u0010G\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\f\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR*\u0010I\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\f\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010FR\u001e\u0010L\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001e\u0010N\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010KR\u0016\u0010P\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010?R\u0016\u0010R\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010?R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010\u0010\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010?R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006W"}, d2 = {"Lcom/transsnet/downloader/widget/DownloadResolutionTabView;", "Lcom/noober/background/view/BLConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "n", "()V", "p", "curSeason", "t", "(I)V", "l", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "adapter", "position", "o", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;I)V", "Lcom/transsion/moviedetailapi/bean/Subject;", "subject", "setSubject", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "seasons", "setSeasons", "season", "setSeason", "", "Lcom/transsion/moviedetailapi/bean/DownloadResolutionItem;", "data", "resolutionPosition", "setResolutionContentData", "(Ljava/util/List;I)V", "Lcom/transsion/moviedetailapi/bean/DubsInfo;", "audioPosition", "setAudioContentData", "Lkotlin/Function2;", "listener", "setResolutionItemClickListener", "(Lkotlin/jvm/functions/Function2;)V", "setAudioItemClickListener", "Lkotlin/Function0;", "setSeasonClickListener", "(Lkotlin/jvm/functions/Function0;)V", "setAudioClickListener", "", "name", "updateAudioTrack", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "TAG", "Lpy/y0;", "b", "Lpy/y0;", "viewBinding", "c", "I", "dp16", "Lcom/transsnet/downloader/adapter/r;", "d", "Lcom/transsnet/downloader/adapter/r;", "resolutionTabAdapter", "e", "Lkotlin/jvm/functions/Function2;", "resolutionItemClickListener", "f", "audioItemClickListener", "g", "Lkotlin/jvm/functions/Function0;", "audioClickListener", "h", "seasonClickListener", "i", "curResPosition", "j", "curAudioPosition", "k", "Lcom/transsion/moviedetailapi/bean/Subject;", "m", "Ljava/lang/Integer;", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
@SuppressLint({"ViewConstructor"})
/* compiled from: source */
public final class DownloadResolutionTabView extends BLConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    private final String f72089a;

    /* renamed from: b  reason: collision with root package name */
    private final y0 f72090b;

    /* renamed from: c  reason: collision with root package name */
    private final int f72091c;

    /* renamed from: d  reason: collision with root package name */
    private r f72092d;

    /* renamed from: e  reason: collision with root package name */
    private Function2 f72093e;

    /* renamed from: f  reason: collision with root package name */
    private Function2 f72094f;

    /* renamed from: g  reason: collision with root package name */
    private Function0 f72095g;

    /* renamed from: h  reason: collision with root package name */
    private Function0 f72096h;

    /* renamed from: i  reason: collision with root package name */
    private int f72097i;

    /* renamed from: j  reason: collision with root package name */
    private int f72098j;

    /* renamed from: k  reason: collision with root package name */
    private Subject f72099k;

    /* renamed from: l  reason: collision with root package name */
    private int f72100l;

    /* renamed from: m  reason: collision with root package name */
    private Integer f72101m;

    /* compiled from: source */
    public static final class a implements zm.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadResolutionTabView f72102a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ BaseQuickAdapter f72103b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f72104c;

        a(DownloadResolutionTabView downloadResolutionTabView, BaseQuickAdapter baseQuickAdapter, int i11) {
            this.f72102a = downloadResolutionTabView;
            this.f72103b = baseQuickAdapter;
            this.f72104c = i11;
        }

        public void a(MemberCheckResult memberCheckResult) {
            a.C0734a.f(this, memberCheckResult);
        }

        public void b(MemberCheckResult memberCheckResult) {
            a.C0734a.d(this, memberCheckResult);
        }

        public void c(MemberCheckResult memberCheckResult) {
            a.C0734a.g(this, memberCheckResult);
        }

        public void d(MemberCheckResult memberCheckResult) {
            a.C0734a.e(this, memberCheckResult);
        }

        public void e() {
            a.C0734a.c(this);
            DownloadResolutionTabView downloadResolutionTabView = this.f72102a;
            BaseQuickAdapter baseQuickAdapter = this.f72103b;
            Intrinsics.e(baseQuickAdapter);
            downloadResolutionTabView.o(baseQuickAdapter, this.f72104c);
        }

        public void f(MemberCheckResult memberCheckResult) {
            a.C0734a.a(this, memberCheckResult);
        }

        public void onFail(String str) {
            Intrinsics.h(str, "errorMsg");
            a.C0734a.b(this, str);
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "co_mem", "DownloadResolutionTabView --> initRvAndAdapter() --> 剧集选择分辨率 -->  " + str, false, 4, (Object) null);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DownloadResolutionTabView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final void l() {
        r rVar = new r();
        rVar.E1(this.f72099k);
        rVar.w1(new v(this));
        this.f72092d = rVar;
        RecyclerView recyclerView = this.f72090b.f76707h;
        recyclerView.setLayoutManager(new NpaGridLayoutManager(recyclerView.getContext(), 4));
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new ig.a(dk.a.b(8), 0, 0, 0));
        }
        recyclerView.setAdapter(this.f72092d);
    }

    /* access modifiers changed from: private */
    public static final void m(DownloadResolutionTabView downloadResolutionTabView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        DownloadResolutionItem downloadResolutionItem;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (i11 != downloadResolutionTabView.f72097i) {
            if (!m.f34545a.e()) {
                b.f35468a.d(R$string.no_network_tips);
                return;
            }
            Object f02 = baseQuickAdapter.f0(i11);
            if (f02 instanceof DownloadResolutionItem) {
                downloadResolutionItem = (DownloadResolutionItem) f02;
            } else {
                downloadResolutionItem = null;
            }
            if (downloadResolutionItem != null) {
                IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
                if (iMemberApi != null) {
                    iMemberApi.o(Integer.valueOf(downloadResolutionItem.getResolution()), new a(downloadResolutionTabView, baseQuickAdapter, i11));
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0011, code lost:
        if (r0 == null) goto L_0x0013;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void n() {
        /*
            r3 = this;
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            if (r0 == 0) goto L_0x0013
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
            kotlin.jvm.internal.Intrinsics.f(r0, r1)
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = (androidx.constraintlayout.widget.ConstraintLayout.b) r0
            if (r0 != 0) goto L_0x001a
        L_0x0013:
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = new androidx.constraintlayout.widget.ConstraintLayout$b
            r1 = -1
            r2 = -2
            r0.<init>((int) r1, (int) r2)
        L_0x001a:
            int r1 = r3.f72091c
            r0.setMarginStart(r1)
            int r1 = r3.f72091c
            r0.setMarginEnd(r1)
            r3.setLayoutParams(r0)
            r3.l()
            r3.p()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.widget.DownloadResolutionTabView.n():void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: com.transsion.moviedetailapi.bean.DownloadResolutionItem} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o(com.chad.library.adapter.base.BaseQuickAdapter r4, int r5) {
        /*
            r3 = this;
            r0 = 0
            int r1 = r3.f72097i     // Catch:{ all -> 0x000e }
            java.lang.Object r1 = r4.f0(r1)     // Catch:{ all -> 0x000e }
            boolean r2 = r1 instanceof com.transsion.moviedetailapi.bean.DownloadResolutionItem     // Catch:{ all -> 0x000e }
            if (r2 == 0) goto L_0x0010
            com.transsion.moviedetailapi.bean.DownloadResolutionItem r1 = (com.transsion.moviedetailapi.bean.DownloadResolutionItem) r1     // Catch:{ all -> 0x000e }
            goto L_0x0011
        L_0x000e:
            r1 = move-exception
            goto L_0x001f
        L_0x0010:
            r1 = r0
        L_0x0011:
            if (r1 == 0) goto L_0x0017
            r2 = 0
            r1.setSelected(r2)     // Catch:{ all -> 0x000e }
        L_0x0017:
            int r1 = r3.f72097i     // Catch:{ all -> 0x000e }
            java.lang.Boolean r2 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x000e }
            r4.notifyItemChanged(r1, r2)     // Catch:{ all -> 0x000e }
            goto L_0x0022
        L_0x001f:
            r1.printStackTrace()
        L_0x0022:
            java.lang.Object r1 = r4.f0(r5)
            boolean r2 = r1 instanceof com.transsion.moviedetailapi.bean.DownloadResolutionItem
            if (r2 == 0) goto L_0x002d
            r0 = r1
            com.transsion.moviedetailapi.bean.DownloadResolutionItem r0 = (com.transsion.moviedetailapi.bean.DownloadResolutionItem) r0
        L_0x002d:
            if (r0 == 0) goto L_0x0033
            r1 = 1
            r0.setSelected(r1)
        L_0x0033:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r4.notifyItemChanged(r5, r1)
            r3.f72097i = r5
            if (r0 == 0) goto L_0x0047
            kotlin.jvm.functions.Function2 r4 = r3.f72093e
            if (r4 == 0) goto L_0x0047
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.invoke(r5, r0)
        L_0x0047:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.widget.DownloadResolutionTabView.o(com.chad.library.adapter.base.BaseQuickAdapter, int):void");
    }

    private final void p() {
        this.f72090b.f76701b.setOnClickListener(new s(this));
        this.f72090b.f76708i.setOnClickListener(new t(this));
        this.f72090b.f76705f.setOnClickListener(new u(this));
    }

    /* access modifiers changed from: private */
    public static final void q(DownloadResolutionTabView downloadResolutionTabView, View view) {
        String str;
        Navigator K = TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SUBJECT_DETAIL");
        Subject subject = downloadResolutionTabView.f72099k;
        if (subject != null) {
            str = subject.getSubjectId();
        } else {
            str = null;
        }
        Navigator.x(K.K("subject_id", str), downloadResolutionTabView.getContext(), (c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void r(DownloadResolutionTabView downloadResolutionTabView, View view) {
        a.C0299a.f(lg.a.f27369a, "DownloadDialog", "innerTvTitle click then switch audio track", false, 4, (Object) null);
        Function0 function0 = downloadResolutionTabView.f72095g;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* access modifiers changed from: private */
    public static final void s(DownloadResolutionTabView downloadResolutionTabView, View view) {
        a.C0299a.f(lg.a.f27369a, "DownloadDialog", "Switch seasons", false, 4, (Object) null);
        com.blankj.utilcode.util.a.b();
        Function0 function0 = downloadResolutionTabView.f72096h;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void t(int i11) {
        this.f72100l = i11;
        Subject subject = this.f72099k;
        String str = null;
        if (subject == null || !subject.isTvType()) {
            Subject subject2 = this.f72099k;
            if (subject2 == null || !subject2.isEduType()) {
                BLTextView bLTextView = this.f72090b.f76705f;
                Intrinsics.g(bLTextView, "ivSeasons");
                jg.c.g(bLTextView);
                return;
            }
            BLTextView bLTextView2 = this.f72090b.f76705f;
            Context context = getContext();
            if (context != null) {
                str = context.getString(com.transsnet.downloader.R$string.download_video_detail_unit_index, new Object[]{f.a(i11)});
            }
            bLTextView2.setText(str);
            return;
        }
        BLTextView bLTextView3 = this.f72090b.f76705f;
        Context context2 = getContext();
        if (context2 != null) {
            str = context2.getString(com.transsnet.downloader.R$string.download_video_detail_season_index, new Object[]{f.a(i11)});
        }
        bLTextView3.setText(str);
    }

    public final void setAudioClickListener(Function0<Unit> function0) {
        Intrinsics.h(function0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f72095g = function0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x003e, code lost:
        if (r8.size() > 1) goto L_0x0042;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setAudioContentData(java.util.List<com.transsion.moviedetailapi.bean.DubsInfo> r8, int r9) {
        /*
            r7 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.h(r8, r0)
            lg.a$a r1 = lg.a.f27369a
            int r0 = r8.size()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "setAudioContentData size:"
            r2.append(r3)
            r2.append(r0)
            java.lang.String r3 = r2.toString()
            r5 = 4
            r6 = 0
            java.lang.String r2 = "DownloadDialog"
            r4 = 0
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)
            r7.f72098j = r9
            py.y0 r0 = r7.f72090b
            com.noober.background.view.BLTextView r0 = r0.f76708i
            java.lang.String r1 = "tvLanguage"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)
            r1 = r8
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r2 = 0
            if (r1 != 0) goto L_0x0041
            int r1 = r8.size()
            r3 = 1
            if (r1 <= r3) goto L_0x0041
            goto L_0x0042
        L_0x0041:
            r3 = r2
        L_0x0042:
            if (r3 == 0) goto L_0x0045
            goto L_0x0047
        L_0x0045:
            r2 = 8
        L_0x0047:
            r0.setVisibility(r2)
            if (r9 < 0) goto L_0x0063
            int r0 = r8.size()
            if (r9 >= r0) goto L_0x0063
            py.y0 r0 = r7.f72090b
            com.noober.background.view.BLTextView r0 = r0.f76708i
            java.lang.Object r8 = r8.get(r9)
            com.transsion.moviedetailapi.bean.DubsInfo r8 = (com.transsion.moviedetailapi.bean.DubsInfo) r8
            java.lang.String r8 = r8.getLanName()
            r0.setText(r8)
        L_0x0063:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.widget.DownloadResolutionTabView.setAudioContentData(java.util.List, int):void");
    }

    public final void setAudioItemClickListener(Function2<? super Integer, ? super DubsInfo, Unit> function2) {
        Intrinsics.h(function2, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f72094f = function2;
    }

    public final void setResolutionContentData(List<DownloadResolutionItem> list, int i11) {
        Intrinsics.h(list, "data");
        RecyclerView recyclerView = this.f72090b.f76707h;
        Intrinsics.g(recyclerView, "qualityRecyclerView");
        jg.c.k(recyclerView);
        View view = this.f72090b.f76710k;
        Intrinsics.g(view, "vLine");
        jg.c.k(view);
        this.f72097i = i11;
        r rVar = this.f72092d;
        if (rVar != null) {
            Collection collection = list;
            rVar.n1(collection);
            if (!collection.isEmpty()) {
                o(rVar, i11);
            }
        }
    }

    public final void setResolutionItemClickListener(Function2<? super Integer, ? super DownloadResolutionItem, Unit> function2) {
        Intrinsics.h(function2, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f72093e = function2;
    }

    public final void setSeason(int i11) {
        t(i11);
    }

    public final void setSeasonClickListener(Function0<Unit> function0) {
        Intrinsics.h(function0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f72096h = function0;
    }

    public final void setSeasons(int i11) {
        this.f72101m = Integer.valueOf(i11);
        if (i11 <= 1) {
            BLTextView bLTextView = this.f72090b.f76705f;
            Intrinsics.g(bLTextView, "ivSeasons");
            jg.c.g(bLTextView);
            return;
        }
        BLTextView bLTextView2 = this.f72090b.f76705f;
        Intrinsics.g(bLTextView2, "ivSeasons");
        jg.c.k(bLTextView2);
    }

    public final void setSubject(Subject subject) {
        ResourceDetectors resourceDetectors;
        Intrinsics.h(subject, "subject");
        this.f72099k = subject;
        List<ResourceDetectors> resourceDetectors2 = subject.getResourceDetectors();
        if (resourceDetectors2 != null && (resourceDetectors = (ResourceDetectors) CollectionsKt.k0(resourceDetectors2)) != null) {
            this.f72090b.f76703d.setText(resourceDetectors.getUploadBy());
        }
    }

    public final void updateAudioTrack(String str) {
        this.f72090b.f76708i.setText(str);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DownloadResolutionTabView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DownloadResolutionTabView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f72089a = "DownloadResolutionTabView";
        this.f72091c = a0.a(16.0f);
        this.f72097i = -1;
        this.f72098j = -1;
        this.f72100l = 1;
        View.inflate(context, R$layout.layout_download_re_resolution_tab, this);
        y0 a11 = y0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f72090b = a11;
        n();
    }
}
