package com.transsnet.downloader.adapter;

import android.annotation.SuppressLint;
import android.app.Application;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.hisavana.common.interfacz.TAdditionalListener;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.fragment.DownloadPanelFragment;
import com.transsnet.downloader.manager.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import r6.f;
import r6.h;
import r6.i;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001cB¤\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012w\u0010\u0019\u001as\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0016¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00180\r¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\u00032\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u00182\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001cH\u0007¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\u00182\u0006\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0002H\u0014¢\u0006\u0004\b/\u00100J-\u00103\u001a\u00020\u00182\u0006\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u00022\f\u00102\u001a\b\u0012\u0004\u0012\u0002010\u001cH\u0014¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00182\u0006\u0010-\u001a\u00020\u0003H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u00182\u0006\u0010-\u001a\u00020\u0003H\u0016¢\u0006\u0004\b7\u00106J\u0015\u00108\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0018¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010@R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0001\u0010\u0019\u001as\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u00010\u0016¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00180\r8\u0002X\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001d\u0010R\u001a\u0004\u0018\u00010M8BX\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001d\u0010W\u001a\u0004\u0018\u00010S8BX\u0002¢\u0006\f\n\u0004\bT\u0010O\u001a\u0004\bU\u0010VR\u001d\u0010\\\u001a\u0004\u0018\u00010X8BX\u0002¢\u0006\f\n\u0004\bY\u0010O\u001a\u0004\bZ\u0010[R$\u0010b\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u00109¨\u0006d"}, d2 = {"Lcom/transsnet/downloader/adapter/DownloadExpandAdapter;", "Lcom/chad/library/adapter/base/BaseMultiItemQuickAdapter;", "Ln6/a;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lr6/i;", "", "pageType", "Lcom/transsnet/downloader/fragment/DownloadPanelFragment;", "fragment", "Landroid/widget/FrameLayout;", "fragmentRootView", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "wrapperNativeManager", "Lkotlin/Function5;", "Lkotlin/ParameterName;", "name", "position", "Landroid/view/View;", "view", "Lcom/transsion/baselib/db/download/DownloadBean;", "bean", "type", "Lcom/transsnet/downloader/adapter/u0$b;", "listener", "", "popSaveListener", "<init>", "(ILcom/transsnet/downloader/fragment/DownloadPanelFragment;Landroid/widget/FrameLayout;Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;Lkotlin/jvm/functions/Function5;)V", "", "list", "", "O1", "(Ljava/util/List;)Ljava/util/List;", "it", "P1", "(Lcom/transsion/baselib/db/download/DownloadBean;)I", "Z1", "(I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "z0", "(Landroid/view/ViewGroup;I)Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "X1", "(Ljava/util/List;)V", "holder", "item", "L1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ln6/a;)V", "", "payloads", "M1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ln6/a;Ljava/util/List;)V", "B0", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;)V", "V1", "W1", "(Lcom/transsnet/downloader/adapter/u0$b;)V", "K1", "()V", "G", "I", "H", "Lcom/transsnet/downloader/fragment/DownloadPanelFragment;", "Landroid/widget/FrameLayout;", "J", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "K", "Lkotlin/jvm/functions/Function5;", "Lcom/transsnet/downloader/manager/u;", "L", "Lcom/transsnet/downloader/manager/u;", "guideHelper", "", "M", "Z", "isSmallScreen", "Lcom/transsion/room/api/IAudioApi;", "N", "Lkotlin/Lazy;", "Q1", "()Lcom/transsion/room/api/IAudioApi;", "mAudioApi", "Lcom/transsion/room/api/IFloatingApi;", "O", "R1", "()Lcom/transsion/room/api/IFloatingApi;", "mFloatApi", "Ljj/a;", "P", "N1", "()Ljj/a;", "audioDao", "Q", "Lcom/transsnet/downloader/adapter/u0$b;", "S1", "()Lcom/transsnet/downloader/adapter/u0$b;", "Y1", "onItemChangeListener", "LayoutType", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
/* compiled from: source */
public final class DownloadExpandAdapter extends BaseMultiItemQuickAdapter<n6.a, BaseViewHolder> implements i {
    /* access modifiers changed from: private */
    public final int G;
    private final DownloadPanelFragment H;
    private final FrameLayout I;
    private final BiddingNativeManager J;
    private final Function5<Integer, View, DownloadBean, Integer, u0.b, Unit> K;
    private u L;
    private final boolean M;
    private final Lazy N;
    private final Lazy O;
    private final Lazy P;
    private u0.b Q;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/transsnet/downloader/adapter/DownloadExpandAdapter$LayoutType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "NO_DONE_LAYOUT", "DONE_LAYOUT", "TITLE_LAYOUT", "HIDE_MORE_LAYOUT", "AD_LAYOUT", "ALL_EP_BTN", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    private enum LayoutType {
        NO_DONE_LAYOUT(1),
        DONE_LAYOUT(2),
        TITLE_LAYOUT(3),
        HIDE_MORE_LAYOUT(4),
        AD_LAYOUT(5),
        ALL_EP_BTN(6);

        static {
            LayoutType[] $values;
            $ENTRIES = EnumEntriesKt.a($values);
        }

        private LayoutType(int i11) {
        }

        public static EnumEntries<LayoutType> getEntries() {
            return $ENTRIES;
        }
    }

