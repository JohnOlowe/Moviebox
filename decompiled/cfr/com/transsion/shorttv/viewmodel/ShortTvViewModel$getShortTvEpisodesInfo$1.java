/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv.bean.Media;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.ShortTvInfoEpisodeList;
import com.transsion.shorttv.bean.Video;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;
import os.a;

final class ShortTvViewModel$getShortTvEpisodesInfo$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $selectEp;
    final /* synthetic */ int $start;
    final /* synthetic */ String $subjectId;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$getShortTvEpisodesInfo$1(int n8, int n9, ShortTvViewModel shortTvViewModel, String string2, Continuation continuation) {
        this.$start = n8;
        this.$selectEp = n9;
        this.this$0 = shortTvViewModel;
        this.$subjectId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        int n8 = this.$start;
        int n9 = this.$selectEp;
        ShortTvViewModel shortTvViewModel = this.this$0;
        String string2 = this.$subjectId;
        object = new ShortTvViewModel$getShortTvEpisodesInfo$1(n8, n9, shortTvViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$getShortTvEpisodesInfo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$getShortTvEpisodesInfo$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        int n8;
        Object object2;
        Object object3;
        int n9;
        Object object4;
        Object object5;
        Object object6;
        Object object7;
        ShortTvViewModel$getShortTvEpisodesInfo$1 shortTvViewModel$getShortTvEpisodesInfo$1;
        block24: {
            Throwable throwable2;
            block23: {
                block20: {
                    block22: {
                        int n10;
                        block21: {
                            block18: {
                                String string2;
                                Object object8;
                                int n11;
                                block19: {
                                    shortTvViewModel$getShortTvEpisodesInfo$1 = this;
                                    object7 = IntrinsicsKt.f();
                                    int n12 = this.label;
                                    n11 = 2;
                                    n10 = 1;
                                    if (n12 != 0) {
                                        if (n12 != n10) {
                                            if (n12 != n11) {
                                                object7 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                throw object7;
                                            }
                                            object7 = (Video)this.L$3;
                                            object6 = (Video)this.L$2;
                                            object6 = (ShortTVItem)this.L$1;
                                            object6 = this.L$0;
                                            ResultKt.b(object);
                                            object5 = object;
                                            break block18;
                                        }
                                        object6 = (String)this.L$1;
                                        object5 = (ShortTvViewModel)this.L$0;
                                        ResultKt.b(object);
                                        object8 = object6;
                                        object6 = object;
                                        break block19;
                                    }
                                    ResultKt.b(object);
                                    object4 = lg.a.a;
                                    n12 = this.$start;
                                    n9 = this.$selectEp;
                                    object3 = new StringBuilder();
                                    ((StringBuilder)object3).append("getShortTvEpisodes start isDataNotComplete\uff1a");
                                    ((StringBuilder)object3).append(n12);
                                    object6 = " ,";
                                    ((StringBuilder)object3).append((String)object6);
                                    ((StringBuilder)object3).append(n9);
                                    object3 = ((StringBuilder)object3).toString();
                                    int n13 = 4;
                                    int n14 = 0;
                                    object2 = "ShortTvViewModel";
                                    string2 = null;
                                    a$a.f((a$a)object4, (String)object2, (String)object3, false, n13, null);
                                    ShortTvViewModel shortTvViewModel = this.this$0;
                                    object8 = this.$subjectId;
                                    n9 = this.$selectEp;
                                    try {
                                        object6 = Result.Companion;
                                        object6 = ShortTvViewModel.t(shortTvViewModel);
                                        this.L$0 = shortTvViewModel;
                                        this.L$1 = object8;
                                        this.label = n10;
                                        object3 = null;
                                        string2 = null;
                                        n14 = 24;
                                        object5 = object8;
                                        n8 = n9;
                                        object6 = os.a$a.c((a)object6, (String)object8, n9, n9, 0, null, this, n14, null);
                                        if (object6 == object7) {
                                            return object7;
                                        }
                                        object5 = shortTvViewModel;
                                    }
                                    catch (Throwable throwable2) {}
                                }
                                object4 = object6;
                                object4 = (BaseDto)object6;
                                object4 = ((BaseDto)object4).getData();
                                object4 = (ShortTvInfoEpisodeList)object4;
                                if (object4 == null || (object4 = ((ShortTvInfoEpisodeList)object4).getItems()) == null) break block20;
                                object4 = CollectionsKt.k0((List)object4);
                                if ((object4 = (ShortTVItem)object4) == null) break block20;
                                n9 = ((ShortTVItem)object4).getEp();
                                object3 = ((ShortTVItem)object4).getVideo();
                                if (object3 == null || (object3 = ((Media)object3).getVideoAddress()) == null) break block20;
                                string2 = ((Video)object3).getUrl();
                                if (string2 == null || (object5 = ((ShortTvViewModel)object5).s0()) == null) break block21;
                                shortTvViewModel$getShortTvEpisodesInfo$1.L$0 = object6;
                                shortTvViewModel$getShortTvEpisodesInfo$1.L$1 = object4;
                                shortTvViewModel$getShortTvEpisodesInfo$1.L$2 = object3;
                                shortTvViewModel$getShortTvEpisodesInfo$1.L$3 = object3;
                                shortTvViewModel$getShortTvEpisodesInfo$1.label = n11;
                                if ((object5 = object5.a((String)object8, n9, string2, this)) == object7) {
                                    return object7;
                                }
                                object7 = object3;
                            }
                            object5 = (String)object5;
                            object3 = object7;
                            break block22;
                            break block23;
                        }
                        n10 = 0;
                        object5 = null;
                    }
                    ((Video)object3).setUrl((String)object5);
                }
                object6 = (BaseDto)object6;
                object7 = Result.constructor-impl(object6);
                break block24;
            }
            object6 = Result.Companion;
            object7 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object6 = shortTvViewModel$getShortTvEpisodesInfo$1.this$0;
        object5 = shortTvViewModel$getShortTvEpisodesInfo$1.$subjectId;
        n8 = Result.isSuccess-impl(object7);
        if (n8 != 0) {
            object4 = object7;
            object4 = (BaseDto)object7;
            object2 = (ShortTvInfoEpisodeList)((BaseDto)object4).getData();
            if (object2 != null) {
                object2 = ((ShortTvInfoEpisodeList)object2).getItems();
            } else {
                n9 = 0;
                object2 = null;
            }
            n9 = ShortTvViewModel.E((ShortTvViewModel)object6, (List)object2) ? 1 : 0;
            if (n9 != 0) {
                object2 = ShortTvViewModel.A((ShortTvViewModel)object6);
                object3 = ((BaseDto)object4).getData();
                ((b0)object2).q(object3);
            }
            if ((object4 = (ShortTvInfoEpisodeList)((BaseDto)object4).getData()) != null && (object4 = ((ShortTvInfoEpisodeList)object4).getItems()) != null) {
                object4 = CollectionsKt.U0((Collection)object4);
            } else {
                n8 = 0;
                object4 = null;
            }
            ShortTvViewModel.G((ShortTvViewModel)object6, (String)object5, (List)object4);
        }
        object6 = shortTvViewModel$getShortTvEpisodesInfo$1.this$0;
        if ((object7 = Result.exceptionOrNull-impl(object7)) != null) {
            object7 = ShortTvViewModel.A((ShortTvViewModel)object6);
            ((b0)object7).q(null);
        }
        return Unit.a;
    }
}

