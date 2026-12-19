package com.electricversion.geneticgoats.model.modeldata;

import com.electricversion.geneticgoats.model.ModelEnhancedGoat;
import com.mojang.math.Vector3f;
import mokiyoki.enhancedanimals.model.modeldata.Phenotype;
import mokiyoki.enhancedanimals.model.util.ModelHelper;
import net.minecraft.util.Mth;

import java.util.List;

import static com.electricversion.geneticgoats.model.ModelEnhancedGoat.MAX_HORN_LENGTH;
import static com.electricversion.geneticgoats.util.AddonUtils.getDigit;
import static net.minecraft.util.Mth.clamp;

// The phenotype class is used for storing model data related to immutable genetic traits that need to be accessed by the model
public class GoatPhenotype implements Phenotype {
    public EarLength getEarLength() {
        return earLength;
    }

    public float getEarZRot() {
        return earZRot;
    }

    public float getEarX() {
        return earX;
    }

    public float getEarXRot() {
        return earXRot;

    }

    public float getEarZ() {
        return earZ;
    }

    public float getEarY() {
        return earY;
    }

    public float getEarYRot() {
        return earYRot;
    }

    public float getSmallEarPivotZ() {
        return smallEarPivotZ;
    }

    public float getMuzzleXRot() {
        return muzzleXRot;
    }

    public float getMuzzleY() {
        return muzzleY;
    }

    public boolean isShortMuzzled() {
        return shortMuzzled;
    }

    public float getMouthXRot() {
        return mouthXRot;
    }

    public float getBeardZ() {
        return beardZ;
    }

    public float getBeardY() {
        return beardY;
    }

    public float getBodyHeight() {
        return bodyHeight;
    }

    public float getNeckDepth() {
        return neckDepth;
    }

    public float getNeckWidth() {
        return neckWidth;
    }


    public List<Float> getFullBodyScalings() {
        return fullBodyScalings;
    }

    public float getUpperLegHeight() {
        return upperLegHeight;
    }

    public List<Float> getHeadScalings() {
        return headScalings;
    }

    public List<Float> getLowerMuzzleScalings() {
        return lowerMuzzleScalings;
    }

    public List<Float> getMouthScalings() {
        return mouthScalings;
    }

    public boolean isBearded() {
        return bearded;
    }

    public int getHornLength() {
        return hornLength;
    }

    public Vector3f getHornLeftRotation(int segment) {
        return hornLeftRotations[segment];
    }

    public Vector3f getHornRightRotation(int segment) {
        return hornRightRotations[segment];
    }

    public Vector3f getHornYOffset(int segment) {
        return hornOffsets[segment];
    }

    public List<Float> getHornScalings() {
        return hornScalings;
    }

    public boolean isLongHaired() {
        return longHaired;
    }

    public boolean isFemale() {
        return female;
    }

    public boolean isHeadWooled() {
        return headWooled;
    }

    public boolean isAngora() {
        return angora;
    }

    public Vector3f getFullHornLeftRotation() {
        return fullHornLeftRotation;
    }

    public Vector3f getFullHornRightRotation() {
        return fullHornRightRotation;
    }

    public boolean isWattled() {
        return wattled;
    }

    public float getUpperMouthY() {
        return upperMouthY;
    }

    public boolean isPolled() {
        return polled;
    }

    public enum EarLength {
        GOPHER,
        ELF,
        SMALL,
        NORMAL,
        LONG1,
        LONG2,
        LONG3,
    }

    // Ear Settings
    private EarLength earLength;
    private float earXRot;
    private float earYRot;
    private float earZRot; //Ear angle from -1 (upwards) to 1 (lopped)
    private float earX;
    private float earY;
    private float earZ;
    private float smallEarPivotZ;

    //Muzzle Settings
    private float mouthScaleZ;
    private float upperMouthScaleZ;
    private float upperMouthY;
    private float muzzleXRot;
    private float muzzleY;
    private boolean shortMuzzled;
    private float mouthXRot;
    private float beardZ;
    private float beardY;

