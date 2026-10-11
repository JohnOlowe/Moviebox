.class public final Lcom/transsion/postdetail/shorttv/c;
.super Ljava/lang/Object;
.source "source.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/transsion/postdetail/shorttv/c$a;
    }
.end annotation


# static fields
.field public static final a:Lcom/transsion/postdetail/shorttv/c$a;

.field private static final b:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/transsion/postdetail/shorttv/c$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/transsion/postdetail/shorttv/c$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 7
    sput-object v0, Lcom/transsion/postdetail/shorttv/c;->a:Lcom/transsion/postdetail/shorttv/c$a;

    .line 9
    new-instance v0, Lcom/transsion/postdetail/shorttv/b;

    .line 11
    invoke-direct {v0}, Lcom/transsion/postdetail/shorttv/b;-><init>()V

    .line 14
    invoke-static {v0}, Lkotlin/LazyKt;->b(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lcom/transsion/postdetail/shorttv/c;->b:Lkotlin/Lazy;

    .line 20
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic a()Lcom/transsion/postdetail/shorttv/c;
    .locals 1

    .line 1
    invoke-static {}, Lcom/transsion/postdetail/shorttv/c;->c()Lcom/transsion/postdetail/shorttv/c;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic b()Lkotlin/Lazy;
    .locals 1

    .line 1
    sget-object v0, Lcom/transsion/postdetail/shorttv/c;->b:Lkotlin/Lazy;

    .line 3
    return-object v0
.end method

.method private static final c()Lcom/transsion/postdetail/shorttv/c;
    .locals 1

    .line 1
    new-instance v0, Lcom/transsion/postdetail/shorttv/c;

    .line 3
    invoke-direct {v0}, Lcom/transsion/postdetail/shorttv/c;-><init>()V

    .line 6
    return-object v0
.end method


# virtual methods
.method public final d(Lcom/therouter/router/RouteItem;Lbg/b;)V
    .locals 11

    .line 1
    const-string v0, "is_music_liked_fragment"

    .line 3
    const-string v1, "postcard"

    .line 5
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    const-string v1, "callback"

    .line 10
    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    sget-object v1, Lcom/transsion/baselib/report/l;->a:Lcom/transsion/baselib/report/l;

    .line 15
    invoke-virtual {v1}, Lcom/transsion/baselib/report/l;->m()Ljava/util/List;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/lang/Iterable;

    .line 21
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 24
    move-result-object v1

    .line 25
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    move-result v2

    .line 29
    const/4 v3, 0x0

    .line 30
    const/4 v4, 0x2

    .line 31
    const/4 v5, 0x0

    .line 32
    if-eqz v2, :cond_1

    .line 34
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    move-result-object v2

    .line 38
    move-object v6, v2

    .line 39
    check-cast v6, Landroid/app/Activity;

    .line 41
    invoke-virtual {v6}, Landroid/app/Activity;->getLocalClassName()Ljava/lang/String;

    .line 44
    move-result-object v6

    .line 45
    const-string v7, "getLocalClassName(...)"

    .line 47
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    const-string v7, "MainActivity"

    .line 52
    invoke-static {v6, v7, v3, v4, v5}, Lkotlin/text/StringsKt;->c0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    .line 55
    move-result v6

    .line 56
    if-eqz v6, :cond_0

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    move-object v2, v5

    .line 60
    :goto_0
    check-cast v2, Landroid/app/Activity;

    .line 62
    if-nez v2, :cond_2

    .line 64
    sget-object v1, Lcom/transsion/baselib/report/l;->a:Lcom/transsion/baselib/report/l;

    .line 66
    invoke-virtual {v1}, Lcom/transsion/baselib/report/l;->o()Landroid/app/Activity;

    .line 69
    move-result-object v2

    .line 70
    :cond_2
    invoke-virtual {p1}, Lcom/therouter/router/RouteItem;->getPath()Ljava/lang/String;

    .line 73
    move-result-object v1

    .line 74
    const-string v6, "/movie/detail"

    .line 76
    invoke-static {v1, v6}, Lkotlin/jvm/internal/Intrinsics;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 79
    move-result v1

    .line 80
    const-string v6, "/playvideo/music_detail"

    .line 82
    const-string v7, "subject_type"

    .line 84
    if-eqz v1, :cond_9

    .line 86
    :try_start_0
    invoke-virtual {p1}, Lcom/therouter/router/RouteItem;->getExtras()Landroid/os/Bundle;

    .line 89
    move-result-object v1

    .line 90
    const-string v8, "ts_enter"

    .line 92
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 95
    move-result-wide v9

    .line 96
    invoke-virtual {v1, v8, v9, v10}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 99
    sget-object v8, Lcom/transsion/moviedetailapi/SubjectType;->MOVIE:Lcom/transsion/moviedetailapi/SubjectType;

    .line 101
    invoke-virtual {v8}, Lcom/transsion/moviedetailapi/SubjectType;->getValue()I

    .line 104
    move-result v8

    .line 105
    invoke-virtual {v1, v7, v8}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 108
    move-result v7

    .line 109
    const-string v8, "without_intercept"

    .line 111
    invoke-virtual {v1, v8, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 114
    move-result v8

    .line 115
    sget-object v9, Lox/e;->a:Lox/e$a;

    .line 117
    invoke-virtual {v9}, Lox/e$a;->b()Lox/e;

    .line 120
    move-result-object v9

    .line 121
    const/4 v10, 0x1

    .line 122
    invoke-static {v9, v3, v10, v5}, Lox/e$b;->a(Lox/e;ZILjava/lang/Object;)V

    .line 125
    if-nez v8, :cond_4

    .line 127
    sget-object v3, Lcom/transsion/moviedetailapi/SubjectType;->SHORT_TV:Lcom/transsion/moviedetailapi/SubjectType;

    .line 129
    invoke-virtual {v3}, Lcom/transsion/moviedetailapi/SubjectType;->getValue()I

    .line 132
    move-result v3

    .line 133
    if-ne v7, v3, :cond_4

    .line 135
    if-eqz v2, :cond_3

    .line 137
    invoke-virtual {v2}, Landroid/app/Activity;->isDestroyed()Z

    .line 140
    move-result v0

    .line 141
    if-nez v0, :cond_3

    .line 143
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 146
    move-result v0

    .line 147
    if-nez v0, :cond_3

    .line 149
    sget-object v0, Lls/a;->a:Lls/a;

    .line 151
    invoke-virtual {v0}, Lls/a;->b()Ljava/lang/String;

    .line 154
    move-result-object v0

    .line 155
    invoke-static {v0}, Lcom/therouter/TheRouter;->c(Ljava/lang/String;)Lcom/therouter/router/Navigator;

    .line 158
    move-result-object v0

    .line 159
    invoke-virtual {p1}, Lcom/therouter/router/RouteItem;->getExtras()Landroid/os/Bundle;

    .line 162
    move-result-object v1

    .line 163
    invoke-static {v0, v1}, Lak/k;->b(Lcom/therouter/router/Navigator;Landroid/os/Bundle;)Lcom/therouter/router/Navigator;

    .line 166
    move-result-object v0

    .line 167
    invoke-static {v0, v2, v5, v4, v5}, Lcom/therouter/router/Navigator;->x(Lcom/therouter/router/Navigator;Landroid/content/Context;Lbg/c;ILjava/lang/Object;)V

    .line 170
    :cond_3
    invoke-static {p2}, Lxj/b;->a(Lbg/b;)V

    .line 173
    goto/16 :goto_6

    .line 175
    :cond_4
    sget-object v3, Lcom/transsion/moviedetailapi/SubjectType;->MUSIC:Lcom/transsion/moviedetailapi/SubjectType;

    .line 177
    invoke-virtual {v3}, Lcom/transsion/moviedetailapi/SubjectType;->getValue()I

    .line 180
    move-result v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 181
    if-ne v7, v3, :cond_6

    .line 183
    :try_start_1
    sget-object v3, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    .line 185
    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 188
    move-result v1

    .line 189
    invoke-virtual {p1}, Lcom/therouter/router/RouteItem;->getExtras()Landroid/os/Bundle;

    .line 192
    move-result-object v3

    .line 193
    invoke-virtual {v3, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 196
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 198
    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 201
    goto :goto_1

    .line 202
    :catchall_0
    move-exception v0

    .line 203
    :try_start_2
    sget-object v1, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    .line 205
    invoke-static {v0}, Lkotlin/ResultKt;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 208
    move-result-object v0

    .line 209
    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    .line 212
    :goto_1
    if-eqz v2, :cond_5

    .line 214
    invoke-virtual {v2}, Landroid/app/Activity;->isDestroyed()Z

    .line 217
    move-result v0

    .line 218
    if-nez v0, :cond_5

    .line 220
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 223
    move-result v0

    .line 224
    if-nez v0, :cond_5

    .line 226
    invoke-static {v6}, Lcom/therouter/TheRouter;->c(Ljava/lang/String;)Lcom/therouter/router/Navigator;

    .line 229
    move-result-object v0

    .line 230
    invoke-virtual {p1}, Lcom/therouter/router/RouteItem;->getExtras()Landroid/os/Bundle;

    .line 233
    move-result-object v1

    .line 234
    invoke-static {v0, v1}, Lak/k;->b(Lcom/therouter/router/Navigator;Landroid/os/Bundle;)Lcom/therouter/router/Navigator;

    .line 237
    move-result-object v0

    .line 238
    invoke-static {v0, v2, v5, v4, v5}, Lcom/therouter/router/Navigator;->x(Lcom/therouter/router/Navigator;Landroid/content/Context;Lbg/c;ILjava/lang/Object;)V

    .line 241
    :cond_5
    invoke-static {p2}, Lxj/b;->a(Lbg/b;)V

    .line 244
    goto/16 :goto_6

    .line 246
    :cond_6
    sget-object v0, Lak/t;->a:Lak/t;

    .line 248
    invoke-virtual {v0}, Lak/t;->b()Z

    .line 251
    move-result v0

    .line 252
    if-eqz v0, :cond_8

    .line 254
    if-eqz v2, :cond_7

    .line 256
    invoke-virtual {v2}, Landroid/app/Activity;->isDestroyed()Z

    .line 259
    move-result v0

    .line 260
    if-nez v0, :cond_7

    .line 262
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 265
    move-result v0

    .line 266
    if-nez v0, :cond_7

    .line 268
    const-string v0, "/playvideo/detail"

    .line 270
    invoke-static {v0}, Lcom/therouter/TheRouter;->c(Ljava/lang/String;)Lcom/therouter/router/Navigator;

    .line 273
    move-result-object v0

    .line 274
    invoke-virtual {p1}, Lcom/therouter/router/RouteItem;->getExtras()Landroid/os/Bundle;

    .line 277
    move-result-object v1

    .line 278
    invoke-static {v0, v1}, Lak/k;->b(Lcom/therouter/router/Navigator;Landroid/os/Bundle;)Lcom/therouter/router/Navigator;

    .line 281
    move-result-object v0

    .line 282
    invoke-static {v0, v2, v5, v4, v5}, Lcom/therouter/router/Navigator;->x(Lcom/therouter/router/Navigator;Landroid/content/Context;Lbg/c;ILjava/lang/Object;)V

    .line 285
    :cond_7
    invoke-static {p2}, Lxj/b;->a(Lbg/b;)V

    .line 288
    goto/16 :goto_6

    .line 290
    :cond_8
    invoke-interface {p2, p1}, Lbg/b;->a(Lcom/therouter/router/RouteItem;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 293
    goto/16 :goto_6

    .line 295
    :catch_0
    invoke-interface {p2, p1}, Lbg/b;->a(Lcom/therouter/router/RouteItem;)V

    .line 298
    goto :goto_6

    .line 299
    :cond_9
    invoke-virtual {p1}, Lcom/therouter/router/RouteItem;->getPath()Ljava/lang/String;

    .line 302
    move-result-object v0

    .line 303
    const-string v1, "/video/detail"

    .line 305
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 308
    move-result v0

    .line 309
    if-eqz v0, :cond_d

    .line 311
    :try_start_3
    sget-object v0, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    .line 313
    invoke-virtual {p1}, Lcom/therouter/router/RouteItem;->getExtras()Landroid/os/Bundle;

    .line 316
    move-result-object v0

    .line 317
    sget-object v1, Lcom/transsion/moviedetailapi/SubjectType;->MOVIE:Lcom/transsion/moviedetailapi/SubjectType;

    .line 319
    invoke-virtual {v1}, Lcom/transsion/moviedetailapi/SubjectType;->getValue()I

    .line 322
    move-result v1

    .line 323
    invoke-virtual {v0, v7, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 326
    move-result v0

    .line 327
    sget-object v1, Lcom/transsion/moviedetailapi/SubjectType;->MUSIC:Lcom/transsion/moviedetailapi/SubjectType;

    .line 329
    invoke-virtual {v1}, Lcom/transsion/moviedetailapi/SubjectType;->getValue()I

    .line 332
    move-result v1

    .line 333
    if-ne v0, v1, :cond_b

    .line 335
    if-eqz v2, :cond_a

    .line 337
    invoke-virtual {v2}, Landroid/app/Activity;->isDestroyed()Z

    .line 340
    move-result v0

    .line 341
    if-nez v0, :cond_a

    .line 343
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 346
    move-result v0

    .line 347
    if-nez v0, :cond_a

    .line 349
    invoke-static {v6}, Lcom/therouter/TheRouter;->c(Ljava/lang/String;)Lcom/therouter/router/Navigator;

    .line 352
    move-result-object v0

    .line 353
    invoke-virtual {p1}, Lcom/therouter/router/RouteItem;->getExtras()Landroid/os/Bundle;

    .line 356
    move-result-object v1

    .line 357
    invoke-static {v0, v1}, Lak/k;->b(Lcom/therouter/router/Navigator;Landroid/os/Bundle;)Lcom/therouter/router/Navigator;

    .line 360
    move-result-object v0

    .line 361
    invoke-static {v0, v2, v5, v4, v5}, Lcom/therouter/router/Navigator;->x(Lcom/therouter/router/Navigator;Landroid/content/Context;Lbg/c;ILjava/lang/Object;)V

    .line 364
    goto :goto_2

    .line 365
    :catchall_1
    move-exception v0

    .line 366
    goto :goto_4

    .line 367
    :cond_a
    :goto_2
    invoke-static {p2}, Lxj/b;->a(Lbg/b;)V

    .line 370
    goto :goto_3

    .line 371
    :cond_b
    invoke-interface {p2, p1}, Lbg/b;->a(Lcom/therouter/router/RouteItem;)V

    .line 374
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 376
    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    .line 379
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 380
    goto :goto_5

    .line 381
    :goto_4
    sget-object v1, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    .line 383
    invoke-static {v0}, Lkotlin/ResultKt;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 386
    move-result-object v0

    .line 387
    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    .line 390
    move-result-object v0

    .line 391
    :goto_5
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 394
    move-result-object v0

    .line 395
    if-nez v0, :cond_c

    .line 397
    goto :goto_6

    .line 398
    :cond_c
    invoke-interface {p2, p1}, Lbg/b;->a(Lcom/therouter/router/RouteItem;)V

    .line 401
    goto :goto_6

    .line 402
    :cond_d
    invoke-interface {p2, p1}, Lbg/b;->a(Lcom/therouter/router/RouteItem;)V

    .line 405
    :goto_6
    return-void
.end method
