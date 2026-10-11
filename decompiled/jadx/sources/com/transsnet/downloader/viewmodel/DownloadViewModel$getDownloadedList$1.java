package com.transsnet.downloader.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;
import lg.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.viewmodel.DownloadViewModel$getDownloadedList$1", f = "DownloadViewModel.kt", l = {219}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadViewModel$getDownloadedList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $fromDb;
    int label;
    final /* synthetic */ DownloadViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadViewModel$getDownloadedList$1(boolean z10, DownloadViewModel downloadViewModel, Continuation<? super DownloadViewModel$getDownloadedList$1> continuation) {
        super(2, continuation);
        this.$fromDb = z10;
        this.this$0 = downloadViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadViewModel$getDownloadedList$1(this.$fromDb, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        String str;
        Object obj3;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
            boolean z10 = this.$fromDb;
            this.label = 1;
            obj2 = a11.A(z10, this);
            if (obj2 == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
            obj2 = obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List<DownloadBean> list = (List) obj2;
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            a.C0299a aVar = a.f27369a;
            String y10 = this.this$0.f71999a;
            Intrinsics.g(y10, "access$getTAG$p(...)");
            a.C0299a.r(aVar, y10, new String[]{"getDownloadedList, is empty"}, false, 4, (Object) null);
            this.this$0.f72014p.n(new ArrayList());
            this.this$0.f72015q.n(MapsKt.h());
            return Unit.f74408a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (true) {
            String str2 = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            DownloadBean downloadBean = (DownloadBean) next;
            String subjectId = downloadBean.getSubjectId();
            if (subjectId == null || StringsKt.q0(subjectId)) {
                subjectId = null;
            }
            String ugcVideoCollectionId = downloadBean.getUgcVideoCollectionId();
            if (ugcVideoCollectionId != null && !StringsKt.q0(ugcVideoCollectionId)) {
                str2 = ugcVideoCollectionId;
            }
            if (subjectId != null) {
                obj3 = "subject:" + subjectId;
            } else if (str2 != null) {
                obj3 = "collection:" + str2;
            } else {
                obj3 = new Object();
            }
            Object obj4 = linkedHashMap.get(obj3);
            if (obj4 == null) {
                obj4 = new ArrayList();
                linkedHashMap.put(obj3, obj4);
            }
            ((List) obj4).add(next);
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (DownloadBean downloadBean2 : list) {
            String subjectId2 = downloadBean2.getSubjectId();
            if (subjectId2 == null || StringsKt.q0(subjectId2)) {
                subjectId2 = null;
            }
            String ugcVideoCollectionId2 = downloadBean2.getUgcVideoCollectionId();
            if (ugcVideoCollectionId2 == null || StringsKt.q0(ugcVideoCollectionId2)) {
                ugcVideoCollectionId2 = null;
            }
            if (subjectId2 == null && ugcVideoCollectionId2 == null) {
                arrayList.add(downloadBean2);
            } else {
                if (subjectId2 != null) {
                    str = "subject:" + subjectId2;
                } else {
                    str = "collection:" + ugcVideoCollectionId2;
                }
                if (!linkedHashSet.contains(str)) {
                    List list2 = (List) linkedHashMap.get(str);
                    Collection collection2 = list2;
                    if (collection2 != null && !collection2.isEmpty()) {
                        if (list2.size() == 1) {
                            arrayList.addAll(list2);
                        } else {
                            arrayList.add(this.this$0.o0(list2));
                        }
                    }
                    linkedHashSet.add(str);
                }
            }
        }
        a.C0299a aVar2 = a.f27369a;
        String y11 = this.this$0.f71999a;
        Intrinsics.g(y11, "access$getTAG$p(...)");
        a.C0299a.r(aVar2, y11, new String[]{"getDownloadedList, size = " + arrayList.size()}, false, 4, (Object) null);
        this.this$0.f72014p.n(arrayList);
        this.this$0.f72015q.n(this.this$0.D(arrayList));
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadViewModel$getDownloadedList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
