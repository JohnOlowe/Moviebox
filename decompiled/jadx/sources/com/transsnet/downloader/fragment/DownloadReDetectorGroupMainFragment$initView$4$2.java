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
import ok.b;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment$initView$4$2", f = "DownloadReDetectorGroupMainFragment.kt", l = {402}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadReDetectorGroupMainFragment$initView$4$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DownloadReDetectorGroupMainFragment this$0;

    /* access modifiers changed from: private */
    public static final Unit g(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, PremiumV2CheckAccessDto premiumV2CheckAccessDto) {
        return h(downloadReDetectorGroupMainFragment);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadReDetectorGroupMainFragment$initView$4$2(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, Continuation<? super DownloadReDetectorGroupMainFragment$initView$4$2> continuation) {
        super(2, continuation);
        this.this$0 = downloadReDetectorGroupMainFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadReDetectorGroupMainFragment$initView$4$2(this.this$0, continuation);
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadReDetectorGroupMainFragment$initView$4$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }

    /* access modifiers changed from: private */
    public static final Unit h(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        downloadReDetectorGroupMainFragment.T1();
        return Unit.f74408a;
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            ArrayList arrayList = new ArrayList();
            for (DownloadBean ep2 : this.this$0.E) {
                arrayList.add(Boxing.d(ep2.getEp()));
            }
            IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
            if (iPremiumApi != null) {
                Subject h12 = this.this$0.f70985n;
                if (h12 != null) {
                    str = h12.getSubjectId();
                } else {
                    str = null;
                }
                PremiumV2CheckAccessRequestBean premiumV2CheckAccessRequestBean = new PremiumV2CheckAccessRequestBean(str, "subject_download", "free_download_count", (String) null, (Integer) null, (Integer) null, arrayList, this.this$0.F, 56, (DefaultConstructorMarker) null);
                w2 w2Var = new w2(this.this$0);
                this.label = 1;
                if (iPremiumApi.q(premiumV2CheckAccessRequestBean, w2Var, this) == f11) {
                    return f11;
                }
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    /* compiled from: source */
    public static final class a implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadReDetectorGroupMainFragment f71000a;

        a(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
            this.f71000a = downloadReDetectorGroupMainFragment;
        }

        /* access modifiers changed from: private */
        public static final Unit c(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
            downloadReDetectorGroupMainFragment.T1();
            return Unit.f74408a;
        }

        public void a(boolean z10) {
            b.a.a(this, z10);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
            r1 = r5.f71000a;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onSuccess() {
            /*
                r5 = this;
                com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment r0 = r5.f71000a
                androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
                if (r0 == 0) goto L_0x001e
                com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment r1 = r5.f71000a
                com.transsion.moviedetailapi.bean.Subject r2 = r1.f70985n
                if (r2 == 0) goto L_0x001e
                com.transsnet.downloader.manager.f$a r3 = com.transsnet.downloader.manager.f.f2247a
                com.transsnet.downloader.manager.f r3 = r3.a()
                com.transsnet.downloader.fragment.y2 r4 = new com.transsnet.downloader.fragment.y2
                r4.<init>(r1)
                r3.j(r0, r2, r4)
            L_0x001e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment.initView.4.2.a.onSuccess():void");
        }

        public void onFail() {
        }
    }
}