    //Beard & Hair Settings
    private boolean bearded;
    private boolean longHaired;
    private boolean headWooled;
    private boolean angora;

    //Body Settings
    private float bodyWidth;
    private float bodyHeight;
    private float neckDepth;
    private float neckWidth;
    private float headWidth;
    private final float upperLegHeight;
    private final List<Float> fullBodyScalings;
    private final List<Float> headScalings;
    private final List<Float> lowerMuzzleScalings;
    private final List<Float> mouthScalings;

    // Horn Settings
    private int hornLength;
    private Vector3f fullHornLeftRotation;
    private Vector3f fullHornRightRotation;
    private Vector3f[] hornLeftRotations;
    private Vector3f[] hornRightRotations;
    private Vector3f[] hornOffsets;
    private List<Float> hornScalings;
    private boolean polled;

    // Misc Settings
    private boolean wattled;

    // General
    private final boolean female;

    private void calculateEars(int[] genes) {
        if (genes[30] == 2 || genes[31] == 2) {
            // Gopher Ears when homozygous, Elf Ears when heterozygous
            earLength = genes[30] == genes[31] ? EarLength.GOPHER : EarLength.ELF;
        } else {
            int earLengthCounter = 0;
            // Ear Size 1
            if (genes[14] == 3 || genes[15] == 3) {
                earLengthCounter += (genes[14] == genes[15]) ? 2 : 1;
            } else if (genes[14] == 2 || genes[15] == 2) {
                earLengthCounter += 1;
            }
            // Ear Size 2
            if (genes[16] == 3 || genes[17] == 3) {
                earLengthCounter += (genes[16] == genes[17]) ? 2 : 1;
            } else if (genes[16] == 2 || genes[17] == 2) {
                earLengthCounter += 1;
            }
            switch (earLengthCounter) {
                case 4 -> earLength = EarLength.LONG3;
                case 3 -> earLength = EarLength.LONG2;
                case 2 -> earLength = EarLength.LONG1;
                case 1 -> earLength = EarLength.NORMAL;
                default -> earLength = EarLength.SMALL;
            }
        }
        // Ear Flop
        float earFlop = 0.25F;
        earFlop += 0.75F * ((genes[18] + genes[19] + genes[20] + genes[21] - 4) / 6F);
        earFlop -= 0.25F * ((genes[22] + genes[23] - 2) / 4F);
        earFlop = clamp(earFlop, polled ? 0F : 0.25F, 1F); // 0 to 1

        float earForward = clamp((genes[24] + genes[25] - 2) / 4F, 0F, 1F);  // 0 to 1
        float earLowering = 0;
        if (genes[26] == 2 || genes[27] == 2) {
            // Ear Height 1
            earLowering = 0.5F;
        }
        if (genes[28] == 2 || genes[29] == 2) {
            // Ear Height 2
            earLowering += 0.5F;
        }

        earXRot = 0F;
        earYRot = 0F;
        earZRot = (earFlop * 2F) - 1;
        earY = 0.01F;
        earZ = -2.05F;
        smallEarPivotZ = 0F;

        switch (earLength) {
            case GOPHER -> {
                earZRot = -0.1F;
                earX = 3F;
                earY = 0.01F;
            }
            case ELF -> {
                earZRot = -0.5F;
                earX = 3F;
                earY = 1F;
            }
            case SMALL, NORMAL -> {
                earZRot = (earZRot * 0.8F);
                earY += earLowering / 2F;
                if (earZRot > 0.5F) {
                    // High Flop
                    earXRot = 1F;
                    earZ -= 1F;
                    smallEarPivotZ = 1F - earForward;
                    if (earForward > 0F) {
                        earXRot += 0.75F * earForward;
                        earYRot += 0.35F * earForward * earFlop;
                        earZRot += 0.1F * earForward;
                    }
                } else if (earZRot > -0.25F) {
                    // Medium Flop
                    earXRot = 0.5F;
                    earZ -= 1F;
                    if (earForward > 0F) {
                        earXRot += (0.2F * earFlop) + earForward * earFlop;
                        earYRot += 0.25F * earForward * earFlop;
                        earZRot += 0.1F;
                    }
                }
            }
            case LONG1 -> {
                earZRot = (earZRot * 0.2F) + 0.75F;
                earY += 0.5F + earLowering;
                earZ -= 2F;
                if (earForward > 0F) {
                    earXRot += 0.75F * earForward * earFlop;
                    earYRot += 0.25F * earForward * earFlop;
                    earZRot += 0.1F * earForward * earFlop;
                }
            }
            case LONG2 -> {
                earZRot = (earZRot * 0.1F) + 0.8F;
                earY += 0.5F + earLowering;
                earZ -= 2F;
                if (earForward > 0F) {
                    earXRot += 0.5F * earForward * earFlop;
                    earYRot += 0.125F * earForward * earFlop;
                    earZRot += 0.05F * earForward * earFlop;
                }
            }
            case LONG3 -> {
                earZRot = (earZRot * 0.1F) + 0.85F;
                earY += 0.5F + earLowering;
                earZ -= 2F;
                if (earForward > 0F) {
                    earXRot += 0.25F * earForward * earFlop;
                    earYRot += 0.05F * earForward * earFlop;
                    earZRot += 0.02F * earForward * earFlop;
                }
            }
        }

        if (earLength != EarLength.GOPHER && earLength != EarLength.ELF) {
            earX = earZRot < -0.5F ? 1F : earZRot < 0F ? 2F : 3F;
        }

        earXRot *= Mth.HALF_PI;
        earYRot *= Mth.HALF_PI;
        earZRot *= Mth.HALF_PI;
    }

