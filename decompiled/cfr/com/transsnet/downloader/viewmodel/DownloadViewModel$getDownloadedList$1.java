/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class DownloadViewModel$getDownloadedList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $fromDb;
    int label;
    final /* synthetic */ DownloadViewModel this$0;

    DownloadViewModel$getDownloadedList$1(boolean bl, DownloadViewModel downloadViewModel, Continuation continuation) {
        this.$fromDb = bl;
        this.this$0 = downloadViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$fromDb;
        DownloadViewModel downloadViewModel = this.this$0;
        object = new DownloadViewModel$getDownloadedList$1(bl, downloadViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadViewModel$getDownloadedList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadViewModel$getDownloadedList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        boolean bl;
        int n8;
        Object object2;
        Object object3;
        Object object4;
        ArrayList<Object> arrayList;
        Object object5;
        boolean bl2;
        Object object6;
        DownloadViewModel$getDownloadedList$1 downloadViewModel$getDownloadedList$1 = this;
        Object object7 = IntrinsicsKt.f();
        int n9 = this.label;
        int n10 = 1;
        if (n9 != 0) {
            if (n9 != n10) {
                object7 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object7;
            }
            ResultKt.b(object);
            object6 = object;
        } else {
            ResultKt.b(object);
            object6 = DownloadEsHelper.m.a();
            boolean bl3 = this.$fromDb;
            this.label = n10;
            object6 = ((DownloadEsHelper)object6).A(bl3, this);
            if (object6 == object7) {
                return object7;
            }
        }
        object7 = object6 = (List)object6;
        object7 = (Collection)object6;
        String[] stringArray = "access$getTAG$p(...)";
        if (object7 == null || (bl2 = object7.isEmpty())) {
            object6 = a.a;
            String string2 = DownloadViewModel.y(downloadViewModel$getDownloadedList$1.this$0);
            Intrinsics.g(string2, (String)stringArray);
            stringArray = new String[]{"getDownloadedList, is empty"};
            a$a.r((a$a)object6, string2, stringArray, false, 4, null);
            object7 = DownloadViewModel.u(downloadViewModel$getDownloadedList$1.this$0);
            object6 = new ArrayList();
            ((b0)object7).n(object6);
            object7 = DownloadViewModel.t(downloadViewModel$getDownloadedList$1.this$0);
            object6 = MapsKt.h();
            ((b0)object7).n(object6);
            return Unit.a;
        }
        object7 = object6;
        object7 = (Iterable)object6;
        LinkedHashMap<Object, ArrayList<Object>> linkedHashMap = new LinkedHashMap<Object, ArrayList<Object>>();
        object7 = object7.iterator();
        while (true) {
            boolean bl4 = object7.hasNext();
            object5 = "collection:";
            arrayList = "subject:";
            Object object8 = null;
            if (!bl4) break;
            object3 = object4 = object7.next();
            object3 = (DownloadBean)object4;
            object2 = ((DownloadBean)object3).getSubjectId();
            if (object2 == null || (n8 = StringsKt.q0((CharSequence)object2)) != 0) {
                bl = false;
                object2 = null;
            }
            object3 = ((DownloadBean)object3).getUgcVideoCollectionId();
            if (object3 != null && (n8 = StringsKt.q0((CharSequence)object3)) == 0) {
                object8 = object3;
            }
            if (object2 != null) {
                object5 = new StringBuilder();
                ((StringBuilder)object5).append((String)((Object)arrayList));
                ((StringBuilder)object5).append((String)object2);
                object5 = ((StringBuilder)object5).toString();
            } else if (object8 != null) {
                arrayList = new ArrayList<Object>();
                ((StringBuilder)((Object)arrayList)).append((String)object5);
                ((StringBuilder)((Object)arrayList)).append((String)object8);
                object5 = ((StringBuilder)((Object)arrayList)).toString();
            } else {
                object5 = new Object();
            }
            arrayList = linkedHashMap.get(object5);
            if (arrayList == null) {
                arrayList = new ArrayList<Object>();
                linkedHashMap.put(object5, arrayList);
            }
            arrayList = arrayList;
            arrayList.add(object4);
        }
        object7 = new ArrayList();
        object4 = new LinkedHashSet();
        object6 = object6.iterator();
        while (true) {
            boolean bl5;
            Object object9;
            boolean bl6;
            if (!(bl6 = object6.hasNext())) {
                object9 = a.a;
                String string3 = DownloadViewModel.y(downloadViewModel$getDownloadedList$1.this$0);
                Intrinsics.g(string3, (String)stringArray);
                n9 = object7.size();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("getDownloadedList, size = ");
                stringBuilder.append(n9);
                object6 = stringBuilder.toString();
                String[] stringArray2 = new String[]{object6};
                a$a.r((a$a)object9, string3, stringArray2, false, 4, null);
                DownloadViewModel.u(downloadViewModel$getDownloadedList$1.this$0).n(object7);
                object6 = DownloadViewModel.t(downloadViewModel$getDownloadedList$1.this$0);
                object7 = DownloadViewModel.r(downloadViewModel$getDownloadedList$1.this$0, (List)object7);
                ((b0)object6).n(object7);
                return Unit.a;
            }
            object3 = (DownloadBean)object6.next();
            object2 = ((DownloadBean)object3).getSubjectId();
            if (object2 == null || (n8 = StringsKt.q0((CharSequence)object2)) != 0) {
                bl = false;
                object2 = null;
            }
            object9 = ((DownloadBean)object3).getUgcVideoCollectionId();
            if (object9 == null || (bl5 = StringsKt.q0((CharSequence)object9))) {
                n8 = 0;
                object9 = null;
            }
            if (object2 == null && object9 == null) {
                object7.add(object3);
                continue;
            }
            if (object2 != null) {
                object3 = new StringBuilder();
                ((StringBuilder)object3).append((String)((Object)arrayList));
                ((StringBuilder)object3).append((String)object2);
                object3 = ((StringBuilder)object3).toString();
            } else {
                object3 = new StringBuilder();
                ((StringBuilder)object3).append((String)object5);
                ((StringBuilder)object3).append((String)object9);
                object3 = ((StringBuilder)object3).toString();
            }
            bl = object4.contains(object3);
            if (bl) continue;
            object9 = object2 = (List)linkedHashMap.get(object3);
            object9 = (Collection)object2;
            if (object9 != null && (n8 = object9.isEmpty()) == 0) {
                n8 = object2.size();
                if (n8 == n10) {
                    object2 = (Collection)object2;
                    object7.addAll(object2);
                } else {
                    object9 = downloadViewModel$getDownloadedList$1.this$0;
                    object2 = DownloadViewModel.A((DownloadViewModel)object9, (List)object2);
                    object7.add(object2);
                }
            }
            object4.add(object3);
        }
    }
}

