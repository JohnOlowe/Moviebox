package com.transsnet.downloader.fragment;

import com.therouter.TheRouter;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.PremiumV2CheckAccessDto;
import com.transsion.memberapi.PremiumV2CheckAccessRequestBean;
import com.transsion.moviedetailapi.bean.Subject;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment$initView$4$2", f = "DownloadReDetectorGroupMainFragment.kt", l = {402}, m = "invokeSuspend")
@SuppressWarnings({"unchecked", "rawtypes"})
final class DownloadReDetectorGroupMainFragment$initView$4$2 extends SuspendLambda implements Function2<Object, Object, Object> {
    int label;
    final /* synthetic */ DownloadReDetectorGroupMainFragment this$0;

    public static /* synthetic */ Unit a(DownloadReDetectorGroupMainFragment f, PremiumV2CheckAccessDto d) {
        return g(f, d);
    }

    public static /* synthetic */ Unit d(DownloadReDetectorGroupMainFragment f) {
        return h(f);
    }

    private static final Unit g(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, PremiumV2CheckAccessDto premiumV2CheckAccessDto) {
        return h(downloadReDetectorGroupMainFragment);
    }

    DownloadReDetectorGroupMainFragment$initView$4$2(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, Continuation continuation) {
        super(2, continuation);
        this.this$0 = downloadReDetectorGroupMainFragment;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new DownloadReDetectorGroupMainFragment$initView$4$2(this.this$0, continuation);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((n0) obj, (Continuation) obj2);
    }

    public final Object invoke(n0 n0Var, Continuation continuation) {
        return ((DownloadReDetectorGroupMainFragment$initView$4$2) create(n0Var, continuation)).invokeSuspend(Unit.a);
    }

    private static final Unit h(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        DownloadReDetectorGroupMainFragment.j1(downloadReDetectorGroupMainFragment);
        return Unit.a;
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        Object f = IntrinsicsKt.f();
        int i = this.label;
        if (i == 0) {
            ResultKt.b(obj);
            ArrayList arrayList = new ArrayList();
            for (Object item : DownloadReDetectorGroupMainFragment.c1(this.this$0)) {
                DownloadBean ep = (DownloadBean) item;
                arrayList.add(Boxing.d(ep.getEp()));
            }
            IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
            if (iPremiumApi != null) {
                Subject h1 = DownloadReDetectorGroupMainFragment.h1(this.this$0);
                if (h1 != null) {
                    str = h1.getSubjectId();
                } else {
                    str = null;
                }
                PremiumV2CheckAccessRequestBean premiumV2CheckAccessRequestBean = new PremiumV2CheckAccessRequestBean(str, "subject_download", "free_download_count", (String) null, (Integer) null, (Integer) null, arrayList, DownloadReDetectorGroupMainFragment.e1(this.this$0), 56, (DefaultConstructorMarker) null);
                w2 w2Var = new w2(this.this$0);
                this.label = 1;
                if (iPremiumApi.q(premiumV2CheckAccessRequestBean, w2Var, this) == f) {
                    return f;
                }
            }
        } else if (i == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.a;
    }
}
