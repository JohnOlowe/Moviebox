/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import android.app.Application;
import android.content.Context;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.TnTextView;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.util.q;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsnet.downloader.R$color;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$mipmap;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.adapter.DownloadedHolder$a;
import com.transsnet.downloader.adapter.DownloadedHolder$b;
import com.transsnet.downloader.adapter.DownloadedHolder$initData$7;
import com.transsnet.downloader.adapter.DownloadedHolder$openMedia$1;
import com.transsnet.downloader.adapter.DownloadedHolderKt;
import com.transsnet.downloader.adapter.a0;
import com.transsnet.downloader.adapter.b0;
import com.transsnet.downloader.adapter.c0;
import com.transsnet.downloader.adapter.d0;
import com.transsnet.downloader.adapter.e0;
import com.transsnet.downloader.adapter.f0;
import com.transsnet.downloader.adapter.g0;
import com.transsnet.downloader.adapter.h0;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.downloader.adapter.u0$b;
import com.transsnet.downloader.adapter.v;
import com.transsnet.downloader.adapter.w;
import com.transsnet.downloader.adapter.x;
import com.transsnet.downloader.adapter.y;
import com.transsnet.downloader.adapter.z;
import com.transsnet.downloader.util.LocalVideoNotExistUtil;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadListManager$a;
import java.io.File;
import java.lang.ref.SoftReference;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import n6.a;
import oh.b;

