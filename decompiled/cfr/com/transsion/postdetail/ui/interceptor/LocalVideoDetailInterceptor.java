/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.interceptor;

import ak.k;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.therouter.router.RouteItem;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.l;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.ui.interceptor.LocalVideoDetailInterceptor$a;
import com.transsion.postdetail.ui.interceptor.LocalVideoDetailInterceptor$process$1;
import com.transsion.postdetail.ui.interceptor.a;
import com.transsion.postdetail.ui.interceptor.b;
import com.transsion.postdetail.ui.interceptor.c;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.util.LocalVideoNotExistUtil;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import ox.e;
import ox.e$b;
import uh.b$a;

public final class LocalVideoDetailInterceptor {
    public static final LocalVideoDetailInterceptor$a a;
    private static final Lazy b;

    static {
        Object object = new LocalVideoDetailInterceptor$a(null);
        a = object;
        object = new c();
        b = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ tt.a a() {
        return LocalVideoDetailInterceptor.k();
    }

    public static /* synthetic */ rs.a b() {
        return LocalVideoDetailInterceptor.j();
    }

    public static /* synthetic */ LocalVideoDetailInterceptor c() {
        return LocalVideoDetailInterceptor.g();
    }

    public static final /* synthetic */ Lazy d() {
        return b;
    }

    public static final /* synthetic */ void e(LocalVideoDetailInterceptor localVideoDetailInterceptor, RouteItem routeItem, bg.b b9) {
        localVideoDetailInterceptor.h(routeItem, b9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean f(String object, String object2) {
        long l8 = 0L;
        boolean bl = true;
        if (object != null) {
            String string2 = "content";
            int n8 = StringsKt.W((String)object2, string2, false, 2, null);
            if (n8 != 0) {
                object = Utils.a();
                if ((object = k1.a.g((Context)object, (Uri)(object2 = Uri.parse((String)object2)))) == null) return bl;
                return ((k1.a)object).e();
            }
            object = new File((String)object2);
            boolean bl2 = ((File)object).exists();
            if (!bl2) return false;
            long l9 = ((File)object).length();
            long l10 = l9 - l8;
            n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (n8 <= 0) return false;
            return bl;
        } else {
            object = new File((String)object2);
            boolean bl3 = ((File)object).exists();
            if (!bl3) return false;
            long l11 = ((File)object).length();
            long l12 = l11 - l8;
            long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
            if (l13 <= 0) return false;
        }
        return bl;
    }

    private static final LocalVideoDetailInterceptor g() {
        LocalVideoDetailInterceptor localVideoDetailInterceptor = new LocalVideoDetailInterceptor();
        return localVideoDetailInterceptor;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void h(RouteItem routeItem, bg.b b9) {
        try {
            Object object = routeItem.getExtras();
            Object object2 = "subject_type";
            int n8 = -1;
            int n9 = ((BaseBundle)object).getInt((String)object2, n8);
            object2 = SubjectType.SHORT_TV;
            int n10 = ((SubjectType)((Object)object2)).getValue();
            if (n9 == n10) {
                object = ls.a.a;
                object = ((ls.a)object).b();
                object = TheRouter.c(object);
                object2 = routeItem.getExtras();
                object = k.b((Navigator)object, (Bundle)object2);
                k.p((Navigator)object);
                xj.b.a(b9);
                return;
            }
            object2 = lg.a.a;
            String string2 = "VideoFloat";
            object = LocalVideoDetailInterceptor.class;
            object = ((Class)object).getSimpleName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            object = " open page ----2";
            stringBuilder.append((String)object);
            String string3 = stringBuilder.toString();
            int n11 = 4;
            a$a.l((a$a)object2, string2, string3, false, n11, null);
            b9.a(routeItem);
            return;
        }
        catch (Throwable throwable) {
            b9.a(routeItem);
        }
    }

    private static final rs.a j() {
        com.transsion.postdetail.shorttv.factory.i i8 = new com.transsion.postdetail.shorttv.factory.i();
        return i8;
    }

    private static final tt.a k() {
        com.transsion.postdetail.shorttv.factory.a a9 = new com.transsion.postdetail.shorttv.factory.a();
        return a9;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void i(RouteItem routeItem, bg.b b9) {
        Object object;
        Object object2;
        LocalVideoDetailInterceptor localVideoDetailInterceptor = this;
        Object object3 = routeItem;
        Object object4 = b9;
        Intrinsics.h(routeItem, "postcard");
        Intrinsics.h(b9, "callback");
        Object object5 = routeItem.getPath();
        int n8 = Intrinsics.c(object5, "/ugc_video/detail");
        int n9 = 0;
        Object object6 = null;
        boolean bl = true;
        int n10 = 0;
        String string2 = null;
        if (n8 != 0 || (n8 = Intrinsics.c(object5 = routeItem.getPath(), object2 = "/ugc_video/local_detail")) != 0 || (n8 = Intrinsics.c(object5 = routeItem.getPath(), object2 = "/ugc_shorts/detail")) != 0) {
            object5 = e.a.b();
            e$b.a((e)object5, false, bl ? 1 : 0, null);
        }
        object5 = routeItem.getPath();
        object2 = "/video/detail";
        n8 = Intrinsics.c(object5, object2);
        int n11 = -1;
        Object object7 = "extra_series_position";
        if (n8 != 0) {
            LocalVideoDetailInterceptor localVideoDetailInterceptor2;
            int n12;
            e$b.a(e.a.b(), false, bl ? 1 : 0, null);
            object5 = routeItem.getExtras();
            Object object8 = ((BaseBundle)object5).getString("extra_url");
            String string3 = ((BaseBundle)object5).getString("extra_subject_id");
            if (string3 == null) {
                string3 = "";
            }
            String string4 = "extra_local_path";
            Object object9 = ((BaseBundle)object5).getString(string4);
            String string5 = ((BaseBundle)object5).getString("extra_resource_id");
            Object object10 = "extra_is_series";
            boolean bl2 = ((BaseBundle)object5).getBoolean((String)object10);
            int n13 = ((BaseBundle)object5).getInt((String)object7, n11);
            object2 = "extra_completed";
            boolean bl3 = ((BaseBundle)object5).getBoolean((String)object2, bl);
            object7 = "extra_from_deeplink";
            boolean bl4 = ((BaseBundle)object5).getBoolean((String)object7, false);
            if (bl4) {
                object4.a((RouteItem)object3);
                return;
            }
            if (string5 != null) {
                object7 = DownloadEsHelper.m.a().q(string5);
                if (object7 != null && (object7 = ((DownloadBean)object7).getPath()) != null) {
                    object9 = object7;
                }
                ((BaseBundle)object5).putString(string4, (String)object9);
            }
            object5 = lg.a.a;
            object7 = new StringBuilder();
            ((StringBuilder)object7).append("isDownloadCompleted  = ");
            ((StringBuilder)object7).append(bl3);
            ((StringBuilder)object7).append("\uff0c path = ");
            ((StringBuilder)object7).append((String)object9);
            object7 = ((StringBuilder)object7).toString();
            string4 = "Download_LocalVideoDetailInterceptor";
            ((a$a)object5).c(string4, (String)object7, bl);
            if (object8 == null || (n9 = (int)(StringsKt.W((String)object8, (String)(object7 = "http"), false, n12 = 2, null) ? 1 : 0)) != 0 || (n9 = string3.length()) != 0) {
                bl = false;
                localVideoDetailInterceptor2 = null;
            }
            if (object9 != null && (n9 = object9.length()) > 0) {
                n9 = localVideoDetailInterceptor.f(string5, (String)object9) ? 1 : 0;
                if (!bl3) {
                    a$a.f((a$a)object5, "Download_LocalVideoDetailInterceptor", "downloading play, open page", false, 4, null);
                    object7 = o0.a(y0.b());
                    object5 = object8;
                    object6 = string5;
                    localVideoDetailInterceptor2 = this;
                    object3 = routeItem;
                    object4 = b9;
                    string2 = string3;
                    object8 = new LocalVideoDetailInterceptor$process$1(string5, this, routeItem, b9, string3, null);
                    object6 = object7;
                    object4 = object8;
                    i.d((n0)object7, null, null, (Function2)object8, 3, null);
                    return;
                }
                if (n9 != 0) {
                    int n14 = 4;
                    String string6 = "Download_LocalVideoDetailInterceptor";
                    String string7 = "open page";
                    a$a.f((a$a)object5, string6, string7, false, n14, null);
                    this.h(routeItem, b9);
                    return;
                }
                object6 = new StringBuilder();
                object3 = "file is error, show error dialog, c, isOutside = ";
                ((StringBuilder)object6).append((String)object3);
                ((StringBuilder)object6).append(bl);
                String string8 = ((StringBuilder)object6).toString();
                int n15 = 4;
                String string9 = "Download_LocalVideoDetailInterceptor";
                a$a.f((a$a)object5, string9, string8, false, n15, null);
                if (bl) {
                    object5 = uh.b.a;
                    n9 = R$string.download_no_local_file_tips;
                    ((b$a)object5).d(n9);
                    return;
                }
                object5 = l.a;
                Activity activity = ((l)object5).o();
                if (activity == null) return;
                n8 = activity.isDestroyed() ? 1 : 0;
                if (n8 != 0) return;
                n8 = activity.isFinishing() ? 1 : 0;
                if (n8 != 0) return;
                object10 = LocalVideoNotExistUtil.a;
                Intrinsics.e(string5);
                ((LocalVideoNotExistUtil)object10).w(activity, string5, (String)object9, bl2, n13);
                return;
            }
            int n16 = 4;
            String string10 = "Download_LocalVideoDetailInterceptor";
            String string11 = "file is error, show error dialog, ";
            a$a.f((a$a)object5, string10, string11, false, n16, null);
            object5 = l.a;
            Activity activity = ((l)object5).o();
            if (activity == null) return;
            n8 = activity.isDestroyed() ? 1 : 0;
            if (n8 != 0) return;
            n8 = activity.isFinishing() ? 1 : 0;
            if (n8 != 0) return;
            object10 = LocalVideoNotExistUtil.a;
            Intrinsics.e(string5);
            ((LocalVideoNotExistUtil)object10).w(activity, string5, (String)object9, bl2, n13);
            return;
        }
        object5 = routeItem.getPath();
        n8 = Intrinsics.c(object5, object = ls.a.a.b());
        if (n8 == 0) {
            object4.a((RouteItem)object3);
            return;
        }
        object5 = lr.c.a;
        object = new a();
        ((lr.c)object5).a((Function0)object);
        object5 = ys.a.a;
        object = new b();
        ((ys.a)object5).a((Function0)object);
        e$b.a(e.a.b(), false, bl ? 1 : 0, null);
        object5 = routeItem.getExtras();
        Object object11 = ((Bundle)object5).getSerializable("item_object");
        n10 = object11 instanceof Subject;
        if (n10 != 0) {
            object11 = (Subject)object11;
        } else {
            bl = false;
            object11 = null;
        }
        object11 = object11 == null ? ((BaseBundle)object5).getString("id") : ((Subject)object11).getSubjectId();
        string2 = "ep";
        n10 = ((BaseBundle)object5).getInt(string2);
        n8 = ((BaseBundle)object5).getInt((String)object7, n11);
        if (object11 == null) {
            object4.a((RouteItem)object3);
            return;
        }
        object2 = DownloadEsHelper.m.a();
        object11 = ((DownloadEsHelper)object2).x((String)object11, n10);
        if (object11 != null) {
            object6 = ((DownloadBean)object11).getPath();
        }
        if (object6 != null && (n9 = ((DownloadBean)object11).isCompleted()) != 0) {
            object6 = ((DownloadBean)object11).getResourceId();
            string2 = ((DownloadBean)object11).getPath();
            Intrinsics.e(string2);
            n9 = localVideoDetailInterceptor.f((String)object6, string2);
            if (n9 == 0) {
                object6 = l.a.o();
                if (object6 == null) return;
                boolean bl5 = ((Activity)object6).isDestroyed();
                if (bl5) return;
                bl5 = ((Activity)object6).isFinishing();
                if (bl5) return;
                object3 = LocalVideoNotExistUtil.a;
                ((LocalVideoNotExistUtil)object3).v((Context)object6, (DownloadBean)object11, n8);
                return;
            }
            object4.a((RouteItem)object3);
            return;
        }
        object4.a((RouteItem)object3);
    }
}

