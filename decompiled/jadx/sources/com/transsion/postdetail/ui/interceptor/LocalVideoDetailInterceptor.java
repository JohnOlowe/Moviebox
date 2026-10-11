package com.transsion.postdetail.ui.interceptor;

import ak.k;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import bg.b;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.therouter.router.RouteItem;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.l;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.shorttv.factory.i;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.util.LocalVideoNotExistUtil;
import java.io.File;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import lr.c;
import ox.e;

/* compiled from: source */
public final class LocalVideoDetailInterceptor {

    /* renamed from: a  reason: collision with root package name */
    public static final a f1994a = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final Lazy f1995b = LazyKt.b(new c());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LocalVideoDetailInterceptor a() {
            return (LocalVideoDetailInterceptor) LocalVideoDetailInterceptor.f1995b.getValue();
        }

        private a() {
        }
    }

    private final boolean f(String str, String str2) {
        if (str == null) {
            File file = new File(str2);
            if (file.exists() && file.length() > 0) {
                return true;
            }
        } else if (StringsKt.W(str2, "content", false, 2, (Object) null)) {
            k1.a g11 = k1.a.g(Utils.a(), Uri.parse(str2));
            if (g11 != null) {
                return g11.e();
            }
            return true;
        } else {
            File file2 = new File(str2);
            if (file2.exists() && file2.length() > 0) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final LocalVideoDetailInterceptor g() {
        return new LocalVideoDetailInterceptor();
    }

    /* access modifiers changed from: private */
    public final void h(RouteItem routeItem, b bVar) {
        try {
            if (routeItem.getExtras().getInt("subject_type", -1) == SubjectType.SHORT_TV.getValue()) {
                k.p(k.b(TheRouter.c(ls.a.f75642a.b()), routeItem.getExtras()));
                xj.b.a(bVar);
                return;
            }
            a.C0299a aVar = lg.a.f27369a;
            String simpleName = LocalVideoDetailInterceptor.class.getSimpleName();
            a.C0299a.l(aVar, "VideoFloat", simpleName + " open page ----2", false, 4, (Object) null);
            bVar.a(routeItem);
        } catch (Throwable unused) {
            bVar.a(routeItem);
        }
    }

    /* access modifiers changed from: private */
    public static final rs.a j() {
        return new i();
    }

    /* access modifiers changed from: private */
    public static final tt.a k() {
        return new com.transsion.postdetail.shorttv.factory.a();
    }

    public final void i(RouteItem routeItem, b bVar) {
        Subject subject;
        String str;
        String path;
        RouteItem routeItem2 = routeItem;
        b bVar2 = bVar;
        Intrinsics.h(routeItem2, "postcard");
        Intrinsics.h(bVar2, "callback");
        String str2 = null;
        boolean z10 = true;
        if (Intrinsics.c(routeItem.getPath(), "/ugc_video/detail") || Intrinsics.c(routeItem.getPath(), "/ugc_video/local_detail") || Intrinsics.c(routeItem.getPath(), "/ugc_shorts/detail")) {
            e.b.a(e.f76209a.b(), false, 1, (Object) null);
        }
        if (Intrinsics.c(routeItem.getPath(), "/video/detail")) {
            e.b.a(e.f76209a.b(), false, 1, (Object) null);
            Bundle extras = routeItem.getExtras();
            String string = extras.getString("extra_url");
            String string2 = extras.getString("extra_subject_id");
            if (string2 == null) {
                string2 = "";
            }
            String string3 = extras.getString("extra_local_path");
            String string4 = extras.getString("extra_resource_id");
            boolean z11 = extras.getBoolean("extra_is_series");
            int i11 = extras.getInt("extra_series_position", -1);
            boolean z12 = extras.getBoolean("extra_completed", true);
            if (extras.getBoolean("extra_from_deeplink", false)) {
                bVar2.a(routeItem2);
                return;
            }
            if (string4 != null) {
                DownloadBean q11 = DownloadEsHelper.f2194m.a().q(string4);
                if (!(q11 == null || (path = q11.getPath()) == null)) {
                    string3 = path;
                }
                extras.putString("extra_local_path", string3);
            }
            a.C0299a aVar = lg.a.f27369a;
            aVar.c("Download_LocalVideoDetailInterceptor", "isDownloadCompleted  = " + z12 + "， path = " + string3, true);
            if (string == null || StringsKt.W(string, "http", false, 2, (Object) null) || string2.length() != 0) {
                z10 = false;
            }
            if (string3 == null || string3.length() <= 0) {
                a.C0299a.f(aVar, "Download_LocalVideoDetailInterceptor", "file is error, show error dialog, ", false, 4, (Object) null);
                Activity o11 = l.f1671a.o();
                if (o11 != null && !o11.isDestroyed() && !o11.isFinishing()) {
                    LocalVideoNotExistUtil localVideoNotExistUtil = LocalVideoNotExistUtil.f71876a;
                    Intrinsics.e(string4);
                    localVideoNotExistUtil.w(o11, string4, string3, z11, i11);
                    return;
                }
                return;
            }
            boolean f11 = f(string4, string3);
            if (!z12) {
                a.C0299a.f(aVar, "Download_LocalVideoDetailInterceptor", "downloading play, open page", false, 4, (Object) null);
                t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new LocalVideoDetailInterceptor$process$1(string4, this, routeItem, bVar, string2, (Continuation<? super LocalVideoDetailInterceptor$process$1>) null), 3, (Object) null);
            } else if (!f11) {
                a.C0299a.f(aVar, "Download_LocalVideoDetailInterceptor", "file is error, show error dialog, c, isOutside = " + z10, false, 4, (Object) null);
                if (z10) {
                    uh.b.f35468a.d(R$string.download_no_local_file_tips);
                    return;
                }
                Activity o12 = l.f1671a.o();
                if (o12 != null && !o12.isDestroyed() && !o12.isFinishing()) {
                    LocalVideoNotExistUtil localVideoNotExistUtil2 = LocalVideoNotExistUtil.f71876a;
                    Intrinsics.e(string4);
                    localVideoNotExistUtil2.w(o12, string4, string3, z11, i11);
                }
            } else {
                a.C0299a.f(aVar, "Download_LocalVideoDetailInterceptor", "open page", false, 4, (Object) null);
                h(routeItem, bVar);
            }
        } else if (Intrinsics.c(routeItem.getPath(), ls.a.f75642a.b())) {
            c.f75639a.a(new a());
            ys.a.f77538a.a(new b());
            e.b.a(e.f76209a.b(), false, 1, (Object) null);
            Bundle extras2 = routeItem.getExtras();
            Serializable serializable = extras2.getSerializable("item_object");
            if (serializable instanceof Subject) {
                subject = (Subject) serializable;
            } else {
                subject = null;
            }
            if (subject == null) {
                str = extras2.getString("id");
            } else {
                str = subject.getSubjectId();
            }
            int i12 = extras2.getInt("ep");
            int i13 = extras2.getInt("extra_series_position", -1);
            if (str != null) {
                DownloadBean x10 = DownloadEsHelper.f2194m.a().x(str, i12);
                if (x10 != null) {
                    str2 = x10.getPath();
                }
                if (str2 == null || !x10.isCompleted()) {
                    bVar2.a(routeItem2);
                    return;
                }
                String resourceId = x10.getResourceId();
                String path2 = x10.getPath();
                Intrinsics.e(path2);
                if (!f(resourceId, path2)) {
                    Activity o13 = l.f1671a.o();
                    if (o13 != null && !o13.isDestroyed() && !o13.isFinishing()) {
                        LocalVideoNotExistUtil.f71876a.v(o13, x10, i13);
                        return;
                    }
                    return;
                }
                bVar2.a(routeItem2);
                return;
            }
            bVar2.a(routeItem2);
        } else {
            bVar2.a(routeItem2);
        }
    }
}
