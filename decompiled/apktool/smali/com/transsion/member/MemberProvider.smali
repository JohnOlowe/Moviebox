.class public final Lcom/transsion/member/MemberProvider;
.super Ljava/lang/Object;
.source "source.java"

# interfaces
.implements Lcom/transsion/memberapi/IMemberApi;


# instance fields
.field private final a:Lkotlin/Lazy;

.field private volatile b:Lcom/transsion/memberapi/MemberDetail;

.field private volatile c:Lcom/transsion/memberapi/MemberTaskInfo;

.field private final d:Lkotlinx/coroutines/flow/y0;

.field private final e:Lkotlinx/coroutines/flow/y0;

.field private f:Ljava/lang/String;

.field private g:Lcom/transsion/member/dialog/ClaimMemberDialog;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    new-instance v0, Lcom/transsion/member/o0;

    .line 6
    .line 7
    .line 8
    invoke-direct {v0}, Lcom/transsion/member/o0;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Lkotlin/LazyKt;->b(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 12
    move-result-object v0

    .line 13
    .line 14
    iput-object v0, p0, Lcom/transsion/member/MemberProvider;->a:Lkotlin/Lazy;

    .line 15
    const/4 v0, 0x0

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, Lkotlinx/coroutines/flow/j1;->a(Ljava/lang/Object;)Lkotlinx/coroutines/flow/y0;

    .line 19
    move-result-object v1

    .line 20
    .line 21
    iput-object v1, p0, Lcom/transsion/member/MemberProvider;->d:Lkotlinx/coroutines/flow/y0;

    .line 22
    .line 23
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 24
    .line 25
    .line 26
    invoke-static {v1}, Lkotlinx/coroutines/flow/j1;->a(Ljava/lang/Object;)Lkotlinx/coroutines/flow/y0;

    .line 27
    move-result-object v1

    .line 28
    .line 29
    iput-object v1, p0, Lcom/transsion/member/MemberProvider;->e:Lkotlinx/coroutines/flow/y0;

    .line 30
    .line 31
    const-string v1, ""

    .line 32
    .line 33
    iput-object v1, p0, Lcom/transsion/member/MemberProvider;->f:Ljava/lang/String;

    .line 34
    .line 35
    sget-object v1, Lcom/transsion/member/c0;->a:Lcom/transsion/member/c0;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/transsion/member/c0;->b()Lcom/tencent/mmkv/MMKV;

    .line 39
    move-result-object v1

    .line 40
    .line 41
    const-string v2, "MEMBER_JSON"

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2, v0}, Lcom/tencent/mmkv/MMKV;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 45
    move-result-object v1

    .line 46
    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    .line 50
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 51
    move-result v2

    .line 52
    .line 53
    if-nez v2, :cond_0

    .line 54
    goto :goto_0

    .line 55
    .line 56
    :cond_0
    :try_start_0
    const-class v2, Lcom/transsion/memberapi/MemberDetail;

    .line 57
    .line 58
    .line 59
    invoke-static {v1, v2}, Lcom/blankj/utilcode/util/o;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 60
    move-result-object v1

    .line 61
    .line 62
    check-cast v1, Lcom/transsion/memberapi/MemberDetail;

    .line 63
    .line 64
    iput-object v1, p0, Lcom/transsion/member/MemberProvider;->b:Lcom/transsion/memberapi/MemberDetail;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    goto :goto_1

    .line 66
    .line 67
    :catch_0
    iput-object v0, p0, Lcom/transsion/member/MemberProvider;->b:Lcom/transsion/memberapi/MemberDetail;

    .line 68
    goto :goto_1

    .line 69
    .line 70
    :cond_1
    :goto_0
    iput-object v0, p0, Lcom/transsion/member/MemberProvider;->b:Lcom/transsion/memberapi/MemberDetail;

    .line 71
    .line 72
    :goto_1
    sget-object v1, Lcom/transsion/member/c0;->a:Lcom/transsion/member/c0;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1}, Lcom/transsion/member/c0;->b()Lcom/tencent/mmkv/MMKV;

    .line 76
    move-result-object v1

    .line 77
    .line 78
    const-string v2, "MEMBER_TASK_JSON"

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, v2, v0}, Lcom/tencent/mmkv/MMKV;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 82
    move-result-object v1

    .line 83
    .line 84
    if-eqz v1, :cond_3

    .line 85
    .line 86
    :try_start_1
    sget-object v2, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    .line 87
    .line 88
    const-class v2, Lcom/transsion/memberapi/MemberTaskInfo;

    .line 89
    .line 90
    .line 91
    invoke-static {v1, v2}, Lcom/blankj/utilcode/util/o;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 92
    move-result-object v1

    .line 93
    .line 94
    check-cast v1, Lcom/transsion/memberapi/MemberTaskInfo;

    .line 95
    .line 96
    .line 97
    invoke-static {v1}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 99
    goto :goto_2

    .line 100
    :catchall_0
    move-exception v1

    .line 101
    .line 102
    sget-object v2, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    .line 103
    .line 104
    .line 105
    invoke-static {v1}, Lkotlin/ResultKt;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 106
    move-result-object v1

    .line 107
    .line 108
    .line 109
    invoke-static {v1}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    move-result-object v1

    .line 111
    .line 112
    .line 113
    :goto_2
    invoke-static {v1}, Lkotlin/Result;->isFailure-impl(Ljava/lang/Object;)Z

    .line 114
    move-result v2

    .line 115
    .line 116
    if-eqz v2, :cond_2

    .line 117
    goto :goto_3

    .line 118
    :cond_2
    move-object v0, v1

    .line 119
    .line 120
    :goto_3
    check-cast v0, Lcom/transsion/memberapi/MemberTaskInfo;

    .line 121
    .line 122
    iput-object v0, p0, Lcom/transsion/member/MemberProvider;->c:Lcom/transsion/memberapi/MemberTaskInfo;

    .line 123
    .line 124
    .line 125
    :cond_3
    invoke-virtual {p0}, Lcom/transsion/member/MemberProvider;->B()Z

    .line 126
    move-result v0

    .line 127
    .line 128
    if-eqz v0, :cond_4

    .line 129
    .line 130
    sget-object v0, Lcom/transsion/member/ObserveLoginAction;->c:Lcom/transsion/member/ObserveLoginAction$a;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0}, Lcom/transsion/member/ObserveLoginAction$a;->a()Lcom/transsion/member/ObserveLoginAction;

    .line 134
    move-result-object v0

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0}, Lcom/transsion/member/ObserveLoginAction;->j()V

    .line 138
    :cond_4
    return-void
.end method

