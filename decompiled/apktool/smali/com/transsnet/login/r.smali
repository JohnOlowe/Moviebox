.class public final Lcom/transsnet/login/r;
.super Ljava/lang/Object;
.source "source.java"

# interfaces
.implements Lcom/transsnet/loginapi/ILoginApi;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/transsnet/login/r$a;
    }
.end annotation


# static fields
.field public static final g:Lcom/transsnet/login/r$a;

.field private static final h:Lkotlin/Lazy;


# instance fields
.field private a:Landroid/content/Context;

.field private final b:Ljava/lang/Object;

.field private volatile c:Lcom/transsnet/loginapi/bean/UserInfo;

.field private final d:Ljava/util/List;

.field private final e:Lkotlin/Lazy;

.field private final f:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/transsnet/login/r$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/transsnet/login/r$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 7
    sput-object v0, Lcom/transsnet/login/r;->g:Lcom/transsnet/login/r$a;

    .line 9
    sget-object v0, Lkotlin/LazyThreadSafetyMode;->SYNCHRONIZED:Lkotlin/LazyThreadSafetyMode;

    .line 11
    new-instance v1, Lcom/transsnet/login/o;

    .line 13
    invoke-direct {v1}, Lcom/transsnet/login/o;-><init>()V

    .line 16
    invoke-static {v0, v1}, Lkotlin/LazyKt;->a(Lkotlin/LazyThreadSafetyMode;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Lcom/transsnet/login/r;->h:Lkotlin/Lazy;

    .line 22
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/transsnet/login/r;->b:Ljava/lang/Object;

    .line 11
    const-string v0, "create"

    .line 13
    invoke-direct {p0, v0}, Lcom/transsnet/login/r;->I(Ljava/lang/String;)Lcom/transsnet/loginapi/bean/UserInfo;

    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/transsnet/login/r;->c:Lcom/transsnet/loginapi/bean/UserInfo;

    .line 19
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 21
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 24
    iput-object v0, p0, Lcom/transsnet/login/r;->d:Ljava/util/List;

    .line 26
    new-instance v0, Lcom/transsnet/login/m;

    .line 28
    invoke-direct {v0}, Lcom/transsnet/login/m;-><init>()V

    .line 31
    invoke-static {v0}, Lkotlin/LazyKt;->b(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Lcom/transsnet/login/r;->e:Lkotlin/Lazy;

    .line 37
    iget-object v0, p0, Lcom/transsnet/login/r;->c:Lcom/transsnet/loginapi/bean/UserInfo;

    .line 39
    invoke-direct {p0, v0}, Lcom/transsnet/login/r;->S(Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 42
    const/4 v0, 0x0

    .line 43
    const/4 v1, 0x2

    .line 44
    const-string v2, "created"

    .line 46
    invoke-static {p0, v2, v0, v1, v0}, Lcom/transsnet/login/r;->K(Lcom/transsnet/login/r;Ljava/lang/String;Lcom/transsnet/loginapi/bean/UserInfo;ILjava/lang/Object;)V

    .line 49
    const-string v0, "X-User"

    .line 51
    iput-object v0, p0, Lcom/transsnet/login/r;->f:Ljava/lang/String;

    .line 53
    return-void
.end method

.method public static final synthetic A(Lcom/transsnet/login/r;Lcom/transsnet/loginapi/bean/UserInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/transsnet/login/r;->O(Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 4
    return-void
.end method

.method public static final synthetic B(Lcom/transsnet/login/r;Lcom/transsnet/loginapi/bean/UserInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/transsnet/login/r;->T(Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 4
    return-void
.end method

.method private final C(Ldz/a;)Ljava/lang/ref/WeakReference;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/transsnet/login/r;->d:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljava/lang/ref/WeakReference;

    .line 19
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Ldz/a;

    .line 25
    if-eqz v2, :cond_0

    .line 27
    if-ne v2, p1, :cond_0

    .line 29
    return-object v1

    .line 30
    :cond_1
    const/4 p1, 0x0

    .line 31
    return-object p1
.end method

.method private final D(Ljava/lang/String;)Lcom/transsnet/loginapi/bean/UserInfo;
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/transsnet/login/r;->c:Lcom/transsnet/loginapi/bean/UserInfo;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/transsnet/login/r;->b:Ljava/lang/Object;

    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object v1, p0, Lcom/transsnet/login/r;->c:Lcom/transsnet/loginapi/bean/UserInfo;

    .line 11
    if-nez v1, :cond_2

    .line 13
    invoke-direct {p0, p1}, Lcom/transsnet/login/r;->I(Ljava/lang/String;)Lcom/transsnet/loginapi/bean/UserInfo;

    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_1

    .line 19
    iput-object v1, p0, Lcom/transsnet/login/r;->c:Lcom/transsnet/loginapi/bean/UserInfo;

    .line 21
    invoke-direct {p0, v1}, Lcom/transsnet/login/r;->S(Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 24
    sget-object v2, Llg/a;->a:Llg/a$a;

    .line 26
    const-string v3, "LoginProvider"

    .line 28
    invoke-direct {p0}, Lcom/transsnet/login/r;->G()I

    .line 31
    move-result v4

    .line 32
    invoke-direct {p0, v1}, Lcom/transsnet/login/r;->V(Lcom/transsnet/loginapi/bean/UserInfo;)Ljava/lang/String;

    .line 35
    move-result-object v5

    .line 36
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 39
    move-result-object v6

    .line 40
    invoke-virtual {v6}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 43
    move-result-object v6

    .line 44
    new-instance v7, Ljava/lang/StringBuilder;

    .line 46
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    const-string v8, "restore memory from MMKV source="

    .line 51
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    const-string p1, ", instance="

    .line 59
    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 65
    const-string p1, ", user="

    .line 67
    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    const-string p1, ", thread="

    .line 75
    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    move-result-object p1

    .line 85
    const/4 v4, 0x1

    .line 86
    invoke-virtual {v2, v3, p1, v4}, Llg/a$a;->x(Ljava/lang/String;Ljava/lang/String;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 89
    goto :goto_0

    .line 90
    :catchall_0
    move-exception p1

    .line 91
    goto :goto_1

    .line 92
    :cond_1
    const/4 v1, 0x0

    .line 93
    :cond_2
    :goto_0
    monitor-exit v0

    .line 94
    return-object v1

    .line 95
    :goto_1
    monitor-exit v0

    .line 96
    throw p1
.end method

.method private final E()Laz/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/transsnet/login/r;->e:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Laz/a;

    .line 9
    return-object v0
.end method

.method private static final F()Laz/a;
    .locals 2

    .line 1
    sget-object v0, Lzg/c;->e:Lzg/c$a;

    .line 3
    invoke-virtual {v0}, Lzg/c$a;->a()Lzg/c;

    .line 6
    move-result-object v0

    .line 7
    const-class v1, Laz/a;

    .line 9
    invoke-virtual {v0, v1}, Lzg/c;->h(Ljava/lang/Class;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Laz/a;

    .line 15
    return-object v0
.end method

.method private final G()I
    .locals 1

    .line 1
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method private static final H()Lcom/transsnet/loginapi/ILoginApi;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 4
    const-class v1, Lcom/transsnet/loginapi/ILoginApi;

    .line 6
    invoke-static {v1, v0}, Lcom/therouter/TheRouter;->d(Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/transsnet/loginapi/ILoginApi;

    .line 12
    return-object v0
.end method

.method private final I(Ljava/lang/String;)Lcom/transsnet/loginapi/bean/UserInfo;
    .locals 8

    .line 1
    const-string v0, ""

    .line 3
    const/4 v1, 0x0

    .line 4
    :try_start_0
    sget-object v2, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    .line 6
    sget-object v2, Lvy/d;->a:Lvy/d;

    .line 8
    invoke-virtual {v2}, Lvy/d;->b()Lcom/tencent/mmkv/MMKV;

    .line 11
    move-result-object v2

    .line 12
    const-string v3, "login_user"

    .line 14
    invoke-virtual {v2, v3, v0}, Lcom/tencent/mmkv/MMKV;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    move-result-object v2

    .line 18
    if-nez v2, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v0, v2

    .line 22
    :goto_0
    invoke-static {v0}, Lkotlin/text/StringsKt;->q0(Ljava/lang/CharSequence;)Z

    .line 25
    move-result v2

    .line 26
    if-nez v2, :cond_2

    .line 28
    const-string v2, "null"

    .line 30
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const-class v2, Lcom/transsnet/loginapi/bean/UserInfo;

    .line 39
    invoke-static {v0, v2}, Lcom/blankj/utilcode/util/o;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lcom/transsnet/loginapi/bean/UserInfo;

    .line 45
    goto :goto_2

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    goto :goto_3

    .line 48
    :cond_2
    :goto_1
    move-object v0, v1

    .line 49
    :goto_2
    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    goto :goto_4

    .line 54
    :goto_3
    sget-object v2, Lkotlin/Result;->Companion:Lkotlin/Result$Companion;

    .line 56
    invoke-static {v0}, Lkotlin/ResultKt;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 59
    move-result-object v0

    .line 60
    invoke-static {v0}, Lkotlin/Result;->constructor-impl(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    move-result-object v0

    .line 64
    :goto_4
    invoke-static {v0}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 67
    move-result-object v2

    .line 68
    if-eqz v2, :cond_3

    .line 70
    sget-object v3, Llg/a;->a:Llg/a$a;

    .line 72
    invoke-direct {p0}, Lcom/transsnet/login/r;->G()I

    .line 75
    move-result v4

    .line 76
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 79
    move-result-object v5

    .line 80
    invoke-virtual {v5}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 83
    move-result-object v5

    .line 84
    new-instance v6, Ljava/lang/StringBuilder;

    .line 86
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    const-string v7, "loadUserInfo failed source="

    .line 91
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    const-string p1, ", instance="

    .line 99
    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 105
    const-string p1, ", thread="

    .line 107
    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    move-result-object p1

    .line 117
    const/4 v4, 0x1

    .line 118
    const-string v5, "LoginProvider"

    .line 120
    invoke-virtual {v3, v5, p1, v2, v4}, Llg/a$a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Z)V

    .line 123
    :cond_3
    invoke-static {v0}, Lkotlin/Result;->isFailure-impl(Ljava/lang/Object;)Z

    .line 126
    move-result p1

    .line 127
    if-eqz p1, :cond_4

    .line 129
    goto :goto_5

    .line 130
    :cond_4
    move-object v1, v0

    .line 131
    :goto_5
    check-cast v1, Lcom/transsnet/loginapi/bean/UserInfo;

    .line 133
    return-object v1
.end method

.method private final J(Ljava/lang/String;Lcom/transsnet/loginapi/bean/UserInfo;)V
    .locals 4

    .line 1
    sget-object v0, Llg/a;->a:Llg/a$a;

    .line 3
    invoke-direct {p0}, Lcom/transsnet/login/r;->G()I

    .line 6
    move-result v1

    .line 7
    invoke-direct {p0, p2}, Lcom/transsnet/login/r;->V(Lcom/transsnet/loginapi/bean/UserInfo;)Ljava/lang/String;

    .line 10
    move-result-object p2

    .line 11
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 18
    move-result-object v2

    .line 19
    new-instance v3, Ljava/lang/StringBuilder;

    .line 21
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    const-string p1, " instance="

    .line 29
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    const-string p1, ", user="

    .line 37
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    const-string p1, ", thread="

    .line 45
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    move-result-object p1

    .line 55
    const/4 p2, 0x1

    .line 56
    const-string v1, "LoginProvider"

    .line 58
    invoke-virtual {v0, v1, p1, p2}, Llg/a$a;->c(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 61
    return-void
.end method

.method static synthetic K(Lcom/transsnet/login/r;Ljava/lang/String;Lcom/transsnet/loginapi/bean/UserInfo;ILjava/lang/Object;)V
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    iget-object p2, p0, Lcom/transsnet/login/r;->c:Lcom/transsnet/loginapi/bean/UserInfo;

    .line 7
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/transsnet/login/r;->J(Ljava/lang/String;Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 10
    return-void
.end method

.method private final M(Ljava/lang/String;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/transsnet/login/r;->c:Lcom/transsnet/loginapi/bean/UserInfo;

    .line 3
    iget-object v1, p0, Lcom/transsnet/login/r;->b:Ljava/lang/Object;

    .line 5
    monitor-enter v1

    .line 6
    :try_start_0
    sget-object v2, Lvy/d;->a:Lvy/d;

    .line 8
    invoke-virtual {v2}, Lvy/d;->b()Lcom/tencent/mmkv/MMKV;

    .line 11
    move-result-object v2

    .line 12
    const-string v3, "login_user"

    .line 14
    const-string v4, ""

    .line 16
    invoke-virtual {v2, v3, v4}, Lcom/tencent/mmkv/MMKV;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 19
    const/4 v2, 0x0

    .line 20
    iput-object v2, p0, Lcom/transsnet/login/r;->c:Lcom/transsnet/loginapi/bean/UserInfo;

    .line 22
    invoke-direct {p0, v2}, Lcom/transsnet/login/r;->S(Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 25
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    monitor-exit v1

    .line 28
    sget-object v1, Llg/a;->a:Llg/a$a;

    .line 30
    const-string v2, "LoginProvider"

    .line 32
    invoke-direct {p0}, Lcom/transsnet/login/r;->G()I

    .line 35
    move-result v3

    .line 36
    invoke-direct {p0, v0}, Lcom/transsnet/login/r;->V(Lcom/transsnet/loginapi/bean/UserInfo;)Ljava/lang/String;

    .line 39
    move-result-object v0

    .line 40
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v4}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 47
    move-result-object v4

    .line 48
    new-instance v5, Ljava/lang/StringBuilder;

    .line 50
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    const-string v6, "resetData reason="

    .line 55
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    const-string p1, ", instance="

    .line 63
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 69
    const-string p1, ", previous="

    .line 71
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    const-string p1, ", thread="

    .line 79
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    move-result-object p1

    .line 89
    const/4 v0, 0x1

    .line 90
    invoke-virtual {v1, v2, p1, v0}, Llg/a$a;->x(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 93
    new-instance p1, Lcom/transsnet/login/p;

    .line 95
    invoke-direct {p1, p0}, Lcom/transsnet/login/p;-><init>(Lcom/transsnet/login/r;)V

    .line 98
    invoke-static {p1}, Lcom/blankj/utilcode/util/ThreadUtils;->k(Ljava/lang/Runnable;)V

    .line 101
    return-void

    .line 102
    :catchall_0
    move-exception p1

    .line 103
    monitor-exit v1

    .line 104
    throw p1
.end method

.method private static final N(Lcom/transsnet/login/r;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/transsnet/login/r;->d:Ljava/util/List;

    .line 3
    check-cast p0, Ljava/lang/Iterable;

    .line 5
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 8
    move-result-object p0

    .line 9
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/lang/ref/WeakReference;

    .line 21
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ldz/a;

    .line 27
    if-eqz v0, :cond_0

    .line 29
    invoke-interface {v0}, Ldz/a;->onLogout()V

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return-void
.end method

.method private final O(Lcom/transsnet/loginapi/bean/UserInfo;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/transsnet/login/r;->c(Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 4
    new-instance v0, Lcom/transsnet/login/n;

    .line 6
    invoke-direct {v0, p0, p1}, Lcom/transsnet/login/n;-><init>(Lcom/transsnet/login/r;Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 9
    invoke-static {v0}, Lcom/blankj/utilcode/util/ThreadUtils;->k(Ljava/lang/Runnable;)V

    .line 12
    return-void
.end method

.method private static final P(Lcom/transsnet/login/r;Lcom/transsnet/loginapi/bean/UserInfo;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/transsnet/login/r;->d:Ljava/util/List;

    .line 3
    check-cast p0, Ljava/lang/Iterable;

    .line 5
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 8
    move-result-object p0

    .line 9
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/lang/ref/WeakReference;

    .line 21
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ldz/a;

    .line 27
    if-eqz v0, :cond_0

    .line 29
    invoke-interface {v0, p1}, Ldz/a;->onLogin(Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return-void
.end method

.method private final Q()V
    .locals 8

    .line 1
    sget-object v0, Luh/b;->a:Luh/b$a;

    .line 3
    sget v1, Lcom/transsion/baseui/R$layout;->base_layout_new_warn_toast:I

    .line 5
    invoke-static {}, Lcom/blankj/utilcode/util/Utils;->a()Landroid/app/Application;

    .line 8
    move-result-object v2

    .line 9
    sget v3, Lcom/transsnet/login/R$string;->login_signed_out_toast:I

    .line 11
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 14
    move-result-object v2

    .line 15
    const-string v3, "getString(...)"

    .line 17
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    const/16 v6, 0x18

    .line 22
    const/4 v7, 0x0

    .line 23
    const/16 v3, 0x11

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    invoke-static/range {v0 .. v7}, Luh/b$a;->h(Luh/b$a;ILjava/lang/CharSequence;IIIILjava/lang/Object;)V

    .line 30
    sget-object v0, Lcom/transsion/baselib/helper/a;->a:Lcom/transsion/baselib/helper/a;

    .line 32
    const-string v1, "toast"

    .line 34
    const-string v2, "signed_out"

    .line 36
    invoke-virtual {v0, v1, v2}, Lcom/transsion/baselib/helper/a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    return-void
.end method

.method private final S(Lcom/transsnet/loginapi/bean/UserInfo;)V
    .locals 1

    .line 1
    sget-object v0, Lbh/a;->a:Lbh/a$a;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    invoke-virtual {p1}, Lcom/transsnet/loginapi/bean/UserInfo;->getUserId()Ljava/lang/String;

    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    if-nez p1, :cond_1

    .line 13
    const-string p1, ""

    .line 15
    :cond_1
    invoke-virtual {v0, p1}, Lbh/a$a;->h(Ljava/lang/String;)V

    .line 18
    return-void
.end method

.method private final T(Lcom/transsnet/loginapi/bean/UserInfo;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/transsnet/login/r;->c(Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 4
    new-instance v0, Lcom/transsnet/login/q;

    .line 6
    invoke-direct {v0, p0, p1}, Lcom/transsnet/login/q;-><init>(Lcom/transsnet/login/r;Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 9
    invoke-static {v0}, Lcom/blankj/utilcode/util/ThreadUtils;->k(Ljava/lang/Runnable;)V

    .line 12
    return-void
.end method

.method private static final U(Lcom/transsnet/login/r;Lcom/transsnet/loginapi/bean/UserInfo;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/transsnet/login/r;->d:Ljava/util/List;

    .line 3
    check-cast p0, Ljava/lang/Iterable;

    .line 5
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 8
    move-result-object p0

    .line 9
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/lang/ref/WeakReference;

    .line 21
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ldz/a;

    .line 27
    if-eqz v0, :cond_0

    .line 29
    invoke-interface {v0, p1}, Ldz/a;->onUpdateUserInfo(Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    return-void
.end method

.method private final V(Lcom/transsnet/loginapi/bean/UserInfo;)Ljava/lang/String;
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 3
    const-string p1, "null"

    .line 5
    goto :goto_2

    .line 6
    :cond_0
    invoke-virtual {p1}, Lcom/transsnet/loginapi/bean/UserInfo;->getUserId()Ljava/lang/String;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1}, Lcom/transsnet/loginapi/bean/UserInfo;->getUserType()I

    .line 13
    move-result v1

    .line 14
    invoke-virtual {p1}, Lcom/transsnet/loginapi/bean/UserInfo;->getToken()Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    const/4 v2, 0x1

    .line 19
    if-eqz p1, :cond_2

    .line 21
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p1, 0x0

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    :goto_0
    move p1, v2

    .line 31
    :goto_1
    xor-int/2addr p1, v2

    .line 32
    new-instance v2, Ljava/lang/StringBuilder;

    .line 34
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    const-string v3, "id="

    .line 39
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    const-string v0, ", type="

    .line 47
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 53
    const-string v0, ", hasToken="

    .line 55
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 61
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    move-result-object p1

    .line 65
    :goto_2
    return-object p1
.end method

.method public static synthetic q(Lcom/transsnet/login/r;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/transsnet/login/r;->N(Lcom/transsnet/login/r;)V

    .line 4
    return-void
.end method

.method public static synthetic r()Lcom/transsnet/loginapi/ILoginApi;
    .locals 1

    .line 1
    invoke-static {}, Lcom/transsnet/login/r;->H()Lcom/transsnet/loginapi/ILoginApi;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic s()Laz/a;
    .locals 1

    .line 1
    invoke-static {}, Lcom/transsnet/login/r;->F()Laz/a;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic t(Lcom/transsnet/login/r;Lcom/transsnet/loginapi/bean/UserInfo;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/transsnet/login/r;->P(Lcom/transsnet/login/r;Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 4
    return-void
.end method

.method public static synthetic u(Lcom/transsnet/login/r;Lcom/transsnet/loginapi/bean/UserInfo;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/transsnet/login/r;->U(Lcom/transsnet/login/r;Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 4
    return-void
.end method

.method public static final synthetic v(Lcom/transsnet/login/r;Ljava/lang/String;)Lcom/transsnet/loginapi/bean/UserInfo;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/transsnet/login/r;->D(Ljava/lang/String;)Lcom/transsnet/loginapi/bean/UserInfo;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic w(Lcom/transsnet/login/r;)Laz/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/transsnet/login/r;->E()Laz/a;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic x()Lkotlin/Lazy;
    .locals 1

    .line 1
    sget-object v0, Lcom/transsnet/login/r;->h:Lkotlin/Lazy;

    .line 3
    return-object v0
.end method

.method public static final synthetic y(Lcom/transsnet/login/r;)I
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/transsnet/login/r;->G()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic z(Lcom/transsnet/login/r;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/transsnet/login/r;->M(Ljava/lang/String;)V

    .line 4
    return-void
.end method


# virtual methods
.method public final L()V
    .locals 2

    .line 1
    const-string v0, ""

    .line 3
    invoke-static {v0}, Lio/reactivex/rxjava3/core/j;->t(Ljava/lang/Object;)Lio/reactivex/rxjava3/core/j;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/transsnet/login/r$d;->a:Lcom/transsnet/login/r$d;

    .line 9
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->u(Llz/h;)Lio/reactivex/rxjava3/core/j;

    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/transsnet/login/r$e;

    .line 15
    invoke-direct {v1, p0}, Lcom/transsnet/login/r$e;-><init>(Lcom/transsnet/login/r;)V

    .line 18
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->n(Llz/h;)Lio/reactivex/rxjava3/core/j;

    .line 21
    move-result-object v0

    .line 22
    sget-object v1, Lsg/d;->a:Lsg/d;

    .line 24
    invoke-virtual {v1}, Lsg/d;->c()Lio/reactivex/rxjava3/core/n;

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->f(Lio/reactivex/rxjava3/core/n;)Lio/reactivex/rxjava3/core/j;

    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Lcom/transsnet/login/r$f;

    .line 34
    invoke-direct {v1, p0}, Lcom/transsnet/login/r$f;-><init>(Lcom/transsnet/login/r;)V

    .line 37
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->subscribe(Lio/reactivex/rxjava3/core/o;)V

    .line 40
    return-void
.end method

.method public R()V
    .locals 1

    .line 1
    const-string v0, "token_expired"

    .line 3
    invoke-direct {p0, v0}, Lcom/transsnet/login/r;->M(Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method public a()Z
    .locals 3

    .line 1
    const-string v0, "isLogin"

    .line 3
    invoke-direct {p0, v0}, Lcom/transsnet/login/r;->D(Ljava/lang/String;)Lcom/transsnet/loginapi/bean/UserInfo;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {v0}, Lcom/transsnet/loginapi/bean/UserInfo;->getUserType()I

    .line 13
    move-result v0

    .line 14
    const/4 v2, 0x1

    .line 15
    if-ne v0, v2, :cond_0

    .line 17
    move v1, v2

    .line 18
    :cond_0
    return v1
.end method

.method public b()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lcom/blankj/utilcode/util/Utils;->a()Landroid/app/Application;

    .line 4
    move-result-object v0

    .line 5
    sget v1, Lcom/transsnet/login/R$string;->login_success:I

    .line 7
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    const-string v1, "getString(...)"

    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    return-object v0
.end method

.method public c(Lcom/transsnet/loginapi/bean/UserInfo;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/transsnet/login/r;->b:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iput-object p1, p0, Lcom/transsnet/login/r;->c:Lcom/transsnet/loginapi/bean/UserInfo;

    .line 6
    invoke-direct {p0, p1}, Lcom/transsnet/login/r;->S(Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 9
    sget-object v1, Lvy/d;->a:Lvy/d;

    .line 11
    invoke-virtual {v1}, Lvy/d;->b()Lcom/tencent/mmkv/MMKV;

    .line 14
    move-result-object v1

    .line 15
    const-string v2, "login_user"

    .line 17
    if-eqz p1, :cond_0

    .line 19
    invoke-static {p1}, Lcom/blankj/utilcode/util/o;->j(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    move-result-object v3

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    const/4 v3, 0x0

    .line 27
    :goto_0
    if-nez v3, :cond_1

    .line 29
    const-string v3, ""

    .line 31
    :cond_1
    invoke-virtual {v1, v2, v3}, Lcom/tencent/mmkv/MMKV;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    monitor-exit v0

    .line 35
    const-string v0, "saveUserInfo"

    .line 37
    invoke-direct {p0, v0, p1}, Lcom/transsnet/login/r;->J(Ljava/lang/String;Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 40
    return-void

    .line 41
    :goto_1
    monitor-exit v0

    .line 42
    throw p1
.end method

.method public d()V
    .locals 1

    .line 1
    sget-object v0, Lnh/m;->a:Lnh/m;

    .line 3
    invoke-virtual {v0}, Lnh/m;->e()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const-string v0, "logout_without_network"

    .line 11
    invoke-direct {p0, v0}, Lcom/transsnet/login/r;->M(Ljava/lang/String;)V

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/transsnet/login/r;->L()V

    .line 18
    return-void
.end method

.method public e()Lcom/transsnet/loginapi/bean/Country;
    .locals 1

    .line 1
    sget-object v0, Lyy/a;->a:Lyy/a;

    .line 3
    invoke-virtual {v0}, Lyy/a;->b()Lcom/transsnet/loginapi/bean/Country;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public f(Ljava/lang/String;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 3
    const-string p1, ""

    .line 5
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    const-string v1, "fetchUserInfo start requestUserId="

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    move-result-object v0

    .line 22
    const/4 v1, 0x0

    .line 23
    const/4 v2, 0x2

    .line 24
    invoke-static {p0, v0, v1, v2, v1}, Lcom/transsnet/login/r;->K(Lcom/transsnet/login/r;Ljava/lang/String;Lcom/transsnet/loginapi/bean/UserInfo;ILjava/lang/Object;)V

    .line 27
    invoke-direct {p0}, Lcom/transsnet/login/r;->E()Laz/a;

    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0, p1, v1, v2, v1}, Laz/a$a;->c(Laz/a;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lio/reactivex/rxjava3/core/j;

    .line 34
    move-result-object v0

    .line 35
    invoke-static {}, Lqz/a;->c()Lio/reactivex/rxjava3/core/Scheduler;

    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->v(Lio/reactivex/rxjava3/core/Scheduler;)Lio/reactivex/rxjava3/core/j;

    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Lcom/transsnet/login/r$b;

    .line 45
    invoke-direct {v1, p0}, Lcom/transsnet/login/r$b;-><init>(Lcom/transsnet/login/r;)V

    .line 48
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->u(Llz/h;)Lio/reactivex/rxjava3/core/j;

    .line 51
    move-result-object v0

    .line 52
    sget-object v1, Lsg/d;->a:Lsg/d;

    .line 54
    invoke-virtual {v1}, Lsg/d;->c()Lio/reactivex/rxjava3/core/n;

    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->f(Lio/reactivex/rxjava3/core/n;)Lio/reactivex/rxjava3/core/j;

    .line 61
    move-result-object v0

    .line 62
    new-instance v1, Lcom/transsnet/login/r$c;

    .line 64
    invoke-direct {v1, p1, p0}, Lcom/transsnet/login/r$c;-><init>(Ljava/lang/String;Lcom/transsnet/login/r;)V

    .line 67
    invoke-virtual {v0, v1}, Lio/reactivex/rxjava3/core/j;->subscribe(Lio/reactivex/rxjava3/core/o;)V

    .line 70
    return-void
.end method

.method public g(Ldz/a;)V
    .locals 2

    .line 1
    const-string v0, "listener"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0, p1}, Lcom/transsnet/login/r;->C(Ldz/a;)Ljava/lang/ref/WeakReference;

    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    iget-object v0, p0, Lcom/transsnet/login/r;->d:Ljava/util/List;

    .line 14
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 16
    invoke-direct {v1, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 19
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 22
    :cond_0
    return-void
.end method

.method public h(Lokhttp3/Response;)V
    .locals 11

    .line 1
    const-string v0, "LoginProvider"

    .line 3
    const-string v1, "response"

    .line 5
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    const/4 v1, 0x1

    .line 9
    :try_start_0
    invoke-virtual {p1}, Lokhttp3/Response;->code()I

    .line 12
    move-result v2

    .line 13
    const/16 v3, 0xc8

    .line 15
    if-ne v2, v3, :cond_4

    .line 17
    invoke-virtual {p1}, Lokhttp3/Response;->headers()Lokhttp3/Headers;

    .line 20
    move-result-object v2

    .line 21
    iget-object v3, p0, Lcom/transsnet/login/r;->f:Ljava/lang/String;

    .line 23
    invoke-virtual {v2, v3}, Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    move-result-object v2

    .line 27
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_0

    .line 33
    return-void

    .line 34
    :cond_0
    const-class v3, Lcom/transsnet/loginapi/bean/UserInfo;

    .line 36
    invoke-static {v2, v3}, Lcom/blankj/utilcode/util/o;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Lcom/transsnet/loginapi/bean/UserInfo;

    .line 42
    iget-object v3, p0, Lcom/transsnet/login/r;->c:Lcom/transsnet/loginapi/bean/UserInfo;

    .line 44
    if-nez v3, :cond_1

    .line 46
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->e(Ljava/lang/Object;)V

    .line 49
    invoke-direct {p0, v2}, Lcom/transsnet/login/r;->O(Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 52
    goto/16 :goto_2

    .line 54
    :catch_0
    move-exception v2

    .line 55
    goto/16 :goto_1

    .line 57
    :cond_1
    iget-object v3, p0, Lcom/transsnet/login/r;->c:Lcom/transsnet/loginapi/bean/UserInfo;

    .line 59
    if-eqz v3, :cond_2

    .line 61
    invoke-virtual {v3}, Lcom/transsnet/loginapi/bean/UserInfo;->getToken()Ljava/lang/String;

    .line 64
    move-result-object v3

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    const/4 v3, 0x0

    .line 67
    :goto_0
    invoke-virtual {v2}, Lcom/transsnet/loginapi/bean/UserInfo;->getToken()Ljava/lang/String;

    .line 70
    move-result-object v4

    .line 71
    invoke-static {v3, v4}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 74
    move-result v3

    .line 75
    if-nez v3, :cond_5

    .line 77
    iget-object v3, p0, Lcom/transsnet/login/r;->c:Lcom/transsnet/loginapi/bean/UserInfo;

    .line 79
    if-eqz v3, :cond_3

    .line 81
    invoke-virtual {v2}, Lcom/transsnet/loginapi/bean/UserInfo;->getToken()Ljava/lang/String;

    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v3, v2}, Lcom/transsnet/loginapi/bean/UserInfo;->setToken(Ljava/lang/String;)V

    .line 88
    :cond_3
    iget-object v2, p0, Lcom/transsnet/login/r;->c:Lcom/transsnet/loginapi/bean/UserInfo;

    .line 90
    invoke-virtual {p0, v2}, Lcom/transsnet/login/r;->c(Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 93
    goto/16 :goto_2

    .line 95
    :cond_4
    invoke-virtual {p1}, Lokhttp3/Response;->code()I

    .line 98
    move-result v2

    .line 99
    const/16 v3, 0x191

    .line 101
    if-ne v2, v3, :cond_5

    .line 103
    sget-object v2, Llg/a;->a:Llg/a$a;

    .line 105
    invoke-direct {p0}, Lcom/transsnet/login/r;->G()I

    .line 108
    move-result v3

    .line 109
    invoke-virtual {p1}, Lokhttp3/Response;->request()Lokhttp3/Request;

    .line 112
    move-result-object v4

    .line 113
    invoke-virtual {v4}, Lokhttp3/Request;->method()Ljava/lang/String;

    .line 116
    move-result-object v4

    .line 117
    invoke-virtual {p1}, Lokhttp3/Response;->request()Lokhttp3/Request;

    .line 120
    move-result-object v5

    .line 121
    invoke-virtual {v5}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    .line 124
    move-result-object v5

    .line 125
    invoke-virtual {v5}, Lokhttp3/HttpUrl;->host()Ljava/lang/String;

    .line 128
    move-result-object v5

    .line 129
    invoke-virtual {p1}, Lokhttp3/Response;->request()Lokhttp3/Request;

    .line 132
    move-result-object v6

    .line 133
    invoke-virtual {v6}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    .line 136
    move-result-object v6

    .line 137
    invoke-virtual {v6}, Lokhttp3/HttpUrl;->encodedPath()Ljava/lang/String;

    .line 140
    move-result-object v6

    .line 141
    iget-object v7, p0, Lcom/transsnet/login/r;->c:Lcom/transsnet/loginapi/bean/UserInfo;

    .line 143
    invoke-direct {p0, v7}, Lcom/transsnet/login/r;->V(Lcom/transsnet/loginapi/bean/UserInfo;)Ljava/lang/String;

    .line 146
    move-result-object v7

    .line 147
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 150
    move-result-object v8

    .line 151
    invoke-virtual {v8}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 154
    move-result-object v8

    .line 155
    new-instance v9, Ljava/lang/StringBuilder;

    .line 157
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 160
    const-string v10, "HTTP 401 force logout, instance="

    .line 162
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 168
    const-string v3, ", request="

    .line 170
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    const-string v3, " "

    .line 178
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    const-string v3, ", user="

    .line 189
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    const-string v3, ", thread="

    .line 197
    invoke-virtual {v9, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 206
    move-result-object v3

    .line 207
    invoke-virtual {v2, v0, v3, v1}, Llg/a$a;->x(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 210
    invoke-virtual {p0}, Lcom/transsnet/login/r;->R()V

    .line 213
    invoke-direct {p0}, Lcom/transsnet/login/r;->Q()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 216
    goto :goto_2

    .line 217
    :goto_1
    sget-object v3, Llg/a;->a:Llg/a$a;

    .line 219
    invoke-virtual {p1}, Lokhttp3/Response;->code()I

    .line 222
    move-result p1

    .line 223
    invoke-direct {p0}, Lcom/transsnet/login/r;->G()I

    .line 226
    move-result v4

    .line 227
    new-instance v5, Ljava/lang/StringBuilder;

    .line 229
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 232
    const-string v6, "checkTokenExpired failed code="

    .line 234
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 240
    const-string p1, ", instance="

    .line 242
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 248
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 251
    move-result-object p1

    .line 252
    invoke-virtual {v3, v0, p1, v2, v1}, Llg/a$a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Z)V

    .line 255
    :cond_5
    :goto_2
    return-void
.end method

.method public i()Lcom/transsnet/loginapi/bean/UserInfo;
    .locals 1

    .line 1
    const-string v0, "getUserInfo"

    .line 3
    invoke-direct {p0, v0}, Lcom/transsnet/login/r;->D(Ljava/lang/String;)Lcom/transsnet/loginapi/bean/UserInfo;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public j(Landroid/content/Context;)V
    .locals 2

    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroid/content/Intent;

    .line 8
    const-class v1, Lcom/transsnet/login/LoginLikeActivity;

    .line 10
    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 13
    const/high16 v1, 0x10000000

    .line 15
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 18
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 21
    return-void
.end method

.method public k(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/transsnet/login/r;->a:Landroid/content/Context;

    .line 12
    const-string p1, "initialize"

    .line 14
    invoke-direct {p0, p1}, Lcom/transsnet/login/r;->D(Ljava/lang/String;)Lcom/transsnet/loginapi/bean/UserInfo;

    .line 17
    move-result-object p1

    .line 18
    invoke-direct {p0, p1}, Lcom/transsnet/login/r;->S(Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 21
    const-string v0, "initialized"

    .line 23
    invoke-direct {p0, v0, p1}, Lcom/transsnet/login/r;->J(Ljava/lang/String;Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 26
    return-void
.end method

.method public l(Lcom/transsnet/loginapi/bean/UserInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/transsnet/login/r;->O(Lcom/transsnet/loginapi/bean/UserInfo;)V

    .line 4
    invoke-virtual {p1}, Lcom/transsnet/loginapi/bean/UserInfo;->getUserId()Ljava/lang/String;

    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0, p1}, Lcom/transsnet/login/r;->f(Ljava/lang/String;)V

    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p1
.end method

.method public m(J)V
    .locals 2

    .line 1
    sget-object v0, Lvy/d;->a:Lvy/d;

    .line 3
    invoke-virtual {v0}, Lvy/d;->b()Lcom/tencent/mmkv/MMKV;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "login_launch_first_state"

    .line 9
    invoke-virtual {v0, v1, p1, p2}, Lcom/tencent/mmkv/MMKV;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 12
    return-void
.end method

.method public n()J
    .locals 4

    .line 1
    sget-object v0, Lvy/d;->a:Lvy/d;

    .line 3
    invoke-virtual {v0}, Lvy/d;->b()Lcom/tencent/mmkv/MMKV;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "login_launch_first_state"

    .line 9
    const-wide/16 v2, 0x0

    .line 11
    invoke-virtual {v0, v1, v2, v3}, Lcom/tencent/mmkv/MMKV;->getLong(Ljava/lang/String;J)J

    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method

.method public o(Landroid/content/Context;)Landroid/content/Intent;
    .locals 2

    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroid/content/Intent;

    .line 8
    const-class v1, Lcom/transsnet/login/LoginLikeActivity;

    .line 10
    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 13
    return-object v0
.end method

.method public p(Ldz/a;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lcom/transsnet/login/r;->d:Ljava/util/List;

    .line 8
    check-cast v0, Ljava/util/Collection;

    .line 10
    invoke-direct {p0, p1}, Lcom/transsnet/login/r;->C(Ldz/a;)Ljava/lang/ref/WeakReference;

    .line 13
    move-result-object p1

    .line 14
    invoke-static {v0}, Lkotlin/jvm/internal/TypeIntrinsics;->a(Ljava/lang/Object;)Ljava/util/Collection;

    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0, p1}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 21
    return-void
.end method
