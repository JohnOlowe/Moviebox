/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.therouter.TheRouter;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.PremiumV2CheckAccessDto;
import com.transsion.memberapi.PremiumV2CheckAccessRequestBean;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupMainFragment;
import com.transsnet.downloader.fragment.w2;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadReDetectorGroupMainFragment$initView$4$2
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DownloadReDetectorGroupMainFragment this$0;

    DownloadReDetectorGroupMainFragment$initView$4$2(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, Continuation continuation) {
        this.this$0 = downloadReDetectorGroupMainFragment;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, PremiumV2CheckAccessDto premiumV2CheckAccessDto) {
        return DownloadReDetectorGroupMainFragment$initView$4$2.g(downloadReDetectorGroupMainFragment, premiumV2CheckAccessDto);
    }

    public static /* synthetic */ Unit d(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        return DownloadReDetectorGroupMainFragment$initView$4$2.h(downloadReDetectorGroupMainFragment);
    }

    private static final Unit g(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment, PremiumV2CheckAccessDto premiumV2CheckAccessDto) {
        return DownloadReDetectorGroupMainFragment$initView$4$2.h(downloadReDetectorGroupMainFragment);
    }

    private static final Unit h(DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment) {
        DownloadReDetectorGroupMainFragment.j1(downloadReDetectorGroupMainFragment);
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadReDetectorGroupMainFragment downloadReDetectorGroupMainFragment = this.this$0;
        object = new DownloadReDetectorGroupMainFragment$initView$4$2(downloadReDetectorGroupMainFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadReDetectorGroupMainFragment$initView$4$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadReDetectorGroupMainFragment$initView$4$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        ArrayList<Object> arrayList = new ArrayList<Object>();
        object = DownloadReDetectorGroupMainFragment.c1(this.this$0).iterator();
        while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            n8 = ((DownloadBean)object.next()).getEp();
            object2 = Boxing.d(n8);
            arrayList.add(object2);
        }
        object = new Object[]{};
        object2 = IPremiumApi.class;
        if ((object = (IPremiumApi)TheRouter.d(object2, (Object[])object)) == null) return Unit.a;
        object2 = DownloadReDetectorGroupMainFragment.h1(this.this$0);
        if (object2 != null) {
            object2 = ((Subject)object2).getSubjectId();
        } else {
            n8 = 0;
            object2 = null;
        }
        Class<IPremiumApi> clazz = object2;
        Integer n10 = DownloadReDetectorGroupMainFragment.e1(this.this$0);
        int n11 = 56;
        String string2 = "subject_download";
        String string3 = "free_download_count";
        Class<IPremiumApi> clazz2 = object2;
        object2 = new PremiumV2CheckAccessRequestBean((String)((Object)clazz), string2, string3, null, null, null, arrayList, n10, n11, null);
        clazz2 = this.this$0;
        clazz = new w2((DownloadReDetectorGroupMainFragment)((Object)clazz2));
        this.label = n9;
        object = object.q((PremiumV2CheckAccessRequestBean)object2, (Function1)((Object)clazz), this);
        if (object != object3) return Unit.a;
        return object3;
    }
}