.method public static synthetic H()Lvm/a;
    .locals 1

    .line 1
    .line 2
    .line 3
    invoke-static {}, Lcom/transsion/member/MemberProvider;->Y()Lvm/a;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic I(Lcom/transsion/member/MemberProvider;Lkotlin/jvm/functions/Function0;Lcom/transsion/memberapi/TaskRewards;)Lkotlin/Unit;
    .locals 0

    .line 1
    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/transsion/member/MemberProvider;->U(Lcom/transsion/member/MemberProvider;Lkotlin/jvm/functions/Function0;Lcom/transsion/memberapi/TaskRewards;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic J(Lkotlin/jvm/functions/Function2;Ljava/lang/String;Ljava/lang/String;)Lkotlin/Unit;
    .locals 0

    .line 1
    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/transsion/member/MemberProvider;->T(Lkotlin/jvm/functions/Function2;Ljava/lang/String;Ljava/lang/String;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic K(Lcom/transsion/member/MemberProvider;)Ljava/lang/String;
    .locals 0

    .line 1
    .line 2
    .line 3
    invoke-direct {p0}, Lcom/transsion/member/MemberProvider;->V()Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic L(Lcom/transsion/member/MemberProvider;)Ljava/lang/String;
    .locals 0

    .line 1
    .line 2
    .line 3
    invoke-direct {p0}, Lcom/transsion/member/MemberProvider;->W()Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic M(Lcom/transsion/member/MemberProvider;)Lkotlinx/coroutines/flow/y0;
    .locals 0

    .line 1
    .line 2
    iget-object p0, p0, Lcom/transsion/member/MemberProvider;->e:Lkotlinx/coroutines/flow/y0;

    .line 3
    return-object p0
.end method

.method public static final synthetic N(Lcom/transsion/member/MemberProvider;)Lcom/transsion/memberapi/MemberDetail;
    .locals 0

    .line 1
    .line 2
    iget-object p0, p0, Lcom/transsion/member/MemberProvider;->b:Lcom/transsion/memberapi/MemberDetail;

    .line 3
    return-object p0
.end method

.method public static final synthetic O(Lcom/transsion/member/MemberProvider;)Lkotlinx/coroutines/flow/y0;
    .locals 0

    .line 1
    .line 2
    iget-object p0, p0, Lcom/transsion/member/MemberProvider;->d:Lkotlinx/coroutines/flow/y0;

    .line 3
    return-object p0
.end method

.method public static final synthetic P(Lcom/transsion/member/MemberProvider;)Lcom/transsion/memberapi/MemberTaskInfo;
    .locals 0

    .line 1
    .line 2
    iget-object p0, p0, Lcom/transsion/member/MemberProvider;->c:Lcom/transsion/memberapi/MemberTaskInfo;

    .line 3
    return-object p0
.end method

.method public static final synthetic Q(Lcom/transsion/member/MemberProvider;Ljava/lang/String;)V
    .locals 0

    .line 1
    .line 2
    iput-object p1, p0, Lcom/transsion/member/MemberProvider;->f:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public static final synthetic R(Lcom/transsion/member/MemberProvider;Lcom/transsion/memberapi/MemberDetail;)V
    .locals 0

    .line 1
    .line 2
    iput-object p1, p0, Lcom/transsion/member/MemberProvider;->b:Lcom/transsion/memberapi/MemberDetail;

    .line 3
    return-void
.end method

.method public static final synthetic S(Lcom/transsion/member/MemberProvider;Lcom/transsion/memberapi/MemberTaskInfo;)V
    .locals 0

    .line 1
    .line 2
    iput-object p1, p0, Lcom/transsion/member/MemberProvider;->c:Lcom/transsion/memberapi/MemberTaskInfo;

    .line 3
    return-void
.end method

.method private static final T(Lkotlin/jvm/functions/Function2;Ljava/lang/String;Ljava/lang/String;)Lkotlin/Unit;
    .locals 0

    .line 1
    .line 2
    if-eqz p0, :cond_0

    .line 3
    .line 4
    .line 5
    invoke-interface {p0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    :cond_0
    sget-object p0, Luh/b;->a:Luh/b$a;

    .line 8
    .line 9
    if-nez p2, :cond_1

    .line 10
    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0

    .line 13
    .line 14
    .line 15
    :cond_1
    invoke-virtual {p0, p2}, Luh/b$a;->e(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method

.method private static final U(Lcom/transsion/member/MemberProvider;Lkotlin/jvm/functions/Function0;Lcom/transsion/memberapi/TaskRewards;)Lkotlin/Unit;
    .locals 2

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/member/MemberProvider;->d:Lkotlinx/coroutines/flow/y0;

    .line 3
    const/4 v1, 0x0

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1}, Lkotlinx/coroutines/flow/y0;->setValue(Ljava/lang/Object;)V

    .line 7
    .line 8
    iget-object p0, p0, Lcom/transsion/member/MemberProvider;->e:Lkotlinx/coroutines/flow/y0;

    .line 9
    .line 10
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 11
    .line 12
    .line 13
    invoke-interface {p0, v0}, Lkotlinx/coroutines/flow/y0;->setValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2}, Lcom/transsion/memberapi/TaskRewards;->getTips()Ljava/lang/String;

    .line 19
    move-result-object p0

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    sget-object p0, Luh/b;->a:Luh/b$a;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p2}, Lcom/transsion/memberapi/TaskRewards;->getTips()Ljava/lang/String;

    .line 27
    move-result-object p2

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p2}, Luh/b$a;->e(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    :cond_0
    if-eqz p1, :cond_1

    .line 33
    .line 34
    .line 35
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 36
    .line 37
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    return-object p0
.end method

.method private final V()Ljava/lang/String;
    .locals 2

    .line 1
    .line 2
    const-class v0, Lcom/transsion/member/MemberProvider;

    .line 3
    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    .line 8
    const-string v1, "getSimpleName(...)"

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    return-object v0
.end method

.method private final W()Ljava/lang/String;
    .locals 6

    .line 1
    .line 2
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 3
    .line 4
    const-string v1, "yyyyMMdd"

    .line 5
    .line 6
    .line 7
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 8
    move-result-object v2

    .line 9
    .line 10
    .line 11
    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 12
    .line 13
    new-instance v1, Ljava/util/Date;

    .line 14
    .line 15
    .line 16
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 17
    move-result-object v2

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2}, Ljava/util/Calendar;->getTimeInMillis()J

    .line 21
    move-result-wide v2

    .line 22
    .line 23
    .line 24
    const v4, 0xdbba00

    .line 25
    int-to-long v4, v4

    .line 26
    sub-long/2addr v2, v4

    .line 27
    .line 28
    .line 29
    invoke-direct {v1, v2, v3}, Ljava/util/Date;-><init>(J)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 33
    move-result-object v0

    .line 34
    .line 35
    const-string v1, "format(...)"

    .line 36
    .line 37
    .line 38
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    return-object v0
.end method

.method private final X()Lvm/a;
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/member/MemberProvider;->a:Lkotlin/Lazy;

    .line 3
    .line 4
    .line 5
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    .line 8
    check-cast v0, Lvm/a;

    .line 9
    return-object v0
.end method