    private void calculateMuzzle(int[] genes) {
        float originalMuzzleLength = 4.8F;
        float originalMuzzleHeight = 2.4F;
        float originalMouthLength = 4F;

        float romanNose = 0F;
        for (int i = 32; i < 42; i++) {
            // Higher Snout Angle
            if (genes[i] == 2) {
                romanNose += 0.1F;
            }
        }
        for (int i = 42; i < 46; i++) {
            // Lower Snout Angle
            if (genes[i] == 2) {
                romanNose -= 0.0875F;
            }
        }

        if (genes[46] == 2 || genes[47] == 2) {
            originalMuzzleLength = 4.2F;
            shortMuzzled = true;
        }

        mouthXRot = romanNose < 0F ? (romanNose * Mth.HALF_PI * 0.175F) : 0F;

        muzzleXRot = Mth.HALF_PI * 0.125F;
        muzzleY = 1F;
        muzzleY -= romanNose;
        muzzleXRot += Mth.HALF_PI * 0.25F * romanNose;

        upperMouthY = 4F;

        float mouthLengthA = originalMuzzleLength * Mth.sin(Mth.HALF_PI - muzzleXRot);
        float mouthLengthB = originalMuzzleHeight * Mth.cos(Mth.HALF_PI - muzzleXRot);
        mouthScaleZ = (mouthLengthA - (mouthLengthB + 0.2F)) / originalMouthLength; // the 0.2 block difference just looks better
        // Use the pythagorean theorem to get the diagonal length of the muzzle
        float muzzleDiagonalSquared = (originalMuzzleLength*originalMuzzleLength) + (originalMuzzleHeight*originalMuzzleHeight);
        // Now use that to figure out the distance from the top of the muzzle to the bottom of the uppermouth
        float trueMouthLength = (mouthLengthA - (mouthLengthB));
        float upperMouthYDistance = Mth.sqrt(muzzleDiagonalSquared - (trueMouthLength*trueMouthLength));
        upperMouthY = upperMouthYDistance - romanNose;
        upperMouthScaleZ = trueMouthLength/originalMouthLength;

        beardZ = originalMouthLength - (mouthLengthA - (mouthLengthB + 0.2F));
        beardY = romanNose < 0F ? 1F + (Mth.sin(mouthXRot) * originalMouthLength) : 1F;
    }

