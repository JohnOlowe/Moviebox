.class final LX/2078;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final image:Landroid/widget/ImageView;

.field private final url:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x18

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Landroid/app/Activity;Landroid/widget/ImageView;Ljava/lang/String;)V
    .locals 51

    move-object/from16 v3, p3

    move-object/from16 v2, p2

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2078;->activity:Landroid/app/Activity;

    iput-object v2, v0, LX/2078;->image:Landroid/widget/ImageView;

    iput-object v3, v0, LX/2078;->url:Ljava/lang/String;

    return-void
.end method

.method public static native cncs(Ljava/lang/Object;)Landroid/widget/ImageView;
.end method

.method public static native onoo(Ljava/lang/Object;)Ljava/lang/String;
.end method

.method public static native ooos(Ljava/lang/Object;)Landroid/app/Activity;
.end method


# virtual methods
.method public native run()V
.end method