public final class DownloadedHolder
extends BaseViewHolder
implements u0 {
    private final String a;
    private final float b;
    private final Function5 c;
    private View d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;
    private final TextView h;
    private final TnTextView i;
    private final TnTextView j;
    private final TnTextView k;
    private final View l;
    private final ProgressBar m;
    private final View n;
    private final View o;
    private TextView p;
    private TextView q;
    private u0$b r;

    public DownloadedHolder(View view, String object, float f9, Function5 function5) {
        Intrinsics.h(view, "view");
        Intrinsics.h(object, "pageFrom");
        Intrinsics.h(function5, "popSaveListener");
        super(view);
        this.a = object;
        this.b = f9;
        this.c = function5;
        object = new g0();
        this.e = object = LazyKt.b((Function0)object);
        object = new h0();
        this.f = object = LazyKt.b((Function0)object);
        object = new w();
        this.g = object = LazyKt.b((Function0)object);
        this.d = view;
        int n8 = R$id.tv_name;
        view = (TextView)this.getView(n8);
        this.h = view;
        n8 = R$id.tv_process;
        view = (TnTextView)this.getView(n8);
        this.i = view;
        n8 = R$id.layout_no_file_tips;
        this.l = view = this.getView(n8);
        n8 = R$id.progress_bar;
        view = (ProgressBar)this.getView(n8);
        this.m = view;
        n8 = R$id.v_series_top_bg;
        this.n = view = this.getView(n8);
        n8 = R$id.v_series_top_bg_2;
        this.o = view = this.getView(n8);
        n8 = R$id.tv_file_size;
        view = (TnTextView)this.getView(n8);
        this.j = view;
        n8 = R$id.tv_save_file_name;
        view = (TnTextView)this.getView(n8);
        this.k = view;
        n8 = R$id.tv_save_to;
        view = (TextView)this.getView(n8);
        this.p = view;
        n8 = R$id.tv_ep;
        view = (TextView)this.getView(n8);
        this.q = view;
    }

    private final jj.a A() {
        return (jj.a)this.g.getValue();
    }

    private final IAudioApi B() {
        return (IAudioApi)this.e.getValue();
    }

    private final IFloatingApi C() {
        return (IFloatingApi)this.f.getValue();
    }

    private static final CharSequence E(DownloadedHolder object, a object2, String string2) {
        object = ((RecyclerView$b0)object).itemView.getContext();
        int n8 = R$string.download_files;
        object2 = ((DownloadBean)object2).getCount();
        Object[] objectArray = new Object[]{object2};
        object = ((Context)object).getString(n8, objectArray);
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append(" \u00b7 ");
        ((StringBuilder)object2).append(string2);
        return ((StringBuilder)object2).toString();
    }

    private static final CharSequence F(String string2) {
        return string2;
    }

    private static final void G(DownloadedHolder downloadedHolder, int n8, a a9, View view) {
        Intrinsics.e(view);
        a9 = (DownloadBean)a9;
        downloadedHolder.L(n8, view, (DownloadBean)a9);
    }

    private static final boolean H(DownloadedHolder downloadedHolder, int n8, a a9, View view) {
        Intrinsics.e(view);
        a9 = (DownloadBean)a9;
        downloadedHolder.L(n8, view, (DownloadBean)a9);
        return true;
    }

    private static final void I(a a9, DownloadedHolder downloadedHolder, int n8, View view) {
        int n9;
        com.transsion.baseui.util.c c9 = com.transsion.baseui.util.c.a;
        int n10 = view.getId();
        long l8 = 1000L;
        if ((n10 = (int)(c9.a(n10, l8) ? 1 : 0)) != 0) {
            return;
        }
        n10 = ((DownloadBean)(a9 = (DownloadBean)a9)).getStatus();
        if (n10 == (n9 = 10)) {
            downloadedHolder.O((DownloadBean)a9);
            return;
        }
        downloadedHolder.M((DownloadBean)a9, n8);
    }

    private static final IAudioApi J() {
        Object[] objectArray = new Object[]{};
        return (IAudioApi)TheRouter.d(IAudioApi.class, objectArray);
    }

    private static final IFloatingApi K() {
        Object[] objectArray = new Object[]{};
        return (IFloatingApi)TheRouter.d(IFloatingApi.class, objectArray);
    }

    private final void L(int n8, View object, DownloadBean downloadBean) {
        boolean bl = downloadBean.isAllFileExist();
        if (!bl) {
            LocalVideoNotExistUtil localVideoNotExistUtil = LocalVideoNotExistUtil.a;
            object = ((View)object).getContext();
            Intrinsics.g(object, "getContext(...)");
            localVideoNotExistUtil.v((Context)object, downloadBean, n8);
            return;
        }
        Function5 function5 = this.c;
        Integer n9 = n8;
        Integer n10 = 1;
        u0$b u0$b = this.r;
        function5.invoke(n9, object, downloadBean, n10, u0$b);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private final void M(DownloadBean object, int n8) {
        void var5_22;
        void var5_17;
        String string2;
        String string3;
        String string4;
        void var5_14;
        Object object2;
        String string5;
        Object object3;
        Object object4;
        int n9;
        int n10 = ((DownloadBean)object).getType();
        if (n10 == (n9 = 1)) {
            n10 = ((DownloadBean)object).isFileExist() ? 1 : 0;
            if (n10 == 0) {
                LocalVideoNotExistUtil localVideoNotExistUtil = LocalVideoNotExistUtil.a;
                Object object5 = this.d;
                Intrinsics.e(object5);
                object5 = ((View)object5).getContext();
                Intrinsics.g(object5, "getContext(...)");
                localVideoNotExistUtil.v((Context)object5, (DownloadBean)object, n8);
                return;
            }
            n0 n02 = o0.a(y0.c());
            n8 = 0;
            DownloadedHolder$openMedia$1 downloadedHolder$openMedia$1 = new DownloadedHolder$openMedia$1(this, (DownloadBean)object, null);
            int n11 = 3;
            Object var9_30 = null;
            n9 = 0;
            Object var6_25 = null;
            boolean bl = false;
            Object var11_34 = null;
            kotlinx.coroutines.i.d(n02, null, null, downloadedHolder$openMedia$1, n11, null);
            return;
        }
        String string6 = ((DownloadBean)object).getPath();
        if (string6 != null && (n9 = string6.length()) != 0) {
            object4 = new File(string6);
            boolean bl = ((File)object4).exists();
            boolean bl2 = ((File)object4).canRead();
            object3 = new StringBuilder();
            string5 = "exists:";
            ((StringBuilder)object3).append(string5);
            ((StringBuilder)object3).append(bl);
            ((StringBuilder)object3).append("  canRead");
            ((StringBuilder)object3).append(bl2);
            ((StringBuilder)object3).append("    ");
            ((StringBuilder)object3).append(string6);
            String string7 = ((StringBuilder)object3).toString();
            object2 = "yy";
            Log.e((String)object2, string7);
            String[] stringArray = new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"};
            n10 = PermissionUtils.s(stringArray) ? 1 : 0;
            bl = ((File)object4).exists();
            if (bl && (n9 = (int)(((File)object4).canRead() ? 1 : 0)) == 0 && n10 == 0) {
                object = this.itemView.getContext();
                Intrinsics.e(object);
                this.U((Context)object);
                return;
            }
        }
        String string8 = ((DownloadBean)object).getPath();
        object4 = "";
        object3 = string8 == null ? object4 : string8;
        String string9 = ((DownloadBean)object).getResourceId();
        if (string9 == null) {
            String string10 = ((DownloadBean)object).getUrl();
        }
        string5 = var5_14;
        String string11 = ((DownloadBean)object).getUrl();
        n10 = ((DownloadBean)object).isSeries() ? 1 : 0;
        Object object6 = (n10 != 0 && (string4 = ((DownloadBean)object).getSubjectName()) != null && (n10 = string4.length()) > 0 ? (string3 = ((DownloadBean)object).getSubjectName()) == null : (string2 = ((DownloadBean)object).getName()) == null) ? object4 : var5_17;
        String string12 = ((DownloadBean)object).getPostId();
        if (string12 == null) {
            String string13 = ((DownloadBean)object).getUrl();
        }
        void var16_40 = var5_22;
        String string14 = ((DownloadBean)object).getSubjectId();
        Object object7 = string14 == null ? object4 : string14;
        object2 = this;
        Object object8 = object;
        this.N((DownloadBean)object, (String)object3, string5, string11, (String)object6, (String)var16_40, (String)object7, n8);
    }

    private final void N(DownloadBean object, String object2, String object3, String string2, String string3, String string4, String string5, int n8) {
        boolean bl = ((DownloadBean)object).isShotTV();
        int n9 = 2;
        Object object4 = "id";
        if (bl) {
            object2 = this.d;
            if (object2 != null && (object2 = ((View)object2).getContext()) != null) {
                object3 = TheRouter.c(ls.a.a.b());
                string2 = ((DownloadBean)object).getSubjectId();
                object3 = ((Navigator)object3).K((String)object4, string2);
                int n10 = ((DownloadBean)object).getEp();
                object3 = ((Navigator)object3).F("ep", n10);
                string2 = "ms";
                long l8 = ((DownloadBean)object).getReadProgress();
                object = ((Navigator)object3).G(string2, l8);
                Navigator.x((Navigator)object, (Context)object2, null, n9, null);
            }
            return;
        }
        Object object5 = this.d;
        if (object5 != null) {
            object5 = ((View)object5).getContext();
        } else {
            bl = false;
            object5 = null;
        }
        boolean bl2 = object5 instanceof AppCompatActivity;
        if (bl2) {
            object5 = (AppCompatActivity)object5;
        } else {
            bl = false;
            object5 = null;
        }
        if (object5 == null) {
            return;
        }
        Object object6 = TheRouter.c("/video/detail");
        String string6 = "subject_type";
        int n11 = ((DownloadBean)object).getSubjectType();
        object4 = ((Navigator)object6).F(string6, n11).K((String)object4, string5);
        object6 = "extra_local_path";
        object2 = ((Navigator)object4).K((String)object6, (String)object2);
        object4 = "extra_url";
        object2 = ((Navigator)object2).K((String)object4, string2).K("extra_resource_id", (String)object3).K("extra_subject_id", string5).K("extra_name", string3).K("extra_post_id", string4).z("extra_completed", true);
        boolean n12 = ((DownloadBean)object).isSeries();
        object2 = ((Navigator)object2).z("extra_is_series", n12);
        string2 = this.a;
        object2 = ((Navigator)object2).K("extra_page_from", string2);
        int n10 = ((DownloadBean)object).getVideoHeight();
        object2 = ((Navigator)object2).F("extra_height", n10);
        object3 = "extra_width";
        int n13 = ((DownloadBean)object).getVideoWidth();
        object2 = ((Navigator)object2).F((String)object3, n13);
        boolean bl3 = ((DownloadBean)object).isSeries();
        if (!bl3) {
            n8 = -1;
        }
        Navigator.x(((Navigator)object2).F("extra_series_position", n8), (Context)object5, null, n9, null);
    }

    private final void O(DownloadBean object) {
        Object object2 = DownloadListManager.m;
        Object object3 = ((DownloadListManager$a)object2).a().K();
        ((androidx.lifecycle.b0)object3).q(null);
        ((DownloadListManager$a)object2).a().K().q(object);
        object2 = this.d;
        object2 = object2 != null ? ((View)object2).getContext() : null;
        boolean bl = object2 instanceof AppCompatActivity;
        object2 = bl ? (AppCompatActivity)object2 : null;
        if (object2 == null) {
            return;
        }
        object3 = TheRouter.c("/download/series_list");
        if ((object = ((DownloadBean)object).getSubjectName()) == null) {
            object = "Series";
        }
        Navigator.x(((Navigator)object3).K("extra_name", (String)object), (Context)object2, null, 2, null);
    }

    private final void P(Long object, Long object2, int n8, int n9) {
        long l8;
        long l9 = 0L;
        long l10 = object != null ? (l8 = ((Long)object).longValue()) : l9;
        l8 = 1L;
        long l11 = object2 != null ? (Long)object2 : l8;
        long l12 = l11 - l9;
        long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (l13 > 0) {
            l8 = l11;
        }
        float f9 = (float)l10 * 1.0f;
        float f10 = l8;
        f9 /= f10;
        int n10 = 100;
        f10 = n10;
        int n11 = (int)(f9 *= f10);
        if (n11 >= 0) {
            n10 = 101;
            f10 = 1.42E-43f;
            if (n11 < n10) {
                object2 = this.i;
                v v8 = new v(n11, l10, n9, this);
                ((TnTextView)object2).setTextAction(v8);
                object2 = this.m;
                ((ProgressBar)object2).setProgress(n11);
            }
        }
        n11 = 1;
        f9 = Float.MIN_VALUE;
        if (n8 != n11) {
            n11 = 6;
            f9 = 8.4E-45f;
            if (n8 == n11) {
                object = this.i;
                object2 = new a0(this);
                ((TnTextView)object).setTextAction((Function0)object2);
            }
        } else {
            object = this.i;
            object2 = new z(this);
            ((TnTextView)object).setTextAction((Function0)object2);
        }
    }

    private static final CharSequence Q(int n8, long l8, int n9, DownloadedHolder downloadedHolder) {
        Object object;
        int n10 = 1;
        if (n8 != 0) {
            int n11 = 100;
            if (n8 != n11) {
                if (n9 == n10) {
                    Context context = downloadedHolder.itemView.getContext();
                    int n12 = R$string.download_listened;
                    object = n8;
                    Object[] objectArray = new Object[n10];
                    objectArray[0] = object;
                    object = context.getString(n12, objectArray);
                } else {
                    Context context = downloadedHolder.itemView.getContext();
                    int n13 = R$string.download_watched;
                    object = n8;
                    Object[] objectArray = new Object[n10];
                    objectArray[0] = object;
                    object = context.getString(n13, objectArray);
                }
            } else {
                object = downloadedHolder.itemView.getContext();
                n11 = R$string.download_finished;
                object = ((Context)object).getString(n11);
            }
        } else {
            long l9 = 0L;
            long l10 = l8 - l9;
            n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (n8 > 0) {
                if (n9 == n10) {
                    object = downloadedHolder.itemView.getContext();
                    int n14 = R$string.download_listened;
                    Integer n15 = n10;
                    Object[] objectArray = new Object[n10];
                    objectArray[0] = n15;
                    object = ((Context)object).getString(n14, objectArray);
                } else {
                    object = downloadedHolder.itemView.getContext();
                    int n16 = R$string.download_watched;
                    Integer n17 = n10;
                    Object[] objectArray = new Object[n10];
                    objectArray[0] = n17;
                    object = ((Context)object).getString(n16, objectArray);
                }
            } else {
                object = downloadedHolder.itemView.getContext();
                int n18 = R$string.download_not_open;
                object = ((Context)object).getString(n18);
            }
        }
        return object;
    }

    private static final CharSequence R(DownloadedHolder object) {
        object = ((RecyclerView$b0)object).itemView.getContext();
        int n8 = R$string.download_not_open;
        return ((Context)object).getString(n8);
    }

    private static final CharSequence S(DownloadedHolder object) {
        object = ((RecyclerView$b0)object).itemView.getContext();
        int n8 = R$string.download_finished;
        return ((Context)object).getString(n8);
    }

    private final void T(DownloadBean downloadBean, AudioBean audioBean) {
        SoftReference<DownloadedHolder> softReference = new SoftReference<DownloadedHolder>(this);
        DownloadedHolder$b downloadedHolder$b = new DownloadedHolder$b(audioBean, downloadBean, this, softReference);
        downloadBean.setAudioListener(downloadedHolder$b);
    }

    private final void U(Context object) {
        Object object2;
        Object object3 = this.itemView;
        int n8 = R$string.download_open_file_no_permission;
        object3 = Snackbar.m0((View)object3, n8, -1);
        n8 = com.transsion.transfer.R$string.wifi_setting;
        x x8 = new x(this, (Context)object);
        object3 = ((Snackbar)object3).p0(n8, x8);
        n8 = R$color.download_snackbar_bg;
        n8 = androidx.core.content.b.getColor((Context)object, n8);
        int n9 = R$color.download_snackbar_action;
        n9 = androidx.core.content.b.getColor((Context)object, n9);
        ((Snackbar)object3).r0(n8);
        View view = ((BaseTransientBottomBar)object3).H();
        Object object4 = "getView(...)";
        Intrinsics.g(view, (String)object4);
        int n10 = 0x41000000;
        float f9 = 8.0f;
        float f10 = com.blankj.utilcode.util.i.e(f9);
        com.transsion.baseui.util.q.c(view, f10);
        view = ((BaseTransientBottomBar)object3).H();
        int n11 = com.google.android.material.R$id.snackbar_action;
        view = (Button)view.findViewById(n11);
        n11 = 1096810496;
        f10 = 14.0f;
        if (view != null) {
            TextView textView = new TextView((Context)object);
            textView.setAllCaps(false);
            textView.setTextColor(n8);
            textView.setTextSize(f10);
            textView.setGravity(17);
            textView.setBackgroundColor(n9);
            n8 = com.blankj.utilcode.util.i.e(f9);
            float f11 = n8;
            com.transsion.baseui.util.q.c(textView, f11);
            object2 = jg.a.c((Context)object);
            textView.setTypeface((Typeface)object2);
            object2 = ((TextView)view).getText();
            textView.setText((CharSequence)object2);
            object2 = new y((Button)view);
            textView.setOnClickListener((View.OnClickListener)object2);
            object2 = view.getLayoutParams();
            ((ViewGroup.LayoutParams)object2).width = n10 = com.blankj.utilcode.util.i.e(68.0f);
            f9 = 32.0f;
            ((ViewGroup.LayoutParams)object2).height = n10 = com.blankj.utilcode.util.i.e(f9);
            object4 = (ViewGroup)view.getParent();
            if (object4 != null) {
                ((ViewGroup)object4).addView((View)textView, (ViewGroup.LayoutParams)object2);
            }
            jg.c.g(view);
        }
        object2 = ((BaseTransientBottomBar)object3).H();
        int n12 = com.google.android.material.R$id.snackbar_text;
        if ((object2 = (TextView)((View)object2).findViewById(n12)) != null) {
            ((TextView)object2).setAllCaps(false);
            ((TextView)object2).setTextSize(f10);
            object = jg.a.c((Context)object);
            ((TextView)object2).setTypeface((Typeface)object);
            ((TextView)object2).setTextColor(n9);
        }
        ((Snackbar)object3).X();
    }

    private static final void V(DownloadedHolder downloadedHolder, Context context, View view) {
        downloadedHolder.z(context);
    }

    private static final void W(Button button, View view) {
        button.performClick();
    }

    private final void X(SoftReference object, AudioBean serializable, String string2) {
        int n8;
        if (object != null) {
            string2 = ((SoftReference)object).get();
        } else {
            n8 = 0;
            string2 = null;
        }
        if (string2 != null) {
            object = ((SoftReference)object).get();
            string2 = "null cannot be cast to non-null type com.transsnet.downloader.adapter.DownloadedHolder";
            Intrinsics.f(object, string2);
            object = (DownloadedHolder)object;
            if (serializable != null) {
                n8 = serializable.getStatus();
                Long l8 = serializable.getReadProcess();
                serializable = serializable.getDuration();
                int n9 = 1;
                super.P(l8, (Long)serializable, n8, n9);
            }
        }
    }

    public static /* synthetic */ void f(DownloadedHolder downloadedHolder, Context context, View view) {
        DownloadedHolder.V(downloadedHolder, context, view);
    }

    public static /* synthetic */ IAudioApi g() {
        return DownloadedHolder.J();
    }

    public static /* synthetic */ IFloatingApi h() {
        return DownloadedHolder.K();
    }

    public static /* synthetic */ CharSequence i(String string2) {
        return DownloadedHolder.F(string2);
    }

    public static /* synthetic */ void j(a a9, DownloadedHolder downloadedHolder, int n8, View view) {
        DownloadedHolder.I(a9, downloadedHolder, n8, view);
    }

    public static /* synthetic */ jj.a k() {
        return DownloadedHolder.y();
    }

    public static /* synthetic */ void l(Button button, View view) {
        DownloadedHolder.W(button, view);
    }

    public static /* synthetic */ void m(DownloadedHolder downloadedHolder, int n8, a a9, View view) {
        DownloadedHolder.G(downloadedHolder, n8, a9, view);
    }

    public static /* synthetic */ CharSequence n(DownloadedHolder downloadedHolder) {
        return DownloadedHolder.S(downloadedHolder);
    }

    public static /* synthetic */ CharSequence o(DownloadedHolder downloadedHolder) {
        return DownloadedHolder.R(downloadedHolder);
    }

    public static /* synthetic */ boolean p(DownloadedHolder downloadedHolder, int n8, a a9, View view) {
        return DownloadedHolder.H(downloadedHolder, n8, a9, view);
    }

    public static /* synthetic */ CharSequence q(DownloadedHolder downloadedHolder, a a9, String string2) {
        return DownloadedHolder.E(downloadedHolder, a9, string2);
    }

    public static /* synthetic */ CharSequence r(int n8, long l8, int n9, DownloadedHolder downloadedHolder) {
        return DownloadedHolder.Q(n8, l8, n9, downloadedHolder);
    }

    public static final /* synthetic */ jj.a s(DownloadedHolder downloadedHolder) {
        return downloadedHolder.A();
    }

    public static final /* synthetic */ IAudioApi t(DownloadedHolder downloadedHolder) {
        return downloadedHolder.B();
    }

    public static final /* synthetic */ IFloatingApi u(DownloadedHolder downloadedHolder) {
        return downloadedHolder.C();
    }

    public static final /* synthetic */ void v(DownloadedHolder downloadedHolder, Long l8, Long l9, int n8, int n9) {
        downloadedHolder.P(l8, l9, n8, n9);
    }

    public static final /* synthetic */ void w(DownloadedHolder downloadedHolder, DownloadBean downloadBean, AudioBean audioBean) {
        downloadedHolder.T(downloadBean, audioBean);
    }

    public static final /* synthetic */ void x(DownloadedHolder downloadedHolder, SoftReference softReference, AudioBean audioBean, String string2) {
        downloadedHolder.X(softReference, audioBean, string2);
    }

    private static final jj.a y() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).o1();
    }

    private final void z(Context object) {
        long l8 = System.currentTimeMillis();
        object = PermissionUtils.x("android.permission.WRITE_EXTERNAL_STORAGE");
        DownloadedHolder$a downloadedHolder$a = new DownloadedHolder$a(l8);
        ((PermissionUtils)object).m(downloadedHolder$a).y();
    }

    public final View D() {
        return this.d;
    }

    public void a(u0$b u0$b) {
        Intrinsics.h(u0$b, "listener");
        this.r = u0$b;
    }

    public void b(int n8, a a9) {
        n8 = a9 instanceof DownloadBean;
        if (n8 != 0) {
            a9 = (DownloadBean)a9;
            long l8 = ((DownloadBean)a9).getReadProgress();
            Long l9 = l8;
            Long l10 = ((DownloadBean)a9).getDuration();
            int n9 = ((DownloadBean)a9).getStatus();
            int n10 = ((DownloadBean)a9).getType();
            this.P(l9, l10, n9, n10);
        }
    }

    public void c(int n8, a a9) {
        block17: {
            Object object;
            Object object2;
            int n9;
            Object object3;
            float f9;
            int n10;
            Object object4;
            int n11;
            int n12;
            float f10;
            int n13;
            Object object5;
            float f11;
            Object object6;
            Object object7;
            int n14;
            DownloadedHolder downloadedHolder;
            block22: {
                float f12;
                block20: {
                    block21: {
                        int n15;
                        block19: {
                            block18: {
                                downloadedHolder = this;
                                n14 = n8;
                                object7 = a9;
                                object6 = this.i;
                                f11 = this.b;
                                object5 = null;
                                float f13 = f11 - 0.0f;
                                f12 = f13 == 0.0f ? 0 : (f13 < 0.0f ? -1 : 1);
                                n13 = 0x41400000;
                                f10 = 12.0f;
                                if (f12 == false) {
                                    n12 = n13;
                                    f11 = f10;
                                }
                                f12 = 2;
                                ((AppCompatTextView)object6).setTextSize((int)f12, f11);
                                n11 = object7 instanceof DownloadBean;
                                if (n11 == 0) break block17;
                                object6 = object7;
                                object6 = (DownloadBean)object7;
                                object4 = ((DownloadBean)object6).getSize();
                                n10 = 1;
                                f9 = Float.MIN_VALUE;
                                n15 = 0;
                                object3 = null;
                                if (object4 == null) break block18;
                                long l8 = ((Number)object4).longValue();
                                f11 = downloadedHolder.b;
                                float f14 = f11 - f10;
                                n12 = f14 == 0.0f ? 0 : (f14 < 0.0f ? -1 : 1);
                                if (n12 == 0) {
                                    n12 = n10;
                                    f11 = f9;
                                } else {
                                    n12 = 0;
                                    object4 = null;
                                    f11 = 0.0f;
                                }
                                object4 = oh.b.a(l8, n12);
                                if (object4 != null) break block19;
                            }
                            object4 = "";
                        }
                        if ((n13 = (int)(((DownloadBean)object6).isTransferFailed() ? 1 : 0)) != 0) {
                            n13 = ((DownloadBean)object6).isClosedTransferFailed() ? 1 : 0;
                        }
                        if ((n13 = ((DownloadBean)object6).getStatus()) == (n9 = 10)) {
                            jg.c.k(downloadedHolder.n);
                            jg.c.k(downloadedHolder.o);
                            object2 = downloadedHolder.j;
                            object = new b0(downloadedHolder, (a)object7, (String)object4);
                            ((TnTextView)object2).setTextAction((Function0)object);
                            object4 = downloadedHolder.j;
                            n13 = R$mipmap.ic_download_series;
                            ((AppCompatTextView)object4).setCompoundDrawablesRelativeWithIntrinsicBounds(n13, 0, 0, 0);
                            jg.c.g(downloadedHolder.k);
                            object4 = downloadedHolder.l;
                            jg.c.g((View)object4);
                        } else {
                            jg.c.g(downloadedHolder.n);
                            jg.c.g(downloadedHolder.o);
                            jg.c.g(downloadedHolder.k);
                            object2 = downloadedHolder.j;
                            object = new c0((String)object4);
                            ((TnTextView)object2).setTextAction((Function0)object);
                            downloadedHolder.j.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
                            object4 = downloadedHolder.l;
                            n13 = ((DownloadBean)object6).isFileExist() ? 1 : 0;
                            if (n13 != 0) {
                                n15 = 8;
                            }
                            ((View)object4).setVisibility(n15);
                        }
                        n12 = R$id.iv_cover;
                        object4 = (ImageView)downloadedHolder.getView(n12);
                        object2 = ((DownloadBean)object6).getCover();
                        if (object2 != null && (n15 = (int)(Intrinsics.c(object3 = ((View)object4).getTag(), object2) ? 1 : 0)) == 0) {
                            ((View)object4).setTag(object2);
                            object3 = downloadedHolder.itemView.getContext();
                            Intrinsics.g(object3, "getContext(...)");
                            object = ((DownloadBean)object6).getThumbnail();
                            DownloadedHolderKt.a((Context)object3, (ImageView)object4, (String)object2, (String)object);
                        }
                        n12 = R$id.iv_type;
                        object4 = (ImageView)downloadedHolder.getView(n12);
                        n13 = ((DownloadBean)object6).getType();
                        if (n13 == f12) break block20;
                        f12 = 3;
                        if (n13 == f12) break block21;
                        f12 = 5;
                        if (n13 == f12 || n13 == (f12 = (float)6)) break block20;
                        f12 = com.transsion.baseui.R$mipmap.home_ic_audio_white;
                        ((ImageView)object4).setImageResource((int)f12);
                        break block22;
                    }
                    f12 = (float)((DownloadBean)object6).isShotTV();
                    f12 = f12 != false ? (float)com.transsion.baseui.R$mipmap.home_ic_short_tv_white : (float)com.transsion.baseui.R$mipmap.home_ic_tv_white;
                    ((ImageView)object4).setImageResource((int)f12);
                    break block22;
                }
                f12 = com.transsion.baseui.R$mipmap.home_ic_movie_white;
                ((ImageView)object4).setImageResource((int)f12);
            }
            object4 = downloadedHolder.h;
            object5 = ((DownloadBean)object6).getTitleNameAppendResolution();
            ((TextView)object4).setText((CharSequence)object5);
            object4 = ((DownloadBean)object6).getEpName();
            n12 = object4.length();
            if (n12 > 0) {
                jg.c.k(downloadedHolder.q);
                object4 = downloadedHolder.q;
                object5 = ((DownloadBean)object6).getEpName();
                ((TextView)object4).setText((CharSequence)object5);
            } else {
                object4 = downloadedHolder.q;
                jg.c.g((View)object4);
            }
            n12 = R$id.iv_more;
            object4 = downloadedHolder.getView(n12);
            object5 = new d0(downloadedHolder, n14, (a)object7);
            ((View)object4).setOnClickListener((View.OnClickListener)object5);
            object4 = downloadedHolder.itemView;
            object5 = new e0(downloadedHolder, n14, (a)object7);
            ((View)object4).setOnLongClickListener((View.OnLongClickListener)object5);
            object4 = downloadedHolder.d;
            if (object4 != null) {
                object5 = new f0((a)object7, downloadedHolder, n14);
                ((View)object4).setOnClickListener((View.OnClickListener)object5);
            }
            if ((n12 = ((DownloadBean)object6).getType()) == n10 && (n12 = ((DownloadBean)object6).getStatus()) != n9) {
                object5 = o0.a(y0.c());
                n12 = 0;
                f11 = 0.0f;
                object3 = new DownloadedHolder$initData$7((a)object7, downloadedHolder, n14, null);
                n9 = 3;
                object = null;
                n13 = 0;
                f10 = 0.0f;
                object2 = null;
                n10 = 0;
                f9 = 0.0f;
                kotlinx.coroutines.i.d((n0)object5, null, null, (Function2)object3, n9, null);
                a$a a$a = lg.a.a;
                String string2 = ((DownloadBean)object6).getName();
                int n16 = ((DownloadBean)object6).getAudioStatus();
                object6 = new StringBuilder();
                object4 = "------------------refrehs, name = ";
                ((StringBuilder)object6).append((String)object4);
                ((StringBuilder)object6).append(string2);
                string2 = ", audioStatus = ";
                ((StringBuilder)object6).append(string2);
                ((StringBuilder)object6).append(n16);
                String string3 = ((StringBuilder)object6).toString();
                int n17 = 4;
                String string4 = "audioPlay";
                a$a.f(a$a, string4, string3, false, n17, null);
            } else {
                long l9 = ((DownloadBean)object6).getReadProgress();
                Long l10 = l9;
                object7 = ((DownloadBean)object6).getDuration();
                n12 = ((DownloadBean)object6).getStatus();
                n11 = ((DownloadBean)object6).getType();
                downloadedHolder.P(l10, (Long)object7, n12, n11);
            }
        }
    }
}

