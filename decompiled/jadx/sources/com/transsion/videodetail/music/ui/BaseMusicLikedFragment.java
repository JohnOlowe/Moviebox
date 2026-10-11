package com.transsion.videodetail.music.ui;

import android.graphics.Rect;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cloud.tmc.integration.event.EventConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baselib.db.music.MusicLikedDbBean;
import com.transsion.baseui.fragment.LazyFragment;
import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.videodetail.R$id;
import com.transsion.videodetail.R$string;
import com.transsion.videodetail.music.bean.MusicLikedItemStateEnum;
import com.transsion.videodetail.music.bean.MusicLikedMultiItemEntity;
import com.transsion.videodetail.music.bean.MusicLikedUITypeEnum;
import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel;
import com.transsion.videodetail.music.widget.MusicLikedListEmptyView;
import com.transsion.videodetail.music.widget.MusicLikedListLoadingView;
import com.transsion.web.api.WebConstants;
import hj.i;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import jx.e;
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
import mo.d;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\u0005J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0005J\u001f\u0010,\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b.\u0010\rJ\u0019\u0010/\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b/\u0010\rJ\u0019\u00100\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b0\u0010\rJ!\u00103\u001a\u00020\u00062\u0006\u00102\u001a\u0002012\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u001bH&¢\u0006\u0004\b5\u0010\u001dJ-\u00109\u001a\u00020\u00062\b\u00106\u001a\u0004\u0018\u00010\u001b2\b\u00107\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u00108\u001a\u00020\u0014H&¢\u0006\u0004\b9\u0010:J\u000f\u0010<\u001a\u00020;H&¢\u0006\u0004\b<\u0010=J/\u0010D\u001a\u00020\u00062\u000e\u0010?\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030>2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020BH&¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\bF\u0010\rJ\u000f\u0010G\u001a\u00020\u0006H&¢\u0006\u0004\bG\u0010\u0005J\u000f\u0010I\u001a\u0004\u0018\u00010H¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u0004\u0018\u00010H¢\u0006\u0004\bK\u0010JJ\r\u0010L\u001a\u00020B¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bN\u0010\u001dJ\u0019\u0010O\u001a\u0004\u0018\u00010\u001b2\b\u00106\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020B2\b\u00106\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u0006H\u0016¢\u0006\u0004\bS\u0010\u0005J\u001d\u0010V\u001a\u00020\u00062\u0006\u0010T\u001a\u00020\u001b2\u0006\u0010U\u001a\u00020\u0014¢\u0006\u0004\bV\u0010WR$\u0010_\u001a\u0004\u0018\u00010X8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001b\u0010e\u001a\u00020`8DX\u0002¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR$\u0010k\u001a\u0004\u0018\u00010\n8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010\r¨\u0006l"}, d2 = {"Lcom/transsion/videodetail/music/ui/BaseMusicLikedFragment;", "Lcom/transsion/baseui/fragment/LazyFragment;", "Ljx/e;", "Lcom/transsion/player/orplayer/f;", "<init>", "()V", "", "showLoading", "L0", "A0", "Lao/e;", "mediaSource", "J0", "(Lao/e;)V", "I0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "", "isAudioShowNoNetworkLayout", "()Z", "Landroid/view/LayoutInflater;", "inflater", "y0", "(Landroid/view/LayoutInflater;)Ljx/e;", "", "getPageStateLayoutTitle", "()Ljava/lang/String;", "retryLoadData", "lazyLoadData", "initListener", "initViewModel", "initViewData", "loadDefaultData", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onDisconnected", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onConnected", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "onVideoPause", "onVideoStart", "onPlayerRelease", "", "progress", "onProgress", "(JLao/e;)V", "getPageName", "subjectId", "path", "fromItemClick", "G0", "(Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/transsion/videodetail/music/bean/MusicLikedUITypeEnum;", "x0", "()Lcom/transsion/videodetail/music/bean/MusicLikedUITypeEnum;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "adapter", "Landroid/view/View;", "view", "", "position", "F0", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;Landroid/view/View;I)V", "H0", "E0", "Lcom/transsion/videodetail/music/bean/MusicLikedMultiItemEntity;", "r0", "()Lcom/transsion/videodetail/music/bean/MusicLikedMultiItemEntity;", "o0", "p0", "()I", "v0", "w0", "(Ljava/lang/String;)Ljava/lang/String;", "q0", "(Ljava/lang/String;)I", "showEmpty", "pageName", "fromItemCLick", "K0", "(Ljava/lang/String;Z)V", "Lcom/transsion/videodetail/music/adapter/a;", "a", "Lcom/transsion/videodetail/music/adapter/a;", "t0", "()Lcom/transsion/videodetail/music/adapter/a;", "setMMusicAdapter", "(Lcom/transsion/videodetail/music/adapter/a;)V", "mMusicAdapter", "Lcom/transsion/videodetail/music/data/MusicLikedFragmentViewModel;", "b", "Lkotlin/Lazy;", "u0", "()Lcom/transsion/videodetail/music/data/MusicLikedFragmentViewModel;", "mViewModel", "c", "Lao/e;", "s0", "()Lao/e;", "setMCurrentMediaSource", "mCurrentMediaSource", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public abstract class BaseMusicLikedFragment extends LazyFragment<e> implements f {

    /* renamed from: a  reason: collision with root package name */
    private com.transsion.videodetail.music.adapter.a f69839a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f69840b = FragmentViewModelLazyKt.a(this, Reflection.b(MusicLikedFragmentViewModel.class), new BaseMusicLikedFragment$special$$inlined$activityViewModels$default$1(this), new BaseMusicLikedFragment$special$$inlined$activityViewModels$default$2(this));

    /* renamed from: c  reason: collision with root package name */
    private ao.e f69841c;

    /* compiled from: source */
    public static final class a implements androidx.lifecycle.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BaseMusicLikedFragment f69842a;

        a(BaseMusicLikedFragment baseMusicLikedFragment) {
            this.f69842a = baseMusicLikedFragment;
        }

        public /* synthetic */ void onCreate(u uVar) {
            androidx.lifecycle.e.a(this, uVar);
        }

        public /* synthetic */ void onDestroy(u uVar) {
            androidx.lifecycle.e.b(this, uVar);
        }

        public /* synthetic */ void onPause(u uVar) {
            androidx.lifecycle.e.c(this, uVar);
        }

        public void onResume(u uVar) {
            Intrinsics.h(uVar, "owner");
            androidx.lifecycle.e.d(this, uVar);
            this.f69842a.u0().y("Activity_onResume()");
        }

        public /* synthetic */ void onStart(u uVar) {
            androidx.lifecycle.e.e(this, uVar);
        }

        public /* synthetic */ void onStop(u uVar) {
            androidx.lifecycle.e.f(this, uVar);
        }
    }

    /* compiled from: source */
    public static final class b extends RecyclerView.l {
        b() {
        }

        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.y yVar) {
            Intrinsics.h(rect, "outRect");
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(recyclerView, "parent");
            Intrinsics.h(yVar, "state");
            super.getItemOffsets(rect, view, recyclerView, yVar);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (recyclerView.getAdapter() != null) {
                rect.top = a0.a(10.0f);
            }
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null && childAdapterPosition == adapter.getItemCount() - 1) {
                rect.bottom = a0.a(16.0f);
            }
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69843a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69843a = function1;
        }

        public final Function a() {
            return this.f69843a;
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
            this.f69843a.invoke(obj);
        }
    }

    private final void A0() {
        RecyclerView recyclerView;
        e eVar = (e) getMViewBinding();
        if (eVar != null && (recyclerView = eVar.f74280d) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.addItemDecoration(new b());
            com.transsion.videodetail.music.adapter.a aVar = new com.transsion.videodetail.music.adapter.a(x0());
            this.f69839a = aVar;
            aVar.w1(new a(this));
            aVar.l(R$id.ivNextPlay);
            aVar.s1(new b(this));
            recyclerView.setAdapter(aVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void B0(BaseMusicLikedFragment baseMusicLikedFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        MusicLikedMultiItemEntity musicLikedMultiItemEntity;
        String str;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        Object item = baseQuickAdapter.getItem(i11);
        String str2 = null;
        if (item instanceof MusicLikedMultiItemEntity) {
            musicLikedMultiItemEntity = (MusicLikedMultiItemEntity) item;
        } else {
            musicLikedMultiItemEntity = null;
        }
        if (musicLikedMultiItemEntity != null) {
            MusicLikedDbBean musicLikedDbBean = musicLikedMultiItemEntity.getMusicLikedDbBean();
            if (musicLikedDbBean != null) {
                str = musicLikedDbBean.getSubjectId();
            } else {
                str = null;
            }
            MusicLikedDbBean musicLikedDbBean2 = musicLikedMultiItemEntity.getMusicLikedDbBean();
            if (musicLikedDbBean2 != null) {
                str2 = musicLikedDbBean2.getPath();
            }
            baseMusicLikedFragment.G0(str, str2, true);
        }
    }

    /* access modifiers changed from: private */
    public static final void C0(BaseMusicLikedFragment baseMusicLikedFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        baseMusicLikedFragment.F0(baseQuickAdapter, view, i11);
    }

    /* access modifiers changed from: private */
    public static final Unit D0(BaseMusicLikedFragment baseMusicLikedFragment, List list) {
        AppCompatTextView appCompatTextView;
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            baseMusicLikedFragment.showEmpty();
            com.transsion.videodetail.music.adapter.a aVar = baseMusicLikedFragment.f69839a;
            if (aVar != null) {
                aVar.n1((Collection<Object>) null);
            }
        } else {
            baseMusicLikedFragment.L0();
            kx.a.f75619a.a(baseMusicLikedFragment.getClassTag() + " --> initViewModel() --> 增量更新收藏列表");
            com.transsion.videodetail.music.adapter.a aVar2 = baseMusicLikedFragment.f69839a;
            if (aVar2 != null) {
                DiffUtil.d b11 = DiffUtil.b(new com.transsion.videodetail.music.adapter.b(aVar2.getData(), list));
                Intrinsics.g(b11, "calculateDiff(...)");
                aVar2.q1(list);
                b11.c(aVar2);
            }
            com.transsion.videodetail.music.adapter.a aVar3 = baseMusicLikedFragment.f69839a;
            if (aVar3 != null) {
                aVar3.n1(collection);
            }
            String str = list.size() + " " + baseMusicLikedFragment.getResources().getString(R$string.music_videos);
            e eVar = (e) baseMusicLikedFragment.getMViewBinding();
            if (!(eVar == null || (appCompatTextView = eVar.f74283g) == null)) {
                appCompatTextView.setText(str);
            }
            baseMusicLikedFragment.E0();
            baseMusicLikedFragment.I0(baseMusicLikedFragment.f69841c);
        }
        return Unit.f74408a;
    }

    private final void I0(ao.e eVar) {
        List<Object> data;
        String str;
        RecyclerView recyclerView;
        RecyclerView.m layoutManager;
        List<Object> data2;
        int i11 = 0;
        if (eVar == null) {
            com.transsion.videodetail.music.adapter.a aVar = this.f69839a;
            if (aVar != null && (data2 = aVar.getData()) != null) {
                for (Object next : data2) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt.u();
                    }
                    MusicLikedMultiItemEntity musicLikedMultiItemEntity = (MusicLikedMultiItemEntity) next;
                    if (musicLikedMultiItemEntity.getState() == MusicLikedItemStateEnum.PLAYING) {
                        musicLikedMultiItemEntity.setState(MusicLikedItemStateEnum.NONE);
                        com.transsion.videodetail.music.adapter.a aVar2 = this.f69839a;
                        if (aVar2 != null) {
                            aVar2.notifyItemChanged(i11, musicLikedMultiItemEntity);
                        }
                    }
                    i11 = i12;
                }
                return;
            }
            return;
        }
        com.transsion.videodetail.music.adapter.a aVar3 = this.f69839a;
        if (aVar3 != null && (data = aVar3.getData()) != null) {
            for (Object next2 : data) {
                int i13 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                MusicLikedMultiItemEntity musicLikedMultiItemEntity2 = (MusicLikedMultiItemEntity) next2;
                MusicLikedItemStateEnum state = musicLikedMultiItemEntity2.getState();
                MusicLikedItemStateEnum musicLikedItemStateEnum = MusicLikedItemStateEnum.PLAYING;
                if (state == musicLikedItemStateEnum) {
                    musicLikedMultiItemEntity2.setState(MusicLikedItemStateEnum.NONE);
                    com.transsion.videodetail.music.adapter.a aVar4 = this.f69839a;
                    if (aVar4 != null) {
                        aVar4.notifyItemChanged(i11, musicLikedMultiItemEntity2);
                    }
                }
                MusicLikedDbBean musicLikedDbBean = musicLikedMultiItemEntity2.getMusicLikedDbBean();
                String str2 = null;
                if (musicLikedDbBean != null) {
                    str = musicLikedDbBean.getSubjectId();
                } else {
                    str = null;
                }
                MediaItem i14 = eVar.i();
                if (i14 != null) {
                    str2 = i14.getSubjectId();
                }
                if (TextUtils.equals(str, str2)) {
                    musicLikedMultiItemEntity2.setState(musicLikedItemStateEnum);
                    com.transsion.videodetail.music.adapter.a aVar5 = this.f69839a;
                    if (aVar5 != null) {
                        aVar5.notifyItemChanged(i11, musicLikedMultiItemEntity2);
                    }
                    e eVar2 = (e) getMViewBinding();
                    if (!(eVar2 == null || (recyclerView = eVar2.f74280d) == null || (layoutManager = recyclerView.getLayoutManager()) == null)) {
                        layoutManager.scrollToPosition(i11);
                    }
                }
                i11 = i13;
            }
        }
    }

    private final void J0(ao.e eVar) {
        String str;
        MediaItem i11;
        MediaItem i12;
        String str2 = null;
        if (eVar == null || (i12 = eVar.i()) == null) {
            str = null;
        } else {
            str = i12.getSubjectId();
        }
        ao.e eVar2 = this.f69841c;
        if (!(eVar2 == null || (i11 = eVar2.i()) == null)) {
            str2 = i11.getSubjectId();
        }
        if (!TextUtils.equals(str, str2)) {
            this.f69841c = eVar;
            kx.a.f75619a.a(getClassTag() + " --> refreshStateView() --> 音乐切换了");
            H0(eVar);
            I0(eVar);
        }
    }

    private final void L0() {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        AppCompatTextView appCompatTextView4;
        RecyclerView recyclerView;
        MusicLikedListEmptyView musicLikedListEmptyView;
        MusicLikedListLoadingView musicLikedListLoadingView;
        e eVar = (e) getMViewBinding();
        if (!(eVar == null || (musicLikedListLoadingView = eVar.f74281e) == null)) {
            musicLikedListLoadingView.setVisibility(8);
        }
        e eVar2 = (e) getMViewBinding();
        if (!(eVar2 == null || (musicLikedListEmptyView = eVar2.f74278b) == null)) {
            musicLikedListEmptyView.setVisibility(8);
        }
        e eVar3 = (e) getMViewBinding();
        if (!(eVar3 == null || (recyclerView = eVar3.f74280d) == null)) {
            recyclerView.setVisibility(0);
        }
        if (x0() == MusicLikedUITypeEnum.MUSIC_DETAIL) {
            e eVar4 = (e) getMViewBinding();
            if (!(eVar4 == null || (appCompatTextView4 = eVar4.f74283g) == null)) {
                appCompatTextView4.setVisibility(8);
            }
            e eVar5 = (e) getMViewBinding();
            if (eVar5 != null && (appCompatTextView3 = eVar5.f74282f) != null) {
                appCompatTextView3.setVisibility(8);
                return;
            }
            return;
        }
        e eVar6 = (e) getMViewBinding();
        if (!(eVar6 == null || (appCompatTextView2 = eVar6.f74283g) == null)) {
            appCompatTextView2.setVisibility(0);
        }
        e eVar7 = (e) getMViewBinding();
        if (eVar7 != null && (appCompatTextView = eVar7.f74282f) != null) {
            appCompatTextView.setVisibility(0);
        }
    }

    private final void showLoading() {
        RecyclerView recyclerView;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        MusicLikedListEmptyView musicLikedListEmptyView;
        MusicLikedListLoadingView musicLikedListLoadingView;
        e eVar = (e) getMViewBinding();
        if (!(eVar == null || (musicLikedListLoadingView = eVar.f74281e) == null)) {
            musicLikedListLoadingView.setVisibility(0);
        }
        e eVar2 = (e) getMViewBinding();
        if (!(eVar2 == null || (musicLikedListEmptyView = eVar2.f74278b) == null)) {
            musicLikedListEmptyView.setVisibility(8);
        }
        e eVar3 = (e) getMViewBinding();
        if (!(eVar3 == null || (appCompatTextView2 = eVar3.f74283g) == null)) {
            appCompatTextView2.setVisibility(8);
        }
        e eVar4 = (e) getMViewBinding();
        if (!(eVar4 == null || (appCompatTextView = eVar4.f74282f) == null)) {
            appCompatTextView.setVisibility(8);
        }
        e eVar5 = (e) getMViewBinding();
        if (eVar5 != null && (recyclerView = eVar5.f74280d) != null) {
            recyclerView.setVisibility(8);
        }
    }

    public abstract void E0();

    public abstract void F0(BaseQuickAdapter baseQuickAdapter, View view, int i11);

    public abstract void G0(String str, String str2, boolean z10);

    public abstract void H0(ao.e eVar);

    public final void K0(String str, boolean z10) {
        String str2;
        Intrinsics.h(str, "pageName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z10) {
            str2 = WebConstants.FIELD_ITEM;
        } else {
            str2 = "play_all";
        }
        linkedHashMap.put(EventConstants.KEY_ACTION, str2);
        i.f61672a.p(str, linkedHashMap);
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public abstract String getPageName();

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        AppCompatActivity appCompatActivity;
        MusicLikedListEmptyView musicLikedListEmptyView;
        FragmentActivity activity = getActivity();
        if (activity instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) activity;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            appCompatActivity.getLifecycle().a(new a(this));
        }
        e eVar = (e) getMViewBinding();
        if (eVar != null && (musicLikedListEmptyView = eVar.f74278b) != null) {
            musicLikedListEmptyView.setOnClickListener(new d());
        }
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public void initViewData() {
        A0();
    }

    public void initViewModel() {
        u0().C().j(this, new c(new c(this)));
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public void loadDefaultData() {
        super.loadDefaultData();
        showLoading();
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public final MusicLikedMultiItemEntity o0() {
        List<Object> data;
        String str;
        String str2;
        MediaItem i11;
        com.transsion.videodetail.music.adapter.a aVar = this.f69839a;
        if (!(aVar == null || (data = aVar.getData()) == null)) {
            int i12 = 0;
            for (Object next : data) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.u();
                }
                MusicLikedMultiItemEntity musicLikedMultiItemEntity = (MusicLikedMultiItemEntity) next;
                ao.e eVar = this.f69841c;
                if (eVar == null || (i11 = eVar.i()) == null) {
                    str = null;
                } else {
                    str = i11.getSubjectId();
                }
                MusicLikedDbBean musicLikedDbBean = musicLikedMultiItemEntity.getMusicLikedDbBean();
                if (musicLikedDbBean != null) {
                    str2 = musicLikedDbBean.getSubjectId();
                } else {
                    str2 = null;
                }
                if (TextUtils.equals(str, str2)) {
                    return musicLikedMultiItemEntity;
                }
                i12 = i13;
            }
        }
        return null;
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e eVar) {
        f.a.c(this, eVar);
    }

    public void onBufferedPosition(long j11, ao.e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onCompletion(ao.e eVar) {
        f.a.e(this, eVar);
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        u0().y("onConnected()");
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kx.a aVar = kx.a.f75619a;
        String classTag = getClassTag();
        aVar.a(classTag + " --> onCreate() --> 音乐收藏列表");
        MusicFloatManager.f52649h.b().k(this);
    }

    public void onDestroy() {
        super.onDestroy();
        MusicFloatManager.f52649h.b().z(this);
    }

    public void onDisconnected() {
        super.onDisconnected();
        u0().y("onDisconnected()");
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onIsPlayingChanged(boolean z10) {
        f.a.h(this, z10);
    }

    public void onLoadingBegin(ao.e eVar) {
        f.a.i(this, eVar);
    }

    public void onLoadingEnd(ao.e eVar) {
        f.a.k(this, eVar);
    }

    public void onLoadingProgress(int i11, float f11, ao.e eVar) {
        f.a.m(this, i11, f11, eVar);
    }

    public void onLoopingStart() {
        f.a.o(this);
    }

    public void onMediaItemTransition(String str) {
        f.a.p(this, str);
    }

    public void onPlayError(PlayError playError, ao.e eVar) {
        f.a.q(this, playError, eVar);
    }

    public void onPlayerRelease(ao.e eVar) {
        f.a.t(this, eVar);
        kx.a aVar = kx.a.f75619a;
        String classTag = getClassTag();
        aVar.a(classTag + " --> onPlayerRelease()");
        J0((ao.e) null);
    }

    public void onPlayerReset() {
        f.a.v(this);
    }

    public void onPrepare(ao.e eVar) {
        f.a.w(this, eVar);
    }

    public void onProgress(long j11, ao.e eVar) {
        f.a.y(this, j11, eVar);
        J0(eVar);
    }

    public void onRenderFirstFrame() {
        f.a.A(this);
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

    public void onVideoPause(ao.e eVar) {
        f.a.F(this, eVar);
        J0((ao.e) null);
    }

    public void onVideoSizeChanged(int i11, int i12) {
        f.a.H(this, i11, i12);
    }

    public void onVideoStart(ao.e eVar) {
        f.a.I(this, eVar);
        J0(eVar);
    }

    public final int p0() {
        List<Object> data;
        String str;
        MediaItem i11;
        com.transsion.videodetail.music.adapter.a aVar = this.f69839a;
        if (aVar == null || (data = aVar.getData()) == null) {
            return -1;
        }
        int i12 = 0;
        for (Object next : data) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                CollectionsKt.u();
            }
            MusicLikedMultiItemEntity musicLikedMultiItemEntity = (MusicLikedMultiItemEntity) next;
            ao.e eVar = this.f69841c;
            String str2 = null;
            if (eVar == null || (i11 = eVar.i()) == null) {
                str = null;
            } else {
                str = i11.getSubjectId();
            }
            MusicLikedDbBean musicLikedDbBean = musicLikedMultiItemEntity.getMusicLikedDbBean();
            if (musicLikedDbBean != null) {
                str2 = musicLikedDbBean.getSubjectId();
            }
            if (TextUtils.equals(str, str2)) {
                return i12;
            }
            i12 = i13;
        }
        return -1;
    }

    public final int q0(String str) {
        List<Object> data;
        String str2;
        com.transsion.videodetail.music.adapter.a aVar = this.f69839a;
        int i11 = -1;
        if (!(aVar == null || (data = aVar.getData()) == null)) {
            int i12 = 0;
            for (Object next : data) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.u();
                }
                MusicLikedDbBean musicLikedDbBean = ((MusicLikedMultiItemEntity) next).getMusicLikedDbBean();
                if (musicLikedDbBean != null) {
                    str2 = musicLikedDbBean.getSubjectId();
                } else {
                    str2 = null;
                }
                if (TextUtils.equals(str, str2)) {
                    i11 = i12;
                }
                i12 = i13;
            }
        }
        return i11;
    }

    public final MusicLikedMultiItemEntity r0() {
        com.transsion.videodetail.music.adapter.a aVar;
        List<Object> data;
        List<Object> data2;
        com.transsion.videodetail.music.adapter.a aVar2 = this.f69839a;
        if ((aVar2 != null && (data2 = aVar2.getData()) != null && data2.isEmpty()) || (aVar = this.f69839a) == null || (data = aVar.getData()) == null) {
            return null;
        }
        return (MusicLikedMultiItemEntity) data.get(0);
    }

    /* access modifiers changed from: protected */
    public final ao.e s0() {
        return this.f69841c;
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }

    public void showEmpty() {
        RecyclerView recyclerView;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        MusicLikedListLoadingView musicLikedListLoadingView;
        MusicLikedListEmptyView musicLikedListEmptyView;
        e eVar = (e) getMViewBinding();
        if (!(eVar == null || (musicLikedListEmptyView = eVar.f74278b) == null)) {
            musicLikedListEmptyView.setVisibility(0);
        }
        e eVar2 = (e) getMViewBinding();
        if (!(eVar2 == null || (musicLikedListLoadingView = eVar2.f74281e) == null)) {
            musicLikedListLoadingView.setVisibility(8);
        }
        e eVar3 = (e) getMViewBinding();
        if (!(eVar3 == null || (appCompatTextView2 = eVar3.f74283g) == null)) {
            appCompatTextView2.setVisibility(8);
        }
        e eVar4 = (e) getMViewBinding();
        if (!(eVar4 == null || (appCompatTextView = eVar4.f74282f) == null)) {
            appCompatTextView.setVisibility(8);
        }
        e eVar5 = (e) getMViewBinding();
        if (eVar5 != null && (recyclerView = eVar5.f74280d) != null) {
            recyclerView.setVisibility(8);
        }
    }

    /* access modifiers changed from: protected */
    public final com.transsion.videodetail.music.adapter.a t0() {
        return this.f69839a;
    }

    /* access modifiers changed from: protected */
    public final MusicLikedFragmentViewModel u0() {
        return (MusicLikedFragmentViewModel) this.f69840b.getValue();
    }

    public final String v0() {
        Object obj;
        int i11;
        String str;
        List<Object> data;
        MusicLikedMultiItemEntity musicLikedMultiItemEntity;
        MusicLikedDbBean musicLikedDbBean;
        List<Object> data2;
        MusicLikedMultiItemEntity musicLikedMultiItemEntity2;
        MusicLikedDbBean musicLikedDbBean2;
        List<Object> data3;
        List<Object> data4;
        com.transsion.videodetail.music.adapter.a aVar = this.f69839a;
        String str2 = null;
        if (aVar != null && (data4 = aVar.getData()) != null && data4.size() == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            int p02 = p0();
            if (p02 < 0) {
                return null;
            }
            int i12 = p02 + 1;
            com.transsion.videodetail.music.adapter.a aVar2 = this.f69839a;
            if (aVar2 == null || (data3 = aVar2.getData()) == null) {
                i11 = 0;
            } else {
                i11 = data3.size();
            }
            if (i12 >= i11) {
                com.transsion.videodetail.music.adapter.a aVar3 = this.f69839a;
                if (aVar3 == null || (data2 = aVar3.getData()) == null || (musicLikedMultiItemEntity2 = (MusicLikedMultiItemEntity) data2.get(0)) == null || (musicLikedDbBean2 = musicLikedMultiItemEntity2.getMusicLikedDbBean()) == null) {
                    return null;
                }
                return musicLikedDbBean2.getSubjectId();
            }
            com.transsion.videodetail.music.adapter.a aVar4 = this.f69839a;
            if (aVar4 == null || (data = aVar4.getData()) == null || (musicLikedMultiItemEntity = (MusicLikedMultiItemEntity) data.get(i12)) == null || (musicLikedDbBean = musicLikedMultiItemEntity.getMusicLikedDbBean()) == null) {
                str = null;
            } else {
                str = musicLikedDbBean.getSubjectId();
            }
            obj = Result.m1constructorimpl(str);
            Throwable r22 = Result.m4exceptionOrNullimpl(obj);
            if (r22 == null) {
                str2 = obj;
            } else {
                kx.a.f75619a.b(getClassTag() + " --> getNext() --> it = " + r22);
            }
            return str2;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public final String w0(String str) {
        Object obj;
        int i11;
        String str2;
        List<Object> data;
        MusicLikedMultiItemEntity musicLikedMultiItemEntity;
        MusicLikedDbBean musicLikedDbBean;
        List<Object> data2;
        MusicLikedMultiItemEntity musicLikedMultiItemEntity2;
        MusicLikedDbBean musicLikedDbBean2;
        List<Object> data3;
        List<Object> data4;
        com.transsion.videodetail.music.adapter.a aVar = this.f69839a;
        String str3 = null;
        if (aVar != null && (data4 = aVar.getData()) != null && data4.size() == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            int q02 = q0(str);
            if (q02 < 0) {
                return null;
            }
            int i12 = q02 + 1;
            com.transsion.videodetail.music.adapter.a aVar2 = this.f69839a;
            if (aVar2 == null || (data3 = aVar2.getData()) == null) {
                i11 = 0;
            } else {
                i11 = data3.size();
            }
            if (i12 >= i11) {
                com.transsion.videodetail.music.adapter.a aVar3 = this.f69839a;
                if (aVar3 == null || (data2 = aVar3.getData()) == null || (musicLikedMultiItemEntity2 = (MusicLikedMultiItemEntity) data2.get(0)) == null || (musicLikedDbBean2 = musicLikedMultiItemEntity2.getMusicLikedDbBean()) == null) {
                    return null;
                }
                return musicLikedDbBean2.getSubjectId();
            }
            com.transsion.videodetail.music.adapter.a aVar4 = this.f69839a;
            if (aVar4 == null || (data = aVar4.getData()) == null || (musicLikedMultiItemEntity = (MusicLikedMultiItemEntity) data.get(i12)) == null || (musicLikedDbBean = musicLikedMultiItemEntity.getMusicLikedDbBean()) == null) {
                str2 = null;
            } else {
                str2 = musicLikedDbBean.getSubjectId();
            }
            obj = Result.m1constructorimpl(str2);
            Throwable r02 = Result.m4exceptionOrNullimpl(obj);
            if (r02 == null) {
                str3 = obj;
            } else {
                kx.a.f75619a.b(getClassTag() + " --> getNext() --> it = " + r02);
            }
            return str3;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public abstract MusicLikedUITypeEnum x0();

    /* renamed from: y0 */
    public e getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        e c11 = e.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void lazyLoadData() {
    }

    public void retryLoadData() {
    }

    /* access modifiers changed from: private */
    public static final void z0(View view) {
    }
}
