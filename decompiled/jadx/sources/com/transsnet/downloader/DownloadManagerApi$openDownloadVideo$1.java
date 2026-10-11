package com.transsnet.downloader;

import androidx.fragment.app.FragmentActivity;
import bg.c;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.DownloadManagerApi$openDownloadVideo$1", f = "DownloadManagerApi.kt", l = {706}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadManagerApi$openDownloadVideo$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ FragmentActivity $activity;
    final /* synthetic */ String $pageFrom;
    final /* synthetic */ String $resourceId;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadManagerApi$openDownloadVideo$1(String str, String str2, FragmentActivity fragmentActivity, Continuation<? super DownloadManagerApi$openDownloadVideo$1> continuation) {
        super(2, continuation);
        this.$resourceId = str;
        this.$pageFrom = str2;
        this.$activity = fragmentActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadManagerApi$openDownloadVideo$1(this.$resourceId, this.$pageFrom, this.$activity, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        boolean z10 = true;
        if (i11 == 0) {
            ResultKt.b(obj);
            DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
            String str2 = this.$resourceId;
            this.label = 1;
            obj = a11.p(str2, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        DownloadBean downloadBean = (DownloadBean) obj;
        if (downloadBean == null) {
            return Unit.f74408a;
        }
        if (downloadBean.isOutside()) {
            Navigator.x(TheRouter.c("/video/detail").K("extra_local_path", downloadBean.getPath()).K("extra_url", downloadBean.getUrl()).K("extra_resource_id", downloadBean.getResourceId()).K("extra_name", downloadBean.getName()).K("extra_page_from", this.$pageFrom).F("extra_height", downloadBean.getVideoHeight()).F("extra_width", downloadBean.getVideoWidth()), this.$activity, (c) null, 2, (Object) null);
            return Unit.f74408a;
        }
        g a12 = p.f71502a.a(Utils.a());
        if (downloadBean.getStatus() != 5) {
            a12.k(downloadBean);
        }
        if (downloadBean.getStatus() == 5) {
            str = "";
        } else {
            str = a12.h(downloadBean);
        }
        Navigator K = TheRouter.c("/video/detail").K("extra_local_path", downloadBean.getPath()).K("extra_url", downloadBean.getUrl()).K("extra_proxy_url", str).K("extra_resource_id", downloadBean.getResourceId()).K("extra_subject_id", downloadBean.getSubjectId()).K("extra_name", downloadBean.getName()).K("extra_post_id", downloadBean.getPostId());
        if (downloadBean.getStatus() != 5) {
            z10 = false;
        }
        Navigator.x(K.z("extra_completed", z10).z("extra_is_series", downloadBean.isSeries()).K("extra_page_from", this.$pageFrom).F("extra_height", downloadBean.getVideoHeight()).F("extra_width", downloadBean.getVideoWidth()), this.$activity, (c) null, 2, (Object) null);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadManagerApi$openDownloadVideo$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
