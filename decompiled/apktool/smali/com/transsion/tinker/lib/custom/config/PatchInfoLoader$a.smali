.class public final Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$a;
.super Ljava/lang/Object;
.source "source.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$LoadStatus;

.field public final b:Lou/d;


# direct methods
.method private constructor <init>(Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$LoadStatus;Lou/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$a;->a:Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$LoadStatus;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$a;->b:Lou/d;

    .line 7
    .line 8
    return-void
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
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

.method public static a(Lou/d;)Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$a;
    .locals 2

    .line 1
    new-instance v0, Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$a;

    .line 2
    .line 3
    sget-object v1, Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$LoadStatus;->AVAILABLE:Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$LoadStatus;

    .line 4
    .line 5
    invoke-direct {v0, v1, p0}, Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$a;-><init>(Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$LoadStatus;Lou/d;)V

    .line 6
    .line 7
    .line 8
    return-object v0
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
.end method

.method public static b()Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$a;
    .locals 3

    .line 1
    new-instance v0, Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$a;

    .line 2
    .line 3
    sget-object v1, Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$LoadStatus;->NETWORK_ERROR:Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$LoadStatus;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$a;-><init>(Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$LoadStatus;Lou/d;)V

    .line 7
    .line 8
    .line 9
    return-object v0
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
.end method

.method public static c()Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$a;
    .locals 3

    .line 1
    new-instance v0, Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$a;

    .line 2
    .line 3
    sget-object v1, Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$LoadStatus;->REVOKED_BY_SERVER:Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$LoadStatus;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$a;-><init>(Lcom/transsion/tinker/lib/custom/config/PatchInfoLoader$LoadStatus;Lou/d;)V

    .line 7
    .line 8
    .line 9
    return-object v0
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
.end method