.method private static final Y()Lvm/a;
    .locals 2

    .line 1
    .line 2
    sget-object v0, Lzg/c;->e:Lzg/c$a;

    .line 3
    .line 4
    .line 5
    invoke-virtual {v0}, Lzg/c$a;->a()Lzg/c;

    .line 6
    move-result-object v0

    .line 7
    .line 8
    const-class v1, Lvm/a;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lzg/c;->h(Ljava/lang/Class;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    .line 14
    check-cast v0, Lvm/a;

    .line 15
    return-object v0
.end method


# virtual methods
.method public A(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V
    .locals 2

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/member/MemberProvider;->d:Lkotlinx/coroutines/flow/y0;

    .line 3
    .line 4
    .line 5
    invoke-interface {v0}, Lkotlinx/coroutines/flow/y0;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    .line 8
    check-cast v0, Lcom/transsion/memberapi/MemberTaskItem;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/transsion/member/p0;

    .line 13
    .line 14
    .line 15
    invoke-direct {v1, p1}, Lcom/transsion/member/p0;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 16
    .line 17
    new-instance p1, Lcom/transsion/member/q0;

    .line 18
    .line 19
    .line 20
    invoke-direct {p1, p0, p2}, Lcom/transsion/member/q0;-><init>(Lcom/transsion/member/MemberProvider;Lkotlin/jvm/functions/Function0;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0, v1, p1}, Lcom/transsion/member/MemberProvider;->l(Lcom/transsion/memberapi/MemberTaskItem;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V

    .line 24
    :cond_0
    return-void
.end method

.method public B()Z
    .locals 3

    .line 1
    .line 2
    sget-object v0, Lcom/transsion/member/c0;->a:Lcom/transsion/member/c0;

    .line 3
    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/transsion/member/c0;->b()Lcom/tencent/mmkv/MMKV;

    .line 6
    move-result-object v0

    .line 7
    .line 8
    const-string v1, "kv_is_enable_member"

    .line 9
    const/4 v2, 0x1

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Lcom/tencent/mmkv/MMKV;->getBoolean(Ljava/lang/String;Z)Z

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public C(Lkotlin/jvm/functions/Function0;)V
    .locals 7

    .line 1
    .line 2
    .line 3
    invoke-static {}, Lkotlinx/coroutines/y0;->b()Lkotlinx/coroutines/i0;

    .line 4
    move-result-object v0

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lkotlinx/coroutines/o0;->a(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/n0;

    .line 8
    move-result-object v1

    .line 9
    .line 10
    new-instance v4, Lcom/transsion/member/MemberProvider$checkShowAdState$1;

    .line 11
    const/4 v0, 0x0

    .line 12
    .line 13
    .line 14
    invoke-direct {v4, p0, p1, v0}, Lcom/transsion/member/MemberProvider$checkShowAdState$1;-><init>(Lcom/transsion/member/MemberProvider;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)V

    .line 15
    const/4 v5, 0x3

    .line 16
    const/4 v6, 0x0

    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    .line 20
    .line 21
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->d(Lkotlinx/coroutines/n0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/t1;

    .line 22
    return-void
.end method

.method public D()I
    .locals 3

    const/4 v0, 0x5

    return v0

    .line 1
    .line 2
    sget-object v0, Lcom/transsion/member/c0;->a:Lcom/transsion/member/c0;

    .line 3
    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/transsion/member/c0;->b()Lcom/tencent/mmkv/MMKV;

    .line 6
    move-result-object v0

    .line 7
    .line 8
    const-string v1, "kv_parallel_download_task_num"

    .line 9
    const/4 v2, 0x1

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Lcom/tencent/mmkv/MMKV;->getInt(Ljava/lang/String;I)I

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public E(Lzm/e;)V
    .locals 1

    .line 1
    .line 2
    const-string v0, "listener"

    .line 3
    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    sget-object v0, Lcom/transsion/member/ObserveLoginAction;->c:Lcom/transsion/member/ObserveLoginAction$a;

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/transsion/member/ObserveLoginAction$a;->a()Lcom/transsion/member/ObserveLoginAction;

    .line 11
    move-result-object v0

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/transsion/member/ObserveLoginAction;->e(Lzm/e;)V

    .line 15
    return-void
.end method

.method public F(Lcom/transsion/memberapi/MemberRemindData;)Z
    .locals 2

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/member/MemberProvider;->b:Lcom/transsion/memberapi/MemberDetail;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/transsion/memberapi/MemberDetail;->getMemberInfo()Lcom/transsion/memberapi/MemberInfo;

    .line 8
    move-result-object v0

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/transsion/memberapi/MemberInfo;->getDaysLeft()Ljava/lang/Integer;

    .line 14
    move-result-object v0

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 20
    move-result v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    .line 24
    :goto_0
    sget-object v1, Lcom/transsion/member/a1;->a:Lcom/transsion/member/a1;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, p1, v0}, Lcom/transsion/member/a1;->a(Lcom/transsion/memberapi/MemberRemindData;I)Z

    .line 28
    move-result p1

    .line 29
    return p1
.end method

.method public G()V
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/member/MemberProvider;->g:Lcom/transsion/member/dialog/ClaimMemberDialog;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/transsion/member/dialog/ClaimMemberDialog;->r0()V

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    .line 10
    iput-object v0, p0, Lcom/transsion/member/MemberProvider;->g:Lcom/transsion/member/dialog/ClaimMemberDialog;

    .line 11
    return-void
.end method

.method public a(Landroid/app/Activity;Lcom/transsion/memberapi/MemberSource;Lzm/b;ZLjava/lang/String;)V
    .locals 1

    .line 1
    .line 2
    const-string v0, "sceneId"

    .line 3
    .line 4
    .line 5
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/transsion/member/MemberProvider;->B()Z

    .line 9
    move-result v0

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    sget-object p1, Lcom/transsion/member/a;->a:Lcom/transsion/member/a;

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/transsion/member/MemberProvider;->V()Ljava/lang/String;

    .line 17
    move-result-object p2

    .line 18
    .line 19
    new-instance p3, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string p2, " --> startMemberPage() --> \u5f53\u524d\u4e0d\u5f00\u53d1\u4f1a\u5458\u529f\u80fd"

    .line 28
    .line 29
    .line 30
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    move-result-object p2

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, p2}, Lcom/transsion/member/a;->b(Ljava/lang/String;)V

    .line 38
    return-void

    .line 39
    .line 40
    :cond_0
    sget-object v0, Lcom/transsion/member/dialog/MemberMiddleStateDialog;->h:Lcom/transsion/member/dialog/MemberMiddleStateDialog$a;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, p4}, Lcom/transsion/member/dialog/MemberMiddleStateDialog$a;->a(Z)Lcom/transsion/member/dialog/MemberMiddleStateDialog;

    .line 44
    move-result-object p4

    .line 45
    .line 46
    .line 47
    invoke-virtual {p4, p3}, Lcom/transsion/member/dialog/MemberMiddleStateDialog;->p0(Lzm/b;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p4, p2}, Lcom/transsion/member/dialog/MemberMiddleStateDialog;->q0(Lcom/transsion/memberapi/MemberSource;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p4, p5}, Lcom/transsion/member/dialog/MemberMiddleStateDialog;->r0(Ljava/lang/String;)V

    .line 54
    .line 55
    const-string p2, "MemberMiddleStateDialog"

    .line 56
    .line 57
    .line 58
    invoke-virtual {p4, p1, p2}, Lcom/transsion/baseui/dialog/BaseDialog;->k0(Landroid/content/Context;Ljava/lang/String;)V

    .line 59
    return-void
.end method

.method public b()Lcom/transsion/memberapi/MemberDetail;
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/member/MemberProvider;->b:Lcom/transsion/memberapi/MemberDetail;

    .line 3
    return-object v0
.end method

.method public c()Z
    .locals 1

    const/4 v0, 0x1

    return v0

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/member/MemberProvider;->b:Lcom/transsion/memberapi/MemberDetail;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/transsion/memberapi/MemberDetail;->getMemberInfo()Lcom/transsion/memberapi/MemberInfo;

    .line 8
    move-result-object v0

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/transsion/memberapi/MemberInfo;->isActive()Z

    .line 14
    move-result v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    return v0
.end method

.method public d()Lkotlinx/coroutines/flow/i1;
    .locals 1

    .line 1
    .line 2
    iget-object v0, p0, Lcom/transsion/member/MemberProvider;->e:Lkotlinx/coroutines/flow/y0;

    .line 3
    return-object v0
.end method

.method public e(Lcom/transsion/memberapi/MemberSceneType;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6

    .line 1
    .line 2
    instance-of v0, p4, Lcom/transsion/member/MemberProvider$checkMemberRights$1;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p4

    .line 6
    .line 7
    check-cast v0, Lcom/transsion/member/MemberProvider$checkMemberRights$1;

    .line 8
    .line 9
    iget v1, v0, Lcom/transsion/member/MemberProvider$checkMemberRights$1;->label:I

    .line 10
    .line 11
    const/high16 v2, -0x80000000

    .line 12
    .line 13
    and-int v3, v1, v2

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    .line 18
    iput v1, v0, Lcom/transsion/member/MemberProvider$checkMemberRights$1;->label:I

    .line 19
    goto :goto_0

    .line 20
    .line 21
    :cond_0
    new-instance v0, Lcom/transsion/member/MemberProvider$checkMemberRights$1;

    .line 22
    .line 23
    .line 24
    invoke-direct {v0, p0, p4}, Lcom/transsion/member/MemberProvider$checkMemberRights$1;-><init>(Lcom/transsion/member/MemberProvider;Lkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    :goto_0
    iget-object p4, v0, Lcom/transsion/member/MemberProvider$checkMemberRights$1;->result:Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->f()Ljava/lang/Object;

    .line 30
    move-result-object v1

    .line 31
    .line 32
    iget v2, v0, Lcom/transsion/member/MemberProvider$checkMemberRights$1;->label:I

    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    const/4 v5, 0x0

    .line 36
    .line 37
    if-eqz v2, :cond_3

    .line 38
    .line 39
    if-eq v2, v4, :cond_2

    .line 40
    .line 41
    if-ne v2, v3, :cond_1

    .line 42
    .line 43
    .line 44
    invoke-static {p4}, Lkotlin/ResultKt;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    goto/16 :goto_6

    .line 47
    .line 48
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    .line 53
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    throw p1

    .line 55
    .line 56
    :cond_2
    iget-object p1, v0, Lcom/transsion/member/MemberProvider$checkMemberRights$1;->L$0:Ljava/lang/Object;

    .line 57
    move-object p3, p1

    .line 58
    .line 59
    check-cast p3, Lkotlin/jvm/functions/Function1;

    .line 60
    .line 61
    .line 62
    :try_start_0
    invoke-static {p4}, Lkotlin/ResultKt;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    goto :goto_2

    .line 64
    :catchall_0
    move-exception p1

    .line 65
    goto :goto_3

    .line 66
    .line 67
    .line 68
    :cond_3
    invoke-static {p4}, Lkotlin/ResultKt;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    new-instance p4, Lcom/google/gson/JsonObject;

    .line 71
    .line 72
    .line 73
    invoke-direct {p4}, Lcom/google/gson/JsonObject;-><init>()V

    .line 74
    .line 75
    if-eqz p1, :cond_4

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1}, Lcom/transsion/memberapi/MemberSceneType;->getValue()Ljava/lang/String;

    .line 79
    move-result-object p1

    .line 80
    goto :goto_1

    .line 81
    :cond_4
    move-object p1, v5

    .line 82
    .line 83
    :goto_1
    const-string v2, "sceneType"

    .line 84
    .line 85
    .line 86
    invoke-virtual {p4, v2, p1}, Lcom/google/gson/JsonObject;->addProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    if-eqz p2, :cond_5

    .line 89
    .line 90
    const-string p1, "resolution"

    .line 91
    .line 92
    .line 93
    invoke-virtual {p4, p1, p2}, Lcom/google/gson/JsonObject;->addProperty(Ljava/lang/String;Ljava/lang/Number;)V

    .line 94
    .line 95
    :cond_5
    sget-object p1, Lokhttp3/RequestBody;->Companion:Lokhttp3/RequestBody$Companion;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p4}, Lcom/google/gson/JsonElement;->toString()Ljava/lang/String;

    .line 99
    move-result-object p2

    .line 100
    .line 101
    const-string p4, "toString(...)"

    .line 102
    .line 103
    .line 104
    invoke-static {p2, p4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    .line 106
    sget-object p4, Lokhttp3/MediaType;->Companion:Lokhttp3/MediaType$Companion;

    .line 107
    .line 108
    const-string v2, "application/json"

    .line 109
    .line 110
    .line 111
    invoke-virtual {p4, v2}, Lokhttp3/MediaType$Companion;->parse(Ljava/lang/String;)Lokhttp3/MediaType;

    .line 112
    move-result-object p4

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1, p2, p4}, Lokhttp3/RequestBody$Companion;->create(Ljava/lang/String;Lokhttp3/MediaType;)Lokhttp3/RequestBody;

    .line 116
    move-result-object p1

    .line 117
    .line 118
    :try_start_1
    sget-object p2, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    .line 119
    .line 120
    .line 121
    invoke-direct {p0}, Lcom/transsion/member/MemberProvider;->X()Lvm/a;

    .line 122
    move-result-object p2

    .line 123
    .line 124
    sget-object p4, Lvg/a;->a:Lvg/a$a;

    .line 125
    .line 126
    .line 127
    invoke-virtual {p4}, Lvg/a$a;->a()Ljava/lang/String;

    .line 128
    move-result-object p4

    .line 129
    .line 130
    iput-object p3, v0, Lcom/transsion/member/MemberProvider$checkMemberRights$1;->L$0:Ljava/lang/Object;

    .line 131
    .line 132
    iput v4, v0, Lcom/transsion/member/MemberProvider$checkMemberRights$1;->label:I

    .line 133
    .line 134
    .line 135
    invoke-interface {p2, p4, p1, v0}, Lvm/a;->s(Ljava/lang/String;Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 136
    move-result-object p4

    .line 137
    .line 138
    if-ne p4, v1, :cond_6

    .line 139
    return-object v1

    .line 140
    .line 141
    :cond_6
    :goto_2
    check-cast p4, Lcom/tn/lib/net/bean/BaseDto;

    .line 142
    .line 143
    .line 144
    invoke-static {p4}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 146
    goto :goto_4

    .line 147
    .line 148
    :goto_3
    sget-object p2, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    .line 149
    .line 150
    .line 151
    invoke-static {p1}, Lkotlin/ResultKt;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 152
    move-result-object p1

    .line 153
    .line 154
    .line 155
    invoke-static {p1}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    move-result-object p1

    .line 157
    .line 158
    .line 159
    :goto_4
    invoke-static {p1}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 160
    move-result-object p2

    .line 161
    .line 162
    if-nez p2, :cond_7

    .line 163
    goto :goto_5

    .line 164
    .line 165
    :cond_7
    sget-object p1, Lcom/transsion/member/a;->a:Lcom/transsion/member/a;

    .line 166
    .line 167
    .line 168
    invoke-direct {p0}, Lcom/transsion/member/MemberProvider;->V()Ljava/lang/String;

    .line 169
    move-result-object p4

    .line 170
    .line 171
    new-instance v2, Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    const-string p4, " --> checkMemberRights() ---> getOrElse() --> it = "

    .line 180
    .line 181
    .line 182
    invoke-virtual {v2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 189
    move-result-object p2

    .line 190
    .line 191
    .line 192
    invoke-virtual {p1, p2}, Lcom/transsion/member/a;->b(Ljava/lang/String;)V

    .line 193
    move-object p1, v5

    .line 194
    .line 195
    :goto_5
    check-cast p1, Lcom/tn/lib/net/bean/BaseDto;

    .line 196
    .line 197
    if-eqz p3, :cond_8

    .line 198
    .line 199
    .line 200
    invoke-static {}, Lkotlinx/coroutines/y0;->c()Lkotlinx/coroutines/a2;

    .line 201
    move-result-object p2

    .line 202
    .line 203
    new-instance p4, Lcom/transsion/member/MemberProvider$checkMemberRights$2$1;

    .line 204
    .line 205
    .line 206
    invoke-direct {p4, p3, p1, v5}, Lcom/transsion/member/MemberProvider$checkMemberRights$2$1;-><init>(Lkotlin/jvm/functions/Function1;Lcom/tn/lib/net/bean/BaseDto;Lkotlin/coroutines/Continuation;)V

    .line 207
    .line 208
    iput-object v5, v0, Lcom/transsion/member/MemberProvider$checkMemberRights$1;->L$0:Ljava/lang/Object;

    .line 209
    .line 210
    iput v3, v0, Lcom/transsion/member/MemberProvider$checkMemberRights$1;->label:I

    .line 211
    .line 212
    .line 213
    invoke-static {p2, p4, v0}, Lkotlinx/coroutines/i;->g(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 214
    move-result-object p1

    .line 215
    .line 216
    if-ne p1, v1, :cond_8

    .line 217
    return-object v1

    .line 218
    .line 219
    :cond_8
    :goto_6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 220
    return-object p1
.end method

.method public f()Z
    .locals 3

    const/4 v0, 0x1

    return v0

    .line 1
    .line 2
    sget-object v0, Lcom/transsion/member/c0;->a:Lcom/transsion/member/c0;

    .line 3
    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/transsion/member/c0;->b()Lcom/tencent/mmkv/MMKV;

    .line 6
    move-result-object v0

    .line 7
    .line 8
    const-string v1, "kv_is_pay_enable_member"

    .line 9
    const/4 v2, 0x0

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Lcom/tencent/mmkv/MMKV;->getBoolean(Ljava/lang/String;Z)Z

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public g()Z
    .locals 3

    const/4 v0, 0x1

    return v0

    .line 1
    .line 2
    sget-object v0, Lcom/transsion/member/c0;->a:Lcom/transsion/member/c0;

    .line 3
    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/transsion/member/c0;->b()Lcom/tencent/mmkv/MMKV;

    .line 6
    move-result-object v0

    .line 7
    .line 8
    const-string v1, "kv_is_skip_ad"

    .line 9
    const/4 v2, 0x0

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Lcom/tencent/mmkv/MMKV;->getBoolean(Ljava/lang/String;Z)Z

    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method public h()V
    .locals 2

    .line 1
    .line 2
    .line 3
    invoke-direct {p0}, Lcom/transsion/member/MemberProvider;->X()Lvm/a;

    .line 4
    move-result-object v0

    .line 5
    .line 6
    sget-object v1, Lvg/a;->a:Lvg/a$a;

    .line 7
    .line 8
    .line 9
    invoke-virtual {v1}, Lvg/a$a;->a()Ljava/lang/String;

    .line 10
    move-result-object v1

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lvm/a;->v(Ljava/lang/String;)Lio/reactivex/rxjava3/core/j;

    .line 14
    move-result-object v0

    .line 15
    .line 16
    sget-object v1, Lsg/d;->a:Lsg/d;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Lsg/d;->c()Lio/reactivex/rxjava3/core/n;

    .line 20
    move-result-object v1

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->f(Lio/reactivex/rxjava3/core/n;)Lio/reactivex/rxjava3/core/j;

    .line 24
    move-result-object v0

    .line 25
    .line 26
    new-instance v1, Lcom/transsion/member/MemberProvider$b;

    .line 27
    .line 28
    .line 29
    invoke-direct {v1, p0}, Lcom/transsion/member/MemberProvider$b;-><init>(Lcom/transsion/member/MemberProvider;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->subscribe(Lio/reactivex/rxjava3/core/o;)V

    .line 33
    return-void
.end method

.method public i()V
    .locals 1

    .line 1
    .line 2
    sget-object v0, Lxm/k;->a:Lxm/k;

    .line 3
    .line 4
    .line 5
    invoke-virtual {v0}, Lxm/k;->Y()V

    .line 6
    return-void
.end method

.method public j(Landroidx/fragment/app/Fragment;)Z
    .locals 0

    .line 1
    .line 2
    instance-of p1, p1, Lcom/transsion/member/MemberFragment;

    .line 3
    return p1
.end method

.method public k(Lcom/transsion/memberapi/MemberDetail;)V
    .locals 0

    .line 1
    .line 2
    iput-object p1, p0, Lcom/transsion/member/MemberProvider;->b:Lcom/transsion/memberapi/MemberDetail;

    .line 3
    return-void
.end method

.method public l(Lcom/transsion/memberapi/MemberTaskItem;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V
    .locals 5

    .line 1
    .line 2
    const-string v0, "item"

    .line 3
    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    new-instance v0, Lorg/json/JSONObject;

    .line 8
    .line 9
    .line 10
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 11
    .line 12
    sget-object v1, Lcom/transsion/member/a;->a:Lcom/transsion/member/a;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/transsion/memberapi/MemberTaskItem;->getTaskId()Ljava/lang/String;

    .line 16
    move-result-object v2

    .line 17
    .line 18
    new-instance v3, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    const-string v4, "claimTaskReward taskId: "

    .line 24
    .line 25
    .line 26
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    move-result-object v2

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v2}, Lcom/transsion/member/a;->a(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/transsion/memberapi/MemberTaskItem;->getTaskId()Ljava/lang/String;

    .line 40
    move-result-object p1

    .line 41
    .line 42
    if-nez p1, :cond_0

    .line 43
    const/4 p1, 0x0

    .line 44
    .line 45
    .line 46
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    move-result-object p1

    .line 48
    .line 49
    :cond_0
    const-string v1, "taskId"

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 53
    .line 54
    sget-object p1, Lokhttp3/RequestBody;->Companion:Lokhttp3/RequestBody$Companion;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 58
    move-result-object v0

    .line 59
    .line 60
    const-string v1, "toString(...)"

    .line 61
    .line 62
    .line 63
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    sget-object v1, Lokhttp3/MediaType;->Companion:Lokhttp3/MediaType$Companion;

    .line 66
    .line 67
    const-string v2, "application/json"

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, v2}, Lokhttp3/MediaType$Companion;->parse(Ljava/lang/String;)Lokhttp3/MediaType;

    .line 71
    move-result-object v1

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v0, v1}, Lokhttp3/RequestBody$Companion;->create(Ljava/lang/String;Lokhttp3/MediaType;)Lokhttp3/RequestBody;

    .line 75
    move-result-object p1

    .line 76
    .line 77
    .line 78
    invoke-direct {p0}, Lcom/transsion/member/MemberProvider;->X()Lvm/a;

    .line 79
    move-result-object v0

    .line 80
    .line 81
    sget-object v1, Lvg/a;->a:Lvg/a$a;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1}, Lvg/a$a;->a()Ljava/lang/String;

    .line 85
    move-result-object v1

    .line 86
    .line 87
    .line 88
    invoke-interface {v0, v1, p1}, Lvm/a;->o(Ljava/lang/String;Lokhttp3/RequestBody;)Lio/reactivex/rxjava3/core/j;

    .line 89
    move-result-object p1

    .line 90
    .line 91
    sget-object v0, Lsg/d;->a:Lsg/d;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, Lsg/d;->c()Lio/reactivex/rxjava3/core/n;

    .line 95
    move-result-object v0

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, v0}, Lio/reactivex/rxjava3/core/j;->f(Lio/reactivex/rxjava3/core/n;)Lio/reactivex/rxjava3/core/j;

    .line 99
    move-result-object p1

    .line 100
    .line 101
    new-instance v0, Lcom/transsion/member/MemberProvider$a;

    .line 102
    .line 103
    .line 104
    invoke-direct {v0, p2, p3}, Lcom/transsion/member/MemberProvider$a;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v0}, Lio/reactivex/rxjava3/core/j;->subscribe(Lio/reactivex/rxjava3/core/o;)V

    .line 108
    return-void
.end method

.method public m(Lkotlin/jvm/functions/Function1;)V
    .locals 3

    .line 1
    .line 2
    const-string v0, "callback"

    .line 3
    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/transsion/member/MemberProvider;->X()Lvm/a;

    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x3

    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1, v1, v2, v1}, Lvm/a$a;->g(Lvm/a;Ljava/lang/String;Lokhttp3/RequestBody;ILjava/lang/Object;)Lio/reactivex/rxjava3/core/j;

    .line 15
    move-result-object v0

    .line 16
    .line 17
    sget-object v1, Lsg/d;->a:Lsg/d;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Lsg/d;->c()Lio/reactivex/rxjava3/core/n;

    .line 21
    move-result-object v1

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->f(Lio/reactivex/rxjava3/core/n;)Lio/reactivex/rxjava3/core/j;

    .line 25
    move-result-object v0

    .line 26
    .line 27
    new-instance v1, Lcom/transsion/member/MemberProvider$f;

    .line 28
    .line 29
    .line 30
    invoke-direct {v1, p1}, Lcom/transsion/member/MemberProvider$f;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->subscribe(Lio/reactivex/rxjava3/core/o;)V

    .line 34
    return-void
.end method

.method public n(Lcom/transsion/memberapi/OpType;Lkotlin/jvm/functions/Function1;)V
    .locals 3

    .line 1
    .line 2
    const-string v0, "opType"

    .line 3
    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    new-instance v1, Lcom/google/gson/JsonObject;

    .line 8
    .line 9
    .line 10
    invoke-direct {v1}, Lcom/google/gson/JsonObject;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/transsion/memberapi/OpType;->getValue()Ljava/lang/String;

    .line 14
    move-result-object p1

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v0, p1}, Lcom/google/gson/JsonObject;->addProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    sget-object p1, Lokhttp3/RequestBody;->Companion:Lokhttp3/RequestBody$Companion;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/google/gson/JsonElement;->toString()Ljava/lang/String;

    .line 23
    move-result-object v0

    .line 24
    .line 25
    const-string v1, "toString(...)"

    .line 26
    .line 27
    .line 28
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    sget-object v1, Lokhttp3/MediaType;->Companion:Lokhttp3/MediaType$Companion;

    .line 31
    .line 32
    const-string v2, "application/json"

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v2}, Lokhttp3/MediaType$Companion;->parse(Ljava/lang/String;)Lokhttp3/MediaType;

    .line 36
    move-result-object v1

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0, v1}, Lokhttp3/RequestBody$Companion;->create(Ljava/lang/String;Lokhttp3/MediaType;)Lokhttp3/RequestBody;

    .line 40
    move-result-object p1

    .line 41
    .line 42
    .line 43
    invoke-direct {p0}, Lcom/transsion/member/MemberProvider;->X()Lvm/a;

    .line 44
    move-result-object v0

    .line 45
    .line 46
    sget-object v1, Lvg/a;->a:Lvg/a$a;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Lvg/a$a;->a()Ljava/lang/String;

    .line 50
    move-result-object v1

    .line 51
    .line 52
    .line 53
    invoke-interface {v0, v1, p1}, Lvm/a;->l(Ljava/lang/String;Lokhttp3/RequestBody;)Lio/reactivex/rxjava3/core/j;

    .line 54
    move-result-object p1

    .line 55
    .line 56
    sget-object v0, Lsg/d;->a:Lsg/d;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Lsg/d;->c()Lio/reactivex/rxjava3/core/n;

    .line 60
    move-result-object v0

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v0}, Lio/reactivex/rxjava3/core/j;->f(Lio/reactivex/rxjava3/core/n;)Lio/reactivex/rxjava3/core/j;

    .line 64
    move-result-object p1

    .line 65
    .line 66
    new-instance v0, Lcom/transsion/member/MemberProvider$i;

    .line 67
    .line 68
    .line 69
    invoke-direct {v0, p2}, Lcom/transsion/member/MemberProvider$i;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v0}, Lio/reactivex/rxjava3/core/j;->subscribe(Lio/reactivex/rxjava3/core/o;)V

    .line 73
    return-void
