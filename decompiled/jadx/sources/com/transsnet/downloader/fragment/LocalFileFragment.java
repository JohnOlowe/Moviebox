package com.transsnet.downloader.fragment;

import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.tn.lib.view.TitleLayout;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.viewmodel.a0;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import py.s;
import r6.f;

@Metadata(d1 = {"\u0000;\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0007*\u0001\u001a\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u000bR\u001b\u0010\u0019\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/transsnet/downloader/fragment/LocalFileFragment;", "Lcom/transsnet/downloader/fragment/LocalFileBaseFragment;", "<init>", "()V", "", "initViewData", "initViewModel", "onResume", "onDestroy", "", "getEmptyDescText", "()Ljava/lang/String;", "", "T0", "()Z", "initListener", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "getPageName", "Lcom/transsnet/downloader/manager/g;", "k", "Lkotlin/Lazy;", "p1", "()Lcom/transsnet/downloader/manager/g;", "downloadManager", "com/transsnet/downloader/fragment/LocalFileFragment$b", "l", "Lcom/transsnet/downloader/fragment/LocalFileFragment$b;", "downloadListener", "m", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LocalFileFragment extends LocalFileBaseFragment {

    /* renamed from: m  reason: collision with root package name */
    public static final a f71136m = new a((DefaultConstructorMarker) null);

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f71137k = LazyKt.b(new w6());

    /* renamed from: l  reason: collision with root package name */
    private final b f71138l = new b(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends lj.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LocalFileFragment f71139a;

        b(LocalFileFragment localFileFragment) {
            this.f71139a = localFileFragment;
        }

        public void e(DownloadBean downloadBean, String str) {
            Intrinsics.h(downloadBean, "bean");
            super.e(downloadBean, str);
            this.f71139a.loadDefaultData();
        }
    }

    /* access modifiers changed from: private */
    public static final g o1() {
        return p.f71502a.a(Utils.a());
    }

    private final g p1() {
        return (g) this.f71137k.getValue();
    }

    public boolean T0() {
        return true;
    }

    public String getEmptyDescText() {
        String string = getString(R$string.download_no_local_file_tips_2);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    public String getPageName() {
        return "file_manager_tab_all";
    }

    public void initListener() {
        super.initListener();
        p1().e(this.f71138l);
    }

    public void initViewData() {
        f h02;
        TitleLayout titleLayout;
        super.initViewData();
        s sVar = (s) getMViewBinding();
        if (!(sVar == null || (titleLayout = sVar.f76625d) == null)) {
            titleLayout.setVisibility(8);
        }
        com.transsnet.downloader.adapter.a F0 = F0();
        if (F0 != null && (h02 = F0.h0()) != null) {
            h02.z(false);
        }
    }

    public void initViewModel() {
        super.initViewModel();
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new LocalFileFragment$initViewModel$1(this, (Continuation<? super LocalFileFragment$initViewModel$1>) null), 3, (Object) null);
    }

    public hj.b newLogViewConfig() {
        String str;
        hj.b bVar = new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
        HashMap g11 = bVar.g();
        if (a0.f72043a.a()) {
            str = "1";
        } else {
            str = "0";
        }
        g11.put(TmcConstants.MENU_KEY_PERMISSION, str);
        bVar.g().put(WebConstants.PAGE_FROM, "");
        return bVar;
    }

    public void onDestroy() {
        super.onDestroy();
        p1().x(this.f71138l);
    }

    public void onResume() {
        super.onResume();
    }
}
