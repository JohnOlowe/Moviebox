.class Lcom/transsion/transfer/androidasync/http/v$b;
.super Ljava/lang/Object;
.source "source.java"

# interfaces
.implements Lcom/transsion/transfer/androidasync/v$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/transsion/transfer/androidasync/http/v;->f(Lcom/transsion/transfer/androidasync/http/g$c;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field a:Lcom/transsion/transfer/androidasync/http/Headers;

.field b:Ljava/lang/String;

.field final synthetic c:Lcom/transsion/transfer/androidasync/http/g$c;

.field final synthetic d:Lcom/transsion/transfer/androidasync/http/v;


# direct methods
.method constructor <init>(Lcom/transsion/transfer/androidasync/http/v;Lcom/transsion/transfer/androidasync/http/g$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/transsion/transfer/androidasync/http/v$b;->d:Lcom/transsion/transfer/androidasync/http/v;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/transsion/transfer/androidasync/http/v$b;->c:Lcom/transsion/transfer/androidasync/http/g$c;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance p1, Lcom/transsion/transfer/androidasync/http/Headers;

    .line 9
    .line 10
    invoke-direct {p1}, Lcom/transsion/transfer/androidasync/http/Headers;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/transsion/transfer/androidasync/http/v$b;->a:Lcom/transsion/transfer/androidasync/http/Headers;

    .line 14
    .line 15
    return-void
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 6

    .line 1
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/transsion/transfer/androidasync/http/v$b;->b:Ljava/lang/String;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lcom/transsion/transfer/androidasync/http/v$b;->b:Ljava/lang/String;

    .line 10
    .line 11
    goto/16 :goto_3

    .line 12
    .line 13
    :catch_0
    move-exception p1

    .line 14
    goto/16 :goto_2

    .line 15
    .line 16
    :cond_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lcom/transsion/transfer/androidasync/http/v$b;->a:Lcom/transsion/transfer/androidasync/http/Headers;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Lcom/transsion/transfer/androidasync/http/Headers;->b(Ljava/lang/String;)Lcom/transsion/transfer/androidasync/http/Headers;

    .line 25
    .line 26
    .line 27
    goto/16 :goto_3

    .line 28
    .line 29
    :cond_1
    iget-object p1, p0, Lcom/transsion/transfer/androidasync/http/v$b;->b:Ljava/lang/String;

    .line 30
    .line 31
    const-string v0, " "

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    array-length v0, p1

    .line 39
    const/4 v2, 0x2

    .line 40
    if-lt v0, v2, :cond_6

    .line 41
    .line 42
    iget-object v0, p0, Lcom/transsion/transfer/androidasync/http/v$b;->c:Lcom/transsion/transfer/androidasync/http/g$c;

    .line 43
    .line 44
    iget-object v0, v0, Lcom/transsion/transfer/androidasync/http/g$c;->g:Lcom/transsion/transfer/androidasync/http/g$i;

    .line 45
    .line 46
    iget-object v3, p0, Lcom/transsion/transfer/androidasync/http/v$b;->a:Lcom/transsion/transfer/androidasync/http/Headers;

    .line 47
    .line 48
    invoke-interface {v0, v3}, Lcom/transsion/transfer/androidasync/http/g$i;->y(Lcom/transsion/transfer/androidasync/http/Headers;)Lcom/transsion/transfer/androidasync/http/g$i;

    .line 49
    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    aget-object v3, p1, v0

    .line 53
    .line 54
    iget-object v4, p0, Lcom/transsion/transfer/androidasync/http/v$b;->c:Lcom/transsion/transfer/androidasync/http/g$c;

    .line 55
    .line 56
    iget-object v4, v4, Lcom/transsion/transfer/androidasync/http/g$c;->g:Lcom/transsion/transfer/androidasync/http/g$i;

    .line 57
    .line 58
    invoke-interface {v4, v3}, Lcom/transsion/transfer/androidasync/http/g$i;->k(Ljava/lang/String;)Lcom/transsion/transfer/androidasync/http/g$i;

    .line 59
    .line 60
    .line 61
    iget-object v4, p0, Lcom/transsion/transfer/androidasync/http/v$b;->c:Lcom/transsion/transfer/androidasync/http/g$c;

    .line 62
    .line 63
    iget-object v4, v4, Lcom/transsion/transfer/androidasync/http/g$c;->g:Lcom/transsion/transfer/androidasync/http/g$i;

    .line 64
    .line 65
    const/4 v5, 0x1

    .line 66
    aget-object v5, p1, v5

    .line 67
    .line 68
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    invoke-interface {v4, v5}, Lcom/transsion/transfer/androidasync/http/g$i;->c(I)Lcom/transsion/transfer/androidasync/http/g$i;

    .line 73
    .line 74
    .line 75
    iget-object v4, p0, Lcom/transsion/transfer/androidasync/http/v$b;->c:Lcom/transsion/transfer/androidasync/http/g$c;

    .line 76
    .line 77
    iget-object v4, v4, Lcom/transsion/transfer/androidasync/http/g$c;->g:Lcom/transsion/transfer/androidasync/http/g$i;

    .line 78
    .line 79
    array-length v5, p1

    .line 80
    if-ne v5, v1, :cond_2

    .line 81
    .line 82
    aget-object p1, p1, v2

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    const-string p1, ""

    .line 86
    .line 87
    :goto_0
    invoke-interface {v4, p1}, Lcom/transsion/transfer/androidasync/http/g$i;->u(Ljava/lang/String;)Lcom/transsion/transfer/androidasync/http/g$i;

    .line 88
    .line 89
    .line 90
    iget-object p1, p0, Lcom/transsion/transfer/androidasync/http/v$b;->c:Lcom/transsion/transfer/androidasync/http/g$c;

    .line 91
    .line 92
    iget-object p1, p1, Lcom/transsion/transfer/androidasync/http/g$c;->i:Lbv/a;

    .line 93
    .line 94
    const/4 v1, 0x0

    .line 95
    invoke-interface {p1, v1}, Lbv/a;->g(Ljava/lang/Exception;)V

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, Lcom/transsion/transfer/androidasync/http/v$b;->c:Lcom/transsion/transfer/androidasync/http/g$c;

    .line 99
    .line 100
    iget-object p1, p1, Lcom/transsion/transfer/androidasync/http/g$c;->g:Lcom/transsion/transfer/androidasync/http/g$i;

    .line 101
    .line 102
    invoke-interface {p1}, Lcom/transsion/transfer/androidasync/http/g$i;->socket()Lcom/transsion/transfer/androidasync/j;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    if-nez p1, :cond_3

    .line 107
    .line 108
    return-void

    .line 109
    :cond_3
    iget-object v2, p0, Lcom/transsion/transfer/androidasync/http/v$b;->c:Lcom/transsion/transfer/androidasync/http/g$c;

    .line 110
    .line 111
    iget-object v2, v2, Lcom/transsion/transfer/androidasync/http/g$e;->b:Lcom/transsion/transfer/androidasync/http/j;

    .line 112
    .line 113
    invoke-virtual {v2}, Lcom/transsion/transfer/androidasync/http/j;->q()Z

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    if-nez v2, :cond_4

    .line 118
    .line 119
    invoke-interface {p1}, Lcom/transsion/transfer/androidasync/j;->a()Lcom/transsion/transfer/androidasync/AsyncServer;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-static {p1, v1}, Lcom/transsion/transfer/androidasync/http/HttpUtil$EndEmitter;->P(Lcom/transsion/transfer/androidasync/AsyncServer;Ljava/lang/Exception;)Lcom/transsion/transfer/androidasync/http/HttpUtil$EndEmitter;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    goto :goto_1

    .line 128
    :cond_4
    iget-object v2, p0, Lcom/transsion/transfer/androidasync/http/v$b;->c:Lcom/transsion/transfer/androidasync/http/g$c;

    .line 129
    .line 130
    iget-object v2, v2, Lcom/transsion/transfer/androidasync/http/g$c;->g:Lcom/transsion/transfer/androidasync/http/g$i;

    .line 131
    .line 132
    invoke-interface {v2}, Lcom/transsion/transfer/androidasync/http/g$i;->b()I

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    invoke-static {v2}, Lcom/transsion/transfer/androidasync/http/v;->i(I)Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    if-eqz v2, :cond_5

    .line 141
    .line 142
    invoke-interface {p1}, Lcom/transsion/transfer/androidasync/j;->a()Lcom/transsion/transfer/androidasync/AsyncServer;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-static {p1, v1}, Lcom/transsion/transfer/androidasync/http/HttpUtil$EndEmitter;->P(Lcom/transsion/transfer/androidasync/AsyncServer;Ljava/lang/Exception;)Lcom/transsion/transfer/androidasync/http/HttpUtil$EndEmitter;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    goto :goto_1

    .line 151
    :cond_5
    invoke-static {v3}, Lcom/transsion/transfer/androidasync/http/Protocol;->get(Ljava/lang/String;)Lcom/transsion/transfer/androidasync/http/Protocol;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    iget-object v2, p0, Lcom/transsion/transfer/androidasync/http/v$b;->a:Lcom/transsion/transfer/androidasync/http/Headers;

    .line 156
    .line 157
    invoke-static {p1, v1, v2, v0}, Lcom/transsion/transfer/androidasync/http/HttpUtil;->c(Lcom/transsion/transfer/androidasync/p;Lcom/transsion/transfer/androidasync/http/Protocol;Lcom/transsion/transfer/androidasync/http/Headers;Z)Lcom/transsion/transfer/androidasync/p;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    :goto_1
    iget-object v0, p0, Lcom/transsion/transfer/androidasync/http/v$b;->c:Lcom/transsion/transfer/androidasync/http/g$c;

    .line 162
    .line 163
    iget-object v0, v0, Lcom/transsion/transfer/androidasync/http/g$c;->g:Lcom/transsion/transfer/androidasync/http/g$i;

    .line 164
    .line 165
    invoke-interface {v0, p1}, Lcom/transsion/transfer/androidasync/http/g$i;->m(Lcom/transsion/transfer/androidasync/p;)Lcom/transsion/transfer/androidasync/http/g$i;

    .line 166
    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_6
    new-instance p1, Ljava/lang/Exception;

    .line 170
    .line 171
    new-instance v0, Ljava/io/IOException;

    .line 172
    .line 173
    const-string v1, "Not HTTP"

    .line 174
    .line 175
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 179
    .line 180
    .line 181
    throw p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 182
    :goto_2
    iget-object v0, p0, Lcom/transsion/transfer/androidasync/http/v$b;->c:Lcom/transsion/transfer/androidasync/http/g$c;

    .line 183
    .line 184
    iget-object v0, v0, Lcom/transsion/transfer/androidasync/http/g$c;->i:Lbv/a;

    .line 185
    .line 186
    invoke-interface {v0, p1}, Lbv/a;->g(Ljava/lang/Exception;)V

    .line 187
    .line 188
    .line 189
    :goto_3
    return-void
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
.end method
