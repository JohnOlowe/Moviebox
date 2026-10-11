/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.app.Application;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.n;
import com.blankj.utilcode.util.w;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.danikula.videocache.q;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.TnTextView;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$mipmap;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.DownloadedHolderKt;
import com.transsnet.downloader.adapter.DownloadingHolder$openAudio$1;
import com.transsnet.downloader.adapter.k0;
import com.transsnet.downloader.adapter.l0;
import com.transsnet.downloader.adapter.m0;
import com.transsnet.downloader.adapter.n0;
import com.transsnet.downloader.adapter.o0;
import com.transsnet.downloader.adapter.p0;
import com.transsnet.downloader.adapter.q0;
import com.transsnet.downloader.adapter.r0;
import com.transsnet.downloader.adapter.s0;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.downloader.adapter.u0$b;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.g$a;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.popup.PopupManager;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import lg.a$a;
import n6.a;
import nh.m;
import oh.b;
import uh.b$a;

public final class DownloadingHolder
extends BaseViewHolder
implements u0 {
    private final String a;
    private final float b;
    private final ConstraintLayout c;
    private ImageView d;
    private TextView e;
    private ProgressBar f;
    private TextView g;
    private ShapeableImageView h;
    private ImageView i;
    private TnTextView j;
    private TextView k;
    private View l;
    private final Lazy m;
    private final int n;
    private final int o;
    private final int p;
    private final int q;
    private final int r;
    private final Lazy s;
    private final Lazy t;
    private final Lazy u;
    private u0$b v;
    private long w;
    private long x;

    public DownloadingHolder(View view, String object, float f9) {
        int n8;
        Intrinsics.h(view, "view");
        Intrinsics.h(object, "pageFrom");
        super(view);
        this.a = object;
        this.b = f9;
        object = new k0();
        this.m = object = LazyKt.b((Function0)object);
        this.n = n8 = R$string.downloading_time_left;
        this.o = n8 = R$string.download_status_waiting;
        this.p = n8 = R$string.download_status_paused;
        this.q = n8 = R$string.download_status_failed;
        this.r = n8 = R$string.download_status_no_net;
        object = new l0();
        this.s = object = LazyKt.b((Function0)object);
        object = new m0();
        this.t = object = LazyKt.b((Function0)object);
        object = new n0();
        this.u = object = LazyKt.b((Function0)object);
        this.l = view;
        int n9 = R$id.cl_root;
        view = (ConstraintLayout)this.getView(n9);
        this.c = view;
        n9 = R$id.iv_cover;
        view = (ShapeableImageView)this.getView(n9);
        this.h = view;
        n9 = R$id.tv_name;
        view = (TextView)this.getView(n9);
        this.g = view;
        n9 = R$id.iv_type;
        view = (ImageView)this.getView(n9);
        this.d = view;
        n9 = R$id.tv_ep;
        view = (TextView)this.getView(n9);
        this.k = view;
        n9 = R$id.pb_download;
        view = (ProgressBar)this.getView(n9);
        this.f = view;
        n9 = R$id.tv_state_progress;
        view = (TextView)this.getView(n9);
        this.e = view;
        n9 = R$id.iv_state_bg;
        view = (ImageView)this.getView(n9);
        this.i = view;
    }

    private static final void A(a a9, DownloadBean a10, DownloadingHolder downloadingHolder, int n8, View view) {
        DownloadEsHelper downloadEsHelper = DownloadEsHelper.m.a();
        String string2 = ((DownloadBean)(a9 = (DownloadBean)a9)).getResourceId();
        if (string2 == null) {
            string2 = ((DownloadBean)a9).getUrl();
        }
        if ((a9 = downloadEsHelper.q(string2)) != null) {
            a10 = a9;
        }
        Intrinsics.e(view);
        downloadingHolder.L(n8, view, (DownloadBean)a10);
    }

    private static final boolean B(a a9, DownloadBean a10, DownloadingHolder downloadingHolder, int n8, View view) {
        DownloadEsHelper downloadEsHelper = DownloadEsHelper.m.a();
        String string2 = ((DownloadBean)(a9 = (DownloadBean)a9)).getResourceId();
        if (string2 == null) {
            string2 = ((DownloadBean)a9).getUrl();
        }
        if ((a9 = downloadEsHelper.q(string2)) != null) {
            a10 = a9;
        }
        Intrinsics.e(view);
        downloadingHolder.L(n8, view, (DownloadBean)a10);
        return true;
    }

    private static final boolean C(a a9, DownloadBean a10, DownloadingHolder downloadingHolder, int n8, View view) {
        DownloadEsHelper downloadEsHelper = DownloadEsHelper.m.a();
        String string2 = ((DownloadBean)(a9 = (DownloadBean)a9)).getResourceId();
        if (string2 == null) {
            string2 = ((DownloadBean)a9).getUrl();
        }
        if ((a9 = downloadEsHelper.q(string2)) != null) {
            a10 = a9;
        }
        Intrinsics.e(view);
        downloadingHolder.L(n8, view, (DownloadBean)a10);
        return true;
    }

    private static final void D(a object, DownloadBean a9, DownloadingHolder downloadingHolder, View view) {
        int n8;
        DownloadEsHelper downloadEsHelper = DownloadEsHelper.m.a();
        String string2 = ((DownloadBean)(object = (DownloadBean)object)).getResourceId();
        if (string2 == null) {
            string2 = ((DownloadBean)object).getUrl();
        }
        if ((object = downloadEsHelper.q(string2)) != null) {
            a9 = object;
        }
        object = com.transsion.baseui.util.c.a;
        int n9 = view.getId();
        long l8 = 1000L;
        boolean n10 = ((com.transsion.baseui.util.c)object).a(n9, l8);
        if (n10) {
            return;
        }
        int n11 = ((DownloadBean)a9).getStatus();
        if (n11 != (n9 = 1) && n11 != (n9 = 2) && n11 != (n8 = 3)) {
            boolean bl = downloadingHolder.F((DownloadBean)a9);
            if (!bl) {
                object = downloadingHolder.x();
                downloadingHolder = null;
                n8 = 0;
                downloadEsHelper = null;
                g$a.a((g)object, (DownloadBean)a9, false, n9, null);
            }
        } else {
            object = downloadingHolder.x();
            object.G((DownloadBean)a9);
        }
    }

    private static final void E(a a9, DownloadBean a10, DownloadingHolder downloadingHolder, View object) {
        Object object2 = com.transsion.baseui.util.c.a;
        int n8 = ((View)object).getId();
        long l8 = 1000L;
        if ((n8 = (int)(((com.transsion.baseui.util.c)object2).a(n8, l8) ? 1 : 0)) != 0) {
            return;
        }
        object = DownloadEsHelper.m.a();
        object2 = ((DownloadBean)(a9 = (DownloadBean)a9)).getResourceId();
        if (object2 == null) {
            object2 = ((DownloadBean)a9).getUrl();
        }
        if ((a9 = ((DownloadEsHelper)object).q((String)object2)) != null) {
            a10 = a9;
        }
        boolean bl = a10.isVideo();
        if (bl) {
            downloadingHolder.J((DownloadBean)a10);
        } else {
            downloadingHolder.I((DownloadBean)a10);
        }
    }

    private final boolean F(DownloadBean object) {
        long l8;
        int n8;
        Object object2 = ((DownloadBean)object).getRootPath();
        if (object2 != null && (n8 = object2.length()) > 0) {
            try {
                object2 = ((DownloadBean)object).getRootPath();
            }
            catch (Throwable throwable) {
                return false;
            }
            l8 = com.blankj.utilcode.util.n.j((String)object2);
        } else {
            l8 = com.blankj.utilcode.util.w.a();
        }
        object2 = ((DownloadBean)object).getSize();
        long l9 = object2 != null ? (Long)object2 : 0L;
        long l10 = ((DownloadBean)object).getProgress();
        long l11 = (l9 -= l10) - l8;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 >= 0) {
            object = uh.b.a;
            n8 = com.transsion.baseui.R$string.insufficient_storage_available;
            ((b$a)object).d(n8);
            return true;
        }
        return false;
    }

    private static final IAudioApi G() {
        Object[] objectArray = new Object[]{};
        return (IAudioApi)TheRouter.d(IAudioApi.class, objectArray);
    }

    private static final IFloatingApi H() {
        Object[] objectArray = new Object[]{};
        return (IFloatingApi)TheRouter.d(IFloatingApi.class, objectArray);
    }

    private final void I(DownloadBean downloadBean) {
        kotlinx.coroutines.n0 n02 = kotlinx.coroutines.o0.a(y0.c());
        DownloadingHolder$openAudio$1 downloadingHolder$openAudio$1 = new DownloadingHolder$openAudio$1(this, downloadBean, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadingHolder$openAudio$1, 3, null);
    }

    private final void J(DownloadBean downloadBean) {
        Object object = this.l;
        object = object != null ? ((View)object).getContext() : null;
        boolean bl = object instanceof AppCompatActivity;
        if ((object = bl ? (AppCompatActivity)object : null) == null) {
            return;
        }
        bl = downloadBean.isShotTV();
        int n8 = 2;
        if (bl) {
            Navigator navigator = TheRouter.c(ls.a.a.b());
            String string2 = downloadBean.getSubjectId();
            navigator = navigator.K("id", string2);
            int n9 = downloadBean.getEp();
            navigator = navigator.F("ep", n9);
            string2 = downloadBean.getOps();
            navigator = navigator.K("ops", string2);
            long l8 = downloadBean.getReadProgress();
            Navigator.x(navigator.G("ms", l8), (Context)object, null, n8, null);
            return;
        }
        this.x().k(downloadBean);
        Object object2 = this.x().h(downloadBean);
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("proxyUrl = ");
        ((StringBuilder)object3).append((String)object2);
        com.danikula.videocache.q.a(((StringBuilder)object3).toString());
        object3 = TheRouter.c("/video/detail");
        String string3 = downloadBean.getPath();
        object3 = ((Navigator)object3).K("extra_local_path", string3);
        string3 = downloadBean.getUrl();
        object2 = ((Navigator)object3).K("extra_url", string3).K("extra_proxy_url", (String)object2);
        String string4 = downloadBean.getResourceId();
        object2 = ((Navigator)object2).K("extra_resource_id", string4);
        string4 = downloadBean.getSubjectId();
        object2 = ((Navigator)object2).K("extra_subject_id", string4);
        string4 = downloadBean.getName();
        object2 = ((Navigator)object2).K("extra_name", string4);
        string4 = downloadBean.getPostId();
        object2 = ((Navigator)object2).K("extra_post_id", string4).z("extra_completed", false);
        int n10 = downloadBean.isSeries();
        object2 = ((Navigator)object2).z("extra_is_series", n10 != 0);
        string4 = this.a;
        object2 = ((Navigator)object2).K("extra_page_from", string4);
        n10 = downloadBean.getVideoHeight();
        object2 = ((Navigator)object2).F("extra_height", n10);
        int n11 = downloadBean.getVideoWidth();
        Navigator.x(((Navigator)object2).F("extra_width", n11), (Context)object, null, n8, null);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void K(int n8, int n9, DownloadBean downloadBean) {
        int n10;
        Object object;
        Object object2;
        int n11;
        int n12;
        Object object3;
        int n13;
        Object object4;
        Object object5;
        int n14;
        int n15;
        DownloadingHolder downloadingHolder;
        block35: {
            block38: {
                block39: {
                    float f9;
                    int n16;
                    block37: {
                        Long l8;
                        float f10;
                        long l9;
                        int n17;
                        float f11;
                        int n18;
                        float f12;
                        int n19;
                        float f13;
                        block36: {
                            downloadingHolder = this;
                            n15 = n8;
                            n14 = n9;
                            object5 = DownloadEsHelper.m.a();
                            object4 = downloadBean.getResourceId();
                            if (object4 == null) {
                                object4 = downloadBean.getUrl();
                            }
                            if ((object5 = ((DownloadEsHelper)object5).q((String)object4)) == null) {
                                object5 = downloadBean;
                            }
                            n13 = R$color.text_03;
                            object3 = "/";
                            n12 = 100;
                            f13 = 1.4E-43f;
                            n19 = 1065353216;
                            f12 = 1.0f;
                            int n20 = 6;
                            int n21 = 4;
                            n18 = 3;
                            f11 = 4.2E-45f;
                            n16 = 2;
                            n17 = 0;
                            l9 = 0L;
                            n11 = 1;
                            f10 = Float.MIN_VALUE;
                            if (n14 == n11 || n14 == n16 || n14 == n18) break block36;
                            if (n14 == n21 || n14 == n20) {
                                ((DownloadBean)object5).setCurrentDownloadSpeed(l9);
                                long l10 = ((DownloadBean)object5).getProgress();
                                long l11 = l10 == l9 ? 0 : (l10 < l9 ? -1 : 1);
                                long l12 = l11 < 0 ? l9 : l10;
                                Long l13 = ((DownloadBean)object5).getSize();
                                l10 = l13 != null ? l13 : 1L;
                                long l14 = l10 == l9 ? 0 : (l10 < l9 ? -1 : 1);
                                l9 = l14 <= 0 ? 1L : l10;
                                f11 = (float)l12 * f12;
                                f12 = l9;
                                f11 /= f12;
                                f13 = n12;
                                n12 = (int)(f11 *= f13);
                                object2 = downloadingHolder.f;
                                if (object2 != null) {
                                    ((ProgressBar)object2).setProgress(0);
                                }
                                if ((object2 = downloadingHolder.f) != null) {
                                    ((ProgressBar)object2).setSecondaryProgress(n12);
                                }
                                f12 = downloadingHolder.b;
                                n18 = 0x41400000;
                                f11 = 12.0f;
                                float f14 = f12 - f11;
                                n19 = f14 == 0.0f ? 0 : (f14 < 0.0f ? -1 : 1);
                                if (n19 == 0) {
                                    n19 = n11;
                                    f12 = f10;
                                } else {
                                    n19 = 0;
                                    object2 = null;
                                    f12 = 0.0f;
                                }
                                object2 = oh.b.a(l12, n19);
                                object = new StringBuilder((String)object2);
                                ((StringBuilder)object).append((String)object3);
                                f9 = downloadingHolder.b;
                                n10 = f9 == f11 ? 0 : (f9 < f11 ? -1 : 1);
                                if (n10 == 0) {
                                    n17 = n11;
                                }
                                object3 = oh.b.a(l9, n17);
                                ((StringBuilder)object).append((String)object3);
                                object3 = downloadingHolder.e;
                                if (object3 != null) {
                                    object = ((StringBuilder)object).toString();
                                    ((TextView)object3).setText((CharSequence)object);
                                }
                            }
                            break block37;
                        }
                        long l15 = ((DownloadBean)object5).getProgress();
                        long l16 = l15 - l9;
                        n18 = l16 == 0L ? 0 : (l16 < 0L ? -1 : 1);
                        if (n18 < 0) {
                            l15 = l9;
                        }
                        long l17 = (l8 = ((DownloadBean)object5).getSize()) != null ? l8 : 1L;
                        n18 = l17 == l9 ? 0 : (l17 < l9 ? -1 : 1);
                        l9 = n18 <= 0 ? 1L : l17;
                        f11 = (float)l15 * f12;
                        f12 = l9;
                        f11 /= f12;
                        f13 = n12;
                        n12 = (int)(f11 *= f13);
                        object2 = downloadingHolder.f;
                        if (object2 != null) {
                            ((ProgressBar)object2).setSecondaryProgress(0);
                        }
                        if ((object2 = downloadingHolder.f) != null) {
                            ((ProgressBar)object2).setProgress(n12);
                        }
                        f12 = downloadingHolder.b;
                        n18 = 0x41400000;
                        f11 = 12.0f;
                        float f15 = f12 - f11;
                        n19 = f15 == 0.0f ? 0 : (f15 < 0.0f ? -1 : 1);
                        if (n19 == 0) {
                            n19 = n11;
                            f12 = f10;
                        } else {
                            n19 = 0;
                            object2 = null;
                            f12 = 0.0f;
                        }
                        object2 = oh.b.a(l15, n19);
                        object = new StringBuilder((String)object2);
                        ((StringBuilder)object).append((String)object3);
                        f9 = downloadingHolder.b;
                        n10 = f9 == f11 ? 0 : (f9 < f11 ? -1 : 1);
                        if (n10 == 0) {
                            n17 = n11;
                        }
                        object3 = oh.b.a(l9, n17);
                        ((StringBuilder)object).append((String)object3);
                        object3 = downloadingHolder.e;
                        if (object3 != null) {
                            object = ((StringBuilder)object).toString();
                            ((TextView)object3).setText((CharSequence)object);
                        }
                    }
                    if (n14 == n11 || n14 == n16) break block38;
                    n10 = 3;
                    f9 = 4.2E-45f;
                    if (n14 == n10) break block39;
                    n10 = 4;
                    f9 = 5.6E-45f;
                    if (n14 != n10) {
                        n10 = 6;
                        f9 = 8.4E-45f;
                        if (n14 != n10) {
                            n10 = 0;
                            f9 = 0.0f;
                            object3 = null;
                            break block35;
                        } else {
                            n13 = ((DownloadBean)object5).isNoNetError() ? 1 : 0;
                            if (n13 == 0 && (n13 = (int)(((m)(object4 = nh.m.a)).e() ? 1 : 0)) != 0) {
                                n13 = downloadingHolder.q;
                                object4 = n13;
                            } else {
                                n13 = downloadingHolder.r;
                                object4 = n13;
                            }
                            object3 = object4;
                            n13 = R$color.error_50;
                        }
                        break block35;
                    } else {
                        object3 = downloadingHolder.p;
                        n13 = R$color.error_50;
                    }
                    break block35;
                }
                n10 = downloadingHolder.o;
                object3 = n10;
                break block35;
            }
            n10 = ((DownloadBean)object5).isPreDownload();
            if (n10 != 0) {
                n10 = downloadingHolder.o;
                object3 = n10;
            } else {
                n13 = R$color.text_01;
                object3 = downloadingHolder.u((DownloadBean)object5);
            }
        }
        n12 = object3 instanceof Integer;
        if (n12 != 0) {
            object = downloadingHolder.j;
            if (object != null) {
                object3 = (Number)object3;
                n10 = ((Number)object3).intValue();
                ((TnTextView)object).setTextById(n10);
            }
        } else {
            n12 = object3 instanceof String;
            if (n12 != 0 && (object = downloadingHolder.j) != null) {
                object3 = (CharSequence)object3;
                ((TnTextView)object).setTextWithString((CharSequence)object3);
            }
        }
        if ((object3 = downloadingHolder.j) != null) {
            object = downloadingHolder.itemView.getContext();
            n13 = androidx.core.content.b.getColor((Context)object, n13);
            ((TextView)object3).setTextColor(n13);
        }
        switch (n14) {
            default: {
                return;
            }
            case 6: {
                ImageView imageView = downloadingHolder.i;
                if (imageView == null) return;
                n14 = R$mipmap.ic_download_downloading;
                imageView.setImageResource(n14);
                return;
            }
            case 5: {
                Object object6 = lg.a.a;
                object4 = ((DownloadBean)object5).getName();
                object3 = ((DownloadBean)object5).getSubjectId();
                object5 = ((DownloadBean)object5).getResourceId();
                object = new StringBuilder();
                ((StringBuilder)object).append("DownloadingHolder refresh complete position=");
                ((StringBuilder)object).append(n15);
                object2 = ",bean=";
                ((StringBuilder)object).append((String)object2);
                ((StringBuilder)object).append((String)object4);
                ((StringBuilder)object).append(" subjectId=");
                ((StringBuilder)object).append((String)object3);
                ((StringBuilder)object).append(",resourceId=");
                ((StringBuilder)object).append((String)object5);
                object5 = ((StringBuilder)object).toString();
                object4 = "download";
                ((a$a)object6).i((String)object4, (String)object5, n11 != 0);
                object6 = downloadingHolder.v;
                if (object6 == null) return;
                int n22 = 5;
                object6.a(n15, n22);
                return;
            }
            case 4: {
                ImageView imageView = downloadingHolder.i;
                if (imageView == null) return;
                n14 = R$mipmap.ic_download_downloading;
                imageView.setImageResource(n14);
                return;
            }
            case 1: 
            case 2: 
            case 3: 
        }
        ImageView imageView = downloadingHolder.i;
        if (imageView == null) return;
        n14 = R$mipmap.ic_download_pause;
        imageView.setImageResource(n14);
    }

    private final void L(int n8, View view, DownloadBean downloadBean) {
        PopupManager popupManager = new PopupManager(n8, downloadBean);
        n8 = 2;
        popupManager.J(view, n8);
        u0$b u0$b = this.v;
        if (u0$b != null) {
            popupManager.B(u0$b);
        }
    }

    public static /* synthetic */ g f() {
        return DownloadingHolder.v();
    }

    public static /* synthetic */ void g(a a9, DownloadBean downloadBean, DownloadingHolder downloadingHolder, View view) {
        DownloadingHolder.D(a9, downloadBean, downloadingHolder, view);
    }

    public static /* synthetic */ boolean h(a a9, DownloadBean downloadBean, DownloadingHolder downloadingHolder, int n8, View view) {
        return DownloadingHolder.B(a9, downloadBean, downloadingHolder, n8, view);
    }

    public static /* synthetic */ void i(a a9, DownloadBean downloadBean, DownloadingHolder downloadingHolder, View view) {
        DownloadingHolder.E(a9, downloadBean, downloadingHolder, view);
    }

    public static /* synthetic */ jj.a j() {
        return DownloadingHolder.t();
    }

    public static /* synthetic */ IAudioApi k() {
        return DownloadingHolder.G();
    }

    public static /* synthetic */ void l(a a9, DownloadBean downloadBean, DownloadingHolder downloadingHolder, int n8, View view) {
        DownloadingHolder.A(a9, downloadBean, downloadingHolder, n8, view);
    }

    public static /* synthetic */ IFloatingApi m() {
        return DownloadingHolder.H();
    }

    public static /* synthetic */ boolean n(a a9, DownloadBean downloadBean, DownloadingHolder downloadingHolder, int n8, View view) {
        return DownloadingHolder.C(a9, downloadBean, downloadingHolder, n8, view);
    }

    public static final /* synthetic */ jj.a o(DownloadingHolder downloadingHolder) {
        return downloadingHolder.w();
    }

    public static final /* synthetic */ g p(DownloadingHolder downloadingHolder) {
        return downloadingHolder.x();
    }

    public static final /* synthetic */ IAudioApi q(DownloadingHolder downloadingHolder) {
        return downloadingHolder.y();
    }

    public static final /* synthetic */ IFloatingApi r(DownloadingHolder downloadingHolder) {
        return downloadingHolder.z();
    }

    public static final /* synthetic */ View s(DownloadingHolder downloadingHolder) {
        return downloadingHolder.l;
    }

    private static final jj.a t() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).o1();
    }

    private final String u(DownloadBean object) {
        long l8;
        long l9;
        long l10;
        long l11;
        long l12 = System.currentTimeMillis();
        long l13 = this.x;
        long l14 = l12 - l13;
        int n8 = 1000;
        long l15 = n8;
        l14 /= l15;
        l15 = 0L;
        long l16 = l13 == l15 ? 0 : (l13 < l15 ? -1 : 1);
        String string2 = "/s";
        int n9 = 1;
        float f9 = 12.0f;
        if (l16 > 0 && (l16 = (l11 = l14 - (l10 = (long)2)) == 0L ? 0 : (l11 < 0L ? -1 : 1)) < 0 && (l16 = (l9 = (l10 = ((DownloadBean)object).getCurrentDownloadSpeed()) - l15) == 0L ? 0 : (l9 < 0L ? -1 : 1)) > 0) {
            l12 = ((DownloadBean)object).getCurrentDownloadSpeed();
            float f10 = this.b;
            float f11 = f10 - f9;
            float f12 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
            if (f12 != false) {
                n9 = 0;
            }
            object = oh.b.b(l12, n9, 0);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(string2);
            return stringBuilder.toString();
        }
        this.x = l12;
        long l17 = l14 == l15 ? 0 : (l14 < l15 ? -1 : 1);
        if (l17 <= 0) {
            l12 = l15;
        } else {
            l12 = ((DownloadBean)object).getProgress();
            l10 = this.w;
            l12 = (l12 - l10) / l14;
        }
        this.w = l14 = ((DownloadBean)object).getProgress();
        l16 = l12 == l15 ? 0 : (l12 < l15 ? -1 : 1);
        if (l16 <= 0 && (l16 = (l8 = (l14 = ((DownloadBean)object).getCurrentDownloadSpeed()) - l15) == 0L ? 0 : (l8 < 0L ? -1 : 1)) > 0) {
            l12 = ((DownloadBean)object).getCurrentDownloadSpeed();
        }
        if ((l16 = l12 == l15 ? 0 : (l12 < l15 ? -1 : 1)) <= 0) {
            return "0KB/s";
        }
        ((DownloadBean)object).setCurrentDownloadSpeed(l12);
        float f13 = this.b;
        float f14 = f13 == f9 ? 0 : (f13 < f9 ? -1 : 1);
        if (f14 != false) {
            n9 = 0;
        }
        object = oh.b.b(l12, n9, 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    private static final g v() {
        p$a p$a = com.transsnet.downloader.manager.p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private final jj.a w() {
        return (jj.a)this.u.getValue();
    }

    private final g x() {
        return (g)this.m.getValue();
    }

    private final IAudioApi y() {
        return (IAudioApi)this.s.getValue();
    }

    private final IFloatingApi z() {
        return (IFloatingApi)this.t.getValue();
    }

    public void a(u0$b u0$b) {
        Intrinsics.h(u0$b, "listener");
        this.v = u0$b;
    }

    public void b(int n8, a a9) {
        int n9 = a9 instanceof DownloadBean;
        if (n9 != 0) {
            a9 = (DownloadBean)a9;
            n9 = ((DownloadBean)a9).getStatus();
            this.K(n8, n9, (DownloadBean)a9);
        }
    }

    public void c(int n8, a a9) {
        block14: {
            View view;
            Object object;
            Object object2;
            int n9;
            int n10;
            Object object3;
            block17: {
                int n11;
                block15: {
                    block16: {
                        float f9;
                        boolean bl = a9 instanceof DownloadBean;
                        if (!bl) break block14;
                        object3 = this.e;
                        n10 = 0x41400000;
                        float f10 = 12.0f;
                        n9 = 0;
                        object2 = null;
                        n11 = 2;
                        if (object3 != null) {
                            f9 = this.b;
                            float f11 = f9 - 0.0f;
                            float f12 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                            if (f12 == false) {
                                f9 = f10;
                            }
                            ((TextView)object3).setTextSize(n11, f9);
                        }
                        if ((object3 = this.j) != null) {
                            f9 = this.b;
                            float f13 = f9 - 0.0f;
                            n9 = f13 == 0.0f ? 0 : (f13 < 0.0f ? -1 : 1);
                            if (n9 != 0) {
                                f10 = f9;
                            }
                            ((AppCompatTextView)object3).setTextSize(n11, f10);
                        }
                        object3 = DownloadEsHelper.m.a();
                        object = a9;
                        object = (DownloadBean)a9;
                        object2 = ((DownloadBean)object).getResourceId();
                        if (object2 == null) {
                            object2 = ((DownloadBean)object).getUrl();
                        }
                        if ((object3 = ((DownloadEsHelper)object3).q((String)object2)) == null) {
                            object3 = object;
                        }
                        object2 = ((DownloadBean)object3).getCover();
                        ShapeableImageView shapeableImageView = this.h;
                        if (shapeableImageView != null && object2 != null) {
                            Context context = this.itemView.getContext();
                            Intrinsics.g(context, "getContext(...)");
                            String string2 = ((DownloadBean)object).getThumbnail();
                            DownloadedHolderKt.a(context, shapeableImageView, (String)object2, string2);
                        }
                        if ((n9 = ((DownloadBean)object3).getType()) == n11) break block15;
                        n11 = 3;
                        if (n9 == n11) break block16;
                        n11 = 5;
                        if (n9 == n11 || n9 == (n11 = 6)) break block15;
                        object2 = this.d;
                        n11 = com.transsion.baseui.R$mipmap.home_ic_audio_white;
                        ((ImageView)object2).setImageResource(n11);
                        break block17;
                    }
                    object2 = this.d;
                    n11 = ((DownloadBean)object).isShotTV() ? 1 : 0;
                    n11 = n11 != 0 ? com.transsion.baseui.R$mipmap.home_ic_short_tv_white : com.transsion.baseui.R$mipmap.home_ic_tv_white;
                    ((ImageView)object2).setImageResource(n11);
                    break block17;
                }
                object2 = this.d;
                n11 = com.transsion.baseui.R$mipmap.home_ic_movie_white;
                ((ImageView)object2).setImageResource(n11);
            }
            object2 = this.g;
            if (object2 != null) {
                String string3 = ((DownloadBean)object).getTitleNameAppendResolution();
                ((TextView)object2).setText(string3);
            }
            if ((n9 = (object2 = ((DownloadBean)object).getEpName()).length()) > 0) {
                jg.c.k(this.k);
                object2 = this.k;
                object = ((DownloadBean)object).getEpName();
                ((TextView)object2).setText((CharSequence)object);
            } else {
                object = this.k;
                jg.c.g((View)object);
            }
            object = this.g;
            if (object != null) {
                object2 = ((DownloadBean)object3).getResourceId();
                ((View)object).setTag(object2);
            }
            n10 = R$id.iv_more;
            object = this.getView(n10);
            object2 = new o0(a9, (DownloadBean)object3, this, n8);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
            object = this.itemView;
            object2 = new p0(a9, (DownloadBean)object3, this, n8);
            ((View)object).setOnLongClickListener((View.OnLongClickListener)object2);
            object = this.h;
            if (object != null) {
                object2 = new q0(a9, (DownloadBean)object3, this, n8);
                ((View)object).setOnLongClickListener((View.OnLongClickListener)object2);
            }
            if ((view = this.l) != null) {
                object = new r0(a9, (DownloadBean)object3, this);
                view.setOnClickListener((View.OnClickListener)object);
            }
            if ((view = this.h) != null) {
                object = new s0(a9, (DownloadBean)object3, this);
                view.setOnClickListener((View.OnClickListener)object);
            }
        }
    }
}

