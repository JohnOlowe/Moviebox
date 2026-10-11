package com.transsnet.downloader.fragment;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bg.c;
import com.blankj.utilcode.util.Utils;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.net.bean.BaseDto;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.adapter.k;
import com.transsnet.downloader.adapter.u0;
import com.transsnet.downloader.bean.MovieRecBean;
import com.transsnet.downloader.popup.PopupManager;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.util.LocalVideoNotExistUtil;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import com.transsnet.downloader.widget.DownloadPanelForYouFootView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import nh.m;
import py.v;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJO\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J'\u0010)\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010*J'\u0010+\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010*J'\u0010,\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010*J'\u0010-\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020\b2\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b1\u00102J\u0011\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0006H\u0016¢\u0006\u0004\b8\u00107J\u000f\u00109\u001a\u00020\bH\u0016¢\u0006\u0004\b9\u0010\u0003R\u0016\u0010<\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010?\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R$\u0010F\u001a\u0004\u0018\u00010'8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001d\u0010P\u001a\u0004\u0018\u00010K8BX\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001d\u0010U\u001a\u0004\u0018\u00010Q8BX\u0002¢\u0006\f\n\u0004\bR\u0010M\u001a\u0004\bS\u0010TR\u001d\u0010Z\u001a\u0004\u0018\u00010V8BX\u0002¢\u0006\f\n\u0004\bW\u0010M\u001a\u0004\bX\u0010Y¨\u0006["}, d2 = {"Lcom/transsnet/downloader/fragment/DownloadedBaseFragment;", "Lcom/transsnet/downloader/fragment/DownloadListBaseFragment;", "<init>", "()V", "Lcom/transsion/baselib/db/download/DownloadBean;", "bean", "", "position", "", "b1", "(Lcom/transsion/baselib/db/download/DownloadBean;I)V", "item", "Z0", "", "path", "resourceId", "url", "name", "postId", "subjectId", "a1", "(Lcom/transsion/baselib/db/download/DownloadBean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "Lcom/transsnet/downloader/bean/MovieRecBean;", "movieRecBean", "g1", "(Lcom/transsnet/downloader/bean/MovieRecBean;)V", "V0", "c1", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initViewData", "initViewModel", "Lcom/transsnet/downloader/adapter/k;", "adapter", "o0", "(Lcom/transsnet/downloader/adapter/k;)V", "Landroid/view/View;", "view", "B0", "(Lcom/transsnet/downloader/adapter/k;Landroid/view/View;I)V", "A0", "C0", "X0", "(Lcom/transsion/baselib/db/download/DownloadBean;Landroid/view/View;I)V", "", "list", "D0", "(Ljava/util/List;)V", "Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "q0", "()Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "e1", "()I", "getScreenType", "h1", "d", "I", "movieRecPage", "e", "Lcom/transsnet/downloader/viewmodel/DownloadViewModel;", "mForYouViewModel", "f", "Landroid/view/View;", "R0", "()Landroid/view/View;", "f1", "(Landroid/view/View;)V", "mEmptyView", "", "g", "J", "lastRecLoadTime", "Lcom/transsion/room/api/IAudioApi;", "h", "Lkotlin/Lazy;", "getMAudioApi", "()Lcom/transsion/room/api/IAudioApi;", "mAudioApi", "Lcom/transsion/room/api/IFloatingApi;", "i", "getMFloatApi", "()Lcom/transsion/room/api/IFloatingApi;", "mFloatApi", "Ljj/a;", "j", "Q0", "()Ljj/a;", "audioDao", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public abstract class DownloadedBaseFragment extends DownloadListBaseFragment {

    /* renamed from: d  reason: collision with root package name */
    private int f71101d = 1;

    /* renamed from: e  reason: collision with root package name */
    private DownloadViewModel f71102e;

    /* renamed from: f  reason: collision with root package name */
    private View f71103f;

    /* renamed from: g  reason: collision with root package name */
    private long f71104g;

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f71105h = LazyKt.b(new e5());

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f71106i = LazyKt.b(new f5());

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f71107j = LazyKt.b(new g5());

    /* compiled from: source */
    public static final class a implements u0.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadedBaseFragment f71108a;

        a(DownloadedBaseFragment downloadedBaseFragment) {
            this.f71108a = downloadedBaseFragment;
        }

        public void a(int i11, int i12) {
            FileManagerFragment fileManagerFragment;
            if (i12 == 4 || i12 == 5) {
                Fragment parentFragment = this.f71108a.getParentFragment();
                if (parentFragment instanceof FileManagerFragment) {
                    fileManagerFragment = (FileManagerFragment) parentFragment;
                } else {
                    fileManagerFragment = null;
                }
                if (fileManagerFragment != null) {
                    fileManagerFragment.b1();
                }
            }
        }

        public void b(int i11, int i12, int i13, boolean z10) {
            u0.b.a.a(this, i11, i12, i13, z10);
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f71109a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f71109a = function1;
        }

        public final Function a() {
            return this.f71109a;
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
            this.f71109a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final jj.a P0() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).o1();
    }

    /* access modifiers changed from: private */
    public final jj.a Q0() {
        return (jj.a) this.f71107j.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit S0(DownloadedBaseFragment downloadedBaseFragment) {
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.no_network_toast);
            return Unit.f74408a;
        }
        downloadedBaseFragment.V0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit T0(DownloadedBaseFragment downloadedBaseFragment, BaseDto baseDto) {
        downloadedBaseFragment.g1((MovieRecBean) baseDto.getData());
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit U0(DownloadedBaseFragment downloadedBaseFragment, String str) {
        if (!(str == null || str.length() == 0)) {
            downloadedBaseFragment.c1(str);
        }
        return Unit.f74408a;
    }

    private final void V0() {
        DownloadViewModel downloadViewModel = this.f71102e;
        if (downloadViewModel != null) {
            downloadViewModel.S(this.f71101d, 6);
        }
    }

    /* access modifiers changed from: private */
    public static final IFloatingApi W0() {
        return (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final Unit Y0(DownloadedBaseFragment downloadedBaseFragment) {
        Navigator.x(TheRouter.c("/download/transfer"), downloadedBaseFragment.getContext(), (c) null, 2, (Object) null);
        return Unit.f74408a;
    }

    private final void Z0(DownloadBean downloadBean, int i11) {
        String str;
        String str2;
        String str3;
        String name;
        String subjectName;
        if (downloadBean.getType() != 1) {
            String path = downloadBean.getPath();
            if (path == null) {
                str = "";
            } else {
                str = path;
            }
            String resourceId = downloadBean.getResourceId();
            if (resourceId == null) {
                resourceId = downloadBean.getUrl();
            }
            String str4 = resourceId;
            String url = downloadBean.getUrl();
            if (!downloadBean.isSeries() || (subjectName = downloadBean.getSubjectName()) == null || subjectName.length() <= 0 ? (name = downloadBean.getName()) != null : (name = downloadBean.getSubjectName()) != null) {
                str2 = name;
            } else {
                str2 = "";
            }
            String postId = downloadBean.getPostId();
            if (postId == null) {
                postId = downloadBean.getUrl();
            }
            String str5 = postId;
            String subjectId = downloadBean.getSubjectId();
            if (subjectId == null) {
                str3 = "";
            } else {
                str3 = subjectId;
            }
            a1(downloadBean, str, str4, url, str2, str5, str3, i11);
        } else if (!downloadBean.isFileExist()) {
            LocalVideoNotExistUtil localVideoNotExistUtil = LocalVideoNotExistUtil.f71876a;
            View view = getView();
            Intrinsics.e(view);
            Context context = view.getContext();
            Intrinsics.g(context, "getContext(...)");
            localVideoNotExistUtil.v(context, downloadBean, i11);
        } else {
            t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new DownloadedBaseFragment$openMedia$1(this, downloadBean, (Continuation<? super DownloadedBaseFragment$openMedia$1>) null), 3, (Object) null);
        }
    }

    private final void a1(DownloadBean downloadBean, String str, String str2, String str3, String str4, String str5, String str6, int i11) {
        Context context;
        AppCompatActivity appCompatActivity;
        int i12;
        Context context2;
        AppCompatActivity appCompatActivity2;
        Collection collection;
        String postId;
        String str7 = str6;
        if (downloadBean.isShotTV()) {
            Navigator.x(TheRouter.c(ls.a.f75642a.b()).K("id", downloadBean.getSubjectId()).F("ep", downloadBean.getEp()).K("ops", downloadBean.getOps()).G("ms", downloadBean.getReadProgress()), getContext(), (c) null, 2, (Object) null);
        } else if (downloadBean.isShorts()) {
            View view = getView();
            if (view != null) {
                context2 = view.getContext();
            } else {
                context2 = null;
            }
            if (context2 instanceof AppCompatActivity) {
                appCompatActivity2 = (AppCompatActivity) context2;
            } else {
                appCompatActivity2 = null;
            }
            if (appCompatActivity2 != null) {
                List list = (List) s0().O().f();
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object next : list) {
                        DownloadBean downloadBean2 = (DownloadBean) next;
                        if (!(!downloadBean2.isShorts() || (postId = downloadBean2.getPostId()) == null || postId.length() == 0)) {
                            arrayList.add(next);
                        }
                    }
                    List I0 = CollectionsKt.I0(arrayList, new DownloadedBaseFragment$openMp4File$$inlined$sortedByDescending$1());
                    if (I0 != null) {
                        Iterable<DownloadBean> iterable = I0;
                        collection = new ArrayList(CollectionsKt.v(iterable, 10));
                        for (DownloadBean l11 : iterable) {
                            collection.add(DownloadUtil.f2283a.l(l11));
                        }
                        DownloadBean downloadBean3 = downloadBean;
                        Navigator.x(TheRouter.c("/post/detailVideo").K("id", downloadBean.getPostId()).K(WebConstants.PAGE_FROM, "download_list").z("video_load_more", true).J("downloaded_shorts_list", new ArrayList(collection)).z("prioritize_downloaded", true).z("is_from_downloaded", true).K("media_type", MediaType.VIDEO.getValue()).J("item_object", DownloadUtil.f2283a.l(downloadBean)), appCompatActivity2, (c) null, 2, (Object) null);
                    }
                }
                collection = CollectionsKt.l();
                DownloadBean downloadBean32 = downloadBean;
                Navigator.x(TheRouter.c("/post/detailVideo").K("id", downloadBean.getPostId()).K(WebConstants.PAGE_FROM, "download_list").z("video_load_more", true).J("downloaded_shorts_list", new ArrayList(collection)).z("prioritize_downloaded", true).z("is_from_downloaded", true).K("media_type", MediaType.VIDEO.getValue()).J("item_object", DownloadUtil.f2283a.l(downloadBean)), appCompatActivity2, (c) null, 2, (Object) null);
            }
        } else {
            DownloadBean downloadBean4 = downloadBean;
            View view2 = getView();
            if (view2 != null) {
                context = view2.getContext();
            } else {
                context = null;
            }
            if (context instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) context;
            } else {
                appCompatActivity = null;
            }
            if (appCompatActivity != null) {
                String str8 = str;
                String str9 = str3;
                String str10 = str2;
                String str11 = str4;
                int i13 = i11;
                Navigator F = TheRouter.c("/video/detail").F("subject_type", downloadBean.getSubjectType()).K("id", str7).K("extra_local_path", str).K("extra_url", str3).K("extra_resource_id", str2).K("extra_subject_id", str7).K("extra_name", str4).K("extra_post_id", str5).z("extra_completed", true).z("extra_is_series", downloadBean.isSeries()).K("extra_page_from", getPageName()).F("extra_height", downloadBean.getVideoHeight()).F("extra_width", downloadBean.getVideoWidth()).F("extra_position", i13).F("extra_parent_position", e1());
                if (downloadBean.isSeries()) {
                    i12 = i13;
                } else {
                    i12 = -1;
                }
                Navigator.x(F.F("extra_series_position", i12), appCompatActivity, (c) null, 2, (Object) null);
            }
        }
    }

    private final void b1(DownloadBean downloadBean, int i11) {
        Context context;
        AppCompatActivity appCompatActivity;
        View view = getView();
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            Navigator c11 = TheRouter.c("/download/series_list");
            String subjectName = downloadBean.getSubjectName();
            if (subjectName == null) {
                subjectName = "Series";
            }
            Navigator.x(c11.K("extra_name", subjectName).K("extra_subject_id", downloadBean.getSubjectId()).F("extra_parent_position", i11), appCompatActivity, (c) null, 2, (Object) null);
        }
    }

    private final void c1(String str) {
        v vVar;
        RecyclerView recyclerView;
        k r02 = r0();
        if (r02 != null) {
            Iterator<Object> it = r02.getData().iterator();
            int i11 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i11 = -1;
                    break;
                }
                DownloadBean downloadBean = (DownloadBean) it.next();
                if (Intrinsics.c(downloadBean.getResourceId(), str) || Intrinsics.c(downloadBean.getPostId(), str)) {
                    break;
                }
                i11++;
            }
            if (i11 >= 0 && (vVar = (v) getMViewBinding()) != null && (recyclerView = vVar.f76661e) != null) {
                recyclerView.post(new j5(this, i11));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void d1(DownloadedBaseFragment downloadedBaseFragment, int i11) {
        RecyclerView.m mVar;
        LinearLayoutManager linearLayoutManager;
        RecyclerView recyclerView;
        v vVar = (v) downloadedBaseFragment.getMViewBinding();
        if (vVar == null || (recyclerView = vVar.f76661e) == null) {
            mVar = null;
        } else {
            mVar = recyclerView.getLayoutManager();
        }
        if (mVar instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) mVar;
        } else {
            linearLayoutManager = null;
        }
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(i11, 0);
        }
        downloadedBaseFragment.s0().R().q((Object) null);
    }

    /* JADX WARNING: type inference failed for: r9v2, types: [java.lang.Integer] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void g1(com.transsnet.downloader.bean.MovieRecBean r104) {
        /*
            r103 = this;
            r1 = r103
            r0 = 1
            if (r104 == 0) goto L_0x001c
            com.transsion.moviedetailapi.bean.Pager r2 = r104.getPager()
            if (r2 == 0) goto L_0x001c
            java.lang.String r2 = r2.getNextPage()
            if (r2 == 0) goto L_0x001c
            java.lang.Integer r2 = kotlin.text.StringsKt.v(r2)
            if (r2 == 0) goto L_0x001c
            int r2 = r2.intValue()
            goto L_0x001d
        L_0x001c:
            r2 = r0
        L_0x001d:
            r1.f71101d = r2
            lg.a$a r2 = lg.a.f27369a
            java.lang.String r4 = r103.getTAG()
            int r3 = r1.f71101d
            r9 = 0
            if (r104 == 0) goto L_0x0039
            java.util.List r5 = r104.getItems()
            if (r5 == 0) goto L_0x0039
            int r5 = r5.size()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L_0x003a
        L_0x0039:
            r5 = r9
        L_0x003a:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "----------showFootMovieRec,empty  movieRecPage:"
            r6.append(r7)
            r6.append(r3)
            java.lang.String r3 = ", size:"
            r6.append(r3)
            r6.append(r5)
            java.lang.String r3 = r6.toString()
            java.lang.String[] r5 = new java.lang.String[]{r3}
            r7 = 4
            r8 = 0
            r6 = 0
            r3 = r2
            lg.a.C0299a.r(r3, r4, r5, r6, r7, r8)
            g4.a r3 = r103.getMViewBinding()
            py.v r3 = (py.v) r3
            r10 = 0
            if (r3 == 0) goto L_0x00dc
            androidx.core.widget.NestedScrollView r3 = r3.f76662f
            if (r3 == 0) goto L_0x00dc
            int r3 = r3.getVisibility()
            if (r3 != 0) goto L_0x00dc
            java.lang.String r4 = r103.getTAG()
            java.lang.String r3 = "----------showFootMovieRec,empty  "
            java.lang.String[] r5 = new java.lang.String[]{r3}
            r7 = 4
            r8 = 0
            r6 = 0
            r3 = r2
            lg.a.C0299a.r(r3, r4, r5, r6, r7, r8)
            g4.a r2 = r103.getMViewBinding()
            py.v r2 = (py.v) r2
            if (r2 == 0) goto L_0x00aa
            com.transsnet.downloader.widget.DownloadPanelForYouFootView r2 = r2.f76659c
            if (r2 == 0) goto L_0x00aa
            if (r104 == 0) goto L_0x0095
            java.util.List r3 = r104.getItems()
            goto L_0x0096
        L_0x0095:
            r3 = r9
        L_0x0096:
            java.util.Collection r3 = (java.util.Collection) r3
            if (r3 == 0) goto L_0x00a2
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x00a1
            goto L_0x00a2
        L_0x00a1:
            r0 = r10
        L_0x00a2:
            if (r0 != 0) goto L_0x00a5
            goto L_0x00a7
        L_0x00a5:
            r10 = 8
        L_0x00a7:
            r2.setVisibility(r10)
        L_0x00aa:
            if (r104 == 0) goto L_0x028d
            java.util.List r0 = r104.getItems()
            if (r0 == 0) goto L_0x028d
            g4.a r2 = r103.getMViewBinding()
            py.v r2 = (py.v) r2
            if (r2 == 0) goto L_0x00cb
            com.transsnet.downloader.widget.DownloadPanelForYouFootView r2 = r2.f76659c
            if (r2 == 0) goto L_0x00cb
            g4.a r3 = r103.getMViewBinding()
            py.v r3 = (py.v) r3
            if (r3 == 0) goto L_0x00c8
            androidx.recyclerview.widget.RecyclerView r9 = r3.f76661e
        L_0x00c8:
            r2.initBrowseReport(r9)
        L_0x00cb:
            g4.a r2 = r103.getMViewBinding()
            py.v r2 = (py.v) r2
            if (r2 == 0) goto L_0x028d
            com.transsnet.downloader.widget.DownloadPanelForYouFootView r2 = r2.f76659c
            if (r2 == 0) goto L_0x028d
            r2.setData(r0)
            goto L_0x028d
        L_0x00dc:
            if (r104 == 0) goto L_0x00e3
            java.util.List r3 = r104.getItems()
            goto L_0x00e4
        L_0x00e3:
            r3 = r9
        L_0x00e4:
            java.util.Collection r3 = (java.util.Collection) r3
            if (r3 == 0) goto L_0x028d
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x00f0
            goto L_0x028d
        L_0x00f0:
            com.transsnet.downloader.adapter.k r3 = r103.r0()
            if (r3 == 0) goto L_0x0103
            java.util.List r3 = r3.getData()
            if (r3 == 0) goto L_0x0103
            java.lang.Object r3 = kotlin.collections.CollectionsKt.v0(r3)
            com.transsion.baselib.db.download.DownloadBean r3 = (com.transsion.baselib.db.download.DownloadBean) r3
            goto L_0x0104
        L_0x0103:
            r3 = r9
        L_0x0104:
            if (r3 == 0) goto L_0x0151
            boolean r3 = r3.isFroYouList()
            if (r3 != r0) goto L_0x0151
            java.lang.String r4 = r103.getTAG()
            java.lang.String r3 = "----------2showFootMovieRec, data refresh  "
            java.lang.String[] r5 = new java.lang.String[]{r3}
            r7 = 4
            r8 = 0
            r6 = 0
            r3 = r2
            lg.a.C0299a.r(r3, r4, r5, r6, r7, r8)
            com.transsnet.downloader.adapter.k r2 = r103.r0()
            r3 = -1
            if (r2 == 0) goto L_0x0144
            java.util.List r2 = r2.getData()
            if (r2 == 0) goto L_0x0144
            java.util.Iterator r2 = r2.iterator()
        L_0x012e:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0144
            java.lang.Object r4 = r2.next()
            com.transsion.baselib.db.download.DownloadBean r4 = (com.transsion.baselib.db.download.DownloadBean) r4
            boolean r4 = r4.isFroYouList()
            if (r4 == 0) goto L_0x0142
            r3 = r10
            goto L_0x0144
        L_0x0142:
            int r10 = r10 + r0
            goto L_0x012e
        L_0x0144:
            if (r3 < 0) goto L_0x028d
            com.transsnet.downloader.adapter.k r0 = r103.r0()
            if (r0 == 0) goto L_0x028d
            r0.notifyItemChanged(r3)
            goto L_0x028d
        L_0x0151:
            java.lang.String r4 = r103.getTAG()
            com.transsnet.downloader.adapter.k r3 = r103.r0()
            if (r3 == 0) goto L_0x0169
            java.util.List r3 = r3.getData()
            if (r3 == 0) goto L_0x0169
            int r3 = r3.size()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
        L_0x0169:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "----------3showFootMovieRec, data add  size:"
            r3.append(r5)
            r3.append(r9)
            java.lang.String r3 = r3.toString()
            java.lang.String[] r5 = new java.lang.String[]{r3}
            r7 = 4
            r8 = 0
            r6 = 0
            r3 = r2
            lg.a.C0299a.r(r3, r4, r5, r6, r7, r8)
            com.transsnet.downloader.adapter.k r2 = r103.r0()
            if (r2 == 0) goto L_0x0244
            com.transsion.baselib.db.download.DownloadBean r3 = new com.transsion.baselib.db.download.DownloadBean
            r11 = r3
            r4 = 0
            java.lang.Long r16 = java.lang.Long.valueOf(r4)
            r101 = 65535(0xffff, float:9.1834E-41)
            r102 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r45 = 0
            r46 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r52 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r58 = 0
            r59 = 0
            r61 = 0
            r62 = 0
            r63 = 0
            r64 = 0
            r65 = 0
            r66 = 0
            r67 = 0
            r68 = 0
            r69 = 0
            r70 = 0
            r71 = 0
            r72 = 0
            r73 = 0
            r74 = 0
            r75 = 0
            r76 = 0
            r77 = 0
            r78 = 0
            r79 = 0
            r80 = 0
            r81 = 0
            r82 = 0
            r83 = 0
            r84 = 0
            r85 = 0
            r86 = 0
            r87 = 0
            r88 = 0
            r89 = 0
            r90 = 0
            r91 = 0
            r92 = 0
            r93 = 0
            r94 = 0
            r95 = 0
            r96 = 0
            r97 = 0
            r98 = 0
            r99 = -32
            r100 = -1
            java.lang.String r12 = ""
            java.lang.String r13 = ""
            java.lang.String r14 = ""
            java.lang.String r15 = ""
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r24, r25, r26, r27, r29, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r48, r49, r50, r51, r52, r54, r55, r56, r58, r59, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102)
            r3.setFroYouList(r0)
            r2.p(r3)
        L_0x0244:
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch:{ all -> 0x0257 }
            com.transsnet.downloader.adapter.k r0 = r103.r0()     // Catch:{ all -> 0x0257 }
            if (r0 == 0) goto L_0x0259
            java.util.List r0 = r0.getData()     // Catch:{ all -> 0x0257 }
            if (r0 == 0) goto L_0x0259
            int r0 = r0.size()     // Catch:{ all -> 0x0257 }
            goto L_0x025a
        L_0x0257:
            r0 = move-exception
            goto L_0x0280
        L_0x0259:
            r0 = r10
        L_0x025a:
            int r0 = r0 + -2
            if (r0 < 0) goto L_0x0279
            com.transsnet.downloader.adapter.k r0 = r103.r0()     // Catch:{ all -> 0x0257 }
            if (r0 == 0) goto L_0x0279
            com.transsnet.downloader.adapter.k r2 = r103.r0()     // Catch:{ all -> 0x0257 }
            if (r2 == 0) goto L_0x0274
            java.util.List r2 = r2.getData()     // Catch:{ all -> 0x0257 }
            if (r2 == 0) goto L_0x0274
            int r10 = r2.size()     // Catch:{ all -> 0x0257 }
        L_0x0274:
            int r10 = r10 + -2
            r0.notifyItemChanged(r10)     // Catch:{ all -> 0x0257 }
        L_0x0279:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0257 }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0257 }
            goto L_0x028a
        L_0x0280:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x028a:
            kotlin.Result.m0boximpl(r0)
        L_0x028d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.DownloadedBaseFragment.g1(com.transsnet.downloader.bean.MovieRecBean):void");
    }

    /* access modifiers changed from: private */
    public final IAudioApi getMAudioApi() {
        return (IAudioApi) this.f71105h.getValue();
    }

    /* access modifiers changed from: private */
    public final IFloatingApi getMFloatApi() {
        return (IFloatingApi) this.f71106i.getValue();
    }

    /* access modifiers changed from: private */
    public static final IAudioApi mAudioApi_delegate$lambda$0() {
        return (IAudioApi) TheRouter.d(IAudioApi.class, new Object[0]);
    }

    public void A0(k kVar, View view, int i11) {
        Intrinsics.h(kVar, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        DownloadBean downloadBean = (DownloadBean) kVar.getItem(i11);
        if (view.getId() == R$id.iv_more) {
            X0(downloadBean, view, i11);
        }
    }

    public void B0(k kVar, View view, int i11) {
        Intrinsics.h(kVar, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        DownloadBean downloadBean = (DownloadBean) kVar.getItem(i11);
        if (downloadBean.isFroYouList() || downloadBean.getStatus() == 14) {
            return;
        }
        if (downloadBean.getStatus() == 10) {
            b1(downloadBean, i11);
        } else {
            Z0(downloadBean, i11);
        }
    }

    public void C0(k kVar, View view, int i11) {
        Intrinsics.h(kVar, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        X0((DownloadBean) kVar.getItem(i11), view, i11);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: com.tn.lib.net.bean.BaseDto} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void D0(java.util.List r8) {
        /*
            r7 = this;
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x0048
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x000c
            goto L_0x0048
        L_0x000c:
            g4.a r0 = r7.getMViewBinding()
            py.v r0 = (py.v) r0
            if (r0 == 0) goto L_0x001b
            androidx.recyclerview.widget.RecyclerView r0 = r0.f76661e
            if (r0 == 0) goto L_0x001b
            jg.c.k(r0)
        L_0x001b:
            g4.a r0 = r7.getMViewBinding()
            py.v r0 = (py.v) r0
            if (r0 == 0) goto L_0x002a
            androidx.core.widget.NestedScrollView r0 = r0.f76662f
            if (r0 == 0) goto L_0x002a
            jg.c.g(r0)
        L_0x002a:
            super.D0(r8)
            com.transsnet.downloader.viewmodel.DownloadViewModel r8 = r7.s0()
            androidx.lifecycle.b0 r8 = r8.R()
            java.lang.Object r8 = r8.f()
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L_0x004b
            int r0 = r8.length()
            if (r0 != 0) goto L_0x0044
            goto L_0x004b
        L_0x0044:
            r7.c1(r8)
            goto L_0x004b
        L_0x0048:
            r7.h1()
        L_0x004b:
            boolean r8 = r7 instanceof com.transsnet.downloader.fragment.DownloadEpisodesListFragment
            if (r8 != 0) goto L_0x00b0
            long r0 = java.lang.System.currentTimeMillis()
            com.transsnet.downloader.viewmodel.DownloadViewModel r8 = r7.f71102e
            r2 = 0
            if (r8 == 0) goto L_0x0065
            androidx.lifecycle.b0 r8 = r8.T()
            if (r8 == 0) goto L_0x0065
            java.lang.Object r8 = r8.f()
            com.tn.lib.net.bean.BaseDto r8 = (com.tn.lib.net.bean.BaseDto) r8
            goto L_0x0066
        L_0x0065:
            r8 = r2
        L_0x0066:
            if (r8 == 0) goto L_0x00ab
            java.lang.Object r8 = r8.getData()
            com.transsnet.downloader.bean.MovieRecBean r8 = (com.transsnet.downloader.bean.MovieRecBean) r8
            if (r8 == 0) goto L_0x0075
            java.util.List r8 = r8.getItems()
            goto L_0x0076
        L_0x0075:
            r8 = r2
        L_0x0076:
            java.util.Collection r8 = (java.util.Collection) r8
            if (r8 == 0) goto L_0x00ab
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L_0x0081
            goto L_0x00ab
        L_0x0081:
            long r3 = r7.f71104g
            long r3 = r0 - r3
            r5 = 180000(0x2bf20, double:8.8932E-319)
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 >= 0) goto L_0x00ab
            com.transsnet.downloader.viewmodel.DownloadViewModel r8 = r7.f71102e
            if (r8 == 0) goto L_0x00b0
            androidx.lifecycle.b0 r8 = r8.T()
            if (r8 == 0) goto L_0x00b0
            com.transsnet.downloader.viewmodel.DownloadViewModel r0 = r7.f71102e
            if (r0 == 0) goto L_0x00a7
            androidx.lifecycle.b0 r0 = r0.T()
            if (r0 == 0) goto L_0x00a7
            java.lang.Object r0 = r0.f()
            r2 = r0
            com.tn.lib.net.bean.BaseDto r2 = (com.tn.lib.net.bean.BaseDto) r2
        L_0x00a7:
            r8.q(r2)
            goto L_0x00b0
        L_0x00ab:
            r7.f71104g = r0
            r7.V0()
        L_0x00b0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.DownloadedBaseFragment.D0(java.util.List):void");
    }

    /* access modifiers changed from: protected */
    public final View R0() {
        return this.f71103f;
    }

    public void X0(DownloadBean downloadBean, View view, int i11) {
        Intrinsics.h(downloadBean, "bean");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        PopupManager popupManager = new PopupManager(i11, downloadBean);
        popupManager.J(view, 1);
        popupManager.C(new i5(this));
        popupManager.B(new a(this));
    }

    public int e1() {
        return -1;
    }

    /* access modifiers changed from: protected */
    public final void f1(View view) {
        this.f71103f = view;
    }

    public int getScreenType() {
        return 6;
    }

    public void h1() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        NestedScrollView nestedScrollView;
        RecyclerView recyclerView;
        k r02 = r0();
        if (r02 != null) {
            r02.n1((Collection<Object>) null);
        }
        v vVar = (v) getMViewBinding();
        if (!(vVar == null || (recyclerView = vVar.f76661e) == null)) {
            jg.c.g(recyclerView);
        }
        v vVar2 = (v) getMViewBinding();
        if (!(vVar2 == null || (nestedScrollView = vVar2.f76662f) == null)) {
            jg.c.k(nestedScrollView);
        }
        v vVar3 = (v) getMViewBinding();
        if (!(vVar3 == null || (frameLayout2 = vVar3.f76658b) == null)) {
            frameLayout2.removeAllViews();
        }
        v vVar4 = (v) getMViewBinding();
        if (vVar4 != null && (frameLayout = vVar4.f76658b) != null) {
            frameLayout.addView(getEmptyView(false));
        }
    }

    public void initViewData() {
        DownloadPanelForYouFootView downloadPanelForYouFootView;
        super.initViewData();
        v vVar = (v) getMViewBinding();
        if (vVar != null && (downloadPanelForYouFootView = vVar.f76659c) != null) {
            downloadPanelForYouFootView.setRefreshClickCallback(new h5(this));
        }
    }

    public void initViewModel() {
        b0 T;
        super.initViewModel();
        DownloadViewModel downloadViewModel = this.f71102e;
        if (!(downloadViewModel == null || (T = downloadViewModel.T()) == null)) {
            T.j(this, new b(new c5(this)));
        }
        s0().R().j(this, new b(new d5(this)));
    }

    public void o0(k kVar) {
        Intrinsics.h(kVar, "adapter");
        kVar.l(R$id.iv_more);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f71102e = (DownloadViewModel) new v0((androidx.lifecycle.y0) this).a(DownloadViewModel.class);
    }

    public DownloadViewModel q0() {
        return this.f71102e;
    }
}
