package fr.amu.iut.noel.lycanthrope;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AgeCategoryTest {

    @Test
    void testFromAge() {
        assertEquals(AgeCategory.YOUNG, AgeCategory.fromAge(0));
        assertEquals(AgeCategory.YOUNG, AgeCategory.fromAge(1));
        assertEquals(AgeCategory.ADULT, AgeCategory.fromAge(2));
        assertEquals(AgeCategory.ADULT, AgeCategory.fromAge(9));
        assertEquals(AgeCategory.OLD, AgeCategory.fromAge(10));
        assertEquals(AgeCategory.OLD, AgeCategory.fromAge(15));
    }

    @Test
    void testGetters() {
        assertEquals("young", AgeCategory.YOUNG.getLabel());
        assertEquals(0.5, AgeCategory.YOUNG.getLevelCoefficient());
        assertEquals(0.01, AgeCategory.YOUNG.getTransformationRate());

        assertEquals("adult", AgeCategory.ADULT.getLabel());
        assertEquals(1.0, AgeCategory.ADULT.getLevelCoefficient());
        assertEquals(0.02, AgeCategory.ADULT.getTransformationRate());

        assertEquals("old", AgeCategory.OLD.getLabel());
        assertEquals(0.7, AgeCategory.OLD.getLevelCoefficient());
        assertEquals(0.06, AgeCategory.OLD.getTransformationRate());
    }
}