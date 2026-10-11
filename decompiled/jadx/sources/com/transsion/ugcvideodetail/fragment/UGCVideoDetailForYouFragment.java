package com.transsion.ugcvideodetail.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.router.Navigator;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.adapter.f;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCContentList;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDetailParams;
import com.transsion.ugcvideodetail.hepler.h;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import qv.e;

@SourceDebugExtension
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 T2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00014B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J%\u0010\u0014\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u001d\u0010\u0017\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u0017\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0012H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0005J\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u0005J\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\u0005J\u000f\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010\u0005J\u0017\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0012H\u0016¢\u0006\u0004\b-\u0010\u001bJ\u0017\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u0012H\u0016¢\u0006\u0004\b/\u0010\u001bJ\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102R\u001b\u00108\u001a\u0002038BX\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010FR\u0018\u0010M\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010FR\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010S\u001a\u0004\u0018\u00010!8BX\u0004¢\u0006\u0006\u001a\u0004\bR\u0010#¨\u0006U"}, d2 = {"Lcom/transsion/ugcvideodetail/fragment/UGCVideoDetailForYouFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lqv/e;", "Lix/a;", "<init>", "()V", "", "initExposureHelper", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "item", "", "position", "A0", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;I)V", "z0", "C0", "", "items", "", "hasMore", "D0", "(Ljava/util/List;Z)V", "v0", "E0", "(Ljava/util/List;)V", "q0", "F0", "(Z)V", "r0", "Landroid/view/LayoutInflater;", "inflater", "u0", "(Landroid/view/LayoutInflater;)Lqv/e;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "isShowPageStateLayoutTitle", "()Z", "receiveArguments", "initViewData", "initViewModel", "initListener", "retryLoadData", "onPause", "hidden", "onHiddenChanged", "fullscreen", "onScreenChange", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lcom/transsion/ugcvideodetail/viewmodel/UGCVideoDetailViewModel;", "a", "Lkotlin/Lazy;", "s0", "()Lcom/transsion/ugcvideodetail/viewmodel/UGCVideoDetailViewModel;", "mViewModel", "Lcom/transsion/ugcvideodetail/adapter/f;", "b", "Lcom/transsion/ugcvideodetail/adapter/f;", "forYouAdapter", "Lsj/b;", "c", "Lsj/b;", "exposureHelper", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDetailParams;", "d", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDetailParams;", "videoParams", "e", "Ljava/lang/String;", "pageName", "f", "playFromType", "g", "outSideVideoName", "h", "fromOptId", "", "i", "J", "pageLoadStartTime", "t0", "ugcVideoId", "j", "UGCVideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCVideoDetailForYouFragment extends PageStatusFragment<e> implements ix.a {

    /* renamed from: j  reason: collision with root package name */
    public static final a f68276j = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f68277a = FragmentViewModelLazyKt.a(this, Reflection.b(UGCVideoDetailViewModel.class), new UGCVideoDetailForYouFragment$special$$inlined$activityViewModels$default$1(this), new UGCVideoDetailForYouFragment$special$$inlined$activityViewModels$default$2(this));
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public f f68278b;

    /* renamed from: c  reason: collision with root package name */
    private sj.b f68279c;

    /* renamed from: d  reason: collision with root package name */
    private UGCVideoDetailParams f68280d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f68281e;

    /* renamed from: f  reason: collision with root package name */
    private String f68282f;

    /* renamed from: g  reason: collision with root package name */
    private String f68283g;

    /* renamed from: h  reason: collision with root package name */
    private String f68284h;

    /* renamed from: i  reason: collision with root package name */
    private long f68285i;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UGCVideoDetailForYouFragment a() {
            return new UGCVideoDetailForYouFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements sj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UGCVideoDetailForYouFragment f68286a;

        b(UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment) {
            this.f68286a = uGCVideoDetailForYouFragment;
        }

        public void a(int i11, long j11, View view) {
            UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment;
            String str;
            String str2;
            String str3;
            UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment = this.f68286a;
            try {
                Result.Companion companion = Result.Companion;
                f n02 = uGCVideoDetailForYouFragment.f68278b;
                if (n02 != null) {
                    UGCVideo uGCVideo = (UGCVideo) n02.getItem(i11);
                    if (uGCVideo != null) {
                        String o02 = uGCVideoDetailForYouFragment.f68281e;
                        if (o02 != null) {
                            Fragment parentFragment = uGCVideoDetailForYouFragment.getParentFragment();
                            if (parentFragment instanceof UGCVideoDetailBaseFragment) {
                                uGCVideoDetailBaseFragment = (UGCVideoDetailBaseFragment) parentFragment;
                            } else {
                                uGCVideoDetailBaseFragment = null;
                            }
                            h hVar = h.f68502a;
                            String p02 = uGCVideoDetailForYouFragment.t0();
                            if (uGCVideoDetailBaseFragment != null) {
                                str = uGCVideoDetailBaseFragment.C0();
                            } else {
                                str = null;
                            }
                            if (uGCVideoDetailBaseFragment != null) {
                                str2 = uGCVideoDetailBaseFragment.A0();
                            } else {
                                str2 = null;
                            }
                            if (uGCVideoDetailBaseFragment != null) {
                                str3 = uGCVideoDetailBaseFragment.z0();
                            } else {
                                str3 = null;
                            }
                            hVar.d(o02, uGCVideo, i11, j11, p02, str, str2, str3);
                        }
                    }
                }
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f68287a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f68287a = function1;
        }

        public final Function a() {
            return this.f68287a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f68287a.invoke(obj);
        }
    }

    private final void A0(UGCVideo uGCVideo, int i11) {
        UGCVideoDetailBaseFragment uGCVideoDetailBaseFragment;
        String str;
        String str2;
        String str3;
        Fragment parentFragment = getParentFragment();
        String str4 = null;
        if (parentFragment instanceof UGCVideoDetailBaseFragment) {
            uGCVideoDetailBaseFragment = (UGCVideoDetailBaseFragment) parentFragment;
        } else {
            uGCVideoDetailBaseFragment = null;
        }
        if (uGCVideoDetailBaseFragment != null) {
            str = uGCVideoDetailBaseFragment.C0();
        } else {
            str = null;
        }
        pv.b.a(uGCVideo, new q0(this, str));
        String str5 = this.f68281e;
        if (str5 != null) {
            h hVar = h.f68502a;
            String t02 = t0();
            if (uGCVideoDetailBaseFragment != null) {
                str2 = uGCVideoDetailBaseFragment.C0();
            } else {
                str2 = null;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str3 = uGCVideoDetailBaseFragment.A0();
            } else {
                str3 = null;
            }
            if (uGCVideoDetailBaseFragment != null) {
                str4 = uGCVideoDetailBaseFragment.z0();
            }
            hVar.c(str5, uGCVideo, i11, t02, str2, str3, str4);
        }
    }

    /* access modifiers changed from: private */
    public static final Navigator B0(UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment, String str, Navigator navigator) {
        Intrinsics.h(navigator, "navigator");
        return navigator.K("parent_video_id", uGCVideoDetailForYouFragment.t0()).K("parent_track_id", str);
    }

    private final void C0() {
        s0().U(true, t0(), this.f68283g);
    }

    private final void D0(List list, boolean z10) {
        List<Object> data;
        if (list.isEmpty()) {
            v0();
            return;
        }
        f fVar = this.f68278b;
        if (fVar == null || (data = fVar.getData()) == null || !data.isEmpty()) {
            q0(list);
        } else {
            E0(list);
        }
        F0(z10);
    }

    private final void E0(List list) {
        f fVar = this.f68278b;
        if (fVar != null) {
            fVar.n1(list);
        }
        showContentView();
    }

    private final void F0(boolean z10) {
        r6.f h02;
        r6.f h03;
        if (z10) {
            f fVar = this.f68278b;
            if (fVar != null && (h03 = fVar.h0()) != null) {
                h03.s();
                return;
            }
            return;
        }
        f fVar2 = this.f68278b;
        if (fVar2 != null && (h02 = fVar2.h0()) != null) {
            h02.t(false);
        }
    }

    private final void initExposureHelper() {
        RecyclerView recyclerView;
        sj.b bVar = new sj.b(0.6f, new b(this), false, 4, (DefaultConstructorMarker) null);
        bVar.n(2);
        e eVar = (e) getMViewBinding();
        if (!(eVar == null || (recyclerView = eVar.f76800b) == null)) {
            recyclerView.addOnScrollListener(bVar);
        }
        this.f68279c = bVar;
    }

    private final void q0(List list) {
        f fVar = this.f68278b;
        if (fVar != null) {
            fVar.q(list);
        }
    }

    private final void r0() {
        HashMap g11;
        if (this.f68285i > 0) {
            long currentTimeMillis = System.currentTimeMillis() - this.f68285i;
            hj.b logViewConfig = getLogViewConfig();
            if (logViewConfig != null && (g11 = logViewConfig.g()) != null) {
                String str = (String) g11.put("load_duration", String.valueOf(currentTimeMillis));
            }
        }
    }

    private final UGCVideoDetailViewModel s0() {
        return (UGCVideoDetailViewModel) this.f68277a.getValue();
    }

    /* access modifiers changed from: private */
    public final String t0() {
        UGCVideoDetailParams uGCVideoDetailParams = this.f68280d;
        if (uGCVideoDetailParams != null) {
            return uGCVideoDetailParams.getUgcVideoId();
        }
        return null;
    }

    private final void v0() {
        r6.f h02;
        List<Object> data;
        f fVar = this.f68278b;
        if (!(fVar == null || (data = fVar.getData()) == null || !data.isEmpty())) {
            showContentView();
            f fVar2 = this.f68278b;
            if (fVar2 != null) {
                fVar2.Y0(getEmptyView(false));
            }
        }
        f fVar3 = this.f68278b;
        if (fVar3 != null && (h02 = fVar3.h0()) != null) {
            h02.t(false);
        }
    }

    /* access modifiers changed from: private */
    public static final void w0(UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        UGCVideo uGCVideo;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 2000)) {
            Object item = baseQuickAdapter.getItem(i11);
            if (item instanceof UGCVideo) {
                uGCVideo = (UGCVideo) item;
            } else {
                uGCVideo = null;
            }
            if (uGCVideo != null) {
                uGCVideoDetailForYouFragment.A0(uGCVideo, i11);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void x0(UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment) {
        uGCVideoDetailForYouFragment.z0();
    }

    /* access modifiers changed from: private */
    public static final Unit y0(UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment, UGCContentList uGCContentList) {
        ArrayList arrayList;
        String str;
        boolean z10;
        Pager pager;
        List<UGCContent> items;
        uGCVideoDetailForYouFragment.r0();
        hj.b logViewConfig = uGCVideoDetailForYouFragment.getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        if (uGCContentList == null || (items = uGCContentList.getItems()) == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList();
            for (UGCContent video : items) {
                UGCVideo video2 = video.getVideo();
                if (video2 != null) {
                    arrayList.add(video2);
                }
            }
        }
        List U0 = CollectionsKt.U0(arrayList);
        if (uGCContentList == null || (pager = uGCContentList.getPager()) == null) {
            str = null;
        } else {
            str = pager.getNextPage();
        }
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        uGCVideoDetailForYouFragment.D0(U0, !z10);
        return Unit.f74408a;
    }

    private final void z0() {
        s0().U(false, t0(), this.f68283g);
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    /* JADX WARNING: type inference failed for: r0v10, types: [androidx.fragment.app.Fragment] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void initViewData() {
        /*
            r5 = this;
            r5.initExposureHelper()
            com.transsion.ugcvideodetail.adapter.f r0 = new com.transsion.ugcvideodetail.adapter.f
            r0.<init>()
            com.transsion.ugcvideodetail.fragment.o0 r1 = new com.transsion.ugcvideodetail.fragment.o0
            r1.<init>(r5)
            r0.w1(r1)
            r6.f r1 = r0.h0()
            r2 = 1
            r1.z(r2)
            r6.f r1 = r0.h0()
            r1.y(r2)
            r6.f r1 = r0.h0()
            r2 = 2
            r1.E(r2)
            r6.f r1 = r0.h0()
            com.transsion.ugcvideodetail.fragment.p0 r2 = new com.transsion.ugcvideodetail.fragment.p0
            r2.<init>(r5)
            r1.D(r2)
            r5.f68278b = r0
            g4.a r0 = r5.getMViewBinding()
            qv.e r0 = (qv.e) r0
            if (r0 == 0) goto L_0x0052
            androidx.recyclerview.widget.RecyclerView r0 = r0.f76800b
            if (r0 == 0) goto L_0x0052
            com.tn.lib.view.layoutmanager.NpaLinearLayoutManager r1 = new com.tn.lib.view.layoutmanager.NpaLinearLayoutManager
            android.content.Context r2 = r0.getContext()
            r1.<init>(r2)
            r0.setLayoutManager(r1)
            com.transsion.ugcvideodetail.adapter.f r1 = r5.f68278b
            r0.setAdapter(r1)
        L_0x0052:
            hj.b r0 = r5.getLogViewConfig()
            if (r0 == 0) goto L_0x0068
            java.util.HashMap r0 = r0.g()
            if (r0 == 0) goto L_0x0068
            java.lang.String r1 = "page_tab_name"
            java.lang.String r2 = "foryou"
            java.lang.Object r0 = r0.put(r1, r2)
            java.lang.String r0 = (java.lang.String) r0
        L_0x0068:
            hj.b r0 = r5.getLogViewConfig()
            r1 = 0
            if (r0 == 0) goto L_0x0087
            java.util.HashMap r0 = r0.g()
            if (r0 == 0) goto L_0x0087
            com.transsion.ugcvideodetail.api.bean.UGCVideoDetailParams r2 = r5.f68280d
            if (r2 == 0) goto L_0x007e
            java.lang.String r2 = r2.getOps()
            goto L_0x007f
        L_0x007e:
            r2 = r1
        L_0x007f:
            java.lang.String r3 = "ops"
            java.lang.Object r0 = r0.put(r3, r2)
            java.lang.String r0 = (java.lang.String) r0
        L_0x0087:
            hj.b r0 = r5.getLogViewConfig()
            java.lang.String r2 = ""
            if (r0 == 0) goto L_0x00a4
            java.util.HashMap r0 = r0.g()
            if (r0 == 0) goto L_0x00a4
            java.lang.String r3 = r5.t0()
            if (r3 != 0) goto L_0x009c
            r3 = r2
        L_0x009c:
            java.lang.String r4 = "content_id"
            java.lang.Object r0 = r0.put(r4, r3)
            java.lang.String r0 = (java.lang.String) r0
        L_0x00a4:
            hj.b r0 = r5.getLogViewConfig()
            if (r0 == 0) goto L_0x00c3
            java.util.HashMap r0 = r0.g()
            if (r0 == 0) goto L_0x00c3
            com.transsion.ugcvideodetail.api.bean.UGCVideoDetailParams r3 = r5.f68280d
            if (r3 == 0) goto L_0x00ba
            java.lang.String r3 = r3.getCollectionId()
            if (r3 != 0) goto L_0x00bb
        L_0x00ba:
            r3 = r2
        L_0x00bb:
            java.lang.String r4 = "belong_to_collection_id"
            java.lang.Object r0 = r0.put(r4, r3)
            java.lang.String r0 = (java.lang.String) r0
        L_0x00c3:
            hj.b r0 = r5.getLogViewConfig()
            if (r0 == 0) goto L_0x00e3
            java.util.HashMap r0 = r0.g()
            if (r0 == 0) goto L_0x00e3
            com.transsion.ugcvideodetail.api.bean.UGCVideoDetailParams r3 = r5.f68280d
            if (r3 == 0) goto L_0x00db
            java.lang.String r3 = r3.getSubjectId()
            if (r3 != 0) goto L_0x00da
            goto L_0x00db
        L_0x00da:
            r2 = r3
        L_0x00db:
            java.lang.String r3 = "refer_subject_id"
            java.lang.Object r0 = r0.put(r3, r2)
            java.lang.String r0 = (java.lang.String) r0
        L_0x00e3:
            hj.b r0 = r5.getLogViewConfig()
            if (r0 == 0) goto L_0x00f9
            java.util.HashMap r0 = r0.g()
            if (r0 == 0) goto L_0x00f9
            java.lang.String r2 = "content_type"
            java.lang.String r3 = "ugc_video"
            java.lang.Object r0 = r0.put(r2, r3)
            java.lang.String r0 = (java.lang.String) r0
        L_0x00f9:
            java.lang.String r0 = r5.f68284h
            if (r0 == 0) goto L_0x0111
            hj.b r2 = r5.getLogViewConfig()
            if (r2 == 0) goto L_0x0111
            java.util.HashMap r2 = r2.g()
            if (r2 == 0) goto L_0x0111
            java.lang.String r3 = "from_opt_id"
            java.lang.Object r0 = r2.put(r3, r0)
            java.lang.String r0 = (java.lang.String) r0
        L_0x0111:
            androidx.fragment.app.Fragment r0 = r5.getParentFragment()
            boolean r2 = r0 instanceof com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment
            if (r2 == 0) goto L_0x011c
            r1 = r0
            com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment r1 = (com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment) r1
        L_0x011c:
            if (r1 == 0) goto L_0x016a
            hj.b r0 = r5.getLogViewConfig()
            if (r0 == 0) goto L_0x0136
            java.util.HashMap r0 = r0.g()
            if (r0 == 0) goto L_0x0136
            java.lang.String r2 = "track_id"
            java.lang.String r3 = r1.C0()
            java.lang.Object r0 = r0.put(r2, r3)
            java.lang.String r0 = (java.lang.String) r0
        L_0x0136:
            java.lang.String r0 = r1.A0()
            if (r0 == 0) goto L_0x0150
            hj.b r2 = r5.getLogViewConfig()
            if (r2 == 0) goto L_0x0150
            java.util.HashMap r2 = r2.g()
            if (r2 == 0) goto L_0x0150
            java.lang.String r3 = "parent_track_id"
            java.lang.Object r0 = r2.put(r3, r0)
            java.lang.String r0 = (java.lang.String) r0
        L_0x0150:
            java.lang.String r0 = r1.z0()
            if (r0 == 0) goto L_0x016a
            hj.b r1 = r5.getLogViewConfig()
            if (r1 == 0) goto L_0x016a
            java.util.HashMap r1 = r1.g()
            if (r1 == 0) goto L_0x016a
            java.lang.String r2 = "parent_content_id"
            java.lang.Object r0 = r1.put(r2, r0)
            java.lang.String r0 = (java.lang.String) r0
        L_0x016a:
            r5.C0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.fragment.UGCVideoDetailForYouFragment.initViewData():void");
    }

    public void initViewModel() {
        s0().I().j(getViewLifecycleOwner(), new c(new n0(this)));
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public hj.b newLogViewConfig() {
        String str = this.f68281e;
        if (str == null) {
            str = "/ugc_video/detail";
        }
        return new hj.b(str, false, 2, (DefaultConstructorMarker) null);
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (isResumed()) {
            if (z10) {
                sj.b bVar = this.f68279c;
                if (bVar != null) {
                    bVar.f();
                }
                logPause();
            } else {
                logResume();
            }
        }
        k.h((String) null, this, z10, (String) null, 9, (Object) null);
    }

    public void onPause() {
        super.onPause();
        sj.b bVar = this.f68279c;
        if (bVar != null) {
            bVar.f();
        }
    }

    public void onScreenChange(boolean z10) {
        r6.f h02;
        f fVar = this.f68278b;
        if (fVar != null && (h02 = fVar.h0()) != null) {
            h02.y(!z10);
            a.C0299a aVar = lg.a.f27369a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onScreenChange: fullscreen=");
            sb2.append(z10);
            sb2.append(", isAutoLoadMore=");
            sb2.append(!z10);
            a.C0299a.f(aVar, "UGCVideoDetailForYouFragment", sb2.toString(), false, 4, (Object) null);
        }
    }

    public void receiveArguments() {
        Serializable serializable;
        UGCVideoDetailParams uGCVideoDetailParams;
        String str;
        String str2;
        String str3;
        this.f68285i = System.currentTimeMillis();
        Bundle arguments = getArguments();
        String str4 = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("video_params");
        } else {
            serializable = null;
        }
        if (serializable instanceof UGCVideoDetailParams) {
            uGCVideoDetailParams = (UGCVideoDetailParams) serializable;
        } else {
            uGCVideoDetailParams = null;
        }
        this.f68280d = uGCVideoDetailParams;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            str = arguments2.getString("page_name");
        } else {
            str = null;
        }
        this.f68281e = str;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (str2 = arguments3.getString(NativeComponentConstants.KEY_COMPONENT_TYPE)) == null) {
            str2 = "TYPE_ONLINE";
        }
        this.f68282f = str2;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            str3 = arguments4.getString("from_opt_id");
        } else {
            str3 = null;
        }
        this.f68284h = str3;
        if (Intrinsics.c(this.f68282f, "TYPE_LOCAL_OUT")) {
            Bundle arguments5 = getArguments();
            if (arguments5 != null) {
                str4 = arguments5.getString("content_name");
            }
            this.f68283g = str4;
        }
    }

    /* renamed from: u0 */
    public e getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        e c11 = e.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initListener() {
    }

    public void retryLoadData() {
    }
}