    /* compiled from: source */
    public static final class a implements u0.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadExpandAdapter f70524a;

        a(DownloadExpandAdapter downloadExpandAdapter) {
            this.f70524a = downloadExpandAdapter;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
            r7 = kotlin.Unit.f74408a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0041, code lost:
            r7 = com.transsnet.downloader.viewmodel.DownloadListManager.f2287m.a();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x004f, code lost:
            r7 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x0050, code lost:
            com.transsnet.downloader.viewmodel.DownloadListManager.f2287m.a().K().q(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x005d, code lost:
            throw r7;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x003f */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void a(int r7, int r8) {
            /*
                r6 = this;
                com.transsnet.downloader.adapter.DownloadExpandAdapter r0 = r6.f70524a
                com.transsnet.downloader.adapter.u0$b r0 = r0.S1()
                if (r0 == 0) goto L_0x000b
                r0.a(r7, r8)
            L_0x000b:
                r0 = 3
                if (r8 == r0) goto L_0x0079
                r0 = 4
                if (r8 == r0) goto L_0x0012
                goto L_0x0083
            L_0x0012:
                com.transsnet.downloader.adapter.DownloadExpandAdapter r8 = r6.f70524a
                int r8 = r8.G
                com.transsnet.downloader.api.DownloadPageType r0 = com.transsnet.downloader.api.DownloadPageType.SERIES
                int r0 = r0.ordinal()
                if (r8 != r0) goto L_0x0063
                com.transsnet.downloader.viewmodel.DownloadListManager$a r8 = com.transsnet.downloader.viewmodel.DownloadListManager.f2287m
                com.transsnet.downloader.viewmodel.DownloadListManager r0 = r8.a()
                androidx.lifecycle.b0 r0 = r0.K()
                java.lang.Object r0 = r0.f()
                com.transsion.baselib.db.download.DownloadBean r0 = (com.transsion.baselib.db.download.DownloadBean) r0
                if (r0 == 0) goto L_0x005e
                java.util.List r1 = r0.getSeriesList()     // Catch:{ all -> 0x003f }
                if (r1 == 0) goto L_0x005e
                java.lang.Object r7 = r1.remove(r7)     // Catch:{ all -> 0x003f }
                com.transsion.baselib.db.download.DownloadBean r7 = (com.transsion.baselib.db.download.DownloadBean) r7     // Catch:{ all -> 0x003f }
                goto L_0x005e
            L_0x003f:
                kotlin.Unit r7 = kotlin.Unit.f74408a     // Catch:{ all -> 0x004f }
                com.transsnet.downloader.viewmodel.DownloadListManager$a r7 = com.transsnet.downloader.viewmodel.DownloadListManager.f2287m
                com.transsnet.downloader.viewmodel.DownloadListManager r7 = r7.a()
            L_0x0047:
                androidx.lifecycle.b0 r7 = r7.K()
                r7.q(r0)
                goto L_0x0063
            L_0x004f:
                r7 = move-exception
                com.transsnet.downloader.viewmodel.DownloadListManager$a r8 = com.transsnet.downloader.viewmodel.DownloadListManager.f2287m
                com.transsnet.downloader.viewmodel.DownloadListManager r8 = r8.a()
                androidx.lifecycle.b0 r8 = r8.K()
                r8.q(r0)
                throw r7
            L_0x005e:
                com.transsnet.downloader.viewmodel.DownloadListManager r7 = r8.a()
                goto L_0x0047
            L_0x0063:
                com.transsnet.downloader.viewmodel.DownloadListManager$a r7 = com.transsnet.downloader.viewmodel.DownloadListManager.f2287m
                com.transsnet.downloader.viewmodel.DownloadListManager r0 = r7.a()
                com.transsnet.downloader.viewmodel.DownloadListManager r7 = r7.a()
                boolean r1 = r7.V()
                r4 = 6
                r5 = 0
                r2 = 0
                r3 = 0
                com.transsnet.downloader.viewmodel.DownloadListManager.I(r0, r1, r2, r3, r4, r5)
                goto L_0x0083
            L_0x0079:
                com.transsnet.downloader.adapter.DownloadExpandAdapter r8 = r6.f70524a
                r8.notifyItemChanged(r7)
                com.transsnet.downloader.adapter.DownloadExpandAdapter r8 = r6.f70524a
                r8.Z1(r7)
            L_0x0083:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.adapter.DownloadExpandAdapter.a.a(int, int):void");
        }

        public void b(int i11, int i12, int i13, boolean z10) {
            u0.b.a.a(this, i11, i12, i13, z10);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DownloadExpandAdapter(int i11, DownloadPanelFragment downloadPanelFragment, FrameLayout frameLayout, BiddingNativeManager biddingNativeManager, Function5<? super Integer, ? super View, ? super DownloadBean, ? super Integer, ? super u0.b, Unit> function5) {
        super((List) null, 1, (DefaultConstructorMarker) null);
        Intrinsics.h(downloadPanelFragment, "fragment");
        Intrinsics.h(function5, "popSaveListener");
        boolean z10 = true;
        this.G = i11;
        this.H = downloadPanelFragment;
        this.I = frameLayout;
        this.J = biddingNativeManager;
        this.K = function5;
        this.M = ((double) (((float) a0.a(120.0f)) / ((float) y.e()))) < 0.35d ? false : z10;
        this.N = LazyKt.b(new h());
        this.O = LazyKt.b(new i());
        this.P = LazyKt.b(new j());
    }

    /* access modifiers changed from: private */
    public static final jj.a J1() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).o1();
    }

    /* access modifiers changed from: private */
    public final jj.a N1() {
        return (jj.a) this.P.getValue();
    }

    private final List<n6.a> O1(List<? extends DownloadBean> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (DownloadBean downloadBean : list) {
                downloadBean.setItemType(P1(downloadBean));
                arrayList.add(downloadBean);
            }
        }
        return arrayList;
    }

