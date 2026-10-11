/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import androidx.lifecycle.b0;
import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.bean.FilmListRequest;
import com.transsion.home.bean.FilmListResponse;
import com.transsion.home.bean.UgcGenreTopRespGenreItem;
import com.transsion.home.viewmodel.UGCFilmListViewModel;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import vg.a;

final class UGCFilmListViewModel$getFilmList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $currentPage;
    int label;
    final /* synthetic */ UGCFilmListViewModel this$0;

    UGCFilmListViewModel$getFilmList$1(UGCFilmListViewModel uGCFilmListViewModel, int n8, Continuation continuation) {
        this.this$0 = uGCFilmListViewModel;
        this.$currentPage = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCFilmListViewModel uGCFilmListViewModel = this.this$0;
        int n8 = this.$currentPage;
        object = new UGCFilmListViewModel$getFilmList$1(uGCFilmListViewModel, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCFilmListViewModel$getFilmList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCFilmListViewModel$getFilmList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        int n8;
        int n9;
        int n10;
        CharSequence charSequence;
        Object object2;
        String string2;
        Object object3;
        int n11;
        int n12;
        Object object4;
        boolean bl;
        boolean bl2;
        Object object5;
        Object object6;
        block18: {
            Exception exception2;
            block17: {
                block14: {
                    block16: {
                        block15: {
                            block13: {
                                object6 = ", msg=";
                                object5 = IntrinsicsKt.f();
                                bl2 = this.label;
                                bl = true;
                                if (bl2) {
                                    if (bl2 != bl) {
                                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw object;
                                    }
                                    ResultKt.b(object);
                                    break block13;
                                }
                                ResultKt.b(object);
                                try {
                                    object4 = this.this$0;
                                    object4 = UGCFilmListViewModel.c((UGCFilmListViewModel)object4);
                                    n12 = this.$currentPage;
                                    n11 = 20;
                                    object = new FilmListRequest((String)object4, n12, n11);
                                    object4 = o.j(object);
                                    object3 = lg.a.a;
                                    string2 = "FilmListViewModel";
                                    object2 = new StringBuilder();
                                    charSequence = "getFilmList: request params=";
                                    ((StringBuilder)object2).append((String)charSequence);
                                    ((StringBuilder)object2).append((String)object4);
                                    object2 = ((StringBuilder)object2).toString();
                                    n10 = 4;
                                    n9 = 0;
                                    charSequence = null;
                                    a$a.f((a$a)object3, string2, (String)object2, false, n10, null);
                                    object4 = this.this$0;
                                    object3 = UGCFilmListViewModel.f((UGCFilmListViewModel)object4);
                                    object4 = a.a;
                                    string2 = ((vg.a$a)object4).a();
                                    object2 = ((FilmListRequest)object).getType();
                                    n9 = ((FilmListRequest)object).getPage();
                                    n10 = ((FilmListRequest)object).getPerPage();
                                    this.label = bl;
                                    object = object3.b(string2, (String)object2, n9, n10, this);
                                    if (object != object5) break block13;
                                    return object5;
                                }
                                catch (Exception exception2) {}
                            }
                            object = (BaseDto)object;
                            object5 = lg.a.a;
                            string2 = "FilmListViewModel";
                            object4 = ((BaseDto)object).getCode();
                            object3 = ((BaseDto)object).getMsg();
                            object2 = new StringBuilder();
                            charSequence = "getFilmList: response code=";
                            ((StringBuilder)object2).append((String)charSequence);
                            ((StringBuilder)object2).append((String)object4);
                            ((StringBuilder)object2).append((String)object6);
                            ((StringBuilder)object2).append((String)object3);
                            object2 = ((StringBuilder)object2).toString();
                            n10 = 4;
                            n9 = 0;
                            charSequence = null;
                            object3 = object5;
                            a$a.f((a$a)object5, string2, (String)object2, false, n10, null);
                            object4 = ((BaseDto)object).getCode();
                            object3 = "0";
                            bl2 = Intrinsics.c(object4, object3);
                            if (!bl2 || (object4 = ((BaseDto)object).getData()) == null) break block14;
                            object = ((BaseDto)object).getData();
                            object = (FilmListResponse)object;
                            object6 = this.this$0;
                            if (object == null) break block15;
                            object5 = ((FilmListResponse)object).getPager();
                            break block16;
                            break block17;
                        }
                        n8 = 0;
                        object5 = null;
                    }
                    UGCFilmListViewModel.h((UGCFilmListViewModel)object6, (Pager)object5);
                    if (object == null || (object6 = ((FilmListResponse)object).getItems()) == null) {
                        object6 = CollectionsKt.l();
                    }
                    object6 = (Iterable)object6;
                    object5 = new ArrayList();
                    object6 = object6.iterator();
                    break block18;
                }
                object4 = this.this$0;
                object4 = ((UGCFilmListViewModel)object4).k();
                ((b0)object4).n(null);
                string2 = "FilmListViewModel";
                object4 = ((BaseDto)object).getCode();
                object = ((BaseDto)object).getMsg();
                object3 = new StringBuilder();
                object2 = "getFilmList failed: code=";
                ((StringBuilder)object3).append((String)object2);
                ((StringBuilder)object3).append((String)object4);
                ((StringBuilder)object3).append((String)object6);
                ((StringBuilder)object3).append((String)object);
                object2 = ((StringBuilder)object3).toString();
                n10 = 4;
                n9 = 0;
                charSequence = null;
                object3 = object5;
                a$a.l(object5, string2, (String)object2, false, n10, null);
                return Unit.a;
            }
            exception2.printStackTrace();
            object6 = lg.a.a;
            Object object7 = exception2.getMessage();
            object5 = new StringBuilder();
            object4 = "getFilmList exception: ";
            ((StringBuilder)object5).append((String)object4);
            ((StringBuilder)object5).append((String)object7);
            object7 = ((StringBuilder)object5).toString();
            object5 = "FilmListViewModel";
            ((a$a)object6).i((String)object5, (String)object7, bl);
            object7 = this.this$0.k();
            ((b0)object7).n(null);
            return Unit.a;
        }
        while (bl2 = (boolean)object6.hasNext()) {
            object3 = object4 = object6.next();
            object3 = (UgcGenreTopRespGenreItem)object4;
            if ((object3 = ((UgcGenreTopRespGenreItem)object3).getUgcContent()) != null) {
                string2 = ((UGCContent)object3).getTopicType();
            } else {
                n11 = 0;
                string2 = null;
            }
            if ((n11 = (int)(Intrinsics.c(string2, object2 = "UGC_VIDEO") ? 1 : 0)) == 0 || (object3 = ((UGCContent)object3).getVideo()) == null) continue;
            object5.add(object4);
        }
        object6 = lg.a.a;
        string2 = "FilmListViewModel";
        bl2 = object5.size();
        object3 = this.this$0;
        if ((object3 = UGCFilmListViewModel.e((UGCFilmListViewModel)object3)) != null) {
            object3 = ((Pager)object3).getHasMore();
        } else {
            n12 = 0;
            object3 = null;
        }
        object2 = this.this$0;
        object2 = UGCFilmListViewModel.e((UGCFilmListViewModel)object2);
        object2 = object2 != null ? ((Pager)object2).getNextPage() : null;
        charSequence = new StringBuilder();
        String string3 = "getFilmList success, size=";
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append(bl2 ? 1 : 0);
        object4 = ", hasMore=";
        ((StringBuilder)charSequence).append((String)object4);
        ((StringBuilder)charSequence).append(object3);
        object4 = ", nextPage=";
        ((StringBuilder)charSequence).append((String)object4);
        ((StringBuilder)charSequence).append((String)object2);
        object2 = ((StringBuilder)charSequence).toString();
        n10 = 4;
        n9 = 0;
        charSequence = null;
        object3 = object6;
        a$a.f((a$a)object6, string2, (String)object2, false, n10, null);
        object4 = this.this$0;
        object4 = ((UGCFilmListViewModel)object4).k();
        ((b0)object4).n(object5);
        object = object != null ? ((FilmListResponse)object).getDesc() : null;
        object5 = this.this$0;
        n8 = UGCFilmListViewModel.d((UGCFilmListViewModel)object5);
        if (n8 != 0) return Unit.a;
        n8 = this.$currentPage;
        if (n8 != bl) return Unit.a;
        if (object == null) return Unit.a;
        n8 = object.length();
        if (n8 == 0) {
            return Unit.a;
        }
        string2 = "FilmListViewModel";
        object5 = new StringBuilder();
        object4 = "getFilmList: emit title desc='";
        ((StringBuilder)object5).append((String)object4);
        ((StringBuilder)object5).append((String)object);
        object4 = "' for first load";
        ((StringBuilder)object5).append((String)object4);
        object2 = ((StringBuilder)object5).toString();
        n10 = 4;
        n9 = 0;
        charSequence = null;
        object3 = object6;
        a$a.f((a$a)object6, string2, (String)object2, false, n10, null);
        object6 = this.this$0;
        object6 = ((UGCFilmListViewModel)object6).j();
        ((b0)object6).n(object);
        object = this.this$0;
        UGCFilmListViewModel.g((UGCFilmListViewModel)object, bl);
        return Unit.a;
    }
}