.end method

.method public o(Ljava/lang/Integer;Lzm/a;)V
    .locals 2

    .line 1
    .line 2
    sget-object p1, Lcom/transsion/member/a;->a:Lcom/transsion/member/a;

    .line 3
    .line 4
    .line 5
    invoke-direct {p0}, Lcom/transsion/member/MemberProvider;->V()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v0, " --> showCheckResolutionRightsDialog() --> \u8fd9\u91cc\u4e0d\u9700\u8981\u5224\u65ad\u4e86\uff0c\u7edf\u4e00\u4e0b\u8f7d\u7684\u65f6\u5019\u4f1a\u6709\u6821\u9a8c "

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    move-result-object v0

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Lcom/transsion/member/a;->a(Ljava/lang/String;)V

    .line 27
    .line 28
    if-eqz p2, :cond_0

    .line 29
    .line 30
    .line 31
    invoke-interface {p2}, Lzm/a;->e()V

    .line 32
    :cond_0
    return-void
.end method

.method public p()V
    .locals 2

    .line 1
    .line 2
    .line 3
    invoke-direct {p0}, Lcom/transsion/member/MemberProvider;->X()Lvm/a;

    .line 4
    move-result-object v0

    .line 5
    .line 6
    sget-object v1, Lvg/a;->a:Lvg/a$a;

    .line 7
    .line 8
    .line 9
    invoke-virtual {v1}, Lvg/a$a;->a()Ljava/lang/String;

    .line 10
    move-result-object v1

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lvm/a;->p(Ljava/lang/String;)Lio/reactivex/rxjava3/core/j;

    .line 14
    move-result-object v0

    .line 15
    .line 16
    sget-object v1, Lsg/d;->a:Lsg/d;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Lsg/d;->c()Lio/reactivex/rxjava3/core/n;

    .line 20
    move-result-object v1

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->f(Lio/reactivex/rxjava3/core/n;)Lio/reactivex/rxjava3/core/j;

    .line 24
    move-result-object v0

    .line 25
    .line 26
    new-instance v1, Lcom/transsion/member/MemberProvider$e;

    .line 27
    .line 28
    .line 29
    invoke-direct {v1, p0}, Lcom/transsion/member/MemberProvider$e;-><init>(Lcom/transsion/member/MemberProvider;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->subscribe(Lio/reactivex/rxjava3/core/o;)V

    .line 33
    return-void
.end method

.method public q()V
    .locals 1

    .line 1
    .line 2
    sget-object v0, Lxm/k;->a:Lxm/k;

    .line 3
    .line 4
    .line 5
    invoke-virtual {v0}, Lxm/k;->a0()V

    .line 6
    return-void
.end method

.method public r()Landroidx/fragment/app/Fragment;
    .locals 1

    .line 1
    .line 2
    const-string v0, "/member/MemberPremiumFragment"

    .line 3
    .line 4
    .line 5
    invoke-static {v0}, Lcom/therouter/TheRouter;->c(Ljava/lang/String;)Lcom/therouter/router/Navigator;

    .line 6
    move-result-object v0

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/therouter/router/Navigator;->k()Landroidx/fragment/app/Fragment;

    .line 10
    move-result-object v0

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    new-instance v0, Lcom/transsion/baseui/fragment/EmptyFragment;

    .line 15
    .line 16
    .line 17
    invoke-direct {v0}, Lcom/transsion/baseui/fragment/EmptyFragment;-><init>()V

    .line 18
    :cond_0
    return-object v0
.end method

.method public s(Lzm/c;)V
    .locals 2

    .line 1
    .line 2
    .line 3
    invoke-direct {p0}, Lcom/transsion/member/MemberProvider;->X()Lvm/a;

    .line 4
    move-result-object v0

    .line 5
    .line 6
    sget-object v1, Lvg/a;->a:Lvg/a$a;

    .line 7
    .line 8
    .line 9
    invoke-virtual {v1}, Lvg/a$a;->a()Ljava/lang/String;

    .line 10
    move-result-object v1

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lvm/a;->u(Ljava/lang/String;)Lio/reactivex/rxjava3/core/j;

    .line 14
    move-result-object v0

    .line 15
    .line 16
    sget-object v1, Lsg/d;->a:Lsg/d;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Lsg/d;->c()Lio/reactivex/rxjava3/core/n;

    .line 20
    move-result-object v1

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->f(Lio/reactivex/rxjava3/core/n;)Lio/reactivex/rxjava3/core/j;

    .line 24
    move-result-object v0

    .line 25
    .line 26
    new-instance v1, Lcom/transsion/member/MemberProvider$g;

    .line 27
    .line 28
    .line 29
    invoke-direct {v1, p0}, Lcom/transsion/member/MemberProvider$g;-><init>(Lcom/transsion/member/MemberProvider;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->h(Llz/f;)Lio/reactivex/rxjava3/core/j;

    .line 33
    move-result-object v0

    .line 34
    .line 35
    new-instance v1, Lcom/transsion/member/MemberProvider$h;

    .line 36
    .line 37
    .line 38
    invoke-direct {v1, p0, p1}, Lcom/transsion/member/MemberProvider$h;-><init>(Lcom/transsion/member/MemberProvider;Lzm/c;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->subscribe(Lio/reactivex/rxjava3/core/o;)V

    .line 42
    return-void
.end method

.method public t(Lzm/e;)V
    .locals 1

    .line 1
    .line 2
    const-string v0, "listener"

    .line 3
    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    sget-object v0, Lcom/transsion/member/ObserveLoginAction;->c:Lcom/transsion/member/ObserveLoginAction$a;

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/transsion/member/ObserveLoginAction$a;->a()Lcom/transsion/member/ObserveLoginAction;

    .line 11
    move-result-object v0

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/transsion/member/ObserveLoginAction;->n(Lzm/e;)V

    .line 15
    return-void
.end method

.method public u(Lzm/c;)V
    .locals 2

    .line 1
    .line 2
    .line 3
    invoke-direct {p0}, Lcom/transsion/member/MemberProvider;->X()Lvm/a;

    .line 4
    move-result-object v0

    .line 5
    .line 6
    sget-object v1, Lvg/a;->a:Lvg/a$a;

    .line 7
    .line 8
    .line 9
    invoke-virtual {v1}, Lvg/a$a;->a()Ljava/lang/String;

    .line 10
    move-result-object v1

    .line 11
    .line 12
    .line 13
    invoke-interface {v0, v1}, Lvm/a;->r(Ljava/lang/String;)Lio/reactivex/rxjava3/core/j;

    .line 14
    move-result-object v0

    .line 15
    .line 16
    sget-object v1, Lsg/d;->a:Lsg/d;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Lsg/d;->c()Lio/reactivex/rxjava3/core/n;

    .line 20
    move-result-object v1

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->f(Lio/reactivex/rxjava3/core/n;)Lio/reactivex/rxjava3/core/j;

    .line 24
    move-result-object v0

    .line 25
    .line 26
    sget-object v1, Lcom/transsion/member/MemberProvider$c;->a:Lcom/transsion/member/MemberProvider$c;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->h(Llz/f;)Lio/reactivex/rxjava3/core/j;

    .line 30
    move-result-object v0

    .line 31
    .line 32
    new-instance v1, Lcom/transsion/member/MemberProvider$d;

    .line 33
    .line 34
    .line 35
    invoke-direct {v1, p1}, Lcom/transsion/member/MemberProvider$d;-><init>(Lzm/c;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->subscribe(Lio/reactivex/rxjava3/core/o;)V

    .line 39
    return-void
.end method

.method public v()V
    .locals 1

    .line 1
    .line 2
    sget-object v0, Lxm/k;->a:Lxm/k;

    .line 3
    .line 4
    .line 5
    invoke-virtual {v0}, Lxm/k;->W()V

    .line 6
    return-void
.end method

.method public w(Landroid/app/Activity;Lcom/transsion/memberapi/MemberSource;Lcom/transsion/memberapi/MemberCheckResult;Lzm/b;)V
    .locals 1

    .line 1
    .line 2
    const-string v0, "source"

    .line 3
    .line 4
    .line 5
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    const-string v0, "callback"

    .line 8
    .line 9
    .line 10
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    new-instance v0, Lcom/transsion/member/dialog/MemberGuideDialog;

    .line 13
    .line 14
    .line 15
    invoke-direct {v0}, Lcom/transsion/member/dialog/MemberGuideDialog;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p4}, Lcom/transsion/member/dialog/MemberGuideDialog;->r0(Lzm/b;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p2}, Lcom/transsion/member/dialog/MemberGuideDialog;->w0(Lcom/transsion/memberapi/MemberSource;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p3}, Lcom/transsion/member/dialog/MemberGuideDialog;->v0(Lcom/transsion/memberapi/MemberCheckResult;)V

    .line 25
    .line 26
    const-string p2, "MemberGuideDialog"

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p1, p2}, Lcom/transsion/baseui/dialog/BaseDialog;->k0(Landroid/content/Context;Ljava/lang/String;)V

    .line 30
    return-void
.end method

.method public x(F)V
    .locals 4

    .line 1
    .line 2
    sget-object v0, Lcom/transsion/member/a;->a:Lcom/transsion/member/a;

    .line 3
    .line 4
    iget-object v1, p0, Lcom/transsion/member/MemberProvider;->d:Lkotlinx/coroutines/flow/y0;

    .line 5
    .line 6
    .line 7
    invoke-interface {v1}, Lkotlinx/coroutines/flow/y0;->getValue()Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    .line 10
    new-instance v2, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    const-string v3, "checkMemberShipShow data:"

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    move-result-object v1

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lcom/transsion/member/a;->a(Ljava/lang/String;)V

    .line 29
    .line 30
    :try_start_0
    iget-object v0, p0, Lcom/transsion/member/MemberProvider;->d:Lkotlinx/coroutines/flow/y0;

    .line 31
    .line 32
    .line 33
    invoke-interface {v0}, Lkotlinx/coroutines/flow/y0;->getValue()Ljava/lang/Object;

    .line 34
    move-result-object v0

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    new-instance v0, Lcom/transsion/member/dialog/ClaimMemberDialog;

    .line 39
    .line 40
    .line 41
    invoke-direct {v0}, Lcom/transsion/member/dialog/ClaimMemberDialog;-><init>()V

    .line 42
    .line 43
    iget-object v1, p0, Lcom/transsion/member/MemberProvider;->d:Lkotlinx/coroutines/flow/y0;

    .line 44
    .line 45
    .line 46
    invoke-interface {v1}, Lkotlinx/coroutines/flow/y0;->getValue()Ljava/lang/Object;

    .line 47
    move-result-object v1

    .line 48
    .line 49
    check-cast v1, Lcom/transsion/memberapi/MemberTaskItem;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Lcom/transsion/member/dialog/ClaimMemberDialog;->y0(Lcom/transsion/memberapi/MemberTaskItem;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p1}, Lcom/blankj/utilcode/util/a0;->a(F)I

    .line 56
    move-result p1

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, p1}, Lcom/transsion/member/dialog/ClaimMemberDialog;->z0(I)V

    .line 60
    .line 61
    .line 62
    invoke-static {}, Lcom/blankj/utilcode/util/a;->b()Landroid/app/Activity;

    .line 63
    move-result-object p1

    .line 64
    .line 65
    const-string v1, "ClaimMemberDialog"

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, p1, v1}, Lcom/transsion/baseui/dialog/BaseDialog;->k0(Landroid/content/Context;Ljava/lang/String;)V

    .line 69
    .line 70
    iput-object v0, p0, Lcom/transsion/member/MemberProvider;->g:Lcom/transsion/member/dialog/ClaimMemberDialog;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    goto :goto_0

    .line 72
    :catch_0
    move-exception p1

    .line 73
    .line 74
    sget-object v0, Lcom/transsion/member/a;->a:Lcom/transsion/member/a;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 78
    move-result-object p1

    .line 79
    .line 80
    new-instance v1, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    const-string v2, "checkMemberShipShow error:"

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    move-result-object p1

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, p1}, Lcom/transsion/member/a;->b(Ljava/lang/String;)V

    .line 99
    :cond_0
    :goto_0
    return-void
