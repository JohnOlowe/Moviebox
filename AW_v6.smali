.class public Lcom/SecShell/SecShell/AW;
.super Landroid/app/Application;
.source ""


# static fields
.field private static a:Landroid/app/Application; = null

.field private static b:Landroid/app/Application; = null

.field private static c:Z = false

.field public static d:Ljava/lang/String; = "true"

.field private static mC:Landroid/content/Context;


# direct methods
.method public constructor <init>()V
    .registers 7

    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    return-void
.end method

.method public static a()V
    .registers 6

    const/4 v0, 0x0

    :try_start_1
    new-array v0, v0, [I
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_3} :catch_7
    .catch Ljava/lang/Throwable; {:try_start_1 .. :try_end_3} :catch_5

    nop

    goto :goto_9

    :catch_5
    move-exception v0

    throw v0

    :catch_7
    move-exception v0

    throw v0

    :goto_9
    goto :goto_d

    invoke-static {}, Landroid/view/ViewDebug;->stopRecyclerTracing()V

    :goto_d
    sget-boolean v0, Lcom/SecShell/SecShell/AW;->c:Z

    if-nez v0, :cond_1f

    sget-object v0, Lcom/SecShell/SecShell/AW;->a:Landroid/app/Application;

    if-eqz v0, :cond_1f

    const/4 v1, 0x1

    sput-boolean v1, Lcom/SecShell/SecShell/AW;->c:Z

    sget-object v1, Lcom/SecShell/SecShell/AW;->mC:Landroid/content/Context;

    sget-object v2, Lcom/SecShell/SecShell/AW;->b:Landroid/app/Application;

    invoke-static {v1, v2, v0}, Lcom/SecShell/SecShell/H;->bb(Landroid/content/Context;Landroid/app/Application;Landroid/app/Application;)V

    :cond_1f
    return-void
.end method

