.class final Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "source.java"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/transsnet/downloader/viewmodel/DownloadListManager;->H(ZZLcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/n0;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lkotlinx/coroutines/n0;",
        "",
        "<anonymous>",
        "(Lkotlinx/coroutines/n0;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "com.transsnet.downloader.viewmodel.DownloadListManager$getList$1"
    f = "DownloadListManager.kt"
    l = {
        0x52,
        0x55,
        0x58,
        0x5b,
        0x5c,
        0x61,
        0x9b
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field final synthetic $hide:Z

.field final synthetic $isCompletedRefresh:Z

.field final synthetic $wrapNativeManager:Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;

.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/transsnet/downloader/viewmodel/DownloadListManager;


# direct methods
.method constructor <init>(ZLcom/transsnet/downloader/viewmodel/DownloadListManager;ZLcom/transsion/ad/bidding/nativead/BiddingNativeManager;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lcom/transsnet/downloader/viewmodel/DownloadListManager;",
            "Z",
            "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->$isCompletedRefresh:Z

    .line 3
    iput-object p2, p0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->this$0:Lcom/transsnet/downloader/viewmodel/DownloadListManager;

    .line 5
    iput-boolean p3, p0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->$hide:Z

    .line 7
    iput-object p4, p0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->$wrapNativeManager:Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;

    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;

    .line 3
    iget-boolean v1, p0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->$isCompletedRefresh:Z

    .line 5
    iget-object v2, p0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->this$0:Lcom/transsnet/downloader/viewmodel/DownloadListManager;

    .line 7
    iget-boolean v3, p0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->$hide:Z

    .line 9
    iget-object v4, p0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->$wrapNativeManager:Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;

    .line 11
    move-object v0, p1

    .line 12
    move-object v5, p2

    .line 13
    invoke-direct/range {v0 .. v5}, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;-><init>(ZLcom/transsnet/downloader/viewmodel/DownloadListManager;ZLcom/transsion/ad/bidding/nativead/BiddingNativeManager;Lkotlin/coroutines/Continuation;)V

    .line 16
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlinx/coroutines/n0;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->invoke(Lkotlinx/coroutines/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invoke(Lkotlinx/coroutines/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/n0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p1

    check-cast p1, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;

    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p1, p2}, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 111

    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->f()Ljava/lang/Object;

    .line 6
    move-result-object v1

    .line 7
    iget v2, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->label:I

    .line 9
    const/4 v3, 0x2

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x3

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v7, 0x1

    .line 14
    packed-switch v2, :pswitch_data_0

    .line 17
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 19
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    throw v1

    .line 25
    :pswitch_0
    iget-object v1, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->L$0:Ljava/lang/Object;

    .line 27
    check-cast v1, Ljava/util/List;

    .line 29
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->b(Ljava/lang/Object;)V

    .line 32
    goto/16 :goto_d

    .line 34
    :pswitch_1
    iget-object v2, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->L$1:Ljava/lang/Object;

    .line 36
    check-cast v2, Ljava/util/List;

    .line 38
    iget-object v8, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->L$0:Ljava/lang/Object;

    .line 40
    check-cast v8, Ljava/util/List;

    .line 42
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->b(Ljava/lang/Object;)V

    .line 45
    move-object/from16 v9, p1

    .line 47
    goto/16 :goto_5

    .line 49
    :pswitch_2
    iget-object v2, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->L$1:Ljava/lang/Object;

    .line 51
    check-cast v2, Ljava/util/List;

    .line 53
    iget-object v8, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->L$0:Ljava/lang/Object;

    .line 55
    check-cast v8, Ljava/util/List;

    .line 57
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->b(Ljava/lang/Object;)V

    .line 60
    goto/16 :goto_4

    .line 62
    :pswitch_3
    iget-object v2, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->L$0:Ljava/lang/Object;

    .line 64
    check-cast v2, Ljava/util/List;

    .line 66
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->b(Ljava/lang/Object;)V

    .line 69
    move-object/from16 v8, p1

    .line 71
    goto :goto_3

    .line 72
    :pswitch_4
    iget-object v2, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->L$0:Ljava/lang/Object;

    .line 74
    check-cast v2, Ljava/util/List;

    .line 76
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->b(Ljava/lang/Object;)V

    .line 79
    goto :goto_2

    .line 80
    :pswitch_5
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->b(Ljava/lang/Object;)V

    .line 83
    move-object/from16 v2, p1

    .line 85
    goto :goto_1

    .line 86
    :pswitch_6
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->b(Ljava/lang/Object;)V

    .line 89
    goto :goto_0

    .line 90
    :pswitch_7
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->b(Ljava/lang/Object;)V

    .line 93
    iget-boolean v2, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->$isCompletedRefresh:Z

    .line 95
    if-eqz v2, :cond_0

    .line 97
    iput v7, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->label:I

    .line 99
    const-wide/16 v8, 0x320

    .line 101
    invoke-static {v8, v9, v0}, Lkotlinx/coroutines/u0;->a(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 104
    move-result-object v2

    .line 105
    if-ne v2, v1, :cond_0

    .line 107
    return-object v1

    .line 108
    :cond_0
    :goto_0
    iget-object v2, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->this$0:Lcom/transsnet/downloader/viewmodel/DownloadListManager;

    .line 110
    iget-boolean v8, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->$hide:Z

    .line 112
    invoke-virtual {v2, v8}, Lcom/transsnet/downloader/viewmodel/DownloadListManager;->a0(Z)V

    .line 115
    iget-object v2, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->this$0:Lcom/transsnet/downloader/viewmodel/DownloadListManager;

    .line 117
    iput v3, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->label:I

    .line 119
    invoke-static {v2, v0}, Lcom/transsnet/downloader/viewmodel/DownloadListManager;->k(Lcom/transsnet/downloader/viewmodel/DownloadListManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 122
    move-result-object v2

    .line 123
    if-ne v2, v1, :cond_1

    .line 125
    return-object v1

    .line 126
    :cond_1
    :goto_1
    check-cast v2, Ljava/util/List;

    .line 128
    iget-object v8, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->this$0:Lcom/transsnet/downloader/viewmodel/DownloadListManager;

    .line 130
    invoke-virtual {v8}, Lcom/transsnet/downloader/viewmodel/DownloadListManager;->G()Landroidx/lifecycle/b0;

    .line 133
    move-result-object v8

    .line 134
    invoke-virtual {v8, v2}, Landroidx/lifecycle/b0;->n(Ljava/lang/Object;)V

    .line 137
    invoke-static {}, Lkotlinx/coroutines/y0;->b()Lkotlinx/coroutines/i0;

    .line 140
    move-result-object v8

    .line 141
    new-instance v9, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1$1;

    .line 143
    iget-object v10, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->this$0:Lcom/transsnet/downloader/viewmodel/DownloadListManager;

    .line 145
    invoke-direct {v9, v10, v2, v6}, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1$1;-><init>(Lcom/transsnet/downloader/viewmodel/DownloadListManager;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 148
    iput-object v2, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->L$0:Ljava/lang/Object;

    .line 150
    iput v5, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->label:I

    .line 152
    invoke-static {v8, v9, v0}, Lkotlinx/coroutines/i;->g(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 155
    move-result-object v8

    .line 156
    if-ne v8, v1, :cond_2

    .line 158
    return-object v1

    .line 159
    :cond_2
    :goto_2
    sget-object v8, Lcom/transsnet/downloader/manager/DownloadEsHelper;->m:Lcom/transsnet/downloader/manager/DownloadEsHelper$a;

    .line 161
    invoke-virtual {v8}, Lcom/transsnet/downloader/manager/DownloadEsHelper$a;->a()Lcom/transsnet/downloader/manager/DownloadEsHelper;

    .line 164
    move-result-object v8

    .line 165
    iput-object v2, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->L$0:Ljava/lang/Object;

    .line 167
    const/4 v9, 0x4

    .line 168
    iput v9, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->label:I

    .line 170
    invoke-static {v8, v4, v0, v7, v6}, Lcom/transsnet/downloader/manager/DownloadEsHelper;->B(Lcom/transsnet/downloader/manager/DownloadEsHelper;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 173
    move-result-object v8

    .line 174
    if-ne v8, v1, :cond_3

    .line 176
    return-object v1

    .line 177
    :cond_3
    :goto_3
    check-cast v8, Ljava/util/List;

    .line 179
    invoke-static {}, Lkotlinx/coroutines/y0;->b()Lkotlinx/coroutines/i0;

    .line 182
    move-result-object v9

    .line 183
    new-instance v10, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1$2;

    .line 185
    iget-object v11, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->this$0:Lcom/transsnet/downloader/viewmodel/DownloadListManager;

    .line 187
    invoke-direct {v10, v11, v8, v6}, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1$2;-><init>(Lcom/transsnet/downloader/viewmodel/DownloadListManager;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 190
    iput-object v2, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->L$0:Ljava/lang/Object;

    .line 192
    iput-object v8, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->L$1:Ljava/lang/Object;

    .line 194
    const/4 v11, 0x5

    .line 195
    iput v11, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->label:I

    .line 197
    invoke-static {v9, v10, v0}, Lkotlinx/coroutines/i;->g(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 200
    move-result-object v9

    .line 201
    if-ne v9, v1, :cond_4

    .line 203
    return-object v1

    .line 204
    :cond_4
    move-object/from16 v110, v8

    .line 206
    move-object v8, v2

    .line 207
    move-object/from16 v2, v110

    .line 209
    :goto_4
    iget-object v9, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->this$0:Lcom/transsnet/downloader/viewmodel/DownloadListManager;

    .line 211
    iput-object v8, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->L$0:Ljava/lang/Object;

    .line 213
    iput-object v2, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->L$1:Ljava/lang/Object;

    .line 215
    const/4 v10, 0x6

    .line 216
    iput v10, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->label:I

    .line 218
    invoke-static {v9, v2, v0}, Lcom/transsnet/downloader/viewmodel/DownloadListManager;->j(Lcom/transsnet/downloader/viewmodel/DownloadListManager;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 221
    move-result-object v9

    .line 222
    if-ne v9, v1, :cond_5

    .line 224
    return-object v1

    .line 225
    :cond_5
    :goto_5
    check-cast v9, Ljava/util/List;

    .line 227
    move-object v10, v8

    .line 228
    check-cast v10, Ljava/util/Collection;

    .line 230
    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    .line 233
    move-result v11

    .line 234
    if-nez v11, :cond_6

    .line 236
    iget-object v11, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->this$0:Lcom/transsnet/downloader/viewmodel/DownloadListManager;

    .line 238
    iget-object v12, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->$wrapNativeManager:Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;

    .line 240
    invoke-static {v11, v8, v12}, Lcom/transsnet/downloader/viewmodel/DownloadListManager;->o(Lcom/transsnet/downloader/viewmodel/DownloadListManager;Ljava/util/List;Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V

    .line 243
    goto :goto_6

    .line 244
    :cond_6
    move-object v11, v9

    .line 245
    check-cast v11, Ljava/util/Collection;

    .line 247
    invoke-interface {v11}, Ljava/util/Collection;->isEmpty()Z

    .line 250
    move-result v11

    .line 251
    if-nez v11, :cond_7

    .line 253
    iget-object v11, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->this$0:Lcom/transsnet/downloader/viewmodel/DownloadListManager;

    .line 255
    iget-object v12, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->$wrapNativeManager:Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;

    .line 257
    invoke-static {v11, v9, v12}, Lcom/transsnet/downloader/viewmodel/DownloadListManager;->o(Lcom/transsnet/downloader/viewmodel/DownloadListManager;Ljava/util/List;Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;)V

    .line 260
    :cond_7
    :goto_6
    new-instance v11, Ljava/util/ArrayList;

    .line 262
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 265
    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    .line 268
    move-result v10

    .line 269
    const/16 v12, 0xb

    .line 271
    const-wide/16 v13, 0x0

    .line 273
    const-string v15, "getString(...)"

    .line 275
    if-nez v10, :cond_10

    .line 277
    invoke-static {}, Lcom/blankj/utilcode/util/Utils;->a()Landroid/app/Application;

    .line 280
    move-result-object v10

    .line 281
    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 284
    move-result-object v10

    .line 285
    sget v3, Lcom/transsnet/downloader/R$string;->str_downloading_title:I

    .line 287
    invoke-virtual {v10, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 290
    move-result-object v3

    .line 291
    move-object/from16 v19, v3

    .line 293
    invoke-static {v3, v15}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 296
    new-instance v3, Lcom/transsion/baselib/db/download/DownloadBean;

    .line 298
    move-object/from16 v16, v3

    .line 300
    invoke-static {v13, v14}, Lkotlin/coroutines/jvm/internal/Boxing;->e(J)Ljava/lang/Long;

    .line 303
    move-result-object v21

    .line 304
    const v106, 0xffff

    .line 307
    const/16 v107, 0x0

    .line 309
    const/16 v22, 0x0

    .line 311
    const/16 v23, 0x0

    .line 313
    const/16 v24, 0x0

    .line 315
    const/16 v25, 0x0

    .line 317
    const/16 v26, 0x0

    .line 319
    const-wide/16 v27, 0x0

    .line 321
    const/16 v29, 0x0

    .line 323
    const/16 v30, 0x0

    .line 325
    const/16 v31, 0x0

    .line 327
    const-wide/16 v32, 0x0

    .line 329
    const-wide/16 v34, 0x0

    .line 331
    const/16 v36, 0x0

    .line 333
    const/16 v37, 0x0

    .line 335
    const/16 v38, 0x0

    .line 337
    const/16 v39, 0x0

    .line 339
    const/16 v40, 0x0

    .line 341
    const/16 v41, 0x0

    .line 343
    const/16 v42, 0x0

    .line 345
    const/16 v43, 0x0

    .line 347
    const/16 v44, 0x0

    .line 349
    const/16 v45, 0x0

    .line 351
    const/16 v46, 0x0

    .line 353
    const/16 v47, 0x0

    .line 355
    const/16 v48, 0x0

    .line 357
    const/16 v49, 0x0

    .line 359
    const/16 v50, 0x0

    .line 361
    const-wide/16 v51, 0x0

    .line 363
    const/16 v53, 0x0

    .line 365
    const/16 v54, 0x0

    .line 367
    const/16 v55, 0x0

    .line 369
    const/16 v56, 0x0

    .line 371
    const-wide/16 v57, 0x0

    .line 373
    const/16 v59, 0x0

    .line 375
    const/16 v60, 0x0

    .line 377
    const-wide/16 v61, 0x0

    .line 379
    const/16 v63, 0x0

    .line 381
    const-wide/16 v64, 0x0

    .line 383
    const/16 v66, 0x0

    .line 385
    const/16 v67, 0x0

    .line 387
    const/16 v68, 0x0

    .line 389
    const/16 v69, 0x0

    .line 391
    const/16 v70, 0x0

    .line 393
    const/16 v71, 0x0

    .line 395
    const/16 v72, 0x0

    .line 397
    const/16 v73, 0x0

    .line 399
    const/16 v74, 0x0

    .line 401
    const/16 v75, 0x0

    .line 403
    const/16 v76, 0x0

    .line 405
    const/16 v77, 0x0

    .line 407
    const/16 v78, 0x0

    .line 409
    const/16 v79, 0x0

    .line 411
    const/16 v80, 0x0

    .line 413
    const/16 v81, 0x0

    .line 415
    const/16 v82, 0x0

    .line 417
    const/16 v83, 0x0

    .line 419
    const/16 v84, 0x0

    .line 421
    const/16 v85, 0x0

    .line 423
    const/16 v86, 0x0

    .line 425
    const/16 v87, 0x0

    .line 427
    const/16 v88, 0x0

    .line 429
    const/16 v89, 0x0

    .line 431
    const/16 v90, 0x0

    .line 433
    const/16 v91, 0x0

    .line 435
    const/16 v92, 0x0

    .line 437
    const/16 v93, 0x0

    .line 439
    const/16 v94, 0x0

    .line 441
    const/16 v95, 0x0

    .line 443
    const/16 v96, 0x0

    .line 445
    const/16 v97, 0x0

    .line 447
    const/16 v98, 0x0

    .line 449
    const/16 v99, 0x0

    .line 451
    const/16 v100, 0x0

    .line 453
    const/16 v101, 0x0

    .line 455
    const/16 v102, 0x0

    .line 457
    const/16 v103, 0x0

    .line 459
    const/16 v104, -0x20

    .line 461
    const/16 v105, -0x1

    .line 463
    const-string v17, "title1"

    .line 465
    const-string v18, "titleRes1"

    .line 467
    const-string v20, ""

    .line 469
    invoke-direct/range {v16 .. v107}, Lcom/transsion/baselib/db/download/DownloadBean;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;JIIIJJIIIIIIIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;JIJLjava/lang/String;ILjava/lang/String;Ljava/lang/String;ZZILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 472
    invoke-virtual {v3, v12}, Lcom/transsion/baselib/db/download/DownloadBean;->setStatus(I)V

    .line 475
    invoke-virtual {v3, v7}, Lcom/transsion/baselib/db/download/DownloadBean;->setMore(Z)V

    .line 478
    new-instance v10, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 480
    invoke-direct {v10}, Lkotlin/jvm/internal/Ref$BooleanRef;-><init>()V

    .line 483
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 486
    move-result-object v16

    .line 487
    :goto_7
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 490
    move-result v17

    .line 491
    if-eqz v17, :cond_b

    .line 493
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 496
    move-result-object v17

    .line 497
    check-cast v17, Lcom/transsion/baselib/db/download/DownloadBean;

    .line 499
    invoke-virtual/range {v17 .. v17}, Lcom/transsion/baselib/db/download/DownloadBean;->getAdProvide()Lcom/hisavana/common/interfacz/TAdListener;

    .line 502
    move-result-object v18

    .line 503
    if-eqz v18, :cond_8

    .line 505
    iput-boolean v7, v10, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 507
    sget-object v18, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 509
    :cond_8
    invoke-virtual/range {v17 .. v17}, Lcom/transsion/baselib/db/download/DownloadBean;->getWrapNativeManager()Lcom/hisavana/common/interfacz/TAdditionalListener;

    .line 512
    move-result-object v17

    .line 513
    if-eqz v17, :cond_9

    .line 515
    iput-boolean v7, v10, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 517
    sget-object v17, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 519
    :cond_9
    iget-boolean v6, v10, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 521
    if-eqz v6, :cond_a

    .line 523
    goto :goto_8

    .line 524
    :cond_a
    const/4 v6, 0x0

    .line 525
    goto :goto_7

    .line 526
    :cond_b
    :goto_8
    iget-boolean v6, v10, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 528
    if-eqz v6, :cond_c

    .line 530
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 533
    move-result v6

    .line 534
    sub-int/2addr v6, v7

    .line 535
    goto :goto_9

    .line 536
    :cond_c
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 539
    move-result v6

    .line 540
    :goto_9
    invoke-virtual {v3, v6}, Lcom/transsion/baselib/db/download/DownloadBean;->setCount(I)V

    .line 543
    invoke-interface {v11, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 546
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 549
    move-result v3

    .line 550
    if-le v3, v5, :cond_f

    .line 552
    iget-boolean v3, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->$hide:Z

    .line 554
    if-eqz v3, :cond_d

    .line 556
    invoke-interface {v8, v4, v5}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 559
    move-result-object v8

    .line 560
    :cond_d
    check-cast v8, Ljava/util/Collection;

    .line 562
    invoke-interface {v11, v8}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 565
    invoke-static {}, Lcom/blankj/utilcode/util/Utils;->a()Landroid/app/Application;

    .line 568
    move-result-object v3

    .line 569
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 572
    move-result-object v3

    .line 573
    iget-boolean v5, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->$hide:Z

    .line 575
    if-eqz v5, :cond_e

    .line 577
    sget v5, Lcom/tn/lib/widget/R$string;->player_more:I

    .line 579
    goto :goto_a

    .line 580
    :cond_e
    sget v5, Lcom/tn/lib/widget/R$string;->player_hide:I

    .line 582
    :goto_a
    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 585
    move-result-object v3

    .line 586
    move-object/from16 v21, v3

    .line 588
    invoke-static {v3, v15}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 591
    new-instance v3, Lcom/transsion/baselib/db/download/DownloadBean;

    .line 593
    move-object/from16 v18, v3

    .line 595
    invoke-static {v13, v14}, Lkotlin/coroutines/jvm/internal/Boxing;->e(J)Ljava/lang/Long;

    .line 598
    move-result-object v23

    .line 599
    const v108, 0xffff

    .line 602
    const/16 v109, 0x0

    .line 604
    const/16 v24, 0x0

    .line 606
    const/16 v25, 0x0

    .line 608
    const/16 v26, 0x0

    .line 610
    const/16 v27, 0x0

    .line 612
    const/16 v28, 0x0

    .line 614
    const-wide/16 v29, 0x0

    .line 616
    const/16 v31, 0x0

    .line 618
    const/16 v32, 0x0

    .line 620
    const/16 v33, 0x0

    .line 622
    const-wide/16 v34, 0x0

    .line 624
    const-wide/16 v36, 0x0

    .line 626
    const/16 v38, 0x0

    .line 628
    const/16 v39, 0x0

    .line 630
    const/16 v40, 0x0

    .line 632
    const/16 v41, 0x0

    .line 634
    const/16 v42, 0x0

    .line 636
    const/16 v43, 0x0

    .line 638
    const/16 v44, 0x0

    .line 640
    const/16 v45, 0x0

    .line 642
    const/16 v46, 0x0

    .line 644
    const/16 v47, 0x0

    .line 646
    const/16 v48, 0x0

    .line 648
    const/16 v49, 0x0

    .line 650
    const/16 v50, 0x0

    .line 652
    const/16 v51, 0x0

    .line 654
    const/16 v52, 0x0

    .line 656
    const-wide/16 v53, 0x0

    .line 658
    const/16 v55, 0x0

    .line 660
    const/16 v56, 0x0

    .line 662
    const/16 v57, 0x0

    .line 664
    const/16 v58, 0x0

    .line 666
    const-wide/16 v59, 0x0

    .line 668
    const/16 v61, 0x0

    .line 670
    const/16 v62, 0x0

    .line 672
    const-wide/16 v63, 0x0

    .line 674
    const/16 v65, 0x0

    .line 676
    const-wide/16 v66, 0x0

    .line 678
    const/16 v68, 0x0

    .line 680
    const/16 v69, 0x0

    .line 682
    const/16 v70, 0x0

    .line 684
    const/16 v71, 0x0

    .line 686
    const/16 v72, 0x0

    .line 688
    const/16 v73, 0x0

    .line 690
    const/16 v74, 0x0

    .line 692
    const/16 v75, 0x0

    .line 694
    const/16 v76, 0x0

    .line 696
    const/16 v77, 0x0

    .line 698
    const/16 v78, 0x0

    .line 700
    const/16 v79, 0x0

    .line 702
    const/16 v80, 0x0

    .line 704
    const/16 v81, 0x0

    .line 706
    const/16 v82, 0x0

    .line 708
    const/16 v83, 0x0

    .line 710
    const/16 v84, 0x0

    .line 712
    const/16 v85, 0x0

    .line 714
    const/16 v86, 0x0

    .line 716
    const/16 v87, 0x0

    .line 718
    const/16 v88, 0x0

    .line 720
    const/16 v89, 0x0

    .line 722
    const/16 v90, 0x0

    .line 724
    const/16 v91, 0x0

    .line 726
    const/16 v92, 0x0

    .line 728
    const/16 v93, 0x0

    .line 730
    const/16 v94, 0x0

    .line 732
    const/16 v95, 0x0

    .line 734
    const/16 v96, 0x0

    .line 736
    const/16 v97, 0x0

    .line 738
    const/16 v98, 0x0

    .line 740
    const/16 v99, 0x0

    .line 742
    const/16 v100, 0x0

    .line 744
    const/16 v101, 0x0

    .line 746
    const/16 v102, 0x0

    .line 748
    const/16 v103, 0x0

    .line 750
    const/16 v104, 0x0

    .line 752
    const/16 v105, 0x0

    .line 754
    const/16 v106, -0x20

    .line 756
    const/16 v107, -0x1

    .line 758
    const-string v19, "title1"

    .line 760
    const-string v20, "titleRes3"

    .line 762
    const-string v22, ""

    .line 764
    invoke-direct/range {v18 .. v109}, Lcom/transsion/baselib/db/download/DownloadBean;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;JIIIJJIIIIIIIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;JIJLjava/lang/String;ILjava/lang/String;Ljava/lang/String;ZZILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 767
    const/16 v5, 0xc

    .line 769
    invoke-virtual {v3, v5}, Lcom/transsion/baselib/db/download/DownloadBean;->setStatus(I)V

    .line 772
    iget-boolean v5, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->$hide:Z

    .line 774
    invoke-virtual {v3, v5}, Lcom/transsion/baselib/db/download/DownloadBean;->setMore(Z)V

    .line 777
    invoke-interface {v11, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 780
    goto :goto_b

    .line 781
    :cond_f
    check-cast v8, Ljava/util/Collection;

    .line 783
    invoke-interface {v11, v8}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 786
    :cond_10
    :goto_b
    move-object v3, v9

    .line 787
    check-cast v3, Ljava/util/Collection;

    .line 789
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 792
    move-result v5

    .line 793
    if-nez v5, :cond_12

    .line 795
    invoke-static {}, Lcom/blankj/utilcode/util/Utils;->a()Landroid/app/Application;

    .line 798
    move-result-object v5

    .line 799
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 802
    move-result-object v5

    .line 803
    sget v6, Lcom/transsnet/downloader/R$string;->str_downloaded_title:I

    .line 805
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 808
    move-result-object v5

    .line 809
    move-object/from16 v21, v5

    .line 811
    invoke-static {v5, v15}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 814
    new-instance v5, Lcom/transsion/baselib/db/download/DownloadBean;

    .line 816
    move-object/from16 v18, v5

    .line 818
    invoke-static {v13, v14}, Lkotlin/coroutines/jvm/internal/Boxing;->e(J)Ljava/lang/Long;

    .line 821
    move-result-object v23

    .line 822
    const v108, 0xffff

    .line 825
    const/16 v109, 0x0

    .line 827
    const/16 v24, 0x0

    .line 829
    const/16 v25, 0x0

    .line 831
    const/16 v26, 0x0

    .line 833
    const/16 v27, 0x0

    .line 835
    const/16 v28, 0x0

    .line 837
    const-wide/16 v29, 0x0

    .line 839
    const/16 v31, 0x0

    .line 841
    const/16 v32, 0x0

    .line 843
    const/16 v33, 0x0

    .line 845
    const-wide/16 v34, 0x0

    .line 847
    const-wide/16 v36, 0x0

    .line 849
    const/16 v38, 0x0

    .line 851
    const/16 v39, 0x0

    .line 853
    const/16 v40, 0x0

    .line 855
    const/16 v41, 0x0

    .line 857
    const/16 v42, 0x0

    .line 859
    const/16 v43, 0x0

    .line 861
    const/16 v44, 0x0

    .line 863
    const/16 v45, 0x0

    .line 865
    const/16 v46, 0x0

    .line 867
    const/16 v47, 0x0

    .line 869
    const/16 v48, 0x0

    .line 871
    const/16 v49, 0x0

    .line 873
    const/16 v50, 0x0

    .line 875
    const/16 v51, 0x0

    .line 877
    const/16 v52, 0x0

    .line 879
    const-wide/16 v53, 0x0

    .line 881
    const/16 v55, 0x0

    .line 883
    const/16 v56, 0x0

    .line 885
    const/16 v57, 0x0

    .line 887
    const/16 v58, 0x0

    .line 889
    const-wide/16 v59, 0x0

    .line 891
    const/16 v61, 0x0

    .line 893
    const/16 v62, 0x0

    .line 895
    const-wide/16 v63, 0x0

    .line 897
    const/16 v65, 0x0

    .line 899
    const-wide/16 v66, 0x0

    .line 901
    const/16 v68, 0x0

    .line 903
    const/16 v69, 0x0

    .line 905
    const/16 v70, 0x0

    .line 907
    const/16 v71, 0x0

    .line 909
    const/16 v72, 0x0

    .line 911
    const/16 v73, 0x0

    .line 913
    const/16 v74, 0x0

    .line 915
    const/16 v75, 0x0

    .line 917
    const/16 v76, 0x0

    .line 919
    const/16 v77, 0x0

    .line 921
    const/16 v78, 0x0

    .line 923
    const/16 v79, 0x0

    .line 925
    const/16 v80, 0x0

    .line 927
    const/16 v81, 0x0

    .line 929
    const/16 v82, 0x0

    .line 931
    const/16 v83, 0x0

    .line 933
    const/16 v84, 0x0

    .line 935
    const/16 v85, 0x0

    .line 937
    const/16 v86, 0x0

    .line 939
    const/16 v87, 0x0

    .line 941
    const/16 v88, 0x0

    .line 943
    const/16 v89, 0x0

    .line 945
    const/16 v90, 0x0

    .line 947
    const/16 v91, 0x0

    .line 949
    const/16 v92, 0x0

    .line 951
    const/16 v93, 0x0

    .line 953
    const/16 v94, 0x0

    .line 955
    const/16 v95, 0x0

    .line 957
    const/16 v96, 0x0

    .line 959
    const/16 v97, 0x0

    .line 961
    const/16 v98, 0x0

    .line 963
    const/16 v99, 0x0

    .line 965
    const/16 v100, 0x0

    .line 967
    const/16 v101, 0x0

    .line 969
    const/16 v102, 0x0

    .line 971
    const/16 v103, 0x0

    .line 973
    const/16 v104, 0x0

    .line 975
    const/16 v105, 0x0

    .line 977
    const/16 v106, -0x20

    .line 979
    const/16 v107, -0x1

    .line 981
    const-string v19, "title2"

    .line 983
    const-string v20, "titleRes2"

    .line 985
    const-string v22, ""

    .line 987
    invoke-direct/range {v18 .. v109}, Lcom/transsion/baselib/db/download/DownloadBean;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;JIIIJJIIIIIIIIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIILjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;JIJLjava/lang/String;ILjava/lang/String;Ljava/lang/String;ZZILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 990
    invoke-virtual {v5, v12}, Lcom/transsion/baselib/db/download/DownloadBean;->setStatus(I)V

    .line 993
    if-eqz v2, :cond_11

    .line 995
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 998
    move-result v2

    .line 999
    goto :goto_c

    .line 1000
    :cond_11
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 1003
    move-result v2

    .line 1004
    :goto_c
    invoke-virtual {v5, v2}, Lcom/transsion/baselib/db/download/DownloadBean;->setCount(I)V

    .line 1007
    invoke-interface {v11, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1010
    invoke-interface {v11, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 1013
    :cond_12
    sget-object v2, Llg/a;->a:Llg/a$a;

    .line 1015
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 1018
    move-result v3

    .line 1019
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1021
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 1024
    const-string v6, "get getListByStatus success"

    .line 1026
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1029
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1032
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1035
    move-result-object v3

    .line 1036
    const/4 v5, 0x2

    .line 1037
    const/4 v6, 0x0

    .line 1038
    invoke-static {v2, v3, v4, v5, v6}, Llg/a$a;->g(Llg/a$a;Ljava/lang/String;ZILjava/lang/Object;)V

    .line 1041
    iget-object v2, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->this$0:Lcom/transsnet/downloader/viewmodel/DownloadListManager;

    .line 1043
    invoke-static {v2, v11}, Lcom/transsnet/downloader/viewmodel/DownloadListManager;->i(Lcom/transsnet/downloader/viewmodel/DownloadListManager;Ljava/util/List;)V

    .line 1046
    invoke-static {}, Lkotlinx/coroutines/y0;->c()Lkotlinx/coroutines/a2;

    .line 1049
    move-result-object v2

    .line 1050
    new-instance v3, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1$5;

    .line 1052
    iget-object v4, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->this$0:Lcom/transsnet/downloader/viewmodel/DownloadListManager;

    .line 1054
    invoke-direct {v3, v4, v11, v6}, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1$5;-><init>(Lcom/transsnet/downloader/viewmodel/DownloadListManager;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 1057
    iput-object v11, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->L$0:Ljava/lang/Object;

    .line 1059
    iput-object v6, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->L$1:Ljava/lang/Object;

    .line 1061
    const/4 v4, 0x7

    .line 1062
    iput v4, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->label:I

    .line 1064
    invoke-static {v2, v3, v0}, Lkotlinx/coroutines/i;->g(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 1067
    move-result-object v2

    .line 1068
    if-ne v2, v1, :cond_13

    .line 1070
    return-object v1

    .line 1071
    :cond_13
    move-object v1, v11

    .line 1072
    :goto_d
    iget-object v2, v0, Lcom/transsnet/downloader/viewmodel/DownloadListManager$getList$1;->this$0:Lcom/transsnet/downloader/viewmodel/DownloadListManager;

    .line 1074
    invoke-virtual {v2}, Lcom/transsnet/downloader/viewmodel/DownloadListManager;->B()Landroidx/lifecycle/b0;

    .line 1077
    move-result-object v2

    .line 1078
    invoke-virtual {v2, v1}, Landroidx/lifecycle/b0;->n(Ljava/lang/Object;)V

    .line 1081
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1083
    return-object v1

    nop

    .line 1085
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
