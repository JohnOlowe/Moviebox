package com.transsion.audio.fragment;

import ak.k;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ao.e;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.transsion.audio.adapter.c;
import com.transsion.audio.player.AudioPlayer;
import com.transsion.audio.viewmodel.HistoryListManager;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.p008enum.PlayMimeType;
import com.transsion.room.api.IAudioApi;
import com.transsion.web.api.WebConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mo.d;

@SourceDebugExtension
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001-B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u001b\u0010\u000b\u001a\u00020\u0006*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u001f\u0010\u0011\u001a\u00020\u00062\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\u0019\u0010\"\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b&\u0010'J!\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b,\u0010#R\u0016\u0010/\u001a\u00020\b8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b-\u0010.R\u001d\u00105\u001a\u0004\u0018\u0001008BX\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006?"}, d2 = {"Lcom/transsion/audio/fragment/RecentListFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lbj/b;", "Lcom/transsion/player/orplayer/f;", "<init>", "()V", "", "j0", "Lcom/transsion/audio/adapter/c;", "Lcom/transsion/baselib/db/audio/AudioBean;", "item", "f0", "(Lcom/transsion/audio/adapter/c;Lcom/transsion/baselib/db/audio/AudioBean;)V", "h0", "loadData", "", "list", "l0", "(Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "g0", "(Landroid/view/LayoutInflater;)Lbj/b;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "onResume", "onPause", "Lao/e;", "mediaSource", "onPrepare", "(Lao/e;)V", "", "progress", "onProgress", "(JLao/e;)V", "Lcom/transsion/player/orplayer/PlayError;", "errorInfo", "onPlayError", "(Lcom/transsion/player/orplayer/PlayError;Lao/e;)V", "onCompletion", "a", "Lcom/transsion/audio/adapter/c;", "mAdapter", "Lcom/transsion/room/api/IAudioApi;", "b", "Lkotlin/Lazy;", "getMAudioApi", "()Lcom/transsion/room/api/IAudioApi;", "mAudioApi", "", "c", "Ljava/lang/String;", "previousUrl", "Ljava/util/concurrent/atomic/AtomicBoolean;", "d", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mIsStop", "e", "Audio_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class RecentListFragment extends BaseFragment<bj.b> implements f {

    /* renamed from: e  reason: collision with root package name */
    public static final a f52152e = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private com.transsion.audio.adapter.c f52153a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f52154b = LazyKt.b(new e());

    /* renamed from: c  reason: collision with root package name */
    private String f52155c = "";
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public AtomicBoolean f52156d = new AtomicBoolean(false);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements c.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RecentListFragment f52157a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.transsion.audio.adapter.c f52158b;

        b(RecentListFragment recentListFragment, com.transsion.audio.adapter.c cVar) {
            this.f52157a = recentListFragment;
            this.f52158b = cVar;
        }

        public void a(AudioBean audioBean) {
            Intrinsics.h(audioBean, WebConstants.FIELD_ITEM);
            this.f52157a.f0(this.f52158b, audioBean);
        }

        public void b(AudioBean audioBean) {
            long j11;
            long j12;
            Intrinsics.h(audioBean, WebConstants.FIELD_ITEM);
            boolean z10 = true;
            long j13 = 0;
            Class<IAudioApi> cls = IAudioApi.class;
            if (!AudioPlayer.f52190i.a().y(audioBean)) {
                Long readProcess = audioBean.getReadProcess();
                if (readProcess != null) {
                    j11 = readProcess.longValue();
                } else {
                    j11 = 0;
                }
                Long duration = audioBean.getDuration();
                if (duration != null) {
                    j12 = duration.longValue();
                } else {
                    j12 = -500;
                }
                if (j11 < j12) {
                    z10 = false;
                }
                if (audioBean.getStatus() == 6 || z10) {
                    audioBean.setReadProcess(0L);
                }
                this.f52157a.f52156d.set(false);
                audioBean.setStatus(3);
                IAudioApi iAudioApi = (IAudioApi) TheRouter.d(cls, new Object[0]);
                if (iAudioApi != null) {
                    iAudioApi.d(audioBean, false);
                }
            } else if (audioBean.getStatus() == 3) {
                this.f52157a.f52156d.set(true);
                audioBean.setStatus(4);
                IAudioApi iAudioApi2 = (IAudioApi) TheRouter.d(cls, new Object[0]);
                if (iAudioApi2 != null) {
                    iAudioApi2.stop();
                }
            } else {
                this.f52157a.f52156d.set(false);
                audioBean.setStatus(3);
                IAudioApi iAudioApi3 = (IAudioApi) TheRouter.d(cls, new Object[0]);
                if (iAudioApi3 != null) {
                    iAudioApi3.prepare();
                }
            }
            RecentListFragment recentListFragment = this.f52157a;
            Long readProcess2 = audioBean.getReadProcess();
            if (readProcess2 != null) {
                j13 = readProcess2.longValue();
            }
            recentListFragment.onProgress(j13, new e(audioBean.getAudioUrl(), audioBean.getAudioUrl(), 0, (PlayMimeType) null, (MediaItem) null, 28, (DefaultConstructorMarker) null));
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f52159a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f52159a = function1;
        }

        public final Function a() {
            return this.f52159a;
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
            this.f52159a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public final void f0(com.transsion.audio.adapter.c cVar, AudioBean audioBean) {
        if (audioBean.getStatus() == 3) {
            AudioPlayer.f52190i.a().T();
        }
        com.transsion.audio.adapter.c cVar2 = this.f52153a;
        if (cVar2 == null) {
            Intrinsics.z("mAdapter");
            cVar2 = null;
        }
        cVar2.notifyItemRemoved(cVar.g0(audioBean));
        cVar.getData().remove(audioBean);
        HistoryListManager.f52262e.b().o(audioBean);
    }

    private final IAudioApi getMAudioApi() {
        return (IAudioApi) this.f52154b.getValue();
    }

    private final void h0() {
        HistoryListManager.f52262e.b().p().j(this, new c(new f(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit i0(RecentListFragment recentListFragment, List list) {
        recentListFragment.l0(list);
        return Unit.f74408a;
    }

    private final void j0() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        ViewGroup.LayoutParams layoutParams;
        Fragment parentFragment = getParentFragment();
        Intrinsics.f(parentFragment, "null cannot be cast to non-null type com.transsion.audio.fragment.AudioBottomSheetFragment");
        AudioBottomSheetFragment audioBottomSheetFragment = (AudioBottomSheetFragment) parentFragment;
        bj.b bVar = (bj.b) getMViewBinding();
        if (!(bVar == null || (recyclerView3 = bVar.f50293b) == null || (layoutParams = recyclerView3.getLayoutParams()) == null)) {
            layoutParams.height = audioBottomSheetFragment.D0() - a0.a(48.0f);
        }
        bj.b bVar2 = (bj.b) getMViewBinding();
        if (!(bVar2 == null || (recyclerView2 = bVar2.f50293b) == null)) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        com.transsion.audio.adapter.c cVar = new com.transsion.audio.adapter.c(new ArrayList());
        cVar.w1(new g());
        cVar.I1(new b(this, cVar));
        this.f52153a = cVar;
        bj.b bVar3 = (bj.b) getMViewBinding();
        if (bVar3 != null && (recyclerView = bVar3.f50293b) != null) {
            com.transsion.audio.adapter.c cVar2 = this.f52153a;
            if (cVar2 == null) {
                Intrinsics.z("mAdapter");
                cVar2 = null;
            }
            recyclerView.setAdapter(cVar2);
        }
    }

    /* access modifiers changed from: private */
    public static final void k0(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof AudioBean) {
            AudioBean audioBean = (AudioBean) item;
            if (TextUtils.isEmpty(audioBean.getPostId())) {
                uh.b.f35468a.e("This page is unavailable");
            } else {
                k.p(TheRouter.c("/post/detail").K(WebConstants.PAGE_FROM, "audio_list").K("id", audioBean.getPostId()).K("media_type", MediaType.AUDIO.getValue()).z("video_load_more", true));
            }
        }
    }

    private final void l0(List list) {
        com.transsion.audio.adapter.c cVar = null;
        if (list == null || list.isEmpty()) {
            com.transsion.audio.adapter.c cVar2 = this.f52153a;
            if (cVar2 == null) {
                Intrinsics.z("mAdapter");
                cVar2 = null;
            }
            r6.f.u(cVar2.h0(), false, 1, (Object) null);
            return;
        }
        com.transsion.audio.adapter.c cVar3 = this.f52153a;
        if (cVar3 == null) {
            Intrinsics.z("mAdapter");
        } else {
            cVar = cVar3;
        }
        cVar.n1(list);
    }

    private final void loadData() {
        HistoryListManager.f52262e.b().r();
    }

    /* access modifiers changed from: private */
    public static final IAudioApi mAudioApi_delegate$lambda$0() {
        return (IAudioApi) TheRouter.d(IAudioApi.class, new Object[0]);
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    /* renamed from: g0 */
    public bj.b getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        bj.b c11 = bj.b.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        j0();
        h0();
    }

    public void lazyLoadData() {
        loadData();
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e eVar) {
        f.a.c(this, eVar);
    }

    public void onBufferedPosition(long j11, e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onCompletion(e eVar) {
        String str;
        String str2;
        f.a.e(this, eVar);
        com.transsion.audio.adapter.c cVar = this.f52153a;
        if (cVar == null) {
            Intrinsics.z("mAdapter");
            cVar = null;
        }
        int i11 = 0;
        for (Object next : cVar.getData()) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            AudioBean audioBean = (AudioBean) next;
            if (eVar != null) {
                str = eVar.k();
            } else {
                str = null;
            }
            if (TextUtils.equals(str, audioBean.getAudioUrl())) {
                audioBean.setStatus(6);
                com.transsion.audio.adapter.c cVar2 = this.f52153a;
                if (cVar2 == null) {
                    Intrinsics.z("mAdapter");
                    cVar2 = null;
                }
                cVar2.notifyItemChanged(i11, audioBean);
                if (eVar != null) {
                    str2 = eVar.k();
                } else {
                    str2 = null;
                }
                this.f52155c = str2;
            }
            i11 = i12;
        }
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onIsPlayingChanged(boolean z10) {
        f.a.h(this, z10);
    }

    public void onLoadingBegin(e eVar) {
        f.a.i(this, eVar);
    }

    public void onLoadingEnd(e eVar) {
        f.a.k(this, eVar);
    }

    public void onLoadingProgress(int i11, float f11, e eVar) {
        f.a.m(this, i11, f11, eVar);
    }

    public void onLoopingStart() {
        f.a.o(this);
    }

    public void onMediaItemTransition(String str) {
        f.a.p(this, str);
    }

    public void onPause() {
        super.onPause();
        IAudioApi mAudioApi = getMAudioApi();
        if (mAudioApi != null) {
            mAudioApi.removePlayerListener(this);
        }
    }

    public void onPlayError(PlayError playError, e eVar) {
        Intrinsics.h(playError, "errorInfo");
        f.a.q(this, playError, eVar);
        uh.b.f35468a.e(String.valueOf(playError.getErrorMessage()));
        com.transsion.audio.adapter.c cVar = this.f52153a;
        if (cVar == null) {
            Intrinsics.z("mAdapter");
            cVar = null;
        }
        int i11 = 0;
        for (Object next : cVar.getData()) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            AudioBean audioBean = (AudioBean) next;
            if (audioBean.getStatus() == 3) {
                audioBean.setStatus(7);
                com.transsion.audio.adapter.c cVar2 = this.f52153a;
                if (cVar2 == null) {
                    Intrinsics.z("mAdapter");
                    cVar2 = null;
                }
                cVar2.notifyItemChanged(i11, audioBean);
            }
            i11 = i12;
        }
    }

    public void onPlayerRelease(e eVar) {
        f.a.t(this, eVar);
    }

    public void onPlayerReset() {
        f.a.v(this);
    }

    public void onPrepare(e eVar) {
        String str;
        String str2;
        f.a.w(this, eVar);
        String str3 = this.f52155c;
        if (eVar != null) {
            str = eVar.k();
        } else {
            str = null;
        }
        if (!TextUtils.equals(str3, str)) {
            com.transsion.audio.adapter.c cVar = this.f52153a;
            if (cVar == null) {
                Intrinsics.z("mAdapter");
                cVar = null;
            }
            int i11 = 0;
            for (Object next : cVar.getData()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                AudioBean audioBean = (AudioBean) next;
                if (TextUtils.equals(this.f52155c, audioBean.getAudioUrl())) {
                    audioBean.setStatus(4);
                    com.transsion.audio.adapter.c cVar2 = this.f52153a;
                    if (cVar2 == null) {
                        Intrinsics.z("mAdapter");
                        cVar2 = null;
                    }
                    cVar2.notifyItemChanged(i11, audioBean);
                    if (eVar != null) {
                        str2 = eVar.k();
                    } else {
                        str2 = null;
                    }
                    this.f52155c = str2;
                }
                i11 = i12;
            }
        }
    }

    public void onProgress(long j11, e eVar) {
        String str;
        String str2;
        String str3;
        String str4;
        f.a.y(this, j11, eVar);
        com.transsion.audio.adapter.c cVar = this.f52153a;
        if (cVar == null) {
            Intrinsics.z("mAdapter");
            cVar = null;
        }
        int i11 = 0;
        for (Object next : cVar.getData()) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            AudioBean audioBean = (AudioBean) next;
            if (TextUtils.isEmpty(this.f52155c)) {
                if (eVar != null) {
                    str4 = eVar.k();
                } else {
                    str4 = null;
                }
                this.f52155c = str4;
            }
            String str5 = this.f52155c;
            if (eVar != null) {
                str = eVar.k();
            } else {
                str = null;
            }
            if (!TextUtils.equals(str5, str) && TextUtils.equals(this.f52155c, audioBean.getAudioUrl())) {
                audioBean.setStatus(4);
                com.transsion.audio.adapter.c cVar2 = this.f52153a;
                if (cVar2 == null) {
                    Intrinsics.z("mAdapter");
                    cVar2 = null;
                }
                cVar2.notifyItemChanged(i11, audioBean);
                if (eVar != null) {
                    str3 = eVar.k();
                } else {
                    str3 = null;
                }
                this.f52155c = str3;
            }
            if (eVar != null) {
                str2 = eVar.k();
            } else {
                str2 = null;
            }
            if (TextUtils.equals(str2, audioBean.getAudioUrl()) && !this.f52156d.get()) {
                audioBean.setReadProcess(Long.valueOf(j11));
                audioBean.setStatus(3);
                com.transsion.audio.adapter.c cVar3 = this.f52153a;
                if (cVar3 == null) {
                    Intrinsics.z("mAdapter");
                    cVar3 = null;
                }
                cVar3.notifyItemChanged(i11, audioBean);
            }
            i11 = i12;
        }
    }

    public void onRenderFirstFrame() {
        f.a.A(this);
    }

    public void onResume() {
        super.onResume();
        IAudioApi mAudioApi = getMAudioApi();
        if (mAudioApi != null) {
            mAudioApi.addPlayerListener(this);
        }
    }

    public void onSetDataSource() {
        f.a.B(this);
    }

    public void onTracksAudioBitrateChange(int i11) {
        f.a.C(this, i11);
    }

    public void onTracksChange(mo.c cVar) {
        f.a.D(this, cVar);
    }

    public void onTracksVideoBitrateChange(int i11) {
        f.a.E(this, i11);
    }

    public void onVideoPause(e eVar) {
        f.a.F(this, eVar);
    }

    public void onVideoSizeChanged(int i11, int i12) {
        f.a.H(this, i11, i12);
    }

    public void onVideoStart(e eVar) {
        f.a.I(this, eVar);
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }
}
