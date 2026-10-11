/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.DownloadItem;
import com.transsion.shorttv.bean.DownloadListBean;
import com.transsion.shorttv.bean.Media;
import com.transsion.shorttv.bean.Pager;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.ShortTvInfoEpisodeList;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.bean.Video;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import os.a;

final class ShortTvDownloadViewModel$getEpisodeList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $endPosition;
    final /* synthetic */ int $startPosition;
    final /* synthetic */ String $subjectId;
    int label;
    final /* synthetic */ ShortTvDownloadViewModel this$0;

    ShortTvDownloadViewModel$getEpisodeList$1(ShortTvDownloadViewModel shortTvDownloadViewModel, String string2, int n8, int n9, Continuation continuation) {
        this.this$0 = shortTvDownloadViewModel;
        this.$subjectId = string2;
        this.$startPosition = n8;
        this.$endPosition = n9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvDownloadViewModel shortTvDownloadViewModel = this.this$0;
        String string2 = this.$subjectId;
        int n8 = this.$startPosition;
        int n9 = this.$endPosition;
        object = new ShortTvDownloadViewModel$getEpisodeList$1(shortTvDownloadViewModel, string2, n8, n9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvDownloadViewModel$getEpisodeList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvDownloadViewModel$getEpisodeList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        Object object4;
        String string2;
        Object object5;
        int n8;
        int n9;
        Integer n10;
        int n11;
        int n12;
        Object object6;
        Object object7;
        int n13;
        Object object8;
        Object object9;
        Object object10;
        ArrayList<Object> arrayList;
        Serializable serializable;
        int n14;
        Object object11;
        int n15;
        int n16;
        int n17;
        Object object12;
        Object object13;
        int n18;
        int n19;
        Object object14;
        Object object15;
        ShortTVFavInfo shortTVFavInfo;
        int n20;
        ShortTvDownloadViewModel$getEpisodeList$1 shortTvDownloadViewModel$getEpisodeList$1;
        block31: {
            int n21;
            block30: {
                block29: {
                    shortTvDownloadViewModel$getEpisodeList$1 = this;
                    Object object16 = IntrinsicsKt.f();
                    n21 = this.label;
                    n20 = 1;
                    shortTVFavInfo = null;
                    if (n21 != 0) {
                        if (n21 != n20) {
                            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw illegalStateException;
                        }
                        ResultKt.b(object);
                        object15 = object;
                        break block29;
                    }
                    ResultKt.b(object);
                    object14 = lg.a.a;
                    n19 = 4;
                    n18 = 0;
                    object13 = "ShortTvDownload";
                    object12 = "getShortTvEpisodeList---start";
                    n17 = 0;
                    a$a.f((a$a)object14, (String)object13, (String)object12, false, n19, null);
                    try {
                        object15 = this.this$0;
                        object15 = ShortTvDownloadViewModel.e((ShortTvDownloadViewModel)object15);
                        object14 = this.$subjectId;
                        n16 = this.$startPosition;
                        n15 = this.$endPosition;
                        this.label = n20;
                        n19 = 0;
                        n18 = 24;
                        object11 = object14;
                        n14 = n16;
                        n16 = n15;
                        n15 = 0;
                        object12 = null;
                        n17 = 0;
                        serializable = this;
                        object15 = os.a$a.c((a)object15, (String)object14, n14, n16, 0, null, this, n18, null);
                        if (object15 != object16) break block29;
                        return object16;
                    }
                    catch (Exception exception) {}
                }
                object15 = (BaseDto)object15;
                object11 = ((BaseDto)object15).getCode();
                object14 = "0";
                n20 = Intrinsics.c(object11, object14) ? 1 : 0;
                if (n20 == 0) break block30;
                object15 = ((BaseDto)object15).getData();
                object15 = (ShortTvInfoEpisodeList)object15;
                break block31;
            }
            n21 = 0;
            object15 = null;
        }
        if (object15 != null) {
            n20 = shortTvDownloadViewModel$getEpisodeList$1.$startPosition;
            ((ShortTvInfoEpisodeList)object15).setStartPosition(n20);
        }
        if (object15 != null) {
            n20 = shortTvDownloadViewModel$getEpisodeList$1.$endPosition;
            ((ShortTvInfoEpisodeList)object15).setEndPosition(n20);
        }
        object14 = lg.a.a;
        if (object15 != null && (object11 = ((ShortTvInfoEpisodeList)object15).getItems()) != null) {
            n20 = object11.size();
            object11 = Boxing.d(n20);
        } else {
            n20 = 0;
            object11 = null;
        }
        object13 = new StringBuilder();
        ((StringBuilder)object13).append("getShortTvEpisodeList---end, size= ");
        ((StringBuilder)object13).append(object11);
        object12 = ((StringBuilder)object13).toString();
        n19 = 4;
        n18 = 0;
        object13 = "ShortTvDownload";
        n17 = 0;
        a$a.f((a$a)object14, (String)object13, (String)object12, false, n19, null);
        if (object15 != null && (object11 = ((ShortTvInfoEpisodeList)object15).getItems()) != null) {
            arrayList = new ArrayList<Object>();
            object11 = ((Iterable)object11).iterator();
        } else {
            shortTvDownloadViewModel$getEpisodeList$1.this$0.l().n(null);
            return Unit.a;
        }
        while ((n14 = (int)(object11.hasNext() ? 1 : 0)) != 0) {
            Object object17;
            object14 = (ShortTVItem)object11.next();
            object10 = ((ShortTVItem)object14).getId();
            object12 = ((ShortTvInfoEpisodeList)object15).getInfo();
            if (object12 == null || (object12 = ((Subject)object12).getTitle()) == null) {
                object12 = "";
            }
            n17 = ((ShortTVItem)object14).getEp();
            serializable = new StringBuilder();
            ((StringBuilder)serializable).append((String)object12);
            ((StringBuilder)serializable).append(" EP");
            ((StringBuilder)serializable).append(n17);
            object9 = ((StringBuilder)serializable).toString();
            object12 = ((ShortTVItem)object14).getVideo();
            object8 = object12 != null && (object12 = ((Media)object12).getVideoAddress()) != null ? (object12 = ((Video)object12).getUrl()) : null;
            object12 = ((ShortTVItem)object14).getVideo();
            if (object12 != null && (object12 = ((Media)object12).getVideoAddress()) != null && (object12 = ((Video)object12).getSize()) != null) {
                n15 = (Integer)object12;
                long l8 = n15;
                object17 = object12 = Boxing.e(l8);
            } else {
                n13 = 0;
                object17 = null;
            }
            object7 = ((ShortTVItem)object14).getId();
            object6 = Boxing.d(((ShortTVItem)object14).getSe());
            n12 = ((ShortTVItem)object14).getSe();
            n11 = ((ShortTVItem)object14).getEp();
            n15 = 0;
            object12 = null;
            n10 = Boxing.d(0);
            n9 = 1024;
            n8 = 2;
            object5 = "";
            string2 = "";
            object4 = object13;
            object13 = new DownloadItem((String)object10, (String)object9, (String)object8, n8, (Long)object17, (String)object5, (String)object7, (Integer)object6, n12, n11, 0, string2, null, n10, null, n9, null);
            ((DownloadItem)object13).setEpisodeItem((ShortTVItem)object14);
            arrayList.add(object13);
        }
        object4 = ((ShortTvInfoEpisodeList)object15).getPager();
        object11 = ((ShortTvInfoEpisodeList)object15).getInfo();
        object10 = object11 != null ? (object11 = ((Subject)object11).getCover()) : null;
        object11 = ((ShortTvInfoEpisodeList)object15).getInfo();
        object9 = object11 != null ? (object11 = ((Subject)object11).getSubjectId()) : null;
        object11 = ((ShortTvInfoEpisodeList)object15).getInfo();
        if (object11 != null) {
            object3 = object11 = ((Subject)object11).getTitle();
        } else {
            n8 = 0;
            object3 = null;
        }
        object11 = ((ShortTvInfoEpisodeList)object15).getInfo();
        n20 = object11 != null && (object11 = ((Subject)object11).getSubjectType()) != null ? (Integer)object11 : 7;
        n13 = n20;
        object11 = ((ShortTvInfoEpisodeList)object15).getInfo();
        object5 = object11 != null ? (object11 = ((Subject)object11).getTitle()) : null;
        object11 = ((ShortTvInfoEpisodeList)object15).getInfo();
        if (object11 != null) {
            object2 = object11 = ((Subject)object11).getDescription();
        } else {
            n11 = 0;
            object2 = null;
        }
        object11 = ((ShortTvInfoEpisodeList)object15).getInfo();
        if (object11 != null) {
            n20 = ((Subject)object11).getTotalEpisode();
            object6 = object11 = Boxing.d(n20);
        } else {
            object6 = null;
        }
        object7 = Boxing.d(shortTvDownloadViewModel$getEpisodeList$1.$startPosition);
        int n22 = 2094080;
        object8 = null;
        n12 = 0;
        string2 = null;
        n10 = null;
        n9 = 0;
        object11 = new DownloadListBean(arrayList, (Pager)object4, (Cover)object10, (String)object9, null, (String)object3, n13, (String)object5, (Integer)object7, (Integer)object6, null, (String)object2, null, null, null, null, null, null, false, 0, 0, n22, null);
        n14 = shortTvDownloadViewModel$getEpisodeList$1.$startPosition;
        n16 = shortTvDownloadViewModel$getEpisodeList$1.$endPosition;
        ((DownloadListBean)object11).setStartPosition(n14);
        ((DownloadListBean)object11).setEndPosition(n16);
        object14 = ((ShortTvInfoEpisodeList)object15).getInfo();
        if (object14 != null) {
            object14 = ((Subject)object14).getGenre();
        } else {
            n14 = 0;
            object14 = null;
        }
        ((DownloadListBean)object11).setGenre((String)object14);
        object14 = ((ShortTvInfoEpisodeList)object15).getInfo();
        if (object14 != null && (object14 = ((Subject)object14).getTags()) != null) {
            object14 = CollectionsKt.U0((Collection)object14);
        } else {
            n14 = 0;
            object14 = null;
        }
        ((DownloadListBean)object11).setTags((List)object14);
        object14 = ((ShortTvInfoEpisodeList)object15).getInfo();
        if (object14 != null) {
            object14 = ((Subject)object14).getReleaseDate();
        } else {
            n14 = 0;
            object14 = null;
        }
        ((DownloadListBean)object11).setReleaseDate((String)object14);
        object15 = ((ShortTvInfoEpisodeList)object15).getInfo();
        if (object15 != null) {
            shortTVFavInfo = ((Subject)object15).getShortTVFavInfo();
        }
        ((DownloadListBean)object11).setShortTVFavInfo(shortTVFavInfo);
        shortTvDownloadViewModel$getEpisodeList$1.this$0.l().n(object11);
        return Unit.a;
    }
}

