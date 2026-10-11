/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import android.content.Context;
import android.content.res.Resources;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import com.transsnet.downloader.viewmodel.DownloadListManager$getList$1$2;
import com.transsnet.downloader.viewmodel.DownloadListManager$getList$1$5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

final class DownloadListManager$getList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $hide;
    final /* synthetic */ boolean $isCompletedRefresh;
    final /* synthetic */ BiddingNativeManager $wrapNativeManager;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DownloadListManager this$0;

    DownloadListManager$getList$1(boolean bl, DownloadListManager downloadListManager, boolean bl2, BiddingNativeManager biddingNativeManager, Continuation continuation) {
        this.$isCompletedRefresh = bl;
        this.this$0 = downloadListManager;
        this.$hide = bl2;
        this.$wrapNativeManager = biddingNativeManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$isCompletedRefresh;
        DownloadListManager downloadListManager = this.this$0;
        boolean bl2 = this.$hide;
        BiddingNativeManager biddingNativeManager = this.$wrapNativeManager;
        object = new DownloadListManager$getList$1(bl, downloadListManager, bl2, biddingNativeManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadListManager$getList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadListManager$getList$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object iterator) {
        ArrayList<Iterator<Object>> arrayList;
        DownloadListManager$getList$1 downloadListManager$getList$1;
        block27: {
            Object object;
            long l8;
            long l9;
            long l10;
            long l11;
            long l12;
            long l13;
            char c9;
            String string2;
            Object object2;
            int n8;
            int n9;
            long l14;
            Long l15;
            String string3;
            int n10;
            int n11;
            Object object3;
            Object object4;
            Object object5;
            BiddingNativeManager biddingNativeManager;
            int n12;
            int n13;
            Collection<Iterator<Object>> collection;
            Object object6;
            Iterator iterator2;
            List list2;
            Object object7;
            int n14;
            int n15;
            int n16;
            DownloadListManager downloadListManager;
            int n17;
            int n18;
            int n19;
            block28: {
                block29: {
                    block30: {
                        int n20;
                        block31: {
                            block32: {
                                downloadListManager$getList$1 = this;
                                arrayList = IntrinsicsKt.f();
                                n19 = this.label;
                                n18 = 2;
                                n17 = 0;
                                downloadListManager = null;
                                n16 = 3;
                                n15 = 0;
                                n14 = 1;
                                switch (n19) {
                                    default: {
                                        arrayList = new ArrayList<Iterator<Object>>("call to 'resume' before 'invoke' with coroutine");
                                        throw arrayList;
                                    }
                                    case 7: {
                                        arrayList = (List)this.L$0;
                                        ResultKt.b(iterator);
                                        break block27;
                                    }
                                    case 6: {
                                        object7 = (List)this.L$1;
                                        list2 = (List)this.L$0;
                                        ResultKt.b(iterator);
                                        iterator2 = iterator;
                                        break block28;
                                    }
                                    case 5: {
                                        object7 = (List)this.L$1;
                                        list2 = (List)this.L$0;
                                        ResultKt.b(iterator);
                                        break block29;
                                    }
                                    case 4: {
                                        object7 = (List)this.L$0;
                                        ResultKt.b(iterator);
                                        list2 = iterator;
                                        break block30;
                                    }
                                    case 3: {
                                        object7 = (List)this.L$0;
                                        ResultKt.b(iterator);
                                        break block31;
                                    }
                                    case 2: {
                                        ResultKt.b(iterator);
                                        object7 = iterator;
                                        break block32;
                                    }
                                    case 1: {
                                        ResultKt.b(iterator);
                                        break;
                                    }
                                    case 0: {
                                        ResultKt.b(iterator);
                                        n19 = this.$isCompletedRefresh ? 1 : 0;
                                        if (n19 == 0) break;
                                        this.label = n14;
                                        long l16 = 800L;
                                        object7 = u0.a(l16, this);
                                        if (object7 != arrayList) break;
                                        return arrayList;
                                    }
                                }
                                object7 = downloadListManager$getList$1.this$0;
                                boolean bl = downloadListManager$getList$1.$hide;
                                ((DownloadListManager)object7).a0(bl);
                                object7 = downloadListManager$getList$1.this$0;
                                downloadListManager$getList$1.label = n18;
                                object7 = DownloadListManager.k((DownloadListManager)object7, downloadListManager$getList$1);
                                if (object7 == arrayList) {
                                    return arrayList;
                                }
                            }
                            object7 = (List)object7;
                            downloadListManager$getList$1.this$0.G().n(object7);
                            list2 = y0.b();
                            object6 = downloadListManager$getList$1.this$0;
                            iterator2 = new Iterator((DownloadListManager)object6, (List)object7, null);
                            downloadListManager$getList$1.L$0 = object7;
                            downloadListManager$getList$1.label = n16;
                            list2 = i.g((CoroutineContext)((Object)list2), (Function2)((Object)iterator2), downloadListManager$getList$1);
                            if (list2 == arrayList) {
                                return arrayList;
                            }
                        }
                        list2 = DownloadEsHelper.m.a();
                        downloadListManager$getList$1.L$0 = object7;
                        downloadListManager$getList$1.label = n20 = 4;
                        list2 = DownloadEsHelper.B((DownloadEsHelper)((Object)list2), false, downloadListManager$getList$1, n14, null);
                        if (list2 == arrayList) {
                            return arrayList;
                        }
                    }
                    list2 = list2;
                    iterator2 = y0.b();
                    collection = downloadListManager$getList$1.this$0;
                    object6 = new DownloadListManager$getList$1$2((DownloadListManager)((Object)collection), list2, null);
                    downloadListManager$getList$1.L$0 = object7;
                    downloadListManager$getList$1.L$1 = list2;
                    downloadListManager$getList$1.label = n13 = 5;
                    iterator2 = i.g((CoroutineContext)((Object)iterator2), (Function2)object6, downloadListManager$getList$1);
                    if (iterator2 == arrayList) {
                        return arrayList;
                    }
                    List list3 = list2;
                    list2 = object7;
                    object7 = list3;
                }
                iterator2 = downloadListManager$getList$1.this$0;
                downloadListManager$getList$1.L$0 = list2;
                downloadListManager$getList$1.L$1 = object7;
                downloadListManager$getList$1.label = n12 = 6;
                iterator2 = DownloadListManager.j((DownloadListManager)((Object)iterator2), (List)object7, downloadListManager$getList$1);
                if (iterator2 == arrayList) {
                    return arrayList;
                }
            }
            iterator2 = (List)((Object)iterator2);
            object6 = list2;
            object6 = list2;
            n13 = object6.isEmpty();
            if (n13 == 0) {
                collection = downloadListManager$getList$1.this$0;
                biddingNativeManager = downloadListManager$getList$1.$wrapNativeManager;
                DownloadListManager.o((DownloadListManager)((Object)collection), list2, biddingNativeManager);
            } else {
                collection = iterator2;
                collection = (Collection)((Object)iterator2);
                n13 = collection.isEmpty() ? 1 : 0;
                if (n13 == 0) {
                    collection = downloadListManager$getList$1.this$0;
                    biddingNativeManager = downloadListManager$getList$1.$wrapNativeManager;
                    DownloadListManager.o(collection, (List)((Object)iterator2), biddingNativeManager);
                }
            }
            collection = new Collection<Iterator<Object>>();
            n12 = object6.isEmpty() ? 1 : 0;
            int n21 = 11;
            long l17 = 0L;
            String string4 = "getString(...)";
            if (n12 == 0) {
                boolean bl;
                object6 = ((Context)Utils.a()).getResources();
                n18 = R$string.str_downloading_title;
                object4 = object5 = ((Resources)object6).getString(n18);
                Intrinsics.g(object5, string4);
                Iterator iterator3 = object5;
                object3 = Boxing.e(l17);
                n11 = -1;
                n10 = 0;
                string3 = null;
                l15 = null;
                long l18 = 0L;
                long l19 = 0L;
                l14 = 0L;
                long l20 = 0L;
                long l21 = 0L;
                long l22 = 0L;
                long l23 = 0L;
                n9 = -32;
                n8 = -1;
                Object object8 = "title1";
                object2 = "titleRes1";
                string2 = "";
                object5 = new DownloadBean((String)object8, (String)object2, (String)object4, string2, (Long)object3, null, null, null, null, null, l18, 0, 0, 0, l19, l14, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l20, 0, 0, null, null, l21, null, null, l22, 0, l23, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n9, n8, n11, null);
                ((DownloadBean)object5).setStatus(n21);
                ((DownloadBean)object5).setMore(n14 != 0);
                object6 = new Ref$BooleanRef();
                iterator3 = list2.iterator();
                while (bl = iterator3.hasNext()) {
                    object8 = (DownloadBean)iterator3.next();
                    object2 = ((DownloadBean)object8).getAdProvide();
                    if (object2 != null) {
                        ((Ref$BooleanRef)object6).element = n14;
                        object2 = Unit.a;
                    }
                    if ((object8 = ((DownloadBean)object8).getWrapNativeManager()) != null) {
                        ((Ref$BooleanRef)object6).element = n14;
                        object8 = Unit.a;
                    }
                    if ((n15 = (int)(((Ref$BooleanRef)object6).element ? 1 : 0)) != 0) break;
                    n15 = 0;
                }
                n15 = (n15 = (int)(((Ref$BooleanRef)object6).element ? 1 : 0)) != 0 ? list2.size() - n14 : list2.size();
                ((DownloadBean)object5).setCount(n15);
                collection.add((Iterator<Object>)object5);
                n18 = list2.size();
                if (n18 > n16) {
                    n18 = downloadListManager$getList$1.$hide ? 1 : 0;
                    if (n18 != 0) {
                        list2 = list2.subList(0, n16);
                    }
                    list2 = list2;
                    collection.addAll(list2);
                    object5 = ((Context)Utils.a()).getResources();
                    n16 = downloadListManager$getList$1.$hide ? 1 : 0;
                    n16 = n16 != 0 ? com.tn.lib.widget.R$string.player_more : com.tn.lib.widget.R$string.player_hide;
                    object3 = object5 = ((Resources)object5).getString(n16);
                    Intrinsics.g(object5, string4);
                    object2 = object5;
                    l15 = Boxing.e(l17);
                    c9 = (char)-1;
                    l13 = 0L;
                    l14 = 0L;
                    l12 = 0L;
                    l11 = 0L;
                    l10 = 0L;
                    l9 = 0L;
                    l8 = 0L;
                    n9 = 0;
                    n8 = 0;
                    n11 = -32;
                    n10 = -1;
                    object4 = "title1";
                    string2 = "titleRes3";
                    string3 = "";
                    object5 = new DownloadBean((String)object4, string2, (String)object3, string3, l15, null, null, null, null, null, l13, 0, 0, 0, l14, l12, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l11, 0, 0, null, null, l10, null, null, l9, 0, l8, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n11, n10, c9, null);
                    ((DownloadBean)object5).setStatus(12);
                    n16 = downloadListManager$getList$1.$hide ? 1 : 0;
                    ((DownloadBean)object5).setMore(n16 != 0);
                    collection.add((Iterator<Object>)object5);
                } else {
                    list2 = list2;
                    collection.addAll(list2);
                }
            }
            object5 = iterator2;
            object5 = (Collection)((Object)iterator2);
            n16 = object5.isEmpty() ? 1 : 0;
            if (!n16) {
                object = ((Context)Utils.a()).getResources();
                n15 = R$string.str_downloaded_title;
                object3 = object = ((Resources)object).getString(n15);
                Intrinsics.g(object, string4);
                object2 = object;
                l15 = Boxing.e(l17);
                c9 = (char)-1;
                l13 = 0L;
                l14 = 0L;
                l12 = 0L;
                l11 = 0L;
                l10 = 0L;
                l9 = 0L;
                l8 = 0L;
                n9 = 0;
                n8 = 0;
                n11 = -32;
                n10 = -1;
                object4 = "title2";
                string2 = "titleRes2";
                string3 = "";
                object = new DownloadBean((String)object4, string2, (String)object3, string3, l15, null, null, null, null, null, l13, 0, 0, 0, l14, l12, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, l11, 0, 0, null, null, l10, null, null, l9, 0, l8, null, 0, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, n11, n10, c9, null);
                ((DownloadBean)object).setStatus(n21);
                n19 = object7 != null ? object7.size() : iterator2.size();
                ((DownloadBean)object).setCount(n19);
                collection.add((Iterator<Object>)object);
                collection.addAll((Collection<Iterator<Object>>)object5);
            }
            object7 = a.a;
            n18 = collection.size();
            object = new StringBuilder();
            ((StringBuilder)object).append("get getListByStatus success");
            ((StringBuilder)object).append(n18);
            object5 = ((StringBuilder)object).toString();
            n16 = 2;
            n15 = 0;
            a$a.g((a$a)object7, (String)object5, false, n16, null);
            DownloadListManager.i(downloadListManager$getList$1.this$0, collection);
            object7 = y0.c();
            downloadListManager = downloadListManager$getList$1.this$0;
            object5 = new DownloadListManager$getList$1$5(downloadListManager, (List)collection, null);
            downloadListManager$getList$1.L$0 = collection;
            downloadListManager$getList$1.L$1 = null;
            downloadListManager$getList$1.label = n17 = 7;
            object7 = i.g((CoroutineContext)object7, (Function2)object5, downloadListManager$getList$1);
            if (object7 == arrayList) {
                return arrayList;
            }
            arrayList = collection;
        }
        downloadListManager$getList$1.this$0.B().n(arrayList);
        return Unit.a;
    }
}