    private final int P1(DownloadBean downloadBean) {
        LayoutType layoutType = LayoutType.NO_DONE_LAYOUT;
        int ordinal = layoutType.ordinal();
        switch (downloadBean.getStatus()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 6:
            case 7:
                return layoutType.ordinal();
            case 5:
            case 10:
                return LayoutType.DONE_LAYOUT.ordinal();
            case 11:
                return LayoutType.TITLE_LAYOUT.ordinal();
            case 12:
                return LayoutType.HIDE_MORE_LAYOUT.ordinal();
            case 13:
                return LayoutType.AD_LAYOUT.ordinal();
            case 14:
                return LayoutType.ALL_EP_BTN.ordinal();
            default:
                return ordinal;
        }
    }

    private final IAudioApi Q1() {
        return (IAudioApi) this.N.getValue();
    }

    private final IFloatingApi R1() {
        return (IFloatingApi) this.O.getValue();
    }

    /* access modifiers changed from: private */
    public static final IAudioApi T1() {
        return (IAudioApi) TheRouter.d(IAudioApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final IFloatingApi U1() {
        return (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public final void Z1(int i11) {
        IFloatingApi R1;
        n6.a aVar = (n6.a) getItem(i11);
        if (aVar instanceof DownloadBean) {
            IAudioApi Q1 = Q1();
            if (!(Q1 == null || !Q1.a(((DownloadBean) aVar).getUrl()) || (R1 = R1()) == null)) {
                String name = ((DownloadBean) aVar).getName();
                if (name == null) {
                    name = "";
                }
                R1.f(name);
            }
            t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new DownloadExpandAdapter$upDateAudioName$1(aVar, this, (Continuation<? super DownloadExpandAdapter$upDateAudioName$1>) null), 3, (Object) null);
        }
    }

    /* renamed from: B0 */
    public void onViewAttachedToWindow(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.onViewAttachedToWindow(baseViewHolder);
        if (this.I != null && this.G == DownloadPageType.DOWNLOAD.ordinal() && (baseViewHolder instanceof DownloadingHolder)) {
            if (this.L == null) {
                this.L = new u();
            }
            u uVar = this.L;
            if (uVar != null) {
                uVar.d(this.I, baseViewHolder, 3000);
            }
        }
    }

    public final void K1() {
        Iterator it = getData().iterator();
        while (it.hasNext()) {
            n6.a aVar = (n6.a) it.next();
            if (aVar instanceof DownloadBean) {
                ((DownloadBean) aVar).setWrapNativeManager((TAdditionalListener) null);
            }
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: L1 */
    public void F(BaseViewHolder baseViewHolder, n6.a aVar) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(aVar, WebConstants.FIELD_ITEM);
        if (baseViewHolder instanceof u0) {
            u0 u0Var = (u0) baseViewHolder;
            u0Var.c(baseViewHolder.getBindingAdapterPosition(), aVar);
            u0Var.b(baseViewHolder.getBindingAdapterPosition(), aVar);
            u0Var.a(new a(this));
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: M1 */
    public void G(BaseViewHolder baseViewHolder, n6.a aVar, List<? extends Object> list) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(aVar, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        super.G(baseViewHolder, aVar, list);
        if (!list.isEmpty()) {
            Object obj = list.get(list.size() - 1);
            if ((obj instanceof DownloadBean) && (baseViewHolder instanceof u0)) {
                ((u0) baseViewHolder).b(baseViewHolder.getBindingAdapterPosition(), (n6.a) obj);
            }
        }
    }

    public final u0.b S1() {
        return this.Q;
    }

    /* renamed from: V1 */
    public void onViewRecycled(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.onViewRecycled(baseViewHolder);
    }

    public final void W1(u0.b bVar) {
        Intrinsics.h(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.Q = bVar;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void X1(List<? extends DownloadBean> list) {
        q1(O1(list));
    }

    public final void Y1(u0.b bVar) {
        this.Q = bVar;
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }

    /* renamed from: z0 */
    public BaseViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        String str;
        String str2;
        Intrinsics.h(viewGroup, "parent");
        float f11 = 12.0f;
        if (i11 == LayoutType.NO_DONE_LAYOUT.ordinal()) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.adapter_downloading_item, viewGroup, false);
            Intrinsics.e(inflate);
            int i12 = this.G;
            DownloadPageType downloadPageType = DownloadPageType.SERIES;
            if (i12 == downloadPageType.ordinal()) {
                str2 = downloadPageType.getPageName();
            } else {
                str2 = DownloadPageType.DOWNLOAD.getPageName();
            }
            if (this.M) {
                f11 = 11.0f;
            }
            return new DownloadingHolder(inflate, str2, f11);
        } else if (i11 == LayoutType.DONE_LAYOUT.ordinal()) {
            View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.adapter_downloaded_item, viewGroup, false);
            Intrinsics.e(inflate2);
            int i13 = this.G;
            DownloadPageType downloadPageType2 = DownloadPageType.SERIES;
            if (i13 == downloadPageType2.ordinal()) {
                str = downloadPageType2.getPageName();
            } else {
                str = DownloadPageType.DOWNLOAD.getPageName();
            }
            if (this.M) {
                f11 = 11.0f;
            }
            return new DownloadedHolder(inflate2, str, f11, this.K);
        } else if (i11 == LayoutType.TITLE_LAYOUT.ordinal()) {
            View inflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.adapter_download_item_header, viewGroup, false);
            Intrinsics.e(inflate3);
            return new DownTitleHolder(inflate3, this.H);
        } else if (i11 == LayoutType.HIDE_MORE_LAYOUT.ordinal()) {
            View inflate4 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.adapter_download_item_hide_more, viewGroup, false);
            Intrinsics.e(inflate4);
            return new DownHideMoreHolder(inflate4, this.J);
        } else if (i11 == LayoutType.AD_LAYOUT.ordinal()) {
            View inflate5 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.adapter_download_item_ad, viewGroup, false);
            Intrinsics.e(inflate5);
            return new DownloadAdHolder(inflate5);
        } else if (i11 != LayoutType.ALL_EP_BTN.ordinal()) {
            return super.onCreateViewHolder(viewGroup, i11);
        } else {
            View inflate6 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.adapter_download_item_all_ep, viewGroup, false);
            Intrinsics.e(inflate6);
            DownloadAllEpBtnHolder downloadAllEpBtnHolder = new DownloadAllEpBtnHolder(inflate6);
            z(downloadAllEpBtnHolder, i11);
            return downloadAllEpBtnHolder;
        }
    }
}
