/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadBean$a;
import com.transsion.moviedetailapi.DownloadItem;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.moviedetailapi.bean.SubtitleItem;
import com.transsion.moviedetailapi.bean.SubtitleItem$a;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.bean.DownloadUrlBean;
import com.transsnet.downloader.fragment.DownloadBottomAnalyzeFragment;
import com.transsnet.downloader.fragment.w;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.manager.StartDownloadHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;
import uh.b;
import uh.b$a;

final class DownloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadItem $item;
    final /* synthetic */ Ref$IntRef $totalEpisode;
    final /* synthetic */ DownloadUrlBean $urlBean;
    int label;
    final /* synthetic */ DownloadBottomAnalyzeFragment this$0;

    DownloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2(DownloadItem downloadItem, DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment, Ref$IntRef ref$IntRef, DownloadUrlBean downloadUrlBean, Continuation continuation) {
        this.$item = downloadItem;
        this.this$0 = downloadBottomAnalyzeFragment;
        this.$totalEpisode = ref$IntRef;
        this.$urlBean = downloadUrlBean;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a() {
        return DownloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.d();
    }

    private static final Unit d() {
        b$a b$a = b.a;
        int n8 = R$string.already_in_downloads;
        b$a.d(n8);
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadItem downloadItem = this.$item;
        DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment = this.this$0;
        Ref$IntRef ref$IntRef = this.$totalEpisode;
        DownloadUrlBean downloadUrlBean = this.$urlBean;
        object = new DownloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2(downloadItem, downloadBottomAnalyzeFragment, ref$IntRef, downloadUrlBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        boolean bl;
        long l8;
        int n8;
        Object object2;
        Object object3;
        Object object4;
        DownloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2 downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2 = this;
        Object object5 = null;
        int n9 = 1;
        Object object6 = IntrinsicsKt.f();
        int n10 = this.label;
        String string2 = "";
        String string3 = null;
        if (n10 != 0) {
            if (n10 != n9) {
                object5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object5;
            }
            ResultKt.b(object);
            object4 = object;
        } else {
            ResultKt.b(object);
            object4 = DownloadEsHelper.m.a();
            object3 = this.$item;
            if ((object3 == null || (object3 = ((DownloadItem)object3).getResourceId()) == null) && (object3 = (object3 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.$item) != null ? ((DownloadItem)object3).getUrl() : null) == null) {
                object3 = string2;
            }
            downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.label = n9;
            if ((object4 = ((DownloadEsHelper)object4).p((String)object3, downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2)) == object6) {
                return object6;
            }
        }
        object4 = (DownloadBean)object4;
        if (object4 != null) {
            object3 = a.a;
            int n11 = 4;
            Object var12_13 = null;
            String string4 = "downloadAna";
            String string5 = "url start download, is downloading";
            Object var15_19 = null;
            a$a.f((a$a)object3, string4, string5, false, n11, null);
            object5 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0;
            w w8 = new w();
            ((DownloadBottomAnalyzeFragment)object5).Q0(w8);
            object5 = Unit.a;
            return Unit.a;
        }
        object6 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0;
        object3 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.$item;
        Object object7 = object3 != null && (object3 = ((DownloadItem)object3).getUrl()) != null ? object3 : string2;
        object3 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.$item;
        Object object8 = object3 != null && (object3 = ((DownloadItem)object3).getResourceId()) != null ? object3 : string2;
        object3 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.$item;
        Object object9 = object3 != null && (object3 = ((DownloadItem)object3).getName()) != null ? object3 : string2;
        object3 = DownloadBottomAnalyzeFragment.C0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0);
        if (object3 != null && (object3 = ((Subject)object3).getCover()) != null) {
            object2 = object3 = ((Cover)object3).getUrl();
        } else {
            n8 = 0;
            object2 = null;
        }
        object3 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.$item;
        Object object10 = object3 != null ? (object3 = ((DownloadItem)object3).getSize()) : null;
        char c9 = (char)-1;
        String string6 = null;
        int n12 = 0;
        long l9 = 0L;
        long l10 = 0L;
        long l11 = 0L;
        long l12 = 0L;
        long l13 = 0L;
        long l14 = 0L;
        long l15 = 0L;
        int n13 = -32;
        int n14 = -1;
        object3 = object4;
        object4 = new DownloadBean((String)object7, (String)object8, (String)object9, (String)object2, (Long)object10, null, null, null, null, null, l9, 0, 0, 0, l10, l11, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l12, 0, 0, null, null, l13, null, null, l14, 0, l15, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n13, n14, c9, null);
        DownloadBottomAnalyzeFragment.F0((DownloadBottomAnalyzeFragment)object6, (DownloadBean)object4);
        object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0);
        if (object6 != null) {
            object4 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.$item;
            if (object4 == null || (object4 = ((DownloadItem)object4).getUploadBy()) == null) {
                object4 = string2;
            }
            ((DownloadBean)object6).setUploadBy((String)object4);
            object6 = Unit.a;
        }
        if ((object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0)) != null) {
            object4 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.$item;
            if (object4 == null || (object4 = ((DownloadItem)object4).getSourceUrl()) == null) {
                object4 = string2;
            }
            ((DownloadBean)object6).setSourceUrl((String)object4);
            object6 = Unit.a;
        }
        if ((object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0)) != null) {
            object4 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.$item;
            if (object4 != null) {
                object4 = ((DownloadItem)object4).getPostId();
            } else {
                n10 = 0;
                object4 = null;
            }
            ((DownloadBean)object6).setPostId((String)object4);
            object6 = Unit.a;
        }
        if ((object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0)) != null) {
            object4 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.$item;
            if (object4 != null && (object4 = ((DownloadItem)object4).getEpse()) != null) {
                n10 = (Integer)object4;
            } else {
                n10 = 0;
                object4 = null;
            }
            ((DownloadBean)object6).setEpse(n10);
            object6 = Unit.a;
        }
        if ((object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0)) != null) {
            object4 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.$item;
            if (object4 != null) {
                n10 = ((DownloadItem)object4).getEp();
            } else {
                n10 = 0;
                object4 = null;
            }
            ((DownloadBean)object6).setEp(n10);
            object6 = Unit.a;
        }
        if ((object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0)) != null) {
            object4 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.$item;
            if (object4 != null) {
                n10 = ((DownloadItem)object4).getSe();
            } else {
                n10 = 0;
                object4 = null;
            }
            ((DownloadBean)object6).setSe(n10);
            object6 = Unit.a;
        }
        if ((object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0)) != null) {
            object4 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.$item;
            if (object4 != null && (object4 = ((DownloadItem)object4).getResolution()) != null) {
                n10 = (Integer)object4;
            } else {
                n10 = 0;
                object4 = null;
            }
            ((DownloadBean)object6).setResolution(n10);
            object6 = Unit.a;
        }
        if ((object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0)) != null) {
            object4 = DownloadBottomAnalyzeFragment.C0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0);
            if (object4 != null) {
                object4 = ((Subject)object4).getSubjectId();
            } else {
                n10 = 0;
                object4 = null;
            }
            ((DownloadBean)object6).setSubjectId((String)object4);
            object6 = Unit.a;
        }
        if ((object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0)) != null) {
            object4 = DownloadBean.Companion;
            object3 = DownloadBottomAnalyzeFragment.C0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0);
            object3 = object3 != null ? ((Subject)object3).getSubjectType() : null;
            n10 = ((DownloadBean$a)object4).c((Integer)object3);
            ((DownloadBean)object6).setType(n10);
            object6 = Unit.a;
        }
        if ((object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0)) != null) {
            object4 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.$totalEpisode;
            n10 = ((Ref$IntRef)object4).element;
            ((DownloadBean)object6).setTotalEpisode(n10);
            object6 = Unit.a;
        }
        if ((object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0)) != null) {
            l8 = System.currentTimeMillis();
            ((DownloadBean)object6).setCreateAt(l8);
            object6 = Unit.a;
        }
        if ((object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0)) != null) {
            l8 = System.currentTimeMillis();
            object4 = Boxing.e(l8);
            ((DownloadBean)object6).setUpdateTimeStamp((Long)object4);
            object6 = Unit.a;
        }
        if ((object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0)) != null) {
            object4 = DownloadBottomAnalyzeFragment.C0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0);
            if (object4 != null) {
                object4 = ((Subject)object4).getTitle();
            } else {
                n10 = 0;
                object4 = null;
            }
            if (object4 != null && (n10 = object4.length()) != 0) {
                object4 = DownloadBottomAnalyzeFragment.C0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0);
                if (object4 != null) {
                    object4 = ((Subject)object4).getTitle();
                } else {
                    n10 = 0;
                    object4 = null;
                }
            } else {
                object4 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.$urlBean.getName();
            }
            ((DownloadBean)object6).setSubjectName((String)object4);
            object6 = Unit.a;
        }
        object6 = new ArrayList();
        object4 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.$item;
        if (object4 != null && (object4 = ((DownloadItem)object4).getExtSubtitle()) != null) {
            boolean bl2;
            object4 = (Iterable)object4;
            object3 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.$item;
            object4 = object4.iterator();
            while (bl2 = object4.hasNext()) {
                object9 = object7 = object4.next();
                object9 = (SubtitleItem)object7;
                object8 = SubtitleItem.Companion;
                object7 = ((DownloadItem)object3).getPostId();
                object2 = object7 == null && (object7 = ((DownloadItem)object3).getResourceId()) == null ? string2 : object7;
                n12 = 28;
                object10 = null;
                string6 = null;
                object7 = SubtitleItem$a.b((SubtitleItem$a)object8, (SubtitleItem)object9, (String)object2, null, 0, 0, n12, null);
                object6.add(object7);
            }
            object4 = Unit.a;
        }
        if ((object4 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0)) != null && (object4 = ((DownloadBean)object4).getSubtitleList()) != null) {
            bl = object4.addAll(object6);
            Boxing.a(bl);
        }
        if ((object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0)) != null) {
            object4 = DownloadBottomAnalyzeFragment.A0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0);
            ((DownloadBean)object6).setPageFrom((String)object4);
            object6 = Unit.a;
        }
        if ((object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0)) != null) {
            object4 = DownloadBottomAnalyzeFragment.x0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0);
            ((DownloadBean)object6).setLastPageFrom((String)object4);
            object6 = Unit.a;
        }
        if ((object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0)) != null) {
            object4 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0;
            DownloadBottomAnalyzeFragment.G0((DownloadBottomAnalyzeFragment)object4, (DownloadBean)object6);
            object6 = Unit.a;
        }
        if ((object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0)) != null) {
            object4 = DownloadBottomAnalyzeFragment.z0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0);
            ((DownloadBean)object6).setOps((String)object4);
            object6 = Unit.a;
        }
        object3 = a.a;
        object6 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.$item;
        if (object6 != null) {
            object6 = ((DownloadItem)object6).getName();
        } else {
            bl = false;
            object6 = null;
        }
        object4 = new StringBuilder();
        string2 = "url start download, name = ";
        ((StringBuilder)object4).append(string2);
        ((StringBuilder)object4).append((String)object6);
        object8 = ((StringBuilder)object4).toString();
        n8 = 4;
        object10 = null;
        object7 = "downloadAna";
        object9 = null;
        a$a.f((a$a)object3, (String)object7, (String)object8, false, n8, null);
        string6 = UUID.randomUUID().toString();
        Intrinsics.g(string6, "toString(...)");
        object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0);
        if (object6 != null) {
            ((DownloadBean)object6).setTaskId(string6);
            object6 = Unit.a;
        }
        if ((object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0)) != null) {
            object4 = DownloadBottomAnalyzeFragment.C0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0);
            if (object4 != null) {
                long l16 = ((Subject)object4).getResourceAboutDuration();
                object4 = Boxing.e(l16);
            } else {
                n10 = 0;
                object4 = null;
            }
            ((DownloadBean)object6).setDuration((Long)object4);
            object6 = Unit.a;
        }
        object3 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0;
        object7 = DownloadBottomAnalyzeFragment.A0((DownloadBottomAnalyzeFragment)object3);
        object8 = DownloadBottomAnalyzeFragment.x0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0);
        object6 = DownloadBottomAnalyzeFragment.C0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0);
        object9 = object6 != null ? (object6 = ((Subject)object6).getSubjectId()) : null;
        object6 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.$item;
        if (object6 != null) {
            object2 = object6 = ((DownloadItem)object6).getPostId();
        } else {
            n8 = 0;
            object2 = null;
        }
        object10 = DownloadBottomAnalyzeFragment.z0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0);
        object6 = downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.$item;
        if (object6 != null) {
            string3 = ((DownloadItem)object6).getResourceId();
        }
        DownloadBottomAnalyzeFragment.s0((DownloadBottomAnalyzeFragment)object3, (String)object7, (String)object8, (String)object9, (String)object2, (String)object10, string3, string6);
        object6 = DownloadBottomAnalyzeFragment.v0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0);
        object4 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0);
        Intrinsics.e(object4);
        object6.p((DownloadBean)object4);
        object6 = DownloadBottomAnalyzeFragment.u0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0);
        if (object6 == null) return Unit.a;
        object4 = DownloadBottomAnalyzeFragment.B0(downloadBottomAnalyzeFragment$onGetUrlDownloadConfig$2.this$0);
        Object[] objectArray = new DownloadBean[n9];
        objectArray[0] = object6;
        object5 = CollectionsKt.h(objectArray);
        ((StartDownloadHelper)object4).f((List)object5);
        object5 = Unit.a;
        return Unit.a;
    }
}

