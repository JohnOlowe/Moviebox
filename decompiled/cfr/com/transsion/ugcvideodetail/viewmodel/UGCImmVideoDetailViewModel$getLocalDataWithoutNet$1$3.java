/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideoContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3$emit$$inlined$compareBy$1;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3$emit$$inlined$thenBy$1;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3$emit$$inlined$thenBy$2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3
implements c {
    final /* synthetic */ UGCImmVideoDetailViewModel a;
    final /* synthetic */ Ref$ObjectRef b;

    UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, Ref$ObjectRef ref$ObjectRef) {
        this.a = uGCImmVideoDetailViewModel;
        this.b = ref$ObjectRef;
    }

    public final Object a(Triple triple, Continuation continuation) {
        int n8;
        UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3 uGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3 = this;
        boolean bl = true;
        if (triple == null) {
            return Unit.a;
        }
        Object object = (String)triple.component1();
        Object object2 = (UGCVideoDetailPlayBean)triple.component2();
        Object object3 = (List)triple.component3();
        Object object4 = object3;
        object4 = (Collection)object3;
        if (object4 != null && (n8 = object4.isEmpty()) == 0) {
            int n9;
            Object object5;
            Object object6;
            Object object7;
            Object object8;
            Object object9;
            String string2;
            String string3;
            Object object10;
            Object object11;
            int n10;
            Object object12;
            Object object13;
            Object object14;
            boolean bl2;
            Object object15;
            int n11;
            int n12;
            Object object16;
            block30: {
                int n13;
                block29: {
                    object3 = (Iterable)object3;
                    object4 = new UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3$emit$$inlined$compareBy$1();
                    object16 = new UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3$emit$$inlined$thenBy$1((Comparator)object4);
                    object4 = new UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3$emit$$inlined$thenBy$2((Comparator)object16);
                    object3 = CollectionsKt.I0((Iterable)object3, (Comparator)object4);
                    n8 = object3.size();
                    n12 = 10;
                    n11 = CollectionsKt.v(object3, n12);
                    object16 = new ArrayList(n11);
                    object15 = object3.iterator();
                    while (true) {
                        UGCVideoCreator uGCVideoCreator;
                        Object object17;
                        Object object18;
                        Object object19;
                        int n14;
                        bl2 = object15.hasNext();
                        int n15 = 0;
                        Object object20 = null;
                        if (!bl2) break;
                        object14 = (DownloadBean)object15.next();
                        object13 = ((DownloadBean)object14).getCover();
                        if (object13 != null && (object12 = (n10 = object13.length()) > 0 ? object13 : null) != null) {
                            n14 = 471;
                            object11 = null;
                            object10 = null;
                            string3 = null;
                            string2 = null;
                            object9 = null;
                            object8 = null;
                            object19 = null;
                            object7 = object13;
                            object6 = object12;
                            object18 = object13 = new Cover(null, null, null, (String)object12, null, (String)object12, null, null, null, n14, null);
                        } else {
                            object18 = null;
                        }
                        object13 = ((DownloadBean)object14).getUgcVideoCollectionId();
                        object5 = object13 == null ? object : object13;
                        object7 = ((DownloadBean)object14).getUgcVideoCollectionName();
                        object11 = Boxing.d(n8);
                        object13 = ((DownloadBean)object14).getUgcVideoPosition();
                        n13 = object13 != null ? ((Integer)object13).intValue() : ((DownloadBean)object14).videoUGCPosition();
                        object10 = Boxing.d(n13);
                        int n16 = 16;
                        string2 = null;
                        string3 = null;
                        object13 = object12;
                        object12 = new UGCVideoBelongToCollection((String)object5, (String)object7, (Integer)object11, (Integer)object10, null, n16, null);
                        object8 = object2 != null ? (object13 = ((UGCVideoDetailPlayBean)object2).getUid()) : null;
                        object19 = object2 != null ? (object13 = ((UGCVideoDetailPlayBean)object2).getUserName()) : null;
                        if (object2 != null) {
                            object17 = object13 = ((UGCVideoDetailPlayBean)object2).getUserAvatar();
                        } else {
                            n14 = 0;
                            object17 = null;
                        }
                        int n17 = 8;
                        Object object21 = null;
                        object9 = uGCVideoCreator;
                        uGCVideoCreator = new UGCVideoCreator((String)object8, (String)object19, (String)object17, null, n17, null);
                        object13 = ((DownloadBean)object14).getUgcVideoId();
                        if (object13 == null) {
                            object13 = ((DownloadBean)object14).getResourceId();
                        }
                        object21 = object13;
                        object13 = ((DownloadBean)object14).getUgcVideoName();
                        if (object13 == null) {
                            object13 = ((DownloadBean)object14).getName();
                        }
                        Object object22 = object13;
                        if (object2 != null) {
                            object20 = ((UGCVideoDetailPlayBean)object2).getDescription();
                        }
                        Long l8 = ((DownloadBean)object14).getDuration();
                        String string4 = ((DownloadBean)object14).getUgcVideoType();
                        String string5 = ((DownloadBean)object14).getOps();
                        String string6 = ((DownloadBean)object14).getSubjectId();
                        String string7 = ((DownloadBean)object14).getUgcVideoEpTitle();
                        int n18 = 536225640;
                        object14 = new UGCVideo((String)object21, (String)object22, (String)object20, null, (Cover)object18, null, null, l8, null, null, null, string4, uGCVideoCreator, null, (UGCVideoBelongToCollection)object12, string5, string6, null, null, string7, null, null, null, 0, false, null, null, null, null, n18, null);
                        object20 = ((UGCVideoBelongToCollection)object12).getPosition();
                        n15 = object20 != null ? (Integer)object20 : -1;
                        ((UGCVideo)object14).setPlayListPosition(n15);
                        object16.add(object14);
                    }
                    object2 = CollectionsKt.U0(object16);
                    object16 = uGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3.b;
                    object3 = object3.iterator();
                    while ((n11 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                        object14 = object15 = object3.next();
                        object14 = (DownloadBean)object15;
                        object13 = ((DownloadBean)object14).getUgcVideoId();
                        n13 = Intrinsics.c(object13, object5 = ((Ref$ObjectRef)object16).element);
                        if (n13 == 0 && !(bl2 = Intrinsics.c(object14 = ((DownloadBean)object14).getResourceId(), object13 = ((Ref$ObjectRef)object16).element))) continue;
                        break block29;
                    }
                    n11 = 0;
                    object15 = null;
                }
                object15 = (DownloadBean)object15;
                object3 = object2;
                object3 = (Iterable)object2;
                object16 = uGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3.b;
                object14 = object3.iterator();
                while ((n13 = (int)(object14.hasNext() ? 1 : 0)) != 0) {
                    object5 = object13 = object14.next();
                    object5 = (UGCVideo)object13;
                    object7 = ((UGCVideo)object5).getUgcVideoId();
                    boolean bl3 = Intrinsics.c(object7, object11 = ((Ref$ObjectRef)object16).element);
                    if (!bl3 && !(bl3 = Intrinsics.c(object7 = ((UGCVideo)object5).getUgcVideoId(), object11 = object15 != null ? ((DownloadBean)object15).getUgcVideoId() : null))) {
                        object5 = ((UGCVideo)object5).getUgcVideoId();
                        if (object15 != null) {
                            object7 = ((DownloadBean)object15).getResourceId();
                        } else {
                            bl3 = false;
                            object7 = null;
                        }
                        if ((n10 = (int)(Intrinsics.c(object5, object7) ? 1 : 0)) == 0) continue;
                    }
                    break block30;
                }
                n13 = 0;
                object13 = null;
            }
            if ((object13 = (UGCVideo)object13) == null) {
                object13 = object2 = CollectionsKt.k0((List)object2);
                object13 = (UGCVideo)object2;
            }
            if (object15 != null && (object2 = ((DownloadBean)object15).getPath()) != null && (object10 = (n9 = object2.length()) > 0 ? object2 : null) != null) {
                object16 = ((DownloadBean)object15).getUgcVideoId();
                if (object16 == null) {
                    object16 = ((DownloadBean)object15).getResourceId();
                }
                if ((object5 = ((DownloadBean)object15).getResourceId()) == null) {
                    object5 = "";
                }
                object11 = object5;
                n10 = ((DownloadBean)object15).getResolution();
                string3 = String.valueOf(n10);
                object5 = ((DownloadBean)object15).getSize();
                long l9 = 0L;
                long l10 = object5 != null ? (Long)object5 : l9;
                object12 = String.valueOf(l10);
                object5 = ((DownloadBean)object15).getDuration();
                if (object5 != null) {
                    l9 = (Long)object5;
                }
                string2 = String.valueOf(l9);
                if ((object15 = ((DownloadBean)object15).getSubtitleIdType()) == null) {
                    object15 = "ResourceId";
                }
                object8 = object15;
                object7 = "Mp4";
                object9 = "";
                object5 = object14;
                object6 = object12;
                object12 = "";
                object14 = new UGCVideoPlayStream((String)object7, (String)object11, (String)object10, string3, (String)object6, string2, (String)object12, (String)object9, (String)object15);
                object15 = CollectionsKt.e(object14);
                object2 = new UGCVideoPlayInfo((String)object16, (List)object15, null);
            } else {
                object2 = null;
            }
            if (object13 != null) {
                object16 = UGCImmVideoDetailViewModel.w0(uGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3.a);
                object15 = new UGCImmVideo((UGCVideo)object13, (UGCVideoPlayInfo)object2);
                bl2 = ((UGCVideo)object13).isCollection();
                ((UGCImmVideo)object15).setCollectionList(bl2);
                ((b0)object16).q(object15);
            }
            n12 = CollectionsKt.v((Iterable)object3, n12);
            object16 = new ArrayList(n12);
            object3 = object3.iterator();
            while ((n12 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                UGCVideo uGCVideo = (UGCVideo)object3.next();
                object15 = uGCVideo.getUgcVideoId();
                if (object13 != null) {
                    object14 = ((UGCVideo)object13).getUgcVideoId();
                } else {
                    bl2 = false;
                    object14 = null;
                }
                n11 = Intrinsics.c(object15, object14) ? 1 : 0;
                if (n11 != 0) {
                    object15 = object2;
                } else {
                    n11 = 0;
                    object15 = null;
                }
                object14 = new UGCImmVideo(uGCVideo, (UGCVideoPlayInfo)object15);
                ((UGCImmVideo)object14).setCollectionList(bl);
                object16.add(object14);
            }
            object2 = CollectionsKt.U0((Collection)object16);
            if (object != null) {
                object3 = UGCImmVideoDetailViewModel.x0(uGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3.a);
                object4 = Boxing.d(n8);
                object = TuplesKt.a(object, object4);
                object4 = new Pair[bl];
                n9 = 0;
                object16 = null;
                object4[0] = object;
                object = MapsKt.m(object4);
                ((b0)object3).q(object);
            }
            object = UGCImmVideoDetailViewModel.y0(uGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3.a);
            object3 = new UGCImmVideoContent((List)object2, bl, null);
            ((b0)object).q(object3);
            object13 = lg.a.a;
            int n19 = object2.size();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("getLocalDataWithoutNet size:");
            ((StringBuilder)object3).append(n19);
            object7 = ((StringBuilder)object3).toString();
            a$a.f((a$a)object13, "UGCImmVideoDetailViewModel", (String)object7, false, 4, null);
            uGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3.a.E0((List)object2, bl);
            return Unit.a;
        }
        return Unit.a;
    }
}

