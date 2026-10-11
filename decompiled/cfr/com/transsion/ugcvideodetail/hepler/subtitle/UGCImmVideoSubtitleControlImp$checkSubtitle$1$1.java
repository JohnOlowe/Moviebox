/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler.subtitle;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp;
import com.transsion.ugcvideodetail.hepler.subtitle.a;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.b;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.b$b;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;
import lg.a$a;
import nh.m;

final class UGCImmVideoSubtitleControlImp$checkSubtitle$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ UGCVideoDetailPlayBean $history;
    final /* synthetic */ List $list;
    int label;
    final /* synthetic */ UGCImmVideoSubtitleControlImp this$0;

    UGCImmVideoSubtitleControlImp$checkSubtitle$1$1(List list2, UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp, UGCVideoDetailPlayBean uGCVideoDetailPlayBean, Continuation continuation) {
        this.$list = list2;
        this.this$0 = uGCImmVideoSubtitleControlImp;
        this.$history = uGCVideoDetailPlayBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$list;
        UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp = this.this$0;
        UGCVideoDetailPlayBean uGCVideoDetailPlayBean = this.$history;
        object = new UGCImmVideoSubtitleControlImp$checkSubtitle$1$1(list2, uGCImmVideoSubtitleControlImp, uGCVideoDetailPlayBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCImmVideoSubtitleControlImp$checkSubtitle$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoSubtitleControlImp$checkSubtitle$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        UGCImmVideoSubtitleControlImp$checkSubtitle$1$1 uGCImmVideoSubtitleControlImp$checkSubtitle$1$1 = this;
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 != 0) {
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw illegalStateException;
        }
        ResultKt.b(object);
        Object object6 = this.$list;
        int n9 = 2;
        if (object6 != null && (n8 = (int)(object6.isEmpty() ? 1 : 0)) == 0) {
            object6 = UGCImmVideoSubtitleControlImp.s(this.this$0);
            if (object6 == null || (object6 = ((a)object6).d()) == null || (object6 = (List)((LiveData)object6).f()) == null) {
                object6 = new ArrayList();
            }
            object6.clear();
            object5 = uGCImmVideoSubtitleControlImp$checkSubtitle$1$1.$list;
            object6.addAll(object5);
            object5 = lg.a.a;
            int n10 = object6.size();
            object4 = new StringBuilder();
            object3 = "checkSubtitle setList, size:";
            ((StringBuilder)object4).append((String)object3);
            ((StringBuilder)object4).append(n10);
            object2 = ((StringBuilder)object4).toString();
            object4 = null;
            a$a.g((a$a)object5, (String)object2, false, n9, null);
            object5 = UGCImmVideoSubtitleControlImp.s(uGCImmVideoSubtitleControlImp$checkSubtitle$1$1.this$0);
            if (object5 != null && (object5 = ((a)object5).d()) != null) {
                ((b0)object5).q(object6);
            }
            object5 = uGCImmVideoSubtitleControlImp$checkSubtitle$1$1.this$0;
            object2 = uGCImmVideoSubtitleControlImp$checkSubtitle$1$1.$history;
            if (object2 != null) {
                object2 = ((UGCVideoDetailPlayBean)object2).getSubtitleSelectId();
            } else {
                n10 = 0;
                object2 = null;
            }
            UGCImmVideoSubtitleControlImp.t((UGCImmVideoSubtitleControlImp)object5, (List)object6, (String)object2);
        }
        if ((n8 = (int)(((m)(object6 = m.a)).e() ? 1 : 0)) != 0) {
            Object object7;
            object6 = UGCImmVideoSubtitleControlImp.o(uGCImmVideoSubtitleControlImp$checkSubtitle$1$1.this$0);
            if (object6 == null || (object6 = ((UGCVideoPlayStream)object6).getUrl()) == null) {
                object6 = "";
            }
            object2 = object6;
            object6 = UGCImmVideoSubtitleControlImp.o(uGCImmVideoSubtitleControlImp$checkSubtitle$1$1.this$0);
            object4 = object6 != null ? (object6 = ((UGCVideoPlayStream)object6).getId()) : null;
            object6 = UGCImmVideoSubtitleControlImp.r(uGCImmVideoSubtitleControlImp$checkSubtitle$1$1.this$0);
            object3 = object6 != null && (object6 = ((UGCImmVideo)object6).getUgcVideo()) != null && (object6 = ((UGCVideo)object6).getBelongToCollection()) != null ? (object6 = ((UGCVideoBelongToCollection)object6).getCollectionName()) : null;
            object6 = UGCImmVideoSubtitleControlImp.o(uGCImmVideoSubtitleControlImp$checkSubtitle$1$1.this$0);
            Object object8 = object6 != null && (object6 = ((UGCVideoPlayStream)object6).getSize()) != null ? (object6 = StringsKt.x((String)object6)) : null;
            object6 = UGCImmVideoSubtitleControlImp.r(uGCImmVideoSubtitleControlImp$checkSubtitle$1$1.this$0);
            Object object9 = object6 != null && (object6 = ((UGCImmVideo)object6).getUgcVideo()) != null && (object6 = ((UGCVideo)object6).getBelongToCollection()) != null ? (object6 = ((UGCVideoBelongToCollection)object6).getCollectionName()) : null;
            String string2 = UGCImmVideoSubtitleControlImp.n(uGCImmVideoSubtitleControlImp$checkSubtitle$1$1.this$0);
            object6 = UGCImmVideoSubtitleControlImp.o(uGCImmVideoSubtitleControlImp$checkSubtitle$1$1.this$0);
            Object object10 = object6 != null ? (object6 = ((UGCVideoPlayStream)object6).getIdType()) : null;
            object6 = UGCImmVideoSubtitleControlImp.r(uGCImmVideoSubtitleControlImp$checkSubtitle$1$1.this$0);
            Object object11 = object6 != null && (object6 = ((UGCImmVideo)object6).getUgcVideo()) != null ? (object6 = ((UGCVideo)object6).getUgcVideoId()) : null;
            object6 = UGCImmVideoSubtitleControlImp.r(uGCImmVideoSubtitleControlImp$checkSubtitle$1$1.this$0);
            if (object6 != null && (object6 = ((UGCImmVideo)object6).getUgcVideo()) != null) {
                n8 = ((UGCVideo)object6).videoUGCPosition();
                object7 = object6 = Boxing.d(n8);
            } else {
                object7 = null;
            }
            object6 = UGCImmVideoSubtitleControlImp.r(uGCImmVideoSubtitleControlImp$checkSubtitle$1$1.this$0);
            Object object12 = object6 != null && (object6 = ((UGCImmVideo)object6).getUgcVideo()) != null && (object6 = ((UGCVideo)object6).getBelongToCollection()) != null ? (object6 = ((UGCVideoBelongToCollection)object6).getCollectionId()) : null;
            object6 = UGCImmVideoSubtitleControlImp.r(uGCImmVideoSubtitleControlImp$checkSubtitle$1$1.this$0);
            Object object13 = object6 != null && (object6 = ((UGCImmVideo)object6).getUgcVideo()) != null ? (object6 = ((UGCVideo)object6).getTitle()) : null;
            object6 = UGCImmVideoSubtitleControlImp.r(uGCImmVideoSubtitleControlImp$checkSubtitle$1$1.this$0);
            Object object14 = object6 != null && (object6 = ((UGCImmVideo)object6).getUgcVideo()) != null && (object6 = ((UGCVideo)object6).getBelongToCollection()) != null ? (object6 = ((UGCVideoBelongToCollection)object6).getCollectionName()) : null;
            object6 = UGCImmVideoSubtitleControlImp.r(uGCImmVideoSubtitleControlImp$checkSubtitle$1$1.this$0);
            Object object15 = object6 != null && (object6 = ((UGCImmVideo)object6).getUgcVideo()) != null ? (object6 = ((UGCVideo)object6).getCategory()) : null;
            object6 = UGCImmVideoSubtitleControlImp.r(uGCImmVideoSubtitleControlImp$checkSubtitle$1$1.this$0);
            Object object16 = object6 != null && (object6 = ((UGCImmVideo)object6).getUgcVideo()) != null ? (object6 = ((UGCVideo)object6).getOps()) : null;
            object5 = object6;
            char c9 = (char)-32;
            long l8 = 0L;
            long l9 = 0L;
            long l10 = 0L;
            long l11 = 0L;
            long l12 = 0L;
            long l13 = 0L;
            long l14 = 0L;
            int n11 = -1477181472;
            int n12 = 0x3FDFFFFF;
            String string3 = "";
            String string4 = "";
            object6 = new DownloadBean((String)object2, (String)object4, (String)object3, string3, (Long)object8, null, null, null, null, null, l8, 0, 0, 0, l9, l10, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, string4, string2, null, (String)object9, l11, 0, 0, null, null, l12, null, null, l13, 0, l14, null, 0, null, null, false, false, 0, null, null, null, null, (String)object16, null, null, null, null, null, null, null, null, (String)object10, (String)object12, (String)object11, (String)object13, (String)object14, (Integer)object7, (String)object15, null, null, null, null, null, null, null, null, false, null, null, n11, n12, c9, null);
            object5 = b.a.b();
            b$b.a((b)object5, (DownloadBean)object6, null, n9, null);
        }
        return Unit.a;
    }
}