    private void calculateBody(int[] genes) {
        int meatGeneTotal = 0;
        for (int i = 108; i < 114; i++) {
            // Fatter
            meatGeneTotal += genes[i];
        }
        for (int i = 114; i < 120; i++) {
            // Thinner
            meatGeneTotal -= genes[i];
        }

        float fatness = (meatGeneTotal) / 24F; // Fatness: -1 to 1 (thin/dairy to fat/meaty)
        if (fatness >= 0) {
            // Meaty
            headWidth = 1F + (fatness * 0.2F);
            bodyWidth = 1F + (fatness * 0.3F);
            neckDepth = 1F;
            neckWidth = bodyWidth;
            bodyHeight = fatness * 0.5F;
        } else {
            // Dairy body
            headWidth = 1F + (fatness * 0.025F);
            bodyWidth = 1F + (fatness * 0.1F);
            neckDepth = 1F + (fatness * 0.1F);
            neckWidth = 1F + (fatness * 0.0125F);
            bodyHeight = fatness * 0.25F;
        }
        if (!female) {
            // Male goats should be a little thicker
            headWidth += 0.0125F;
            bodyWidth += 0.05F;
            neckWidth += 0.025F;
        }
        earX += (headWidth * 3) - 3; // Move the ears to account for the difference
    }

    private void calculateHair(int[] genes) {
        // Beard
        if (genes[70] == 2 || genes[71] == 2) {
            // At least one copy of the beardless gene
            if (female) {
                // One copy is all we need to suppress the beard in females
                bearded = false;
            } else {
                // If only het for beardless, the male can still have a beard
                bearded = genes[70] != genes[71];
            }
        } else {
            // No copies of beardless, thus the goat has a beard
            bearded = true;
        }
        // Overall Hair Length
        longHaired = genes[50] == 2 && genes[51] == 2;
        // Angora Wool
        if (genes[134] == 2 || genes[135] == 2) {
            angora = true;
            headWooled = genes[136] == 2 && genes[137] == 2;
        } else {
            angora = false;
            headWooled = false;
        }
    }

    private float[] calculateHornSegment(int geneValue, float wildtypeX, float xMin, float xMax, float zMin, float zMax) {
        if (geneValue == 1) {
            return new float[]{wildtypeX * Mth.HALF_PI, 0F};
        }

        float[] lerpFactors = {
                0.5F, 0.5F,
                0F, 0.125F, 0.25F, 0.375F,
                0.625F, 0.75F, 0.875F, 1F,
        };

//        float[] digitXRotations = {
//                0F, 0F,
//                0.25F, 0.1875F, 0.125F, 0.0625F,
//                -0.225F, -0.25F, -0.3125F, -0.375F,
//        };
//
//        float[] digitZRotations = {
//                0F, 0F,
//                -0.375F, -0.25F, -0.1875F, -0.125F,
//                0.125F, 0.1875F, 0.25F, 0.375F,
//        };

        float xRot = Mth.lerp(lerpFactors[getDigit(geneValue, 0)], xMin, xMax);
        float zRot = Mth.lerp(lerpFactors[getDigit(geneValue, 1)], zMin, zMax);

        return new float[]{xRot * Mth.HALF_PI, zRot * Mth.HALF_PI};
    }

