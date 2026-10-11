package com.transsnet.downloader.util;

import android.content.Context;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.dialog.LocalFileErrorDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import lg.a;
import nh.m;
import uh.b;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.util.LocalVideoNotExistUtil$showErrorDialog$1", f = "LocalVideoNotExistUtil.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class LocalVideoNotExistUtil$showErrorDialog$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $contextI;
    final /* synthetic */ boolean $isSeries;
    final /* synthetic */ String $path;
    final /* synthetic */ String $resourceId;
    final /* synthetic */ boolean $seriesCollection;
    final /* synthetic */ List<DownloadBean> $seriesCollectionList;
    final /* synthetic */ int $seriesPosition;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LocalVideoNotExistUtil$showErrorDialog$1(Context context, boolean z10, String str, List<DownloadBean> list, String str2, boolean z11, int i11, Continuation<? super LocalVideoNotExistUtil$showErrorDialog$1> continuation) {
        super(2, continuation);
        this.$contextI = context;
        this.$seriesCollection = z10;
        this.$resourceId = str;
        this.$seriesCollectionList = list;
        this.$path = str2;
        this.$isSeries = z11;
        this.$seriesPosition = i11;
    }

    /* access modifiers changed from: private */
    public static final Unit g(boolean z10, Context context, String str, List list, String str2, boolean z11, int i11, int i12) {
        Context context2 = context;
        String str3 = str;
        List<DownloadBean> list2 = list;
        int i13 = i12;
        if (i13 != 1) {
            if (i13 == 2) {
                if (!z10) {
                    LocalVideoNotExistUtil.n(LocalVideoNotExistUtil.f71876a, str, str2, z11, i11, (String) null, 16, (Object) null);
                } else if (list2 != null) {
                    for (DownloadBean downloadBean : list2) {
                        if (downloadBean.getStatus() < 10) {
                            LocalVideoNotExistUtil localVideoNotExistUtil = LocalVideoNotExistUtil.f71876a;
                            String resourceId = downloadBean.getResourceId();
                            if (resourceId == null) {
                                resourceId = downloadBean.getUrl();
                            }
                            localVideoNotExistUtil.m(resourceId, downloadBean.getPath(), false, -1, downloadBean.getSubjectId());
                        }
                    }
                }
            }
        } else if (!m.f34545a.e()) {
            b.f35468a.d(R$string.no_network_toast);
            return Unit.f74408a;
        } else if (z10) {
            a.C0299a.f(a.f27369a, "LocalVideoNotExistUtil", "合集列表, 展示路径选择弹窗", false, 4, (Object) null);
            LocalVideoNotExistUtil.f71876a.s(context, str, list);
        } else {
            a.C0299a.f(a.f27369a, "LocalVideoNotExistUtil", "单资源, 展示路径选择弹窗", false, 4, (Object) null);
            String str4 = str2;
            boolean z12 = z11;
            LocalVideoNotExistUtil.f71876a.k(context, str, (DownloadBean) null, new z(str, str2, z11, i11));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit h(String str, String str2, boolean z10, int i11, String str3) {
        a.C0299a aVar = a.f27369a;
        aVar.i("long_video_play", "单资源, 本地源文件不存在，开始重新下载, resourceId = " + str + "，path =" + str2, true);
        LocalVideoNotExistUtil.f71876a.p(str, str2, z10, i11);
        return Unit.f74408a;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalVideoNotExistUtil$showErrorDialog$1(this.$contextI, this.$seriesCollection, this.$resourceId, this.$seriesCollectionList, this.$path, this.$isSeries, this.$seriesPosition, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            LocalFileErrorDialog localFileErrorDialog = new LocalFileErrorDialog();
            Context context = this.$contextI;
            localFileErrorDialog.v0(new y(this.$seriesCollection, context, this.$resourceId, this.$seriesCollectionList, this.$path, this.$isSeries, this.$seriesPosition));
            localFileErrorDialog.k0(context, "LocalFileErrorDialog");
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LocalVideoNotExistUtil$showErrorDialog$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
