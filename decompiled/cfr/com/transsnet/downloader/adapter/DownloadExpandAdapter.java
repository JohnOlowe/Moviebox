/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.app.Application;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.adapter.DownHideMoreHolder;
import com.transsnet.downloader.adapter.DownTitleHolder;
import com.transsnet.downloader.adapter.DownloadAdHolder;
import com.transsnet.downloader.adapter.DownloadAllEpBtnHolder;
import com.transsnet.downloader.adapter.DownloadExpandAdapter$LayoutType;
import com.transsnet.downloader.adapter.DownloadExpandAdapter$a;
import com.transsnet.downloader.adapter.DownloadExpandAdapter$upDateAudioName$1;
import com.transsnet.downloader.adapter.DownloadedHolder;
import com.transsnet.downloader.adapter.DownloadingHolder;
import com.transsnet.downloader.adapter.h;
import com.transsnet.downloader.adapter.i;
import com.transsnet.downloader.adapter.j;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.downloader.adapter.u0$b;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.fragment.DownloadPanelFragment;
import com.transsnet.downloader.manager.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import n6.a;

public final class DownloadExpandAdapter
extends BaseMultiItemQuickAdapter
implements r6.i {
    private final int G;
    private final DownloadPanelFragment H;
    private final FrameLayout I;
    private final BiddingNativeManager J;
    private final Function5 K;
    private u L;
    private final boolean M;
    private final Lazy N;
    private final Lazy O;
    private final Lazy P;
    private u0$b Q;

    public DownloadExpandAdapter(int n8, DownloadPanelFragment downloadPanelFragment, FrameLayout frameLayout, BiddingNativeManager biddingNativeManager, Function5 function5) {
        Intrinsics.h(downloadPanelFragment, "fragment");
        Intrinsics.h(function5, "popSaveListener");
        int n9 = 1;
        super(null, n9, null);
        this.G = n8;
        this.H = downloadPanelFragment;
        this.I = frameLayout;
        this.J = biddingNativeManager;
        this.K = function5;
        float f9 = a0.a(120.0f);
        int n10 = y.e();
        float f10 = n10;
        double d9 = f9 /= f10;
        double d10 = 0.35;
        n8 = d9 == d10 ? 0 : (d9 > d10 ? 1 : -1);
        if (n8 < 0) {
            n9 = 0;
        }
        this.M = n9;
        Object object = new h();
        this.N = object = LazyKt.b((Function0)object);
        object = new i();
        this.O = object = LazyKt.b((Function0)object);
        object = new j();
        this.P = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ IAudioApi D1() {
        return DownloadExpandAdapter.T1();
    }

    public static /* synthetic */ jj.a E1() {
        return DownloadExpandAdapter.J1();
    }

    public static /* synthetic */ IFloatingApi F1() {
        return DownloadExpandAdapter.U1();
    }

    public static final /* synthetic */ jj.a G1(DownloadExpandAdapter downloadExpandAdapter) {
        return downloadExpandAdapter.N1();
    }

    public static final /* synthetic */ int H1(DownloadExpandAdapter downloadExpandAdapter) {
        return downloadExpandAdapter.G;
    }

    public static final /* synthetic */ void I1(DownloadExpandAdapter downloadExpandAdapter, int n8) {
        downloadExpandAdapter.Z1(n8);
    }

    private static final jj.a J1() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).o1();
    }

    private final jj.a N1() {
        return (jj.a)this.P.getValue();
    }

    private final List O1(List object) {
        ArrayList<DownloadBean> arrayList = new ArrayList<DownloadBean>();
        if (object != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                DownloadBean downloadBean = (DownloadBean)object.next();
                int n8 = this.P1(downloadBean);
                downloadBean.setItemType(n8);
                arrayList.add(downloadBean);
            }
        }
        return arrayList;
    }

    private final int P1(DownloadBean object) {
        DownloadExpandAdapter$LayoutType downloadExpandAdapter$LayoutType = DownloadExpandAdapter$LayoutType.NO_DONE_LAYOUT;
        int n8 = downloadExpandAdapter$LayoutType.ordinal();
        int n9 = ((DownloadBean)object).getStatus();
        switch (n9) {
            default: {
                break;
            }
            case 14: {
                object = DownloadExpandAdapter$LayoutType.ALL_EP_BTN;
                n8 = ((Enum)object).ordinal();
                break;
            }
            case 13: {
                object = DownloadExpandAdapter$LayoutType.AD_LAYOUT;
                n8 = ((Enum)object).ordinal();
                break;
            }
            case 12: {
                object = DownloadExpandAdapter$LayoutType.HIDE_MORE_LAYOUT;
                n8 = ((Enum)object).ordinal();
                break;
            }
            case 11: {
                object = DownloadExpandAdapter$LayoutType.TITLE_LAYOUT;
                n8 = ((Enum)object).ordinal();
                break;
            }
            case 5: 
            case 10: {
                object = DownloadExpandAdapter$LayoutType.DONE_LAYOUT;
                n8 = ((Enum)object).ordinal();
                break;
            }
            case 0: 
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 6: 
            case 7: {
                n8 = downloadExpandAdapter$LayoutType.ordinal();
            }
        }
        return n8;
    }

    private final IAudioApi Q1() {
        return (IAudioApi)this.N.getValue();
    }

    private final IFloatingApi R1() {
        return (IFloatingApi)this.O.getValue();
    }

    private static final IAudioApi T1() {
        Object[] objectArray = new Object[]{};
        return (IAudioApi)TheRouter.d(IAudioApi.class, objectArray);
    }

    private static final IFloatingApi U1() {
        Object[] objectArray = new Object[]{};
        return (IFloatingApi)TheRouter.d(IFloatingApi.class, objectArray);
    }

    private final void Z1(int n8) {
        a a9 = (a)this.getItem(n8);
        boolean bl = a9 instanceof DownloadBean;
        if (bl) {
            Object object;
            Object object2 = this.Q1();
            if (object2 != null) {
                boolean bl2;
                object = a9;
                object = ((DownloadBean)a9).getUrl();
                bl = object2.a((String)object);
                if (bl == (bl2 = true) && (object2 = this.R1()) != null) {
                    object = a9;
                    object = ((DownloadBean)a9).getName();
                    if (object == null) {
                        object = "";
                    }
                    object2.f((String)object);
                }
            }
            object = o0.a(y0.c());
            bl = false;
            object2 = null;
            DownloadExpandAdapter$upDateAudioName$1 downloadExpandAdapter$upDateAudioName$1 = new DownloadExpandAdapter$upDateAudioName$1(a9, this, null);
            int n9 = 3;
            kotlinx.coroutines.i.d((n0)object, null, null, downloadExpandAdapter$upDateAudioName$1, n9, null);
        }
    }

    public void B0(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.B0(baseViewHolder);
        Object object = this.I;
        if (object == null) {
            return;
        }
        int n8 = this.G;
        Object object2 = DownloadPageType.DOWNLOAD;
        int n9 = object2.ordinal();
        if (n8 == n9 && (n8 = baseViewHolder instanceof DownloadingHolder) != 0) {
            object = this.L;
            if (object == null) {
                this.L = object = new u();
            }
            if ((object = this.L) != null) {
                object2 = this.I;
                long l8 = 3000L;
                ((u)object).d((FrameLayout)object2, baseViewHolder, l8);
            }
        }
    }

    public final void K1() {
        boolean bl;
        Iterator iterator = ((Iterable)this.getData()).iterator();
        while (bl = iterator.hasNext()) {
            a a9 = (a)iterator.next();
            boolean bl2 = a9 instanceof DownloadBean;
            if (!bl2) continue;
            a9 = (DownloadBean)a9;
            bl2 = false;
            ((DownloadBean)a9).setWrapNativeManager(null);
        }
    }

    protected void L1(BaseViewHolder object, a a9) {
        Intrinsics.h(object, "holder");
        Object object2 = "item";
        Intrinsics.h(a9, (String)object2);
        boolean bl = object instanceof u0;
        if (bl) {
            object2 = object;
            object2 = (u0)object;
            int n8 = ((RecyclerView$b0)object).getBindingAdapterPosition();
            object2.c(n8, a9);
            int n9 = ((RecyclerView$b0)object).getBindingAdapterPosition();
            object2.b(n9, a9);
            object = new DownloadExpandAdapter$a(this);
            object2.a((u0$b)object);
        }
    }

    protected void M1(BaseViewHolder baseViewHolder, a a9, List object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(a9, "item");
        String string2 = "payloads";
        Intrinsics.h(object, string2);
        super.G(baseViewHolder, a9, (List)object);
        int n8 = object.isEmpty();
        if (n8 != 0) {
            return;
        }
        n8 = object.size() + -1;
        a9 = object.get(n8);
        boolean bl = a9 instanceof DownloadBean;
        if (bl && (bl = baseViewHolder instanceof u0)) {
            object = baseViewHolder;
            object = (u0)((Object)baseViewHolder);
            int n9 = ((RecyclerView$b0)baseViewHolder).getBindingAdapterPosition();
            object.b(n9, a9);
        }
    }

    public final u0$b S1() {
        return this.Q;
    }

    public void V1(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.onViewRecycled(baseViewHolder);
    }

    public final void W1(u0$b u0$b) {
        Intrinsics.h(u0$b, "listener");
        this.Q = u0$b;
    }

    public final void X1(List list2) {
        list2 = this.O1(list2);
        this.q1(list2);
    }

    public final void Y1(u0$b u0$b) {
        this.Q = u0$b;
    }

    public BaseViewHolder z0(ViewGroup view, int n8) {
        Object object;
        Intrinsics.h(view, "parent");
        Object object2 = DownloadExpandAdapter$LayoutType.NO_DONE_LAYOUT;
        int n9 = object2.ordinal();
        int n10 = 0x41400000;
        float f9 = 12.0f;
        int n11 = 1093664768;
        float f10 = 11.0f;
        boolean bl = false;
        DownloadPageType downloadPageType = null;
        if (n8 == n9) {
            object = LayoutInflater.from(view.getContext());
            n9 = R$layout.adapter_downloading_item;
            view = ((LayoutInflater)object).inflate(n9, (ViewGroup)view, false);
            Intrinsics.e(view);
            n9 = this.G;
            downloadPageType = DownloadPageType.SERIES;
            int n12 = downloadPageType.ordinal();
            object2 = n9 == n12 ? downloadPageType.getPageName() : DownloadPageType.DOWNLOAD.getPageName();
            bl = this.M;
            if (bl) {
                n10 = n11;
                f9 = f10;
            }
            object = new DownloadingHolder(view, (String)object2, f9);
        } else {
            object2 = DownloadExpandAdapter$LayoutType.DONE_LAYOUT;
            n9 = object2.ordinal();
            if (n8 == n9) {
                object = LayoutInflater.from(view.getContext());
                n9 = R$layout.adapter_downloaded_item;
                view = ((LayoutInflater)object).inflate(n9, (ViewGroup)view, false);
                Intrinsics.e(view);
                n9 = this.G;
                downloadPageType = DownloadPageType.SERIES;
                int n13 = downloadPageType.ordinal();
                object2 = n9 == n13 ? downloadPageType.getPageName() : DownloadPageType.DOWNLOAD.getPageName();
                bl = this.M;
                if (bl) {
                    n10 = n11;
                    f9 = f10;
                }
                Function5 function5 = this.K;
                object = new DownloadedHolder(view, (String)object2, f9, function5);
            } else {
                object2 = DownloadExpandAdapter$LayoutType.TITLE_LAYOUT;
                n9 = object2.ordinal();
                if (n8 == n9) {
                    object = LayoutInflater.from(view.getContext());
                    n9 = R$layout.adapter_download_item_header;
                    view = ((LayoutInflater)object).inflate(n9, (ViewGroup)view, false);
                    Intrinsics.e(view);
                    object2 = this.H;
                    object = new DownTitleHolder(view, (DownloadPanelFragment)object2);
                } else {
                    object2 = DownloadExpandAdapter$LayoutType.HIDE_MORE_LAYOUT;
                    n9 = object2.ordinal();
                    if (n8 == n9) {
                        object = LayoutInflater.from(view.getContext());
                        n9 = R$layout.adapter_download_item_hide_more;
                        view = ((LayoutInflater)object).inflate(n9, (ViewGroup)view, false);
                        Intrinsics.e(view);
                        object2 = this.J;
                        object = new DownHideMoreHolder(view, (BiddingNativeManager)object2);
                    } else {
                        object2 = DownloadExpandAdapter$LayoutType.AD_LAYOUT;
                        n9 = object2.ordinal();
                        if (n8 == n9) {
                            object = LayoutInflater.from(view.getContext());
                            n9 = R$layout.adapter_download_item_ad;
                            view = ((LayoutInflater)object).inflate(n9, (ViewGroup)view, false);
                            Intrinsics.e(view);
                            object = new DownloadAdHolder(view);
                        } else {
                            object2 = DownloadExpandAdapter$LayoutType.ALL_EP_BTN;
                            n9 = object2.ordinal();
                            if (n8 == n9) {
                                object2 = LayoutInflater.from(view.getContext());
                                n10 = R$layout.adapter_download_item_all_ep;
                                view = ((LayoutInflater)object2).inflate(n10, (ViewGroup)view, false);
                                Intrinsics.e(view);
                                object2 = new DownloadAllEpBtnHolder(view);
                                this.z((BaseViewHolder)object2, n8);
                                object = object2;
                            } else {
                                object = super.z0((ViewGroup)view, n8);
                            }
                        }
                    }
                }
            }
        }
        return object;
    }
}