    private void calculateHorns(int[] genes) {
        if (polled) {
            return; // It would be pointless to calculate horns on a hornless goat!
        }
        hornLength = female ? MAX_HORN_LENGTH - 4 : MAX_HORN_LENGTH;
        float hornThickness = 1F;
        hornOffsets = new Vector3f[MAX_HORN_LENGTH];
        hornLeftRotations = new Vector3f[MAX_HORN_LENGTH];
        hornRightRotations = new Vector3f[MAX_HORN_LENGTH];

        float[] hornXRots = new float[MAX_HORN_LENGTH];
        float[] hornYRots = new float[MAX_HORN_LENGTH];
        float[] hornZRots = new float[MAX_HORN_LENGTH];

        // Horn Base
        float xMin = 0F;
        float xMax = isFemale() ? -0.25F : -0.375F;
        float zMin = isFemale() ? -0.0625F : -0.125F;
        float zMax = isFemale() ? 0.25F : 0.375F;
        float[] baseRots1 = calculateHornSegment(genes[154], 0, xMin, xMax, zMin, zMax);
        float[] baseRots2 = calculateHornSegment(genes[155], 0, xMin, xMax, zMin, zMax);
        // Note the divide by 4 - this gene is intentionally only half as strong as the others
        float fullHornXRot = (baseRots1[0] + baseRots2[0]) / 4F;
        float fullHornYRot = (0.1875F * Mth.HALF_PI) + ((baseRots1[1] + baseRots2[1]) / 4F);
        fullHornLeftRotation = new Vector3f(fullHornXRot, 0f, fullHornYRot);
        fullHornRightRotation = new Vector3f(fullHornXRot, 0f, -fullHornYRot);

        // Horn Root
        float[] rootRots1 = calculateHornSegment(genes[90], 0, xMin, xMax, zMin, zMax);
        float[] rootRots2 = calculateHornSegment(genes[91], 0, xMin, xMax, zMin, zMax);
        // Note the divide by 4 - this gene is intentionally only half as strong as the others
        hornXRots[0] = (rootRots1[0] + rootRots2[0]) / 4F;
        hornZRots[0] = (rootRots1[1] + rootRots2[1]) / 4F;

        // Horn Middle 1
        xMin = isFemale() ? 0F : 0.0625F;
        float[] middle1Rots1 = calculateHornSegment(genes[92], -0.125F, xMin, xMax, zMin, zMax);
        float[] middle1Rots2 = calculateHornSegment(genes[93], -0.125F, xMin, xMax, zMin, zMax);
        hornXRots[4] = (middle1Rots1[0] + middle1Rots2[0]) / 2F;
        hornZRots[4] = (middle1Rots1[1] + middle1Rots2[1]) / 2F;

        // Horn Middle 2
        xMin = isFemale() ? 0F : 0.125F;
        zMin = isFemale() ? -0.0625F : -0.25F;
        float[] middle2Rots1 = calculateHornSegment(genes[94], -0.125F, xMin, xMax, zMin, zMax);
        float[] middle2Rots2 = calculateHornSegment(genes[95], -0.125F, xMin, xMax, zMin, zMax);
        hornXRots[8] = (middle2Rots1[0] + middle2Rots2[0]) / 2F;
        hornZRots[8] = (middle2Rots1[1] + middle2Rots2[1]) / 2F;

        // Horn Middle 3
        xMin = isFemale() ? 0F : 0.25F;
        float[] middle3Rots1 = calculateHornSegment(genes[96], -0.1875F, xMin, xMax, zMin, zMax);
        float[] middle3Rots2 = calculateHornSegment(genes[97], -0.1875F, xMin, xMax, zMin, zMax);
        hornXRots[12] = (middle3Rots1[0] + middle3Rots2[0]) / 2F;
        hornZRots[12] = (middle3Rots1[1] + middle3Rots2[1]) / 2F;

        // Horn Tip
        xMin = isFemale() ? 0F : 0.375F;
        float[] tipRots1 = calculateHornSegment(genes[98], -0.1875F, xMin, xMax, zMin, zMax);
        float[] tipRots2 = calculateHornSegment(genes[99], -0.1875F, xMin, xMax, zMin, zMax);
        hornXRots[16] = (tipRots1[0] + tipRots2[0]) / 2F;
        hornZRots[16] = (tipRots1[1] + tipRots2[1]) / 2F;

        // Manually interpolate the even numbered midpoints
        hornXRots[2] = Mth.lerp(0.25F, hornXRots[0], hornXRots[4]);
        hornXRots[6] = Mth.lerp(0.75F, hornXRots[4], hornXRots[8]);
        hornXRots[10] = Mth.lerp(0.25F, hornXRots[8], hornXRots[12]);
        hornXRots[14] = Mth.lerp(0.75F, hornXRots[12], hornXRots[16]);

        hornZRots[2] = Mth.lerp(0.25F, hornZRots[0], hornZRots[4]);
        hornZRots[6] = Mth.lerp(0.75F, hornZRots[4], hornZRots[8]);
        hornZRots[10] = Mth.lerp(0.25F, hornZRots[8], hornZRots[12]);
        hornZRots[14] = Mth.lerp(0.75F, hornZRots[12], hornZRots[16]);

        // Horn Length

        if (genes[100] == 2 || genes[101] == 2) {
            hornLength -= 2;
        } else if (genes[100] == 3 && genes[101] == 3) {
            hornThickness += isFemale() ? 0.125F : 0.25F;
        }

        if (genes[102] != 1 || genes[103] != 1) {
            hornLength -= 3;
            if (genes[102] == 3 || genes[103] == 3) {
                hornThickness += 0.5F;
            }
        }
        if (genes[104] != 1 || genes[105] != 1) {
            hornLength -= 3;
            if (genes[104] == 3 || genes[105] == 3) {
                hornThickness += 0.5F;
            }
        }


        for (int i = 0; i < MAX_HORN_LENGTH; i++) {
            if (i % 2 != 0) { // Odd numbered indices should be interpolated
                hornXRots[i] = (hornXRots[i - 1] + hornXRots[i + 1]) / 2F;
                hornYRots[i] = (hornYRots[i - 1] + hornYRots[i + 1]) / 2F;
                hornZRots[i] = (hornZRots[i - 1] + hornZRots[i + 1]) / 2F;
            }
            float parentDeform = i == 0 ? 0F : ModelEnhancedGoat.getHornSegmentDeform(i - 1);
            hornOffsets[i] = new Vector3f(0F, i == 0 ? 0F : -(2F + (2F * parentDeform)), 0F);
            hornLeftRotations[i] = new Vector3f(hornXRots[i], hornYRots[i], hornZRots[i]);
            hornRightRotations[i] = new Vector3f(hornXRots[i], -hornYRots[i], -hornZRots[i]);
        }

        hornScalings = ModelHelper.createScalings(hornThickness, 0F, 0F, 0F);
    }

    public GoatPhenotype(int[] genes, boolean isFemale) {
        female = isFemale;
        wattled = genes[156] == 2 || genes[157] == 2;
        polled = genes[158] == 2 || genes[159] == 2 || (genes[158] == 3 && genes[159] == 3); // Needed for both calculateEars and calculateHorns
        calculateHair(genes);
        calculateEars(genes);
        calculateMuzzle(genes);
        calculateBody(genes);
        calculateHorns(genes);
        // Generate Scalings
        upperLegHeight = (5F - bodyHeight) / 5F;
        fullBodyScalings = ModelHelper.createScalings(bodyWidth, 1F, 1F, 0F, 0F, 0F);
        headScalings = ModelHelper.createScalings(headWidth, 1F, 1F, 0F, 0F, 0F);
        lowerMuzzleScalings = ModelHelper.createScalings(0.999F * headWidth, 1F, upperMouthScaleZ, 0F, 0F, 0F);
        mouthScalings = ModelHelper.createScalings(0.999F * headWidth, 1F, mouthScaleZ, 0F, 0F, 0F);
    }
}