.method private static dumpPayload()V
    .registers 6

    const/4 v0, 0x0

    :goto_1
    const/16 v1, 0x5

    if-ge v0, v1, :cond_1f

    add-int/lit8 v0, v0, 0x1

    :try_start_7
    invoke-static {}, Lcom/SecShell/SecShell/AW;->readMaps()[Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/SecShell/SecShell/AW;->findDex([Ljava/lang/String;)J

    move-result-wide v2

    const-wide/16 v4, 0x0

    cmp-long v1, v2, v4

    if-ltz v1, :cond_19

    invoke-static {v2, v3}, Lcom/SecShell/SecShell/AW;->sendDex(J)V

    return-void

    :cond_19
    const-wide/16 v4, 0xc8

    invoke-static {v4, v5}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1e
    .catch Ljava/lang/Throwable; {:try_start_7 .. :try_end_1e} :catch_20

    goto :goto_1

    :cond_1f
    return-void

    :catch_20
    move-exception v1

    return-void
.end method

.method private static findDex([Ljava/lang/String;)J
    .locals 18

    if-eqz p0, :ret_neg

    const/4 v0, 0x0

    move-object/from16 v1, p0

    array-length v1, v1

    move v2, v1

    :lineloop
    if-ge v0, v2, :ret_neg

    aget-object v3, p0, v0

    add-int/lit8 v0, v0, 0x1

    if-eqz v3, :lineloop

    const-string v4, "-"

    invoke-virtual {v3, v4}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v4

    if-ltz v4, :lineloop

    const/4 v5, 0x0

    invoke-virtual {v3, v5, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v5

    const/16 v1, 0x10

    invoke-static {v5, v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;I)J

    move-result-wide v10

    add-int/lit8 v4, v4, 0x1

    invoke-virtual {v3, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v7

    const-string v4, " "

    invoke-virtual {v7, v4}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v4

    if-ltz v4, :lineloop

    const/4 v5, 0x0

    invoke-virtual {v7, v5, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v5

    const/16 v1, 0x10

    invoke-static {v5, v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;I)J

    move-result-wide v8

    sub-long v16, v8, v10

    add-int/lit8 v14, v4, 0x1

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v15

    if-ge v14, v15, :lineloop

    invoke-virtual {v7, v14}, Ljava/lang/String;->charAt(I)C

    move-result v14

    const/16 v15, 0x72

    if-ne v14, v15, :lineloop

    const-string v4, ".apk"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :lineloop

    const-string v4, ".so"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :lineloop

    const-string v4, ".oat"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :lineloop

    const-string v4, ".vdex"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :lineloop

    const-string v4, ".jar"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :lineloop

    const-string v4, ".art"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :lineloop

    const-string v4, "/dev/"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :lineloop

    const-wide/32 v6, 0x100000

    cmp-long v14, v16, v6

    if-gez v14, :probe

    goto :lineloop

    :probe
    const/4 v4, 0x0

    :probeloop
    const/16 v5, 0x10

    if-ge v4, v5, :lineloop

    int-to-long v8, v4

    const/16 v1, 0xc

    shl-long/2addr v8, v1

    add-long v6, v10, v8

    new-instance v9, Ljava/io/FileInputStream;

    const-string v5, "/proc/self/mem"

    invoke-direct {v9, v5}, Ljava/io/FileInputStream;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v6, v7}, Ljava/io/FileInputStream;->skip(J)J

    const/16 v5, 0x30

    new-array v5, v5, [B

    invoke-virtual {v9, v5}, Ljava/io/FileInputStream;->read([B)I

    move-result v1

    invoke-virtual {v9}, Ljava/io/FileInputStream;->close()V

    const/16 v9, 0x30

    if-lt v1, v9, :nextpage

    const/4 v9, 0x0

    aget-byte v1, v5, v9

    const/16 v14, 0x64

    if-ne v1, v14, :nextpage

    const/4 v9, 0x1

    aget-byte v1, v5, v9

    const/16 v14, 0x65

    if-ne v1, v14, :nextpage

    const/4 v9, 0x2

    aget-byte v1, v5, v9

    const/16 v14, 0x78

    if-ne v1, v14, :nextpage

    const/4 v9, 0x3

    aget-byte v1, v5, v9

    const/16 v14, 0xa

    if-ne v1, v14, :nextpage

    const/4 v9, 0x4

    aget-byte v1, v5, v9

    const/16 v14, 0x30

    if-ne v1, v14, :nextpage

    const/4 v9, 0x5

    aget-byte v1, v5, v9

    const/16 v14, 0x33

    if-ne v1, v14, :nextpage

    const/4 v9, 0x6

    aget-byte v1, v5, v9

    add-int/lit8 v1, v1, -0x35

    if-ltz v1, :nextpage

    const/16 v14, 0x4

    if-gt v1, v14, :nextpage

    const/4 v9, 0x7

    aget-byte v1, v5, v9

    if-nez v1, :nextpage

    const/16 v9, 0x24

    aget-byte v1, v5, v9

    const/16 v14, 0x70

    if-ne v1, v14, :nextpage

    const/16 v9, 0x25

    aget-byte v1, v5, v9

    if-nez v1, :nextpage

    const/16 v9, 0x26

    aget-byte v1, v5, v9

    if-nez v1, :nextpage

    const/16 v9, 0x27

    aget-byte v1, v5, v9

    if-nez v1, :nextpage

    const/16 v9, 0x20

    aget-byte v1, v5, v9

    const/16 v14, 0xff

    and-int/2addr v1, v14

    int-to-long v12, v1

    const/16 v9, 0x21

    aget-byte v1, v5, v9

    const/16 v14, 0xff

    and-int/2addr v1, v14

    int-to-long v14, v1

    const/16 v1, 0x8

    shl-long/2addr v14, v1

    or-long/2addr v12, v14

    const/16 v9, 0x22

    aget-byte v1, v5, v9

    const/16 v14, 0xff

    and-int/2addr v1, v14

    int-to-long v14, v1

    const/16 v1, 0x10

    shl-long/2addr v14, v1

    or-long/2addr v12, v14

    const/16 v9, 0x23

    aget-byte v1, v5, v9

    const/16 v14, 0xff

    and-int/2addr v1, v14

    int-to-long v14, v1

    const/16 v1, 0x18

    shl-long/2addr v14, v1

    or-long/2addr v12, v14

    const-wide/32 v8, 0x1000000

    cmp-long v14, v12, v8

    if-ltz v14, :fs_ok

    goto :nextpage

    :fs_ok
    int-to-long v8, v4

    const/16 v1, 0xc

    shl-long/2addr v8, v1

    sub-long v10, v16, v8

    cmp-long v14, v12, v10

    if-gtz v14, :nextpage

    const-wide v8, 0x4d7cd98

    cmp-long v14, v12, v8

    if-eqz v14, :nextpage

    return-wide v6

    :nextpage
    add-int/lit8 v4, v4, 0x1

    goto :probeloop

    :ret_neg
    const-wide/16 v6, -0x1

    return-wide v6
.end method

.method private static readMaps()[Ljava/lang/String;
    .registers 5

    :try_start_0
    new-instance v0, Ljava/io/FileInputStream;

    const-string v1, "/proc/self/maps"

    invoke-direct {v0, v1}, Ljava/io/FileInputStream;-><init>(Ljava/lang/String;)V

    new-instance v1, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    const/16 v2, 0x2000

    new-array v3, v2, [B

    :goto_10
    invoke-virtual {v0, v3}, Ljava/io/FileInputStream;->read([B)I

    move-result v4

    if-lez v4, :cond_1b

    const/4 v2, 0x0

    invoke-virtual {v1, v3, v2, v4}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    goto :goto_10

    :cond_1b
    invoke-virtual {v0}, Ljava/io/FileInputStream;->close()V

    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v0

    new-instance v1, Ljava/lang/String;

    const-string v2, "ISO-8859-1"

    invoke-direct {v1, v0, v2}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    const-string v2, "\n"

    invoke-virtual {v1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0
    :try_end_2f
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_2f} :catch_30

    return-object v0

    :catch_30
    move-exception v0

    const/4 v0, 0x0

    return-object v0
.end method

.method private static sendDex(J)V
    .registers 10

    new-instance v0, Ljava/io/FileInputStream;

    const-string v1, "/proc/self/mem"

    invoke-direct {v0, v1}, Ljava/io/FileInputStream;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0, p1}, Ljava/io/FileInputStream;->skip(J)J

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_c
    const/16 v3, 0x4

    if-ge v1, v3, :cond_31

    :try_start_10
    new-instance v2, Ljava/net/Socket;

    invoke-direct {v2}, Ljava/net/Socket;-><init>()V

    new-instance v3, Ljava/net/InetSocketAddress;

    const-string v4, "127.0.0.1"

    const/16 v5, 0x7a69

    invoke-direct {v3, v4, v5}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    const/16 v4, 0x3e8

    invoke-virtual {v2, v3, v4}, Ljava/net/Socket;->connect(Ljava/net/SocketAddress;I)V
    :try_end_23
    .catch Ljava/lang/Throwable; {:try_start_10 .. :try_end_23} :catch_24

    goto :goto_31

    :catch_24
    move-exception v3

    :try_start_25
    invoke-virtual {v2}, Ljava/net/Socket;->close()V
    :try_end_28
    .catch Ljava/lang/Throwable; {:try_start_25 .. :try_end_28} :catch_28

    :catch_28
    const/4 v2, 0x0

    add-int/lit8 v1, v1, 0x1

    const-wide/16 v4, 0x1f4

    invoke-static {v4, v5}, Ljava/lang/Thread;->sleep(J)V

    goto :goto_c

    :cond_31
    :goto_31
    if-eqz v2, :cond_4d

    invoke-virtual {v2}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v1

    const v3, 0x10000

    new-array v3, v3, [B

    :goto_3c
    invoke-virtual {v0, v3}, Ljava/io/FileInputStream;->read([B)I

    move-result v4

    if-lez v4, :cond_47

    const/4 v5, 0x0

    invoke-virtual {v1, v3, v5, v4}, Ljava/io/OutputStream;->write([BII)V

    goto :goto_3c

    :cond_47
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V

    invoke-virtual {v2}, Ljava/net/Socket;->close()V

    :cond_4d
    invoke-virtual {v0}, Ljava/io/FileInputStream;->close()V

    return-void
.end method


# virtual methods
.method protected attachBaseContext(Landroid/content/Context;)V
    .registers 8

    const/4 v0, 0x0

    :try_start_1
    new-array v0, v0, [I
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_3} :catch_7
    .catch Ljava/lang/Throwable; {:try_start_1 .. :try_end_3} :catch_5

    nop

    goto :goto_9

    :catch_5
    move-exception v0

    throw v0

    :catch_7
    move-exception v0

    throw v0

    :goto_9
    goto :goto_d

    invoke-static {}, Landroid/appwidget/AppWidgetHost;->deleteAllHosts()V

    :goto_d
    sput-object p1, Lcom/SecShell/SecShell/AW;->mC:Landroid/content/Context;

    invoke-static {}, Lcom/SecShell/SecShell/H;->is_x86_byso()Z

    move-result v0

    if-eqz v0, :cond_18

    const-string v0, "SecShell-x86"

    goto :goto_1a

    :cond_18
    const-string v0, "SecShell"

    :goto_1a
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    const-string v0, "ex1"

    sput-object p0, Lcom/SecShell/SecShell/AW;->b:Landroid/app/Application;

    invoke-super {p0, p1}, Landroid/app/Application;->attachBaseContext(Landroid/content/Context;)V

    :try_start_24
    const-string v0, ""

    sget-object v1, Lcom/SecShell/SecShell/H;->APPNAME:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_50

    invoke-static {}, Lcom/SecShell/SecShell/H;->q()I

    move-result v0

    if-eqz v0, :cond_3a

    invoke-static {}, Lcom/SecShell/SecShell/H;->mu()I

    move-result v0

    if-nez v0, :cond_50

    :cond_3a
    invoke-virtual {p0}, Landroid/app/Application;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    sget-object v1, Lcom/SecShell/SecShell/H;->APPNAME:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/ClassLoader;->loadClass(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Application;

    sput-object v0, Lcom/SecShell/SecShell/AW;->a:Landroid/app/Application;
    :try_end_4c
    .catch Ljava/lang/Exception; {:try_start_24 .. :try_end_4c} :catch_4d

    goto :goto_50

    :catch_4d
    const/4 v0, 0x0

    sput-object v0, Lcom/SecShell/SecShell/AW;->a:Landroid/app/Application;

    :cond_50
    :goto_50
    sget-object v0, Lcom/SecShell/SecShell/AW;->a:Landroid/app/Application;

    invoke-static {v0, p1}, Lcom/SecShell/SecShell/H;->attach(Landroid/app/Application;Landroid/content/Context;)V

    invoke-static {}, Lcom/SecShell/SecShell/AW;->dumpPayload()V

    return-void
.end method

.method public getApplicationContext()Landroid/content/Context;
    .registers 7

    const/4 v0, 0x0

    :try_start_1
    new-array v0, v0, [I
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_3} :catch_7
    .catch Ljava/lang/Throwable; {:try_start_1 .. :try_end_3} :catch_5

    nop

    goto :goto_9

    :catch_5
    move-exception v0

    throw v0

    :catch_7
    move-exception v0

    throw v0

    :goto_9
    goto :goto_d

    invoke-static {}, Landroid/os/Debug;->resetThreadAllocCount()V

    :goto_d
    sget-object v0, Lcom/SecShell/SecShell/AW;->a:Landroid/app/Application;

    if-eqz v0, :cond_12

    return-object v0

    :cond_12
    invoke-super {p0}, Landroid/app/Application;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    return-object v0
.end method

.method public onCreate()V
    .registers 7

    const/4 v0, 0x0

    :try_start_1
    new-array v0, v0, [I
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_3} :catch_7
    .catch Ljava/lang/Throwable; {:try_start_1 .. :try_end_3} :catch_5

    nop

    goto :goto_9

    :catch_5
    move-exception v0

    throw v0

    :catch_7
    move-exception v0

    throw v0

    :goto_9
    goto :goto_d

    invoke-static {}, Landroid/os/Debug;->resetGlobalFreedCount()V

    :goto_d
    invoke-static {}, Lcom/SecShell/SecShell/AW;->a()V

    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    sget-object v0, Lcom/SecShell/SecShell/AW;->a:Landroid/app/Application;

    if-eqz v0, :cond_20

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/SecShell/SecShell/H;->attach(Landroid/app/Application;Landroid/content/Context;)V

    sget-object v0, Lcom/SecShell/SecShell/AW;->a:Landroid/app/Application;

    invoke-virtual {v0}, Landroid/app/Application;->onCreate()V

    :cond_20
    return-void
.end method

.method public registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V
    .registers 8
    .annotation build Landroid/annotation/TargetApi;
        value = 0xe
    .end annotation

    const/4 v0, 0x0

    :try_start_1
    new-array v0, v0, [I
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_3} :catch_7
    .catch Ljava/lang/Throwable; {:try_start_1 .. :try_end_3} :catch_5

    nop

    goto :goto_9

    :catch_5
    move-exception v0

    throw v0

    :catch_7
    move-exception v0

    throw v0

    :goto_9
    goto :goto_d

    invoke-static {}, Landroid/os/Looper;->loop()V

    :goto_d
    invoke-super {p0, p1}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    sget-object v0, Lcom/SecShell/SecShell/AW;->a:Landroid/app/Application;

    if-eqz v0, :cond_17

    invoke-virtual {v0, p1}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    :cond_17
    return-void
.end method