.end method

.method public y(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lzm/k;)V
    .locals 1

    .line 1
    .line 2
    const-string v0, "title"

    .line 3
    .line 4
    .line 5
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    const-string v0, "buttonTitle"

    .line 8
    .line 9
    .line 10
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    new-instance v0, Lcom/transsion/member/dialog/PurchaseSucceedDialog;

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, p2, p3, p4}, Lcom/transsion/member/dialog/PurchaseSucceedDialog;-><init>(Ljava/lang/String;Ljava/lang/String;Lzm/k;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p4}, Lcom/transsion/member/dialog/PurchaseSucceedDialog;->s0(Lzm/k;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p2}, Lcom/transsion/member/dialog/PurchaseSucceedDialog;->t0(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p3}, Lcom/transsion/member/dialog/PurchaseSucceedDialog;->r0(Ljava/lang/String;)V

    .line 25
    .line 26
    const-string p2, "PurchaseSucceedDialog"

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p1, p2}, Lcom/transsion/baseui/dialog/BaseDialog;->k0(Landroid/content/Context;Ljava/lang/String;)V

    .line 30
    return-void
.end method

.method public z(Lcom/transsion/memberapi/MemberSceneType;Ljava/lang/Integer;Lzm/a;)V
    .locals 1

    .line 1
    .line 2
    const-string v0, "sceneType"

    .line 3
    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    new-instance v0, Lcom/transsion/member/dialog/CheckMemberRightsLoadingDialog;

    .line 8
    .line 9
    .line 10
    invoke-direct {v0}, Lcom/transsion/member/dialog/CheckMemberRightsLoadingDialog;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p3}, Lcom/transsion/member/dialog/CheckMemberRightsLoadingDialog;->u0(Lzm/a;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1, p2}, Lcom/transsion/member/dialog/CheckMemberRightsLoadingDialog;->v0(Lcom/transsion/memberapi/MemberSceneType;Ljava/lang/Integer;)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/blankj/utilcode/util/a;->b()Landroid/app/Activity;

    .line 20
    move-result-object p1

    .line 21
    .line 22
    const-string p2, "CheckMemberRightsDialog"

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p1, p2}, Lcom/transsion/baseui/dialog/BaseDialog;->k0(Landroid/content/Context;Ljava/lang/String;)V

    .line 26
    return-void
.end method
